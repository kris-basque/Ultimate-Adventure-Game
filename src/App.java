import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Ultimate Adventure Game!");
        System.out.println("Your goal is to find the hidden treasure. Choose wisely!");
        System.out.println("You are at a crossroad. Do you want to go left or right?");
        String choce1 = scanner.nextLine().trim().toLowerCase();

        switch (choce1) {
            case "left":
                System.out.println("You walk down a dark path and find a mysterious cave.");
                System.out.println("Do you want to enter the cave or walk past it?");
                System.out.print("Type 'enter' or 'walk': ");
                String choice2 = scanner.nextLine().trim().toLowerCase();
                switch (choice2) {
                    case "enter":
                        System.out.println("Inside the cave, you find a sleeping dragon!");
                        System.out.println("Do you want to fight the dragon or sneak past it?");
                        System.out.print("Type 'fight' or 'sneak': ");
                        String choice3 = scanner.nextLine().toLowerCase(); 
                        switch (choice3) {
                            case "fight":
                                System.out.println("You bravely fight the dragon and...");
                                System.out.println("You are victorious! The dragon guards the treasure. You win!");
                                break;
                            case "sneak":
                                System.out.println("You sneak past the dragon and find the treasure behind it. You win!");
                                break;
                            default:
                                System.out.println("Invalid choice. You got caught by the dragon and lost.");
                                break;
                        }
                    case "walk":
                        
                        break;
                
                    default:
                        break;
                }


            case "right":
                System.out.println("You walk through a dense forest and find a river.");
                System.out.println("Do you want to swim across or build a raft?");
                System.out.print("Type 'swim' or 'raft': ");
                String choice2b = scanner.nextLine().toLowerCase();
                switch (choice2b) {
                    case "swim":
                        System.out.println("You swim across the river and encounter a wild bear!");
                        System.out.println("Do you want to run away or climb a tree?");
                        System.out.print("Type 'run' or 'climb': ");
                        String choice3b = scanner.nextLine().toLowerCase();   
                        break;
                        case "raft":
                            System.out.println("You build a raft and safely cross the river. You find the treasure on the other side. You win!");
                        break;

                    default:
                        System.out.println("Invalid choice. You got caught by the dragon and lost.");
                        break;
                }
        
            default:
                System.out.println("Invalid choice. You got caught by the dragon and lost.");
                break;
        }

        scanner.close();
    }
}
