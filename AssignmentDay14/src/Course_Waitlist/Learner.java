package Course_Waitlist;

import com.sun.source.tree.BreakTree;

public class Learner implements Comparable<Learner>{
    private final String name;
    private final boolean senior;
    private final int registerOrder;
    private final String course;
    private final int score;

    public Learner(String name, boolean senior, int registerOrder) {
        this.name = name;
        this.senior = senior;
        this.registerOrder = registerOrder;
        this.course="";
        this.score=0;
    }

    public Learner(String name,String course,int score)
    {
        this.name=name;
        this.course=course;
        this.score=score;
        this.registerOrder=0;
        this.senior=false;
    }

    public String getCourse() {
        return course;
    }

    public int getScore() {
        return score;
    }

    public String getName() {
        return name;
    }

    public boolean isSenior() {
        return senior;
    }

    public int getRegisterOrder() {
        return registerOrder;
    }
    @Override
    public int compareTo(Learner other)
    {
        return this.course.compareTo(other.course);
    }
}
