package MovieManagement;

import MovieManagement.Controller.MainController;
import MovieManagement.View.MainView;

public class Main {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        new MainController(mainView);
    }
}