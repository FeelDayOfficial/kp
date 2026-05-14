package lab9;

public class WaterfallProjectBuilder extends ProjectBuilder {

    @Override
    public Project build() {

        project.type = "Waterfall"; // фіксація типу

        if (project.deadline == 0) {
            project.deadline = 60; // значення за замовчуванням
        }

        return project; // завершення побудови
    }
}