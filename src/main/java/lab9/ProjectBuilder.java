package lab9;

public abstract class ProjectBuilder {

    protected Project project = new Project(); // об'єкт, що формується

    public ProjectBuilder setName(String name) {
        project.name = name; // присвоєння значення
        return this; // для ланцюжка викликів
    }

    public ProjectBuilder setBudget(double budget) {
        project.budget = budget; // встановлення значення
        return this;
    }

    public ProjectBuilder setDeadline(int deadline) {
        project.deadline = deadline; // фіксація параметра
        return this;
    }

    public Project getResult() {
        return project; // поточний стан об'єкта
    }

    public abstract Project build(); // фінальна збірка
}