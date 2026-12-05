import java.util.Scanner;
import java.util.ArrayList;

public class Grammys{
  private Scanner input;
  private ArrayList<AwardsCeremony> pastGrammys;

  // constructor
  public Grammys(){
    input = new Scanner(System.in);
    pastGrammys = new ArrayList<>();
  } // end Grammys()

  // start()
  public void start(){
    menu();
  } // end start()

  // menu()
  public void menu(){
    int choice = 0;

    while(choice != 3){
      System.out.println("\nwelcome to the grammys!");
      System.out.println("your  personal music awards!");
      System.out.println();
      System.out.println("1) create new grammys");
      System.out.println("2) view past grammys");
      System.out.println("3) exit");
      System.out.println();

      System.out.print("please select an option: ");
      choice = input.nextInt();

      if(choice == 1){
        createNewGrammys();
      }
      else if(choice == 2){
        System.out.println("\nviewing past grammys...");
      }
      else if(choice == 3){
        System.out.println("\nthank you for using the grammys!");
      }
      else{
        System.out.println("\ninvalid selection. try again.");
      }

      System.out.println();

    } // end while
  } // end menu()

  // main()
  public static void main(String[] args){
    Grammys application = new Grammys();
    application.start();
  } // end main()

  // createNewGrammys()
  public void createNewGrammys(){
    System.out.print("\nenter the year for this ceremony: ");
    int year = input.nextInt();

    AwardsCeremony ceremony = new AwardsCeremony(year);

    pastGrammys.add(ceremony);

    System.out.println("\nthe " + year + " grammys have been created!");

    ceremonyMenu(ceremony);
  } // end createNewGrammys()

  // ceremonyMenu()
  public void ceremonyMenu(AwardsCeremony ceremony){
    int choice = 0;

    while(choice != 6){
      System.out.println("\nwelcome to the " + ceremony.getYear() + " grammys!");
      System.out.println();
      System.out.println("1) manage award categories");
      System.out.println("2) manage nominations");
      System.out.println("3) cast votes");
      System.out.println("4) view voting results");
      System.out.println("5) host awards ceremony");
      System.out.println("6) return to main menu");
      System.out.println();

      System.out.print("please select an option: ");
      choice = input.nextInt();

      if(choice == 1){
        System.out.println("\nmanaging award categories...");
      }
      else if(choice == 2){
        System.out.println("\nmanaging nominations...");
      }
      else if(choice == 3){
        System.out.println("\ncasting votes...");
      }
      else if(choice == 4){
        System.out.println("\nviewing voting results...");
      }
      else if(choice == 5){
        System.out.println("\nhosting awards ceremony...");
      }
      else if(choice == 6){
        System.out.println("\nreturning to main menu...");
      }
      else{
        System.out.println("\ninvalid selection. try again.");
      }

    } // end while
  } // end ceremonyMenu()

} // end Grammys

