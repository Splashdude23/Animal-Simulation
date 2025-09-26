package simulator;
import animal.*;
import java.util.*;
import java.util.Random;
import java.util.Scanner;

public class AnimalSimulation {
    public static Random random = new Random();//replace Random() with Random(0) to get non-randomized output.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the board size (n): ");
        int n = scanner.nextInt();
        System.out.println("Enter the number of animals per type (k): ");
        int k = scanner.nextInt();

        if (n < 6 || n > 25 || k < 2 || k > 5) {
            System.out.println("Invalid input. n must be 6-25 and k must be 2-5.");
            return;
        }
        Board board = initializeBoard(n, k);
        int time = 0;
        System.out.println("Time t = " + time++ + ": ");
        board.display();

        for (; board.simulateStep() && time <= 50; time++) {
            System.out.println("Time t = " + time + ": ");
            board.display();
        }
        System.out.println("End of simulation ");

        scanner.close();
    }

    private static Board initializeBoard(int n, int k) {
//creates an empty board first
//adds all 3k animals to the board at random positions!
        Board board = new Board(n);
        int id = 0;
        for (int i = 0; i < k; i++) {//Predators...
            while (true) {
                int x = random.nextInt(n);//uniformly distributed random number from 0, 1, ..., n-1
                int y = random.nextInt(n);
                if (board.isEmpty(x, y)) {
                    board.addAnimal(new Cat(id++, x, y));
                    break;
                }
            }

            while (true) {//added Alligator
                int x = random.nextInt(n);
                int y = random.nextInt(n);
                if (board.isEmpty(x, y)) {
                    board.addAnimal(new Alligator(id++, x, y));
                    break;
                }
            }

            while (true){//added Fox new animal
                int x = random.nextInt(n);
                int y = random.nextInt(n);
                if(board.isEmpty(x, y)){
                    board.addAnimal(new Fox(id++, x, y));
                    break;
                }
            }

            while (true){//added Eagle new animal
                int x = random.nextInt(n);
                int y = random.nextInt(n);
                if(board.isEmpty(x, y)){
                    board.addAnimal(new Eagle(id++, x, y));
                    break;
                }
            }
        }
        for(int i = 0; i < k;i++){//add prey on the board
            while (true) {//added Mouse
                int x = random.nextInt(n);
                int y = random.nextInt(n);
                if (board.isEmpty(x, y)) {
                    board.addAnimal(new Mouse(id++, x, y));
                    break;
                }
            }

            while (true){//Added Rabbit new animal
                int x = random.nextInt(n);
                int y = random.nextInt(n);
                if (board.isEmpty(x, y)){
                    board.addAnimal(new Rabbit(id++, x, y));
                    break;
                }
            }
        }
        return board;
    }
}
