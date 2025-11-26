package Tasks.TaskTwo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TaskTwo {

    public static void main() throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();

        FileReader reader = new FileReader("src/Tasks/TaskTwo/result.txt");
        BufferedReader br = new BufferedReader(reader);

        while (br.ready()) {
            String line = br.readLine().trim();
            frequencyMap.put(line, frequencyMap.getOrDefault(line, 0) + 1);
        }
        br.close();

        System.out.println("A: " + frequencyMap.getOrDefault("A", 0));
        System.out.println("B: " + frequencyMap.getOrDefault("B", 0));
        System.out.println("C: " + frequencyMap.getOrDefault("C", 0));
        System.out.println("D: " + frequencyMap.getOrDefault("D", 0));

    }
}
