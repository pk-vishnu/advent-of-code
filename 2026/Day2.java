import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day2 {
  public static void main(String[] args) throws FileNotFoundException {
    File file = new File("./inputs/day2.txt");
    Scanner fileReader = new Scanner(file);

    String program = "";
    String waypoints = "roygbv";

    while (fileReader.hasNextLine()) {
      program = fileReader.nextLine();
    }

    fileReader.close();

    // naive approach
    int result1 = 0;
    int programPtr = 0;
    int waypointPtr = 0;

    while (programPtr < program.length()) {
      int tempDist = 0;
      if (program.charAt(programPtr) == waypoints.charAt(waypointPtr)) {
        tempDist++;
        waypointPtr = (waypointPtr + 1) % 6;
      }
      while (program.charAt(programPtr) != waypoints.charAt(waypointPtr)) {
        tempDist++;
        waypointPtr = (waypointPtr + 1) % 6;
      }

      result1 += tempDist;
      programPtr++;
    }
    System.out.println(result1);

    // optimisation attempt
    Map<String, Integer> distMap = new HashMap<>();

    for (int i = 0; i < waypoints.length(); i++) {
      for (int j = 0; j < waypoints.length(); j++) {
        String key = "" + waypoints.charAt(i) + waypoints.charAt(j);

        int startPtr = i;
        int dist = 0;
        if (waypoints.charAt(startPtr) == waypoints.charAt(j)) {
          dist++;
          startPtr = (startPtr + 1) % 6;
        }
        while (waypoints.charAt(startPtr) != waypoints.charAt(j)) {
          dist++;
          startPtr = (startPtr + 1) % 6;
        }

        distMap.put(key, dist);
      }
    }

    int dist1 = 0;
    dist1 += distMap.get("r" + program.charAt(0));

    for (int i = 0; i < program.length() - 1; i++) {
      String key = "" + program.charAt(i) + program.charAt(i + 1);
      dist1 += distMap.get(key);
    }

    System.out.println(dist1);

    // part 2
    Map<Character, Integer> freq = new HashMap<>();
    for (int i = 0; i < program.length(); i++) {
      freq.put(program.charAt(i), freq.getOrDefault(program.charAt(i), 0) + 1);
    }

    char currentPosn = 'r';
    int result2 = 0;

    for (int i = 0; i < program.length(); i++) {
      int maxDist = 0;
      char bestwaypoint = currentPosn;
      for (int j = 0; j < waypoints.length(); j++) {
        if (freq.containsKey(waypoints.charAt(j)) && freq.get(waypoints.charAt(j)) > 0) {
          String key = "" + currentPosn + waypoints.charAt(j);
          int dist = distMap.get(key);
          if (dist > maxDist) {
            maxDist = dist;
            bestwaypoint = waypoints.charAt(j);
          }
        }
      }
      result2 += maxDist;
      freq.put(bestwaypoint, freq.get(bestwaypoint) - 1);
      currentPosn = bestwaypoint;
    }

    System.out.println(result2);
  }
}
