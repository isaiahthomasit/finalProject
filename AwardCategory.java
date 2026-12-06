import java.util.ArrayList;

public class AwardCategory{
  private String name;
  private ArrayList<Nominee> nominees;
  private boolean voted;

  // constructor
  public AwardCategory(String name){
    this.name = name;
    nominees = new ArrayList<>();
    voted = false;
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

  // hasVoted()
  public boolean hasVoted(){
    return voted;
  } // end hasVoted()

  // setVoted()
  public void setVoted(){
    voted = true;
  } // end setVoted()

} // end AwardCategory
