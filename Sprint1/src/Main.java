// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Player player = new Player(5, 3, 3, "\uD83E\uDDD9\u200D");
        Map gameMap = new Map(5, player);
        Scanner scanner = new Scanner(System.in);
        int difficulty; // Сложность игры (1-3)

        System.out.println("Добро пожаловать в Sprint1");
        System.out.println("Помогите герою (\uD83E\uDDD9\u200D) добраться до замка (\uD83C\uDFF0), преодолевая испытания монстров!\n");

        while (true) { // Запрос на начало игры
            System.out.print("Начать игру? (Y/N): ");
            String beginAnswer = scanner.nextLine();
            if (beginAnswer.equalsIgnoreCase("Y")) {
                System.out.println();
                break;
            } else if (beginAnswer.equalsIgnoreCase("N")) {
                System.out.println("До встречи!");
                return;
            } else {
                System.out.println("Пожалуйста, введите Y или N");
            }
        }

        System.out.println("Выберите уровень сложности:");
        System.out.println("1 - Легко (задания проще)");
        System.out.println("2 - Средне");
        System.out.println("3 - Сложно (задания сложнее)");

        while (true) { // Уровень слонжости
            try {
                System.out.print("Ввод: ");
                difficulty = scanner.nextInt(); // Ввод сложности игры (1-3)
                scanner.nextLine();

                // Проверяем ввод уровня пользователя
                if (difficulty >= 1 && difficulty <= 3) {
                    System.out.println("Выбрана сложность: " +
                            (difficulty == 1 ? "Легко" : difficulty == 2 ? "Средне" : "Сложно"));
                    break;
                } else {
                    System.out.println();
                    System.out.println("Введите число от 1 до 3\n");
                }
            } catch (Exception e) {
                System.out.println();
                System.out.println("Введите корректное число\n");
                scanner.nextLine();
            }
        }

        gameMap.generateFixedMap(); // Создание карты
        gameMap.displayMap(); // Отображение карты

        System.out.println("\nУправление: w - вверх, s - вниз, a - влево, d - вправо");
        System.out.println("Всего жизней: 3");

        while (player.getHp() > 0) { // Игровой цикл
            System.out.println("\n\u2764\uFE0F Жизни: " + player.getHp());
            System.out.print("Ваш ход (w/a/s/d): ");

            String move = scanner.nextLine().toLowerCase(); // Получаем ввод хода и переводим в нижний регистр

            // Проверка ввода пользоваетля
            if (move.length() == 1 && "wasd".contains(move)) {
                player.makeMove(move, gameMap, difficulty);
                gameMap.displayMap();
            } else {
                System.out.println("Неверная команда! Используйте w, a, s, d");
            }

            if (player.getY() == 1 && player.getX() == 3) { // Игрок дошёл до замка
                System.out.println("\n\uD83D\uDC51 WIN! Вы добрались до замка! Поздравляю.");
                break;
            }
        }

        if (player.getHp() <= 0) { // У игрока закончились жизни
            System.out.println("\n\uD83D\uDC94 Game Over! У вас не осталось жизней. ");
        }
    }
}