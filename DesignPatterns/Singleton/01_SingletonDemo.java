/*
Theory: Singleton ensures only one instance exists.
Why it exists: to control access to a shared resource like configuration.
Real-world example: an application settings manager.
Expected output:
Same instance: true
Theme: dark
Memory explanation: one object is allocated and reused; all callers reference the same heap object.
Common mistake: exposing a public constructor.
Best practice: use eager initialization or safe lazy initialization.
Interview questions: Why is singleton useful?
*/
class ApplicationSettings {
    private static final ApplicationSettings INSTANCE = new ApplicationSettings();
    private String theme = "dark";

    private ApplicationSettings() {
    }

    static ApplicationSettings getInstance() {
        return INSTANCE;
    }

    String getTheme() {
        return theme;
    }
}

class SingletonDemo {
    public static void main(String[] args) {
        ApplicationSettings first = ApplicationSettings.getInstance();
        ApplicationSettings second = ApplicationSettings.getInstance();

        System.out.println("Same instance: " + (first == second));
        System.out.println("Theme: " + first.getTheme());
    }
}