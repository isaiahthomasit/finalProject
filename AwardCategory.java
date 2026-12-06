import java.util.ArrayList;
import java.io.Serializable;

public class AwardCategory implements Serializable{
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

  // getWinner()
  public Nominee getWinner(){
    if(nominees.isEmpty()){
      return null;
    }

    Nominee winner = nominees.get(0);

    for(int i = 1; i < nominees.size(); i++){
      if(nominees.get(i).getVotes() > winner.getVotes()){
        winner = nominees.get(i);
      }
    }

    return winner;
  } // end getWinner()

} // end AwardCategory
