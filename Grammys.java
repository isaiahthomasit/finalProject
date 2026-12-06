import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Grammys{
  private Scanner input;
  private ArrayList<AwardsCeremony> pastGrammys;

  // constructor
  public Grammys(){
    input = new Scanner(System.in);
    pastGrammys = new ArrayList<>();
    loadData();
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
        viewPastGrammys();
      }
      else if(choice == 3){
	saveData();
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
        categoryMenu(ceremony);
      }
      else if (choice == 2){
	nominationMenu(ceremony);
      }
      else if(choice == 3){
        castVote(ceremony);
      }
      else if(choice == 4){
        viewResults(ceremony);
      }
      else if(choice == 5){
        hostCeremony(ceremony);
      }
      else if(choice == 6){
        System.out.println("\nreturning to main menu...");
      }
      else{
        System.out.println("\ninvalid selection. try again.");
      }

    } // end while
  } // end ceremonyMenu()

  // categoryMenu()
  public void categoryMenu(AwardsCeremony ceremony){
    int choice = 0;

    while(choice != 4){
      System.out.println("\naward category management");
      System.out.println();
      System.out.println("1) add a category");
      System.out.println("2) view all categories");
      System.out.println("3) remove a category");
      System.out.println("4) return to ceremony menu");
      System.out.println();

      System.out.print("please select an option: ");
      choice = input.nextInt();

      if(choice == 1){
        addCategory(ceremony);
      }
      else if(choice == 2){
        viewCategories(ceremony);
      }
      else if(choice == 3){
        removeCategory(ceremony);
      }
      else if(choice == 4){
        System.out.println("\nreturing to ceremony menu...");
      }
      else{
        System.out.println("\ninvalid selection. try again.");
      }
    } // end while
  } // end categoryMenu()

  // addCategory()
  public void addCategory(AwardsCeremony ceremony){
    input.nextLine();

    System.out.print("\nenter category name: ");
    String name = input.nextLine();

    AwardCategory category = new AwardCategory(name);

    ceremony.addCategory(category);

    System.out.println("\n" + name + " has been added!");
  } // end addCategory() 

  // viewCategories()
  public void viewCategories(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories yet.");
    }
    else{
      System.out.println("\naward categories:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }
    }
  } // end viewCategories()
  
  // removeCategory()
  public void removeCategory(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no categories to remove.");
    }
    else{
      System.out.println("\naward categories:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }

      System.out.print("\nenter the number of the category to remove: ");
      int choice = input.nextInt();

      if(choice >= 1 && choice <= categories.size()){
        AwardCategory removedCategory = categories.remove(choice - 1);

        System.out.println("\n" + removedCategory.getName() + " has been removed!");
      }
      else{
        System.out.println("\ninvalid category number.");
      }
    }
  } // end removeCategory()

  // nominationMenu()
  public void nominationMenu(AwardsCeremony ceremony){
    int choice = 0;

    while(choice != 4){
      System.out.println("\nnomination management");
      System.out.println();
      System.out.println("1) add a nominee");
      System.out.println("2) view nominees");
      System.out.println("3) remove a nominee");
      System.out.println("4) return to ceremony menu");
      System.out.println();

      System.out.print("please select an option: ");
      choice = input.nextInt();

      if(choice == 1){
        addNominee(ceremony);
      }
      else if(choice == 2){
        viewNominees(ceremony);
      }
      else if(choice == 3){
        removeNominee(ceremony);
      }
      else if(choice == 4){
        System.out.println("\nreturning to ceremony menu...");
      }
      else{
        System.out.println("\ninvalid selection. try again.");
      }

    } // end while
  } // end nominationMenu()

  // addNominee()
  public void addNominee(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories yet.");
    }
    else{
      System.out.println("\nselect an award category:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }

      System.out.print("\nplease select a category: ");
      int choice = input.nextInt();

      if(choice >= 1 && choice <= categories.size()){
        AwardCategory category = categories.get(choice - 1);

        input.nextLine();

        System.out.print("\nenter nominee name: ");
        String name = input.nextLine();

        Nominee nominee = new Nominee(name);
        category.addNominee(nominee);

        System.out.println("\n" + name + " has been added to " + category.getName() + "!");
      }
      else{
        System.out.println("\ninvalid category selection.");
      }
    }
  } // end addNominee()

  // viewNominees()
  public void viewNominees(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories yet.");
    }
    else{
      System.out.println("\nselect an award category:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }

      System.out.print("\nplease select a category: ");
      int choice = input.nextInt();

      if(choice >= 1 && choice <= categories.size()){
        AwardCategory category = categories.get(choice - 1);
        ArrayList<Nominee> nominees = category.getNominees();

        if(nominees.isEmpty()){
          System.out.println("\nthere are no nominees for " + category.getName() + ".");
        }
        else{
          System.out.println("\nnominees for " + category.getName() + ":");

          for(int i = 0; i < nominees.size(); i++){
            System.out.println((i + 1) + ") " + nominees.get(i).getName());
          }
        }
      }
      else{
        System.out.println("\ninvalid category selection.");
      }
    }
  } // end viewNominees()

  // removeNominee()
  public void removeNominee(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories yet.");
    }
    else{
      System.out.println("\nselect an award category:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }

      System.out.print("\nplease select a category: ");
      int choice = input.nextInt();

      if(choice >= 1 && choice <= categories.size()){
        AwardCategory category = categories.get(choice - 1);
        ArrayList<Nominee> nominees = category.getNominees();

        if(nominees.isEmpty()){
          System.out.println("\nthere are no nominees to remove.");
        }
        else{
          System.out.println("\nnominees for " + category.getName() + ":");

          for(int i = 0; i < nominees.size(); i++){
            System.out.println((i + 1) + ") " + nominees.get(i).getName());
          }

          System.out.print("\nenter the number of the nominee to remove: ");
          int nomineeChoice = input.nextInt();

          if(nomineeChoice >= 1 && nomineeChoice <= nominees.size()){
            Nominee removedNominee = nominees.remove(nomineeChoice - 1);

            System.out.println("\n" + removedNominee.getName() + " has been removed!");
          }
          else{
            System.out.println("\ninvalid nominee number.");
          }
        }
      }
      else{
        System.out.println("\ninvalid category selection.");
      }
    }
  } // end removeNominee()
 
  // castVote()
  public void castVote(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories yet.");
    }
    else{
      System.out.println("\nselect an award category:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }

      System.out.print("\nplease select a category: ");
      int choice = input.nextInt();

      if(choice >= 1 && choice <= categories.size()){
        AwardCategory category = categories.get(choice - 1);

        if(category.hasVoted()){
          System.out.println("\nyou have already voted in this category.");
        }
        else{
          ArrayList<Nominee> nominees = category.getNominees();

          if(nominees.isEmpty()){
            System.out.println("\nthere are no nominees in this category.");
          }
          else{
            System.out.println("\nnominees for " + category.getName() + ":");

            for(int i = 0; i < nominees.size(); i++){
              System.out.println((i + 1) + ") " + nominees.get(i).getName());
            }

            System.out.print("\nplease select a nominee: ");
            int nomineeChoice = input.nextInt();

            if(nomineeChoice >= 1 && nomineeChoice <= nominees.size()){
              Nominee nominee = nominees.get(nomineeChoice - 1);

              nominee.addVote();
              category.setVoted();

              System.out.println("\nyour vote for " + nominee.getName() + " has been recorded!");
            }
            else{
              System.out.println("\ninvalid nominee selection.");
            }
          }
        }
      }
      else{
        System.out.println("\ninvalid category selection.");
      }
    }
  } // end castVote()
 
  // viewResults()
  public void viewResults(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories yet.");
    }
    else{
      System.out.println("\nselect an award category:");

      for(int i = 0; i < categories.size(); i++){
        System.out.println((i + 1) + ") " + categories.get(i).getName());
      }

      System.out.print("\nplease select a category: ");
      int choice = input.nextInt();

      if(choice >= 1 && choice <= categories.size()){
        AwardCategory category = categories.get(choice - 1);
        ArrayList<Nominee> nominees = category.getNominees();

        if(nominees.isEmpty()){
          System.out.println("\nthere are no nominees in this category.");
        }
        else{
          System.out.println("\nvoting results for " + category.getName() + ":");

          for(int i = 0; i < nominees.size(); i++){
            System.out.println(nominees.get(i).getName() + " - " + nominees.get(i).getVotes() + " votes");
          }

          Nominee winner = category.getWinner();

          System.out.println("\nwinner: " + winner.getName());
          System.out.println("votes: " + winner.getVotes());
        }
      }
      else{
        System.out.println("\ninvalid category selection.");
      }
    }
  } // end viewResults()

  // hostCeremony()
  public void hostCeremony(AwardsCeremony ceremony){
    ArrayList<AwardCategory> categories = ceremony.getCategories();

    if(categories.isEmpty()){
      System.out.println("\nthere are no award categories to announce.");
    }
    else{
      System.out.println("\n______________________________");
      System.out.println("       THE " + ceremony.getYear() + " GRAMMYS");
      System.out.println("______________________________");

      for(int i = 0; i < categories.size(); i++){
        AwardCategory category = categories.get(i);
        ArrayList<Nominee> nominees = category.getNominees();

        System.out.println("\ncategory: " + category.getName());

        if(nominees.isEmpty()){
          System.out.println("no nominees were submitted.");
        }
        else{
          Nominee winner = category.getWinner();

          if(winner.getVotes() == 0){
            System.out.println("no votes were cast.");
          }
          else{
            int tieCount = 0;

            for(int j = 0; j < nominees.size(); j++){
              if(nominees.get(j).getVotes() == winner.getVotes()){
                tieCount++;
              }
            }

            if(tieCount > 1){
              System.out.println("we have a tie!");

              for(int j = 0; j < nominees.size(); j++){
                if(nominees.get(j).getVotes() == winner.getVotes()){
                  System.out.println("winner: " + nominees.get(j).getName());
                }
              }
            }
            else{
              System.out.println("winner: " + winner.getName());
            }

            System.out.println("votes: " + winner.getVotes());
          }
        }
      }

      ceremony.completeCeremony();

      System.out.println("\nthank you for attending the " + ceremony.getYear() + " grammys!");
      System.out.println("this ceremony has been completed.");
    }
  } // end hostCeremony()

  // viewPastGrammys()
  public void viewPastGrammys(){
    int count = 0;

    System.out.println("\npast grammys ceremonies:");

    for(int i = 0; i < pastGrammys.size(); i++){
      AwardsCeremony ceremony = pastGrammys.get(i);

      if(ceremony.isCompleted()){
        count++;

        System.out.println(count + ") " + ceremony.getYear() + " grammys");
      }
    }

    if(count == 0){
      System.out.println("there are no completed ceremonies yet.");
    }
  } // end viewPastGrammys()
  
  // saveData()
  public void saveData(){
    try{
      ObjectOutputStream fileOutput = new ObjectOutputStream(new FileOutputStream("grammys.dat"));

      fileOutput.writeObject(pastGrammys);

      fileOutput.close();

      System.out.println("\ngrammys data saved successfully!");
    }
    catch(IOException e){
      System.out.println("\nerror saving grammys data.");
    }
  } // end saveData()

  // loadData()
  public void loadData(){
    try{
      ObjectInputStream fileInput = new ObjectInputStream(new FileInputStream("grammys.dat"));

      pastGrammys = (ArrayList<AwardsCeremony>) fileInput.readObject();

      fileInput.close();

      System.out.println("\nsaved grammys data loaded successfully!");
    }
    catch(FileNotFoundException e){
      System.out.println("\nno saved grammys data found. starting fresh.");
    }
    catch(IOException e){
      System.out.println("\nerror loading grammys data.");
    }
    catch(ClassNotFoundException e){
      System.out.println("\nunable to load saved grammys data.");
    }
  } // end loadData()

} // end Grammys

