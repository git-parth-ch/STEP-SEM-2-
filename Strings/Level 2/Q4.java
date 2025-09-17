import java.util.Scanner;
public class Q4 {
    public static int getLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
           
        }
        return count;
    }

    public static String[] customSplit(String text) {
        int len = getLength(text);

        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        int[] spaceIndexes = new int[wordCount + 1];
        int index = 0;
        spaceIndexes[index++] = -1;

        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }
        spaceIndexes[index] = len;


        String[] words = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            int start = spaceIndexes[i] + 1;
            int end = spaceIndexes[i + 1];
            StringBuilder word = new StringBuilder();
            for (int j = start; j < end; j++) {
                word.append(text.charAt(j));
            }
            words[i] = word.toString();
        }

        return words;
    }

    public static String[][] getWordLengthArray(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(getLength(words[i]));
        }
        return result;
    }

    public static int[] findShortestAndLongest(String[][] wordLengthArray) {
        int minIndex = 0;
        int maxIndex = 0;

        int minLen = Integer.parseInt(wordLengthArray[0][1]);
        int maxLen = minLen;

        for (int i = 1; i < wordLengthArray.length; i++) {
            int currentLen = Integer.parseInt(wordLengthArray[i][1]);
            if (currentLen < minLen) {
                minLen = currentLen;
                minIndex = i;
            }
            if (currentLen > maxLen) {
                maxLen = currentLen;
                maxIndex = i;
            }
        }

        return new int[] {minIndex, maxIndex};
    }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of text:");
        String input = sc.nextLine();

        String[] words = customSplit(input);
        String[][] wordLengthArray = getWordLengthArray(words);
        int[] result = findShortestAndLongest(wordLengthArray);

        System.out.println("\nWords and their lengths:");
        System.out.printf("%-15s%-10s\n", "Word", "Length");
        System.out.println("-----------------------------");
        for (String[] row : wordLengthArray) {
            System.out.printf("%-15s%-10s\n", row[0], row[1]);
        }

        System.out.println("\nShortest Word: " + wordLengthArray[result[0]][0]);
        System.out.println("Longest Word : " + wordLengthArray[result[1]][0]);
    }
}
