package divisionIntoThreads;

import java.util.ArrayList;
import java.util.List;


/**Class responsible for dividing the intervals of the numerical sequence for each Thread.
 * Since there are 4, there will be 4 packages with a division every 25%*/
public class DivisionIntoThreads {

    /**Method that will divide the intervals of the number sequence N into X packets.
     * @param NumberMax largest numerator of the sequence
     * @param numberThreads Numbers of Threads
     * @return returns a list containing X lists with the intervals of each packet.*/
    public List<int[]> taskDivision(int NumberMax, int numberThreads){
        final List<int[]> primeNumberPackages = new ArrayList<>();
        int size = (NumberMax/numberThreads);
        int firstNumber = 2;
        int endNumber = size-1;
        for(int i = 1; i <= numberThreads; i++){
            if(i == numberThreads){
                primeNumberPackages.add(new int[] {firstNumber, NumberMax});
            }else{
                primeNumberPackages.add(new int[] {firstNumber, endNumber});
                firstNumber = endNumber+1;
                endNumber = endNumber + size;
            }}
        return primeNumberPackages;
    }}


