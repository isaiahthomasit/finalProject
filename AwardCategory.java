import java.util.ArrayList;

public class AwardCategory{
  private String name;
  private ArrayList<Nominee> nominees;

  // constructor
  public AwardCategory(String name){
    this.name = name;
    nominees = new ArrayList<>();
  } // end AwardCategory()

  // getName()
  public String getName(){
    return name;
  } // end getName()

  // addNominee()
  public void addNominee(Nominee nominee){
    nominees.add(nominee);
  } // end addNominee()

  // getNominees()
  public ArrayList<Nominee> getNominees(){
    return nominees;
  } // end getNominees()

} // end AwardCategory
