import java.util.*;

    class Game2 {
    // Выполнили todo 1: Переименовали переменные
    public static List<String> deck = new ArrayList<>();
    public static List<Integer> deckValues = new ArrayList<>();

    public static int player1Score = 0;
    public static int player2Score = 0;

    public static String player1Cards = "";
    public static String player2Cards = "";

    // Выполнили todo 23: Инвертировали логику (было notFinished = true)
    public static boolean isGameOver = false;

    // Выполнили todo 2: Создали константу
    public static final int TARGET_SCORE = 21;

    // Выполнили todo 2: Introduce Field. Сканер теперь на уровне класса!
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Код стал читаться как книга!
        initDeck();
        dealInitialCards();

        // Выполнили todo 10: Избавились от дубликатов, используем один метод
        processTurn("Игрок 1");
        processTurn("Игрок 2");

        printResult();
    }

    // --- НАШИ НОВЫЕ МЕТОДЫ (todo 24) ---

    public static void initDeck() {
        String[] m = {"♥️", "♦️", "♣️", "♠️"};
        String[] t = {"6", "7", "8", "9", "10", "В", "Д", "К", "Т"};
        int[] v = {6, 7, 8, 9, 10, 2, 3, 4, 11};
        for (String s : m) {
            for (int i = 0; i < t.length; i++) {
                deck.add(t[i] + " " + s);
                deckValues.add(v[i]);
            }
        }
        Collections.shuffle(deck);
    }

    public static void dealInitialCards() {
        for(int i = 0; i < 2; i++) {
            drawCard(1); // Даем карту Игроку 1
            drawCard(2); // Даем карту Игроку 2
        }
    }

    public static void processTurn(String playerName) {
        boolean isPlayer1 = playerName.equals("Игрок 1");

        // Вместо "21" используем константу TARGET_SCORE
        while (true) {
            int score = isPlayer1 ? player1Score : player2Score;
            String cards = isPlayer1 ? player1Cards : player2Cards;

            if (score > TARGET_SCORE) break;

            System.out.println(playerName + ": " + cards + "(" + score + "). Еще? 1-да");

            // Обрати внимание: мы используем scanner, который объявили наверху!
            if (scanner.nextLine().equals("1")) {
                drawCard(isPlayer1 ? 1 : 2);

                // Чтобы показать последнюю карту, разбиваем строку по пробелу
                String[] currentCards = (isPlayer1 ? player1Cards : player2Cards).split(" ");
                System.out.println("Выпало: " + currentCards[currentCards.length - 1]);
            } else {
                break;
            }
        }
    }

    // Вспомогательный метод (чтобы не писать код выдачи карты три раза)
    private static void drawCard(int playerNumber) {
        if (deck.isEmpty()) return;

        int r = new Random().nextInt(deck.size());
        String c = deck.remove(r);
        int val = deckValues.remove(r);

        if (playerNumber == 1) {
            player1Cards += c + " ";
            player1Score += val;
        } else {
            player2Cards += c + " ";
            player2Score += val;
        }
    }

    public static void printResult() {
        // Здесь тоже заменили 21 на TARGET_SCORE
        if (player1Score > TARGET_SCORE) System.out.println("П1 проиграл");
        else if (player2Score > TARGET_SCORE || player1Score > player2Score) System.out.println("П1 победил");
        else System.out.println("П2 победил");
    }
}