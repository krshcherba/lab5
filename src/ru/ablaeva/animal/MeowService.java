package ru.ablaeva.animal;

public class MeowService {
    public static void makeAllMeow(Meowable[] meowables) {
        if (meowables == null) {
            return;
        }

        for (Meowable meowable : meowables) {
            if (meowable != null) {
                meowable.meow();
            }
        }
    }
}
