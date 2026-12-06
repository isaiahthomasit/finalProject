import java.io.Serializable;

public class Nominee implements Serializable{
  private String name;
  private int votes;

  // constructor
  public Nominee(String name){
    this.name = name;
    votes = 0;
  } // end Nominee()

  // getName()
  public String getName(){
    return name;
  } // end getName()

  // getVotes()
  public int getVotes(){
    return votes;
  } // end getVotes()

  // addVote()
  public void addVote(){
    votes++;
  } // end addVote()

} // end Nominee
