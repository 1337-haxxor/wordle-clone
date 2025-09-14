import java.util.Random;
import java.util.Scanner;

public class App {
    private static final String[] WORDS = {
        "ABOUT", "ABOVE", "ABUSE", "ACTOR", "ACUTE", "ADMIT", "ADOPT", "ADULT", "AFTER", "AGAIN",
        "AGENT", "AGREE", "AHEAD", "ALARM", "ALBUM", "ALERT", "ALIEN", "ALIGN", "ALIKE", "ALIVE",
        "ALLOW", "ALONE", "ALONG", "ALTER", "AMBER", "AMONG", "ANGER", "ANGLE", "ANGRY", "APART",
        "APPLE", "APPLY", "ARENA", "ARGUE", "ARISE", "ARRAY", "ARROW", "ASIDE", "ASSET", "AUDIO",
        "AUDIT", "AVOID", "AWAKE", "AWARD", "AWARE", "BADLY", "BAKER", "BASES", "BASIC", "BEACH",
        "BEGAN", "BEGIN", "BEING", "BELOW", "BENCH", "BILLY", "BIRTH", "BLACK", "BLAME", "BLANK",
        "BLIND", "BLOCK", "BLOOD", "BOARD", "BOOST", "BOOTH", "BOUND", "BRAIN", "BRAND", "BRASS",
        "BRAVE", "BREAD", "BREAK", "BREED", "BRIEF", "BRING", "BROAD", "BROKE", "BROWN", "BUILD",
        "BUILT", "BUYER", "CABLE", "CALIF", "CARRY", "CATCH", "CAUSE", "CHAIN", "CHAIR", "CHAOS",
        "CHARM", "CHART", "CHASE", "CHEAP", "CHECK", "CHEST", "CHIEF", "CHILD", "CHINA", "CHOSE",
        "CIVIL", "CLAIM", "CLASS", "CLEAN", "CLEAR", "CLICK", "CLIMB", "CLOCK", "CLOSE", "CLOUD",
        "COACH", "COAST", "COULD", "COUNT", "COURT", "COVER", "CRAFT", "CRASH", "CRAZY", "CREAM",
        "CRIME", "CROSS", "CROWD", "CROWN", "CRUDE", "CURVE", "CYCLE", "DAILY", "DANCE", "DATED",
        "DEALT", "DEATH", "DEBUT", "DELAY", "DEPTH", "DOING", "DOUBT", "DOZEN", "DRAFT", "DRAMA",
        "DRANK", "DRAWN", "DREAM", "DRESS", "DRILL", "DRINK", "DRIVE", "DROVE", "DYING", "EAGER",
        "EARLY", "EARTH", "EIGHT", "ELITE", "EMPTY", "ENEMY", "ENJOY", "ENTER", "ENTRY", "EQUAL",
        "ERROR", "EVENT", "EVERY", "EXACT", "EXIST", "EXTRA", "FAITH", "FALSE", "FAULT", "FIBER",
        "FIELD", "FIFTH", "FIFTY", "FIGHT", "FINAL", "FIRST", "FIXED", "FLASH", "FLEET", "FLOOR",
        "FLUID", "FOCUS", "FORCE", "FORTH", "FORTY", "FORUM", "FOUND", "FRAME", "FRANK", "FRAUD",
        "FRESH", "FRONT", "FRUIT", "FULLY", "FUNNY", "GIANT", "GIVEN", "GLASS", "GLOBE", "GOING",
        "GRACE", "GRADE", "GRAND", "GRANT", "GRASS", "GRAVE", "GREAT", "GREEN", "GROSS", "GROUP",
        "GROWN", "GUARD", "GUESS", "GUEST", "GUIDE", "HAPPY", "HARSH", "HATED", "HEARD", "HEART",
        "HEAVY", "HENCE", "HENRY", "HORSE", "HOTEL", "HOUSE", "HUMAN", "IDEAL", "IMAGE", "INDEX",
        "INNER", "INPUT", "ISSUE", "JAPAN", "JIMMY", "JOINT", "JONES", "JUDGE", "KNOWN", "LABEL",
        "LARGE", "LASER", "LATER", "LAUGH", "LAYER", "LEARN", "LEASE", "LEAST", "LEAVE", "LEGAL",
        "LEVEL", "LEWIS", "LIGHT", "LIMIT", "LIVED", "LOCAL", "LOOSE", "LOWER", "LUCKY", "LUNCH",
        "LYING", "MAGIC", "MAJOR", "MAKER", "MARCH", "MARIA", "MATCH", "MAYBE", "MAYOR", "MEANT",
        "MEDIA", "METAL", "MIGHT", "MINOR", "MINUS", "MIXED", "MODEL", "MONEY", "MONTH", "MORAL",
        "MOTOR", "MOUNT", "MOUSE", "MOUTH", "MOVED", "MOVIE", "MUSIC", "NEEDS", "NEVER", "NEWLY",
        "NIGHT", "NOISE", "NORTH", "NOTED", "NOVEL", "NURSE", "OCCUR", "OCEAN", "OFFER", "OFTEN",
        "ORDER", "OTHER", "OUGHT", "PAINT", "PANEL", "PAPER", "PARTY", "PEACE", "PETER", "PHASE",
        "PHONE", "PHOTO", "PIANO", "PRIME", "PIECE", "PILOT", "PITCH", "PLACE", "PLAIN", "PLANE",
        "PLANT", "PLATE", "POINT", "POUND", "POWER", "PRESS", "PRICE", "PRIDE", "PRIME", "PRINT",
        "PRIOR", "PRIZE", "PROOF", "PROUD", "PROVE", "QUEEN", "QUICK", "QUIET", "QUITE", "RADIO",
        "RAISE", "RANGE", "RAPID", "RATIO", "REACH", "READY", "REALM", "REBEL", "REFER", "RELAX",
        "RIDER", "RIDGE", "RIGHT", "RIGID", "RIVER", "ROBOT", "ROGER", "ROMAN", "ROUGH", "ROUND",
        "ROUTE", "ROYAL", "RURAL", "SCALE", "SCENE", "SCOPE", "SCORE", "SENSE", "SERVE", "SEVEN",
        "SHALL", "SHAPE", "SHARE", "SHARP", "SHEET", "SHELF", "SHELL", "SHIFT", "SHINE", "SHIRT",
        "SHOCK", "SHOOT", "SHORT", "SHOWN", "SIGHT", "SILLY", "SIMON", "SINCE", "SIXTH", "SIXTY",
        "SIZED", "SKILL", "SLEEP", "SLIDE", "SMALL", "SMART", "SMILE", "SMITH", "SMOKE", "SOLID",
        "SOLVE", "SORRY", "SOUND", "SOUTH", "SPACE", "SPARE", "SPEAK", "SPEED", "SPEND", "SPENT",
        "SPLIT", "SPOKE", "SPORT", "STAFF", "STAGE", "STAKE", "STAND", "START", "STATE", "STEAM",
        "STEEL", "STEEP", "STEER", "STICK", "STILL", "STOCK", "STONE", "STOOD", "STORE", "STORM",
        "STORY", "STRIP", "STUCK", "STUDY", "STUFF", "STYLE", "SUGAR", "SUITE", "SUPER", "SWEET",
        "TABLE", "TAKEN", "TASTE", "TAXES", "TEACH", "TEETH", "TERRY", "TEXAS", "THANK", "THEFT",
        "THEIR", "THEME", "THERE", "THESE", "THICK", "THING", "THINK", "THIRD", "THOSE", "THREE",
        "THREW", "THROW", "THUMB", "TIGHT", "TIMER", "TIRED", "TITLE", "TODAY", "TOPIC", "TOTAL",
        "TOUCH", "TOUGH", "TOWER", "TRACK", "TRADE", "TRAIN", "TREAT", "TREND", "TRIAL", "TRIBE",
        "TRICK", "TRIED", "TRIES", "TRUCK", "TRULY", "TRUNK", "TRUST", "TRUTH", "TWICE", "UNDER",
        "UNDUE", "UNION", "UNITY", "UNTIL", "UPPER", "UPSET", "URBAN", "USAGE", "USUAL", "VALUE",
        "VIDEO", "VIRUS", "VISIT", "VITAL", "VOCAL", "VOICE", "WASTE", "WATCH", "WATER", "WHEEL",
        "WHERE", "WHICH", "WHILE", "WHITE", "WHOLE", "WHOSE", "WOMAN", "WOMEN", "WORLD", "WORRY",
        "WORSE", "WORST", "WORTH", "WOULD", "WRITE", "WRONG", "WROTE", "YOUNG", "YOUTH"
    };

