package Tasks.TaskOne;

import java.net.URI;

public class TaskOne {
    public static void main() {
        System.out.println(parseStringToURI("https://ya.ru"));
        System.out.println(parseStringToURI("\\\\"));
        System.out.println(parseStringToURI(null));
    }

    public static URI parseStringToURI(final String input) {
        try{
            return new URI(input);
        }
        catch (Throwable e){
            return null;
        }
    }
}


