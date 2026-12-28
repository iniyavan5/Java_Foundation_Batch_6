package Course_Waitlist;

import java.util.*;

public class App {
    public static int totalCapacity(List<? extends Course> courses)
    {
        int total = 0;
        for (Course c : courses)
        {
            total += c.getCapacity();
        }
        return total;
    }
    static void main(String[] args) {
        System.out.println("Task1");
        PriorityQueue<Learner> waitlist = new PriorityQueue<>(
                Comparator.comparing(Learner::isSenior)
                .reversed()
                .thenComparingInt(Learner::getRegisterOrder)
        );
        waitlist.add(new Learner("Arun", false, 1));
        waitlist.add(new Learner("Bala", true, 2));
        waitlist.add(new Learner("David", false, 3));
        waitlist.add(new Learner("Kumar", true, 4));
        waitlist.add(new Learner("Ravi", false, 5));

        System.out.println("Course Waitlist:");
        while (!waitlist.isEmpty())
        {
            Learner learner = waitlist.poll();
            System.out.println(learner.getName());
        }
        System.out.println("\nTask2");
        ArrayList<String> registrations = new ArrayList<>();
        registrations.add("Arun");
        registrations.add("Bala");
        registrations.add("David");
        registrations.add("Arun");
        registrations.add("Kumar");
        registrations.add("Bala");
        registrations.add("Ravi");
        System.out.println("Before removing duplicates: " + registrations);
        HashSet<String> uniqueRegistrations = new HashSet<>(registrations);
        int removed = registrations.size() - uniqueRegistrations.size();
        System.out.println("After removing duplicates: " + uniqueRegistrations);
        System.out.println("Number of duplicates removed: " + removed);

        System.out.println("\nTask3");
        ArrayList<Learner> learners = new ArrayList<>();
        learners.add(new Learner("Arun", "Java", 85));
        learners.add(new Learner("Bala", "Python", 75));
        learners.add(new Learner("David", "Java", 90));
        learners.add(new Learner("Kumar", "Python", 80));
        learners.add(new Learner("Ravi", "Java", 70));
        learners.sort(
                Comparator.comparing(Learner::getCourse)
                        .thenComparingInt(Learner::getScore)
                        .thenComparing(Learner::getName)
        );
        System.out.println("Sorting by Course, Score and Name:");
        for (Learner l : learners)
        {
            System.out.println(l.getCourse() + " " + l.getScore() + " " + l.getName());
        }
        System.out.println("\nTask4");
        TreeSet<Learner> learners1 = new TreeSet<>(
                Comparator.comparingInt(Learner::getScore)
        );

        learners1.add(new Learner("Arun", "Java", 85));
        learners1.add(new Learner("Bala", "Python", 75));
        learners1.add(new Learner("David", "Java", 90));
        learners1.add(new Learner("Kumar", "Python", 80));
        System.out.println("Learners sorted by score:");
        for (Learner l : learners1)
        {
            System.out.println(l.getName() + " " + l.getScore());
        }
        ArrayList<Course> courses = new ArrayList<>();
        courses.add(new Course("Java", 30));
        courses.add(new Course("Python", 40));
        courses.add(new Course("SQL", 20));
        System.out.println("Total Course Capacity: " + totalCapacity(courses));
        System.out.println("\nTask5");
        Integer[] marks = {85, 45, 90, 60, 75};
        Arrays.sort(marks);
        System.out.println("Sorted Marks:");
        System.out.println(Arrays.toString(marks));
        int position = Arrays.binarySearch(marks, 75);
        System.out.println("75 found at index: " + position);
        ArrayList<String> names = new ArrayList<>();
        names.add("Arun");
        names.add("Bala");
        names.add("David");
        names.add("Kumar");
        names.add("Ravi");
        Collections.reverse(names);
        System.out.println("Reversed Names:");
        System.out.println(names);
        List<String> finalNames = Collections.unmodifiableList(names);
        System.out.println("Unmodifiable List:");
        System.out.println(finalNames);
    }
}
