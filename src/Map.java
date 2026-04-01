public class Map {
    private int size; // Размер карты (5х5)
    private String[][] grid; // Хранение всех клеток карты
    // Объекты на карте
    private static final String EMPTY = "  "; // Пустая клетка
    private static final String CASTLE = "\uD83C\uDFF0"; // Замок
    private static final String HERO = "\uD83E\uDDD9\u200D"; // Главный герой
    private static final String BIG_MONSTER = "\uD83D\uDC7A"; // Большой монстр
    private static final String SMALL_MONSTER = "\uD83E\uDDDF\u200D"; // Маленький монстр

    public Map(int size, Player player) { // Создание карты
        this.size = size;
        this.grid = new String[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = EMPTY;
            }
        }
        grid[player.getY() - 1][player.getX() - 1] = HERO;
    }

    public void generateFixedMap() { // Заполнение нашей карты объектами
        grid[0][2] = CASTLE;

        grid[1][0] = BIG_MONSTER;
        grid[1][1] = BIG_MONSTER;
        grid[1][2] = SMALL_MONSTER;
        grid[1][3] = SMALL_MONSTER;

        grid[2][0] = BIG_MONSTER;
        grid[2][1] = BIG_MONSTER;
        grid[2][3] = SMALL_MONSTER;
        grid[2][4] = BIG_MONSTER;

        grid[3][0] = SMALL_MONSTER;
        grid[3][2] = SMALL_MONSTER;
        grid[3][4] = SMALL_MONSTER;

        grid[4][0] = BIG_MONSTER;
        grid[4][1] = SMALL_MONSTER;
        grid[4][3] = SMALL_MONSTER;
        grid[4][4] = SMALL_MONSTER;
    }

    public void displayMap() { // Вывод карты с объектами в консоль
        System.out.println("\n+----+----+----+----+----+");
        for (int i = 0; i < size; i++) {
            System.out.print("|");
            for (int j = 0; j < size; j++) {
                String cell = grid[i][j];
                if (cell.equals(HERO)) {
                    System.out.print(" \uD83E\uDDD9\u200D |");
                } else if (cell.equals(CASTLE)) {
                    System.out.print(" \uD83C\uDFF0  |");
                } else if (cell.equals(BIG_MONSTER)) {
                    System.out.print(" \uD83D\uDC7A |");
                } else if (cell.equals(SMALL_MONSTER)) {
                    System.out.print(" \uD83E\uDDDF\u200D |");
                } else {
                    System.out.print("    |");
                }
            }
            System.out.println("\n+----+----+----+----+----+");
        }
    }

    public String getCell(int x, int y) { // Получаем ход пользователя
        return grid[y - 1][x - 1];
    }

    public void setCell(int x, int y, String value) { // Пермещение игрока по заданным координатам
        grid[y - 1][x - 1] = value;
    }

    public int getSize() { // Получаем размер поля
        return size;
    }
}