import java.util.*;

    class Game3 {
    // Константа для правил игры
    public static final int TARGET_SCORE = 21;

    // Поля класса (наша колода и очки)
    public static List<String> deck = new ArrayList<>();
    public static List<Integer> deckValues = new ArrayList<>();
    public static int player1Score = 0;
    public static int player2Score = 0;
    public static String player1Cards = "";
    public static String player2Cards = "";

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initDeck();         // Создаем колоду
        dealInitialCards(); // Раздаем первые карты

        // Ход первого игрока
        processTurn("Игрок 1");
        // Ход второго игрока
        processTurn("Игрок 2");

        printResult();      // Кто победил?
    }

    // Проверка: можно ли еще играть?
    static boolean notFinished(int score) {
        return score < TARGET_SCORE;
    }

    // Создание и перемешивание колоды
    private static void initDeck() {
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

    // Логика одного хода
    private static void processTurn(String playerName) {
        while (true) {
            // Выбираем данные нужного игрока
            int currentScore = playerName.equals("Игрок 1") ? player1Score : player2Score;
            String currentCards = playerName.equals("Игрок 1") ? player1Cards : player2Cards;

            if (!notFinished(currentScore)) break;

            System.out.println(playerName + ": " + currentCards + "(" + currentScore + "). Еще? 1-да, другое-нет");

            if (scanner.nextLine().equals("1")) {
                int r = new Random().nextInt(deck.size());
                String c = deck.remove(r);
                int val = deckValues.remove(r);

                if (playerName.equals("Игрок 1")) {
                    player1Cards += c + " ";
                    player1Score += val;
                } else {
                    player2Cards += c + " ";
                    player2Score += val;
                }
                System.out.println("Выпало: " + c);
            } else break;
        }
    }

    // Раздача по 2 карты в начале
    private static void dealInitialCards() {
        for (int i = 0; i < 2; i++) {
            drawInitial(1);
            drawInitial(2);
        }
    }

    private static void drawInitial(int playerNum) {
        int r = new Random().nextInt(deck.size());
        if (playerNum == 1) {
            player1Cards += deck.remove(r) + " ";
            player1Score += deckValues.remove(r);
        } else {
            player2Cards += deck.remove(r) + " ";
            player2Score += deckValues.remove(r);
        }
    }

    // Финальный результат
    public static void printResult() {
        System.out.println("\n--- ИТОГИ ---");
        System.out.println("Игрок 1: " + player1Score);
        System.out.println("Игрок 2: " + player2Score);

        if (player1Score > TARGET_SCORE) System.out.println("П1 проиграл (перебор)");
        else if (player2Score > TARGET_SCORE || player1Score > player2Score) System.out.println("П1 победил!");
        else if (player1Score == player2Score) System.out.println("Ничья!");
        else System.out.println("П2 победил!");
    }
}