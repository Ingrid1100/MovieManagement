package MovieManagement.Model.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageManager {
    private static LanguageManager instance;
    private ResourceBundle resourceBundle;
    private Locale currentLocale;
    private final List<Runnable> observers = new ArrayList<>();

    private LanguageManager() {
        setLanguage("en");
    }

    public static LanguageManager getInstance() {
        if (instance == null) {
            instance = new LanguageManager();
        }
        return instance;
    }

    public void setLanguage(String languageCode) {
        currentLocale = new Locale(languageCode);
        resourceBundle = ResourceBundle.getBundle("messages", currentLocale);
        notifyObservers();
    }

    public String getString(String key) {
        return resourceBundle.getString(key);
    }

    public void addObserver(Runnable observer) {
        observers.add(observer);
    }

    public void removeObserver(Runnable observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Runnable observer : observers) {
            observer.run();
        }
    }
}