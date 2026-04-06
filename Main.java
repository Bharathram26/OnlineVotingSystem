import javax.swing.*;
import java.awt.event.*;

public class Main {

    public static void main(String[] args) {

        VotingSystem.initialize();

        JFrame frame = new JFrame("Online Voting System");

        JLabel title = new JLabel("Voting System");
        title.setBounds(120, 10, 200, 30);

        JLabel voterLabel = new JLabel("Voter ID:");
        voterLabel.setBounds(50, 50, 100, 20);

        JTextField voterField = new JTextField();
        voterField.setBounds(150, 50, 150, 25);

        JLabel partyLabel = new JLabel("Party ID:");
        partyLabel.setBounds(50, 90, 100, 20);

        JTextField partyField = new JTextField();
        partyField.setBounds(150, 90, 150, 25);

        JButton voteBtn = new JButton("Vote");
        voteBtn.setBounds(50, 140, 100, 30);

        JButton resultBtn = new JButton("Show Results");
        resultBtn.setBounds(170, 140, 130, 30);

        JTextArea output = new JTextArea();
        output.setBounds(50, 190, 250, 120);

        voteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int voterId = Integer.parseInt(voterField.getText());
                    int partyId = Integer.parseInt(partyField.getText());

                    String message = VotingSystem.vote(voterId, partyId);
                    output.setText(message);

                } catch (Exception ex) {
                    output.setText("Enter valid numbers!");
                }
            }
        });

        resultBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                output.setText(VotingSystem.getResults());
            }
        });

        frame.add(title);
        frame.add(voterLabel);
        frame.add(voterField);
        frame.add(partyLabel);
        frame.add(partyField);
        frame.add(voteBtn);
        frame.add(resultBtn);
        frame.add(output);

        frame.setSize(350, 380);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}