import java.util.Random;

//Backend
public class YanQuenPon {
    //all of the choices that a computer can chose
    private static final String[] computerChoices = {"Rock","Paper","Scissors"};

    //store the computer choice so that we can retrieve the value and display it to the frontend
    private String computerChoice;

    public String getComputerChoice() {
        return computerChoice;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }

    //store the scores so that we can retrieve the values and display it to the fronted
    private int computerScore, playerScore;

    //MINUTO 14:41<----------------------------------------------------------------------------HERE

    //use to generate a random number to randomly choose an option for the computer
    private Random random;

    // constructor - to initialize random obj
    public YanQuenPon(){
        random = new Random();

    }
    //call this method to bwing playing rock paper scissor
    //player choice - is the choice made by the player (rock, paper, sc)
    //this method will return the result of the game (I.E. computer win,player win, draw)
    public String playYanQuenPon(String playerChoise){

        //generate computer choice
        computerChoice = computerChoices[random.nextInt(computerChoices.length
        )];

    //will cointains the returnin message indicating the result of the game
    String result;

    //evaluate the winner
        if(computerChoice.equals("Rock")){
            if(playerChoise.equals(("Paper"))){
                result = "Player wins";
                playerScore++;
            }else if (playerChoise.equals("Scissors")){
                result = "Computer wins";
                computerScore++;
            }else{
                result ="Draw";
            }
        }else if(computerChoice.equals("Paper")){
            if(playerChoise.equals(("Scissors"))){
                result = "Player wins";
                playerScore++;
            }else if (playerChoise.equals("Rock")){
                result = "Computer wins";
                computerScore++;
            }else{
                result ="Draw";
            }
        }else{
            //Computer chooses scissors
            if(playerChoise.equals(("Rock"))){
                result = "Player wins";
                playerScore++;
            }else if (playerChoise.equals("Paper")){
                result = "Computer wins";
                computerScore++;
            }else{
                result ="Draw";
            }
        }
        return result;
    }
}
