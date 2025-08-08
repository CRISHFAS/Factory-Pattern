public class AbstractFactoryDemo {
    public static void main(String[] args) {
        GUIFactory factory = new MacFactory(); // Can switch to WinFactory
        Application app = new Application(factory);
        app.renderUI();
    }
}