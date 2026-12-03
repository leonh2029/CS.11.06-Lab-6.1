import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdventureTime {

    /** This is the main method and it is where you will test your implementations for challengeOne, challengeTwo, etc.
     *
     * @param args
     * @throws IOException
     */
    public static void main(String[] args) throws IOException {
        writeFileAllAnswers("output.txt",challengeOne("inputOneTwo.txt"),challengeTwo("inputOneTwo.txt"),challengeThree("inputThreeFour.txt"),challengeFour("inputThreeFour.txt"));
    }

    /** TODO 1
     *
     * Challenge 1
     *
     * @param fileName
     * @return Answer to Challenge 1
     * @throws IOException
     */
    public static int challengeOne(String fileName) throws IOException {
        int[] depths = readFile(fileName);
        int previousDepth = Integer.MAX_VALUE;
        int prevAmount=0;
        for(Integer depth : depths){
            if(depth>previousDepth){
                prevAmount++;
            }
            previousDepth=depth;
        }
        return prevAmount;
    }

    /** TODO 2
     *
     * Challenge 2
     *
     * @param fileName
     * @return Answer to Challenge 2
     * @throws FileNotFoundException
     */
    public static int challengeTwo(String fileName) throws FileNotFoundException {
        int[] depths = readFile(fileName);
        int previousThreeSum=Integer.MAX_VALUE;
        int prevAmount=0;
        for(int i=0;i<= depths.length-3;i++){
            int sum=depths[i]+depths[i+1]+depths[i+2];
            if(sum>previousThreeSum){
                prevAmount++;
            }
            previousThreeSum=sum;
        }
        return prevAmount;
    }

    /** TODO 3
     *
     * Challenge 3
     *
     * @param fileName
     * @return Answer to Challenge 3
     * @throws FileNotFoundException
     */
    public static int challengeThree(String fileName) throws FileNotFoundException {
        int x=0,y=0;
        File file = new File(fileName);
        Scanner text = new Scanner(file);
        List<String> depths = new ArrayList<>();
        while(text.hasNextLine()){
            depths.add(text.nextLine());
        }
        String[] depthsArray=depths.toArray(new String[0]);
        for(String depth : depthsArray){
            String[] depthSplit=depth.split(" ");
            String direction=depthSplit[0];
            int amount=Integer.parseInt(depthSplit[1]);
            switch (direction) {
                case "up" -> y -= amount;
                case "down" -> y += amount;
                case "forward" -> x += amount;
            }
        }
        return x*y;
    }

    /** TODO 4
     *
     * Challenge 4
     *
     * @param filename
     * @return Answer to Challenge 4
     * @throws FileNotFoundException
     */
    public static int challengeFour(String filename) throws FileNotFoundException {
        int x=0,y=0;
        File file = new File(filename);
        Scanner text = new Scanner(file);
        List<String> depths = new ArrayList<>();
        while(text.hasNextLine()){
            depths.add(text.nextLine());
        }
        String[] depthsArray=depths.toArray(new String[0]);
        int aim=0;
        for(String depth : depthsArray){
            String[] depthSplit=depth.split(" ");
            String direction=depthSplit[0];
            int amount=Integer.parseInt(depthSplit[1]);
            switch (direction) {
                case "up" -> aim -= amount;
                case "down" -> aim += amount;
                case "forward" -> {
                    x += amount;
                    y+=aim*amount;
                }
            }
        }
        return x*y;
    }

    /** This method will write the values passed as challengeOne, challengeTwo, challengeThree, and challengeFour to a text file.
     * Do not edit this method.
     */
    private static void writeFileAllAnswers(String outPutFilename, int challengeOne, int challengeTwo, int challengeThree, int challengeFour) throws IOException {
        File file = new File(outPutFilename);
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
        bufferedWriter.write("Challenge 1: " + "\t" + challengeOne + "\n");
        bufferedWriter.write("Challenge 2: " + "\t" + challengeTwo + "\n");
        bufferedWriter.write("Challenge 3: " + "\t" + challengeThree + "\n");
        bufferedWriter.write("Challenge 4: " + "\t" + challengeFour + "\n");
        bufferedWriter.close();
    }

    /** This method will read the values in inputFilename into an array of integers, which it will return.
     * Do not edit this method.
     */
    private static int[] readFile(String inputFilename) throws FileNotFoundException {
        File file = new File(inputFilename);
        Scanner scanner = new Scanner(file);
        int numberOfLinesInFile = countLinesInFile(inputFilename);
        int[] data = new int[numberOfLinesInFile];
        int index = 0;
        while (scanner.hasNextLine()) {
            data[index++] = scanner.nextInt();
        }
        scanner.close();
        return data;
    }

    /** This method will count the number of lines in a text file, which it will return.
     * Do not edit this method.
     */
    private static int countLinesInFile(String inputFilename) throws FileNotFoundException {
        File file = new File(inputFilename);
        Scanner scanner = new Scanner(file);
        int lineCount = 0;
        while (scanner.hasNextLine()) {
            lineCount++;
            scanner.nextLine();
        }
        scanner.close();
        return lineCount;
    }

}