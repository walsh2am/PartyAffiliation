import java.util.Scanner;

public class Party {
    public static void main (String[] args)
    {
        //Class PolParty
        //   Main()
        //	String party
        //	Output “Enter your party affiliation [D, R, I]: “
        //	Input party
        //	If (party == “D”)
        //	   Output “You get a Democratic Donkey.”
        //	elseIf (party == “R”)
        //	   Output “You get a Republican Elephant.”
        //	elseIf (party == “I”)
        //	   Output “You get an Independent Man.”
        //	Else
        //	   Output “You didn’t enter a valid party affiliation.”
        //   return
        //endClass


        String party;

        Scanner in = new Scanner (System.in);

        System.out.print("Enter your party here [RDI]: ");
        party = in.nextLine();
        party = party.toUpperCase();

        if (party.equals("R") || party.equals("REPUBLICAN"))
        {
            System.out.print("You get a Republican Elephant!");
            //System.exit(0);
        }
        else if (party.equals("D") || party.equals("DEMOCRAT"))
        {
            System.out.print("You get a Democratic Donkey!");
        }
        else if (party.equals("I") || party.equals("INDEPENDENT"))
        {
            System.out.print("You get an Independent Man!");
        }
        else {
            System.out.println("You didn't enter a valid party affiliation. Please try again.");
            System.exit(0);
        }
    }
}
