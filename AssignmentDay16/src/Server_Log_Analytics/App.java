
package Server_Log_Analytics;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.IntStream;

public class App {

    public record LogEntry(String timestamp,String service,String level,String message,int responseTime) {}

    public static void main(String[] args)
    {
        try (Stream<String> lines = Files.lines(Path.of("src/Server_Log_Analytics/server.log")))
        {
            List<LogEntry> entries = lines.map(line -> {
                        try {
                            String[] parts = line.split("\\|", -1);
                            if (parts.length != 5)
                            {
                                throw new IllegalArgumentException("Invalid log format");
                            }
                            return new LogEntry(parts[0].trim(),parts[1].trim(),parts[2].trim(),parts[3].trim(),Integer.parseInt(parts[4].trim()));
                        }
                        catch (IllegalArgumentException e)
                        {
                            System.out.println("Skipping malformed line: " + line);
                            return null;
                        }
                    })
                    .filter(entry -> entry != null)
                    .collect(Collectors.toList());
            System.out.print("\nTask 1");
            entries.forEach(System.out::println);
            System.out.print("\nTask 2");
            entries.stream()
                    .filter(entry -> entry.level().equals("ERROR"))
                    .map(LogEntry::message)
                    .flatMap(message -> Stream.of(message))
                    .distinct()
                    .sorted()
                    .limit(10)
                    .forEach(System.out::println);

            System.out.print("\nTask 3");
            Map<String, Long> errorsPerHour = entries.stream()
                    .filter(entry -> entry.level().equals("ERROR"))
                    .collect(Collectors.groupingBy(
                            entry -> entry.timestamp().substring(11, 13),
                            Collectors.counting()
                    ));
            System.out.println("Errors per hour:");
            errorsPerHour.forEach((hour, count) ->
                    System.out.println(hour + ":00 = " + count));
            Map<String, Double> averagePerService = entries.stream()
                    .collect(Collectors.groupingBy(
                            LogEntry::service,
                            Collectors.averagingDouble(LogEntry::responseTime)
                    ));
            System.out.println("Average response time per service:");
            averagePerService.forEach((service, average) ->
                    System.out.println(service + " = " + average));

            System.out.print("\nTask 4");
            Optional<Integer> maxUsingReduce = entries.stream()
                    .map(LogEntry::responseTime)
                    .reduce(Integer::max);
            Optional<Integer> maxUsingMax = entries.stream()
                    .map(LogEntry::responseTime)
                    .max(Integer::compareTo);
            System.out.println("Maximum using reduce: " + maxUsingReduce.orElse(0));
            System.out.println("Maximum using max: " + maxUsingMax.orElse(0));
            String serviceList = entries.stream()
                    .map(LogEntry::service)
                    .distinct()
                    .sorted()
                    .collect(Collectors.joining(", "));
            System.out.println("Service list: " + serviceList);

            System.out.print("\nTask 5");
            if (!entries.isEmpty())
            {
                List<LogEntry> largeList = IntStream.range(0, 100000)
                        .mapToObj(i -> entries.get(i % entries.size()))
                        .collect(Collectors.toList());
                long start = System.nanoTime();
                long streamCount = largeList.stream()
                        .filter(entry -> entry.level().equals("ERROR"))
                        .count();
                long streamTime = System.nanoTime() - start;
                start = System.nanoTime();
                long loopCount = 0;
                for (LogEntry entry : largeList)
                {
                    if (entry.level().equals("ERROR"))
                    {
                        loopCount++;
                    }
                }
                long loopTime = System.nanoTime() - start;
                start = System.nanoTime();
                long parallelCount = largeList.parallelStream()
                        .filter(entry -> entry.level().equals("ERROR"))
                        .count();
                long parallelTime = System.nanoTime() - start;
                System.out.println("Total records: " + largeList.size());
                System.out.println("Stream count: " + streamCount);
                System.out.println("Loop count: " + loopCount);
                System.out.println("Parallel stream count: " + parallelCount);
                System.out.println("Stream time: " + streamTime + " ns");
                System.out.println("Loop time: " + loopTime + " ns");
                System.out.println("Parallel stream time: " + parallelTime + " ns");
                 }
        }
        catch (IOException e)
        {
            System.out.println("Error reading log file: " + e.getMessage());
        }
    }
}
