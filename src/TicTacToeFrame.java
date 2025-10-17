import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeFrame extends JFrame
{
    // Instance Variables
    private JPanel mainPnl, boardPnl, controlPnl; // panels for layout
    private JLabel statusLbl;                      // displays current status
    private JButton[][] tiles;                     // 3x3 grid of buttons
    private JButton resetBtn, quitBtn;             // control buttons

    // Constructor
    public TicTacToeFrame()
    {
        // Frame setup
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);

        // Create main panel
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);

        // Create board panel and control panel
        createBoardPanel();
        createControlPanel();

        mainPnl.add(boardPnl, BorderLayout.CENTER);
        mainPnl.add(controlPnl, BorderLayout.SOUTH);

        // Show frame
        setVisible(true);

        // Initialize game
        TicTacToe.resetGame();
        statusLbl.setText("Player " + TicTacToe.getPlayer() + "'s Turn");
    }

    // Board Panel
    private void createBoardPanel()
    {
        // Creates the 3x3 grid of buttons for the game board
        boardPnl = new JPanel();
        boardPnl.setLayout(new GridLayout(3, 3));
        tiles = new JButton[3][3];

        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                tiles[row][col] = new JButton(" ");
                tiles[row][col].setFont(new Font("Arial", Font.BOLD, 60));
                tiles[row][col].setFocusPainted(false);

                final int r = row;
                final int c = col;

                // Add Action Listener
                tiles[row][col].addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        handleMove(r, c);
                    }
                });

                boardPnl.add(tiles[row][col]);
            }
        }
    }

    // Control Panel
    private void createControlPanel()
    {
        // Creates bottom panel with status label and reset/quit buttons
        controlPnl = new JPanel();
        controlPnl.setLayout(new GridLayout(2, 1));

        // Status label
        statusLbl = new JLabel("Player X's Turn", SwingConstants.CENTER);
        statusLbl.setFont(new Font("Arial", Font.BOLD, 18));
        controlPnl.add(statusLbl);

        // Button panel for reset and quit
        JPanel btnPnl = new JPanel();
        btnPnl.setLayout(new FlowLayout());

        resetBtn = new JButton("Reset");
        quitBtn = new JButton("Quit");

        // Add Listeners
        resetBtn.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure you want to reset the game?", "Reset Game",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION)
                    resetGame();
            }
        });

        quitBtn.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure you want to quit?", "Quit Game",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION)
                    System.exit(0);
            }
        });

        btnPnl.add(resetBtn);
        btnPnl.add(quitBtn);
        controlPnl.add(btnPnl);
    }

    // Handle Move
    private void handleMove(int row, int col)
    {
        // Check for illegal move
        if (!TicTacToe.getCell(row, col).equals(" "))
        {
            JOptionPane.showMessageDialog(null, "That square is already taken! Try again.");
            return;
        }

        // Make move
        TicTacToe.makeMove(row, col);
        tiles[row][col].setText(TicTacToe.getPlayer());
        tiles[row][col].setEnabled(false);

        // Check win
        if (TicTacToe.checkWin())
        {
            JOptionPane.showMessageDialog(null, "Player " + TicTacToe.getPlayer() + " wins!");
            disableBoard();
            return;
        }

        // Check tie
        if (TicTacToe.checkTie())
        {
            JOptionPane.showMessageDialog(null, "It's a tie!");
            disableBoard();
            return;
        }

        // Switch player and update status
        TicTacToe.switchPlayer();
        statusLbl.setText("Player " + TicTacToe.getPlayer() + "'s Turn");
    }

    // Disable Board
    private void disableBoard()
    {
        // Disables all buttons after game ends
        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                tiles[row][col].setEnabled(false);
            }
        }
    }

    // Reset Game
    private void resetGame()
    {
        // Reset board and GUI
        TicTacToe.resetGame();
        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                tiles[row][col].setText(" ");
                tiles[row][col].setEnabled(true);
            }
        }
        statusLbl.setText("Player " + TicTacToe.getPlayer() + "'s Turn");
    }

    // Main
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new TicTacToeFrame());
    }
}