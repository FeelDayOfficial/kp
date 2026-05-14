package lab9;

public class AgileProjectBuilder extends ProjectBuilder {

    @Override
    public Project build() {

        project.type = "Agile"; // фіксація типу

        if (project.deadline == 0) {
            project.deadline = 30; // дефолтне значення
        }

        if (project.budget == 0) {
            project.budget = 10000; // початкове значення
        }

        return project; // фінальний результат
    }
}