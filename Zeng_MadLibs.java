// importing the module scanner to read text
import java.util.Scanner;
public class Zeng_MadLibs
{
    public static void main(String[] args)
    {
        // creates scanner object and takes stuff in
        Scanner scanner = new Scanner(System.in);
        // the story, using <x> as the placeholder for words the code is going to replace
        String story = ("One day, the <n1> decided to <v2> through the <a3> forest. Along the way, it found a <n4>. Suddenly, the object started to <v5>, and the <a6> adventure began!");

        // asks for the noun, then sets what's going to replace <x> as the response
        System.out.print("Enter a noun: ");
        String n1 = scanner.nextLine();
        System.out.print("Enter a verb: ");
        String v2 = scanner.nextLine();
        System.out.print("Enter an adjective: ");
        String a3 = scanner.nextLine();
        System.out.print("Enter another noun: ");
        String n4 = scanner.nextLine();
        System.out.print("Enter another verb: ");
        String v5 = scanner.nextLine();
        System.out.print("Enter another adjective: ");
        String a6 = scanner.nextLine();

        // finds the <x> placeholder in the story, checks if it exists, if not, then it finds the end of <x> by adding the starting value where <x> is, and adds it to the length of <x> to know how much to replace
        // Then it finds the part from the start of the story to the start of <x>, concatenates it to the response collected before then, and concatenates it to everything from the end of <x> to the end of the story
        int start = story.indexOf("<n1>");
        if (start != -1)
        {
            int end = start + "<n1>".length();
            story = story.substring(0, start) + n1 + story.substring(end);
        }
        start = story.indexOf("<v2>");
        if (start != -1)
        {
            int end = start + "<v2>".length();
            story = story.substring(0, start) + v2 + story.substring(end);
        }
        start = story.indexOf("<a3>");
        if (start != -1)
        {
            int end = start + "<a3>".length();
            story = story.substring(0, start) + a3 + story.substring(end);
        }
        start = story.indexOf("<n4>");
        if (start != -1)
        {
            int end = start + "<n4>".length();
            story = story.substring(0, start) + n4 + story.substring(end);
        }
        start = story.indexOf("<v5>");
        if (start != -1)
        {
            int end = start + "<v5>".length();
            story = story.substring(0, start) + v5 + story.substring(end);
        }
        start = story.indexOf("<a6>");
        if (start != -1)
        {
            int end = start + "<a6>".length();
            story = story.substring(0, start) + a6 + story.substring(end);
        }

        System.out.println("\n Mad Lib:");
        System.out.println(story);
    }
}
