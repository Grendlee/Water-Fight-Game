import ui.GameUI;

/*
 * Main for the water Gun Fort game
 * */
public class Main {
    public static void main(String[] args) {
        try{
            GameUI ui = new GameUI();
            ui.start(args);
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }

    }
}