    // Using simple characters instead of ANSI colors for better compatibility
    private static final String GREEN_SQUARE = "🟩";
    private static final String YELLOW_SQUARE = "🟨";
    private static final String GRAY_SQUARE = "⬜";

    private static final Scanner scanner = new Scanner(System.in);
    private static String targetWord;
    private static int guessCount = 0;
    private static final int MAX_GUESSES = 6;

    public static void main(String[] args) {
        System.out.println("🟩 WORDLE CLONE 🟩");
        System.out.println("Guess the 5-letter word in 6 tries!");
        System.out.println("🟩 = correct letter in correct position");
        System.out.println("🟨 = correct letter in wrong position");
        System.out.println("⬜ = letter not in word");
        System.out.println();

        selectRandomWord();
        playGame();
        scanner.close();
    }

    private static void selectRandomWord() {
        Random rand = new Random();
        targetWord = WORDS[rand.nextInt(WORDS.length)];
    }

    private static void playGame() {
        while (guessCount < MAX_GUESSES) {
            System.out.printf("Guess %d/%d: ", guessCount + 1, MAX_GUESSES);
            String guess = getValidGuess();
            
            if (guess.equals(targetWord)) {
                displayGuessResult(guess);
                System.out.println("\nCongratulations! You guessed it!");
                System.out.println("The word was: " + targetWord);
                return;
            }
            
            displayGuessResult(guess);
            guessCount++;
        }
        
        System.out.println("\nGame Over! You've used all 6 guesses.");
        System.out.println("The word was: " + targetWord);
    }

