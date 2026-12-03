package hangman;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

public class HangmanPanel extends JPanel {
    private int mistakes = 0;
    private int remainingLives = 6;
    private String maskedWord = "";
    private String triedLetters = "-";
    private String statusMessage = "Enter a letter to guess.";

    public HangmanPanel() {
        setBackground(Color.WHITE);
    }

    public void setMistakes(int mistakes) {
        this.mistakes = mistakes;
    }

    public int getMistakes() {
        return mistakes;
    }

    public void setRemainingLives(int remainingLives) {
        this.remainingLives = remainingLives;
    }

    public void setMaskedWord(String maskedWord) {
        this.maskedWord = maskedWord;
    }

    public void setTriedLetters(String triedLetters) {
        this.triedLetters = triedLetters;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawGallows(g2);
        drawHangmanFigure(g2);
        drawGameInfo(g2);
    }

    private void drawGallows(Graphics2D g2) {
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(40, 230, 120, 10);
        g2.fillRect(80, 40, 10, 190);
        g2.fillRect(80, 40, 90, 10);
        g2.drawLine(170, 50, 170, 75);
    }

    private void drawHangmanFigure(Graphics2D g2) {
        g2.setColor(Color.BLACK);

        if (mistakes >= 1) {
            g2.drawOval(155, 75, 30, 30);
        }
        if (mistakes >= 2) {
            g2.drawLine(170, 105, 170, 160);
        }
        if (mistakes >= 3) {
            g2.drawLine(170, 120, 145, 145);
        }
        if (mistakes >= 4) {
            g2.drawLine(170, 120, 195, 145);
        }
        if (mistakes >= 5) {
            g2.drawLine(170, 160, 150, 195);
        }
        if (mistakes >= 6) {
            g2.drawLine(170, 160, 190, 195);
        }
    }

    private void drawGameInfo(Graphics2D g2) {
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Monospaced", Font.BOLD, 24));
        g2.drawString(maskedWord, 225, 100);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g2.setColor(Color.DARK_GRAY);
        g2.drawString("Remaining lives: " + remainingLives, 225, 140);
        g2.drawString("Tried letters: " + triedLetters, 225, 170);

        g2.setFont(new Font("SansSerif", Font.BOLD, 13));
        g2.setColor(new Color(30, 64, 175));
        g2.drawString(statusMessage, 40, 275);
    }
}