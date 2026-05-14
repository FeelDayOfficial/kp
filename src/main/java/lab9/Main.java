package lab9;

public class Main {

    public static void main(String[] args) {

        Project waterfall = new WaterfallProjectBuilder()
                .setName("Bank System") // ініціалізація параметра
                .setBudget(200000)      // встановлення значення
                .build();               // завершення створення

        Project agile = new AgileProjectBuilder()
                .setName("AI Startup")  // ініціалізація параметра
                .setBudget(50000)       // встановлення значення
                .setDeadline(20)        // перевизначення
                .build();               // фіналізація

        Project agileFlexible = new AgileProjectBuilder()
                .setName("Chat App")    // мінімальна ініціалізація
                .build();               // використання значень за замовчуванням

        System.out.println(waterfall); // вивід результату
        System.out.println(agile);
        System.out.println(agileFlexible);
    }
}