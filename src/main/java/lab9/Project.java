package lab9;

public class Project {

    String name;
    double budget;
    int deadline;
    String type;

    @Override
    public String toString() {
        return "Project{" +
                "type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", budget=" + budget +
                ", deadline=" + deadline +
                '}';
    }
}
