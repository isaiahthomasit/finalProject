import java.util.ArrayList;
import java.io.Serializable;

public class AwardsCeremony implements Serializable{
  private int year;
  private boolean completed;
  private ArrayList<AwardCategory> categories;

  // constructor
  public AwardsCeremony(int year){
    this.year = year;
    completed = false;
    categories = new ArrayList<>();
  } // end AwardsCeremony()

  // getYear()
  public int getYear(){
    return year;
  } // end getYear()

  // isCompleted()
  public boolean isCompleted(){
    return completed;
  } // end isCompleted()

  // completeCeremony()
  public void completeCeremony(){
    completed = true;
  } // end completeCeremony()

  // addCategory()
  public void addCategory(AwardCategory category){
    categories.add(category);
  } // end addCategory()

  // getCategories()
  public ArrayList<AwardCategory> getCategories(){
    return categories;
  } // end getCategories()

} // end AwardsCeremony