    private static String getValidGuess() {
        while (true) {
            try {
                String input = scanner.nextLine().trim().toUpperCase();
                
                if (input.length() != 5) {
                    System.out.print("Please enter exactly 5 letters: ");
                    continue;
                }
                
                if (!input.matches("[A-Z]+")) {
                    System.out.print("Please enter only letters: ");
                    continue;
                }
                
                return input;
            } catch (Exception e) {
                System.out.println("\nGame interrupted.");
                System.exit(0);
                return "";
            }
        }
    }

    private static void displayGuessResult(String guess) {
        StringBuilder result = new StringBuilder();
        char[] resultColors = new char[5]; // 'G' = green, 'Y' = yellow, 'X' = gray
        boolean[] targetUsed = new boolean[5];
        boolean[] guessUsed = new boolean[5];
        
        // First pass: mark exact matches (green)
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == targetWord.charAt(i)) {
                resultColors[i] = 'G';
                targetUsed[i] = true;
                guessUsed[i] = true;
            }
        }
        
        // Second pass: mark letters in wrong position (yellow)
        for (int i = 0; i < 5; i++) {
            if (!guessUsed[i]) {
                boolean foundInWrongPosition = false;
                for (int j = 0; j < 5; j++) {
                    if (!targetUsed[j] && guess.charAt(i) == targetWord.charAt(j)) {
                        resultColors[i] = 'Y';
                        targetUsed[j] = true;
                        foundInWrongPosition = true;
                        break;
                    }
                }
                if (!foundInWrongPosition) {
                    resultColors[i] = 'X';
                }
            }
        }
        
        // Display the result with letters and colors
        for (int i = 0; i < 5; i++) {
            result.append(guess.charAt(i));
        }
        result.append(" ");
        for (int i = 0; i < 5; i++) {
            switch (resultColors[i]) {
                case 'G':
                    result.append(GREEN_SQUARE);
                    break;
                case 'Y':
                    result.append(YELLOW_SQUARE);
                    break;
                case 'X':
                    result.append(GRAY_SQUARE);
                    break;
            }
        }
        
        System.out.println(result.toString());
    }
}
