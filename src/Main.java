import Tasks.TaskOne.*;
import Tasks.TaskTwo.*;
import Tasks.TaskThree.*;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        TaskOne();
        TaskTwo();
        TaskThree();
    }

    public static void TaskOne() {
        TaskOne.main();
    }

    public static void TaskTwo() throws IOException {
        TaskTwo.main();
    }

    public static void TaskThree() {
        TaskThree.main();
    }
}