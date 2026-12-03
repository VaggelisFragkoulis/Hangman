package hangman;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import javax.swing.JTextField;

public class HangmanFrame extends JFrame {
    private HangmanGame game;
    private final HangmanPanel panel;
    private final JTextField letterField;
    private final JButton guessButton;
    private final JButton newGameButton;

    public HangmanFrame() {
        this.panel = new HangmanPanel();

        this.setContentPane(panel);
        this.setLayout(new BorderLayout());

        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        this.letterField = new JTextField(3);
        this.guessButton = new JButton("Guess");
        this.newGameButton = new JButton("New Game");

        controlsPanel.add(new JLabel("Letter:"));
        controlsPanel.add(letterField);
        controlsPanel.add(guessButton);
        controlsPanel.add(newGameButton);

        this.add(controlsPanel, BorderLayout.SOUTH);

        GuessActionListener guessListener = new GuessActionListener();
        this.guessButton.addActionListener(guessListener);
        this.letterField.addActionListener(guessListener);

        NewGameActionListener newGameListener = new NewGameActionListener();
        this.newGameButton.addActionListener(newGameListener);

        this.setSize(520, 380);
        this.setLocationRelativeTo(null);
        this.setTitle("Hangman - 2 Players");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

        startNewRound("Player 1: enter a secret word (A-Z) for Player 2.");
    }

    private HangmanGame promptForSecretWord() {
        while (true) {
            JPanel inputPanel = new JPanel(new BorderLayout(0, 6));
            JLabel promptLabel = new JLabel("Player 1: type the secret word");
            JTextField wordField = new JTextField(15);

            inputPanel.add(promptLabel, BorderLayout.NORTH);
            inputPanel.add(wordField, BorderLayout.CENTER);

            int result = JOptionPane.showConfirmDialog(
                this,
                inputPanel,
                "Secret Word Setup",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return null;
            }

            String word = wordField.getText().trim();
            try {
                return new HangmanGame(word);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Word",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    private void startNewRound(String startStatus) {
        HangmanGame nextGame = promptForSecretWord();
        if (nextGame == null) {
            dispose();
            return;
        }

        this.game = nextGame;
        guessButton.setEnabled(true);
        letterField.setEnabled(true);
        letterField.setText("");
        panel.setStatusMessage(startStatus);
        syncPanel();
        letterField.requestFocusInWindow();
    }

    private void syncPanel() {
        panel.setMistakes(game.getMistakes());
        panel.setRemainingLives(game.getRemainingLives());
        panel.setMaskedWord(game.getMaskedWord());
        panel.setTriedLetters(game.getTriedLettersFormatted());
        panel.repaint();
    }

    private void handleRoundEnd() {
        if (!game.isGameOver()) {
            return;
        }

        guessButton.setEnabled(false);
        letterField.setEnabled(false);

        String message = game.isWon()
            ? "Player 2 wins! The word was: " + game.getSecretWord()
            : "Game over! The word was: " + game.getSecretWord();

        JOptionPane.showMessageDialog(this, message, "Round Over", JOptionPane.INFORMATION_MESSAGE);
    }

    class GuessActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (game == null || game.isGameOver()) {
                panel.setStatusMessage("Round finished. Click 'New Game' to play again.");
                panel.repaint();
                return;
            }

            String input = letterField.getText().trim();
            letterField.setText("");

            if (input.isEmpty()) {
                panel.setStatusMessage("Please enter a letter.");
                panel.repaint();
                return;
            }

            String feedback = game.guessLetter(input.charAt(0));
            panel.setStatusMessage(feedback);
            syncPanel();
            handleRoundEnd();
        }
    }

    class NewGameActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            startNewRound("New round started. Enter a letter to guess.");
        }
    }
}