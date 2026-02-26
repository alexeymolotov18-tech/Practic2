import java.util.*;

public class Game {
    // todo 1: Переименовали переменные для понятности
    public static List<String> deck = new ArrayList<>();
    public static List<Integer> deckValues = new ArrayList<>();

    public static int player1Score = 0;
    public static int player2Score = 0;
    public static String hand1 = "";
    public static String hand2 = "";

    // todo 2: Ввели константу (теперь 21 — это закон)
    public static final int TARGET_SCORE = 21;

    // todo 23: Инвертировали логику (был notFinished, стал isGameOver)
    public static boolean isGameOver = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // todo 24: Вынесли генерацию колоды в метод
        initDeck();

        // todo 24: Вынесли начальную раздачу в метод
        dealInitialCards();

        // todo 10 & 24: Используем один метод для обоих игроков вместо дублирования кода
        processTurn("Игрок 1", sc);
        processTurn("Игрок 2", sc);

        printResult();
    }

    // --- МЕТОДЫ (Твои выполненные задания) ---

    // todo 24: Метод инициализации колоды
    public static void initDeck() {
        String[] suits = {"♥️", "♦️", "♣️", "♠️"};
        String[] ranks = {"6", "7", "8", "9", "10", "В", "Д", "К", "Т"};
        int[] values = {6, 7, 8, 9, 10, 2, 3, 4, 11};

        for (String s : suits) {
            for (int i = 0; i < ranks.length; i++) {
                deck.add(ranks[i] + " " + s);
                deckValues.add(values[i]);
            }
        }
        Collections.shuffle(deck);
    }

    // todo 24: Метод начальной раздачи
    public static void dealInitialCards() {
        for(int i = 0; i < 2; i++) {
            giveCardToPlayer(1);
            giveCardToPlayer(2);
        }
    }

    // Вспомогательный метод: вытягивает карту и отдает игроку
    private static void giveCardToPlayer(int playerNum) {
        if (deck.isEmpty()) return;
        int r = new Random().nextInt(deck.size());
        String card = deck.remove(r);
        int val = deckValues.remove(r);

        if (playerNum == 1) {
            hand1 += card + " ";
            player1Score += val;
        } else {
            hand2 += card + " ";
            player2Score += val;
        }
    }

    // todo 24: Общий метод для обработки хода
    public static void processTurn(String playerName, Scanner sc) {
        // Определяем, чьи данные использовать
        boolean isFirstPlayer = playerName.equals("Игрок 1");

        while (true) {
            int score = isFirstPlayer ? player1Score : player2Score;
            String hand = isFirstPlayer ? hand1 : hand2;

            if (score > TARGET_SCORE) break;

            System.out.println(playerName + ": " + hand + "(" + score + "). Еще? 1-да");
            if (sc.nextLine().equals("1")) {
                giveCardToPlayer(isFirstPlayer ? 1 : 2);
                // Показываем, что выпало (последняя карта в руке)
                String[] cards = (isFirstPlayer ? hand1 : hand2).split(" ");
                System.out.println("Выпало: " + cards[cards.length - 1]);
            } else break;
        }
    }

    public static void printResult() {
        System.out.println("\n--- ИТОГ ---");
        System.out.println("Игрок 1: " + player1Score);
        System.out.println("Игрок 2: " + player2Score);

        if (player1Score > TARGET_SCORE) System.out.println("Результат: П1 проиграл (перебор)");
        else if (player2Score > TARGET_SCORE || player1Score > player2Score) System.out.println("Результат: П1 победил!");
        else if (player1Score == player2Score) System.out.println("Результат: Ничья!");
        else System.out.println("Результат: П2 победил!");
    }
}