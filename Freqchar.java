public class Freqchar {

    public static char MostFrequent(StringBuffer sb) {
        
        String str = sb.toString();
        
        int[] frequency = new int[256];
     
        for (int i = 0; i < str.length(); i++) {
            char charAtIndex = str.charAt(i);
            frequency[charAtIndex]++;
        }
        
        int maxCount = -1;
        char mostFrequentChar = ' '; 

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > maxCount) {
                maxCount = frequency[i];
                mostFrequentChar = (char) i;
            }
        }
        
        return mostFrequentChar;
    }

    public static void main(String[] args) {
        StringBuffer inputBuffer = new StringBuffer("programmingisfun");
        char mostFrequent = MostFrequent(inputBuffer);
        System.out.println("The original string is: " + inputBuffer);
        System.out.println("The most frequently occurring character is: " + mostFrequent);
    }
}