
package project.pkg3;
 import java.util.Random;
import java.util.Scanner;
public class Chapter1_Challenge_1_3 {
  
    public static void main(String[] args) {
        int health = 100;
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        for (int room = 1; room <= 5; room++) {
            System.out.println("Entering room " + room + "...");
            int event = rand.nextInt(3) + 1; // Random number between 1-3

            switch (event) {
                case 1: // Trap
                    health -= 20;
                    System.out.println("A trap sprung! Health is now " + health + ".");
                    break;

                case 2: // Healing potion
                    health += 15;
                    if (health > 100) {
                        System.out.println("You found a healing potion! Health is now " + health + " -> capped to 100.");
                        health = 100;
                    } else {
                        System.out.println("You found a healing potion! Health is now " + health + ".");
                    }
                    break;

                case 3: // Monster
                    System.out.println("A monster appears! Guess a number (1-5) to defeat it:");
                    int monsterNumber = rand.nextInt(5) + 1;
                    int guess;
                    do {
                        guess = scanner.nextInt();
                        if (guess != monsterNumber) {
                            System.out.print("Wrong! Try again: ");
                        }
                    } while (guess != monsterNumber);
                    System.out.println("You defeated the monster!");
                    break;
            }

            // Check health
            if (health <= 0) {
                break;
            }
        }

        // After loop
        if (health > 0) {
            System.out.println("You cleared the dungeon! Victorious with " + health + " health!");
        }

        scanner.close();
    }
}


