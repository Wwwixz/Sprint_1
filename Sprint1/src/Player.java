import java.util.Random;
import java.util.Scanner;

// О игроке
public class Player {
    private int x, y; // Текущие расположение игрока
    private int hp; // Текущее кол-во здоровья у игрока
    private String model; // Отображение игрока на карте "🧙"
    private boolean inGame; // Для проверки: идёт ли игра
    private Scanner scanner;
    private Random random;

    // Создаём игрока(всё будет с начальной точки)
    public Player(int y, int x, int hp, String model) {
        this.y = y;
        this.x = x;
        this.hp = hp;
        this.model = model;
        this.inGame = false;
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    // Ход игрока
    public void makeMove(String direction, Map map, int difficulty) {
        int newX = x;
        int newY = y;

        switch (direction) {
            case "w":
                newY--;
                break; // Вверх
            case "s":
                newY++;
                break; // Вниз
            case "a":
                newX--;
                break; // Влево
            case "d":
                newX++;
                break; // Вправо
        }

        if (newX < 1 || newX > map.getSize() || newY < 1 || newY > map.getSize()) { // Проверка, чтобы игрок не смог выйти за пределы игрового поля
            System.out.println("Нельзя выйти за пределы поля!");
            return;
        }

        String targetCell = map.getCell(newX, newY); // Узнаём, что находится в клетке куда перешёл игрок

        if (targetCell.equals("  ")) { // Если поле пустое
            moveTo(newX, newY, map);
            System.out.println("Переместились на пустую клетку");
        } else if (targetCell.equals("\uD83C\uDFF0")) { // Если в поле замок
            moveTo(newX, newY, map);
            System.out.println("Вы достигли замка!");
        } else if (targetCell.equals("\uD83D\uDC7A") || targetCell.equals("\uD83E\uDDDF\u200D")) { // Если на поле какой-нибкдь из монстров
            boolean isBigMonster = targetCell.equals("\uD83D\uDC7A"); // Определяем тип монстра (монстр большой?)
            boolean won = fight(isBigMonster, difficulty); // Узнаём, победил ли игрок монстра

            if (won) { // Если победил
                System.out.println("Вы победили монстра!");
                moveTo(newX, newY, map); // Пермещаем игрока на поле вместо монстра
            } else { // Если проиграл
                hp--;
                System.out.println("Вы проиграли! Потеряна одна жизнь. Осталось жизней: " + hp);
            }
        }
    }

    // Решение задач
    private boolean fight(boolean isBigMonster, int difficulty) {
        System.out.println(isBigMonster ?
                "Вы встретили БОЛЬШОГО монстра (\uD83D\uDC7A)!" :
                "Вы встретили маленького монстра (\uD83E\uDDDF\u200D)!");

        int a, b, answer; // Числа для примеров

        // Если монстр большой
        if (isBigMonster) {
            switch (difficulty) { // Залачи по выбранной сложности
                case 1: // Лёгкий уровень
                    a = random.nextInt(20) + 10;
                    b = random.nextInt(20) + 10;
                    System.out.println("Решите пример: " + a + " + " + b + " = ?");
                    answer = a + b;
                    break;
                case 2: // Средний уровень
                    a = random.nextInt(30) + 20;
                    b = random.nextInt(20) + 10;
                    System.out.println("Решите пример: " + a + " - " + b + " = ?");
                    answer = a - b;
                    break;
                case 3: // Сложный уровень
                    a = random.nextInt(15) + 5;
                    b = random.nextInt(10) + 2;
                    System.out.println("Решите пример: " + a + " × " + b + " = ?");
                    answer = a * b;
                    break;
                default:
                    answer = 0;
            }
        } else { // Если монстр маленький (всегда будет простое сложение)
            a = random.nextInt(15) + 5;
            b = random.nextInt(15) + 5;
            System.out.println("Решите пример: " + a + " + " + b + " = ?");
            answer = a + b;
        }

        // Запрашиваем ответ у игрока
        System.out.print("Ваш ответ: ");
        int userAnswer;
        try {
            userAnswer = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Ошибка ввода!");
            return false; // Неправильный ввод = поражение
        }

        return userAnswer == answer; // Если ответ правильный
    }

    // Метод перемещения игрока на новую клетку
    private void moveTo(int newX, int newY, Map map) {
        map.setCell(x, y, "  "); // Очищаем старую позицию
        x = newX;
        y = newY;
        map.setCell(x, y, model); // Ставим игрока на новую позицию
    }

    public int getX() { // Получаем координату X у игрока
        return x;
    }

    public int getY() { // Получаем координату Y у игрока
        return y;
    }

    public int getHp() { // Получаем кол-во здоровья у игрока
        return hp;
    }
}