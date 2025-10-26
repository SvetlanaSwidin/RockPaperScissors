import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class YanQuenPonGUI extends JFrame implements ActionListener{

    // player buttons
    JButton rockB, paperB, scissorsB;

    //will display the choice of the computer
    JLabel computerChoice;


    //will display the score of the computer and player
    JLabel computerScoreLabel, playerScore;

    //backend obj
    YanQuenPon yanQuenPon;

    public YanQuenPonGUI(){
    // Invoke JFrame constructor and add title to the GUI
    super("Yan Quen Pon");

    // Set the size of the GUI
        setSize(450,574);

    //set layout to null to disable layout management, so we can use absolute positioning for the elements
    //(i.e. setting x,y coordinates and wifth/height values)
        setLayout(null);

     //terminate the java virtual machine when closing the GUI
     setDefaultCloseOperation(EXIT_ON_CLOSE);

    //load GUI in the center of the screen every time we run the application
    setLocationRelativeTo(null);

    //initialize the backend ibj
        yanQuenPon = new YanQuenPon();

    //add GUI components
        addGuiComponents();

    }

    private void addGuiComponents(){
    //create computer score label
    computerScoreLabel = new JLabel("Computer: 0");

    //set x,y coordinates and width/height values
    computerScoreLabel.setBounds(0,43,450,30);

    //set the font to have a font family of dialog , font of bold, and a font-size of 26
    computerScoreLabel.setFont(new Font("Times New Roman",Font.BOLD, 26));

    // places the text in the center
    computerScoreLabel.setHorizontalAlignment(SwingConstants.CENTER);

    //add to GUI
        add(computerScoreLabel);

    //Create a computer choice
        computerChoice = new JLabel("?");
        computerChoice.setBounds(175,118,98,81);
        computerChoice.setFont(new Font("Times New Roman", Font.PLAIN,18));
        computerChoice.setHorizontalAlignment(SwingConstants.CENTER);

    //create a block border around
    computerChoice.setBorder(BorderFactory.createLineBorder(Color.PINK));
    add(computerChoice);

    // create player score label
     playerScore = new JLabel("Player: 0");
    playerScore.setBounds(0,317,50,30);
    playerScore.setFont(new Font("Times New Roman", Font.BOLD, 26));
    playerScore.setHorizontalAlignment(SwingConstants.CENTER);
    add(playerScore);

    // player buttons


    // rock button
    rockB = new JButton("Rock");
    rockB.setBounds(40,387,105,81);
    rockB.setFont(new Font("Times New Roman", Font.PLAIN, 18));
    rockB.addActionListener(this);
    add(rockB);

    //paper button
    paperB = new JButton("Paper");
    paperB.setBounds(165,387,105,81);
    paperB.setFont(new Font("Times New Roman", Font.PLAIN, 18));
       paperB.addActionListener(this);
    add(paperB);

    //Scissors Button
    scissorsB = new JButton("Scissors");
    scissorsB.setBounds(290,387,105,81);
    scissorsB.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        scissorsB.addActionListener(this);
    add(scissorsB);

//        showDialog("Test Message");
    }

    //displays a message dialog which will show the winner and try again button to play again
    private void showDialog(String message){
      JDialog resultDialog = new JDialog(this,"Result", true);
      resultDialog.setSize(227,124);
      resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
      resultDialog.setResizable(false);

      //message label
      JLabel resultLabel = new JLabel(message);
      resultLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
      resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
      resultDialog.add(resultLabel, BorderLayout.CENTER);

      //try again button
        JButton tryAgainButton = new JButton("Try Again?");
        tryAgainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // reset computer choice
                computerChoice.setText("?");

                //close the dialog box
                resultDialog.dispose();

            }
        });
        resultDialog.add(tryAgainButton, BorderLayout.SOUTH);

        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //get player choice
        String playerChoice = e.getActionCommand().toString();

        //play rock paper, scissors and store result into String var
        String result = yanQuenPon.playYanQuenPon(playerChoice);

        //load computer's choice
        computerChoice.setText(yanQuenPon.getComputerChoice());

        //update score
        computerScoreLabel.setText("computer: " + yanQuenPon.getComputerScore());
        playerScore.setText("player: "+ yanQuenPon.getPlayerScore());

        //display result sialog
        showDialog(result);




    }
}
