import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGUI extends JFrame implements ActionListener {

    private JButton[] buttons = new JButton[9];
    private boolean player1Turn = true;
    private String player1Name;
    private String player2Name;
    private JLabel statusLabel;

    public TicTacToeGUI() {
        // Ask for player names
        player1Name = JOptionPane.showInputDialog(this, "Enter Player 1 Name:");
        if (player1Name == null || player1Name.trim().isEmpty()) player1Name = "Player 1";
        player2Name = JOptionPane.showInputDialog(this, "Enter Player 2 Name:");
        if (player2Name == null || player2Name.trim().isEmpty()) player2Name = "Player 2";

        setTitle("Tic Tac Toe - " + player1Name + " vs " + player2Name);
        setSize(400, 450);
        setLayout(new BorderLayout());

        // Status label
        statusLabel = new JLabel(player1Name + "'s turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(statusLabel, BorderLayout.NORTH);

        // Game board
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }
        add(panel, BorderLayout.CENTER);

        // Center the frame
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();
        if (!clickedButton.getText().equals("")) {
            return; // Ignore already clicked buttons
        }

        clickedButton.setText(player1Turn ? "X" : "O");
        clickedButton.setForeground(player1Turn ? Color.RED : Color.BLUE);

        if (checkWin()) {
            String winner = player1Turn ? player1Name : player2Name;
            JOptionPane.showMessageDialog(this, winner + " wins! 🎉");
            resetBoard();
            return;
        } else if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "It's a tie! 🤝");
            resetBoard();
            return;
        }

        player1Turn = !player1Turn;
        statusLabel.setText((player1Turn ? player1Name : player2Name) + "'s turn");
    }

    private boolean checkWin() {
        int[][] winConditions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // cols
            {0, 4, 8}, {2, 4, 6}             // diagonals
        };

        for (int[] wc : winConditions) {
            if (!buttons[wc[0]].getText().equals("") &&
                buttons[wc[0]].getText().equals(buttons[wc[1]].getText()) &&
                buttons[wc[1]].getText().equals(buttons[wc[2]].getText())) {
                return true;
            }
        }
        return false;
    }

    private boolean isBoardFull() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    private void resetBoard() {
        for (JButton button : buttons) {
            button.setText("");
        }
        player1Turn = true;
        statusLabel.setText(player1Name + "'s turn");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeGUI());
    }
}
