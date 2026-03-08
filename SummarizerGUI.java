package studysnap;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;
import java.awt.datatransfer.StringSelection;
import java.awt.Toolkit;

public class SummarizerGUI {

    JFrame frame;
    JTextArea inputArea;
    JTextArea outputArea;
    JLabel wordCountLabel;

    public SummarizerGUI() {

        frame = new JFrame("StudySnap AI - Smart Learning Summarizer");
        frame.setSize(700,600);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // Dark mode background
        frame.getContentPane().setBackground(new Color(40,40,40));

        JLabel label1 = new JLabel("Enter your notes:");
        label1.setBounds(50,20,200,30);
        label1.setForeground(Color.WHITE);
        frame.add(label1);

        inputArea = new JTextArea();
        inputArea.setBackground(new Color(60,60,60));
        inputArea.setForeground(Color.WHITE);

        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBounds(50,50,580,150);
        frame.add(inputScroll);

        JButton openButton = new JButton("Open File");
        openButton.setBounds(50,220,110,30);
        frame.add(openButton);

        JButton copyButton = new JButton("Copy");
        copyButton.setBounds(170,220,100,30);
        frame.add(copyButton);

        JButton summarizeButton = new JButton("Generate Summary");
        summarizeButton.setBounds(280,220,170,30);
        frame.add(summarizeButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(460,220,80,30);
        frame.add(clearButton);

        JButton saveButton = new JButton("Save");
        saveButton.setBounds(550,220,80,30);
        frame.add(saveButton);

        JLabel label2 = new JLabel("Summary:");
        label2.setBounds(50,270,200,30);
        label2.setForeground(Color.WHITE);
        frame.add(label2);

        outputArea = new JTextArea();
        outputArea.setBackground(new Color(60,60,60));
        outputArea.setForeground(Color.WHITE);

        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBounds(50,300,580,120);
        frame.add(outputScroll);

        wordCountLabel = new JLabel("Word Count: 0");
        wordCountLabel.setBounds(50,440,200,30);
        wordCountLabel.setForeground(Color.WHITE);
        frame.add(wordCountLabel);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(300,480,100,30);
        frame.add(exitButton);

        // Generate Summary
        summarizeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String text = inputArea.getText();

                String[] sentences = text.split("\\.");

                String summary = "";

                for(int i=0; i<sentences.length && i<2; i++){
                    summary += sentences[i] + ". ";
                }

                outputArea.setText(summary);

                String[] words = text.split("\\s+");
                wordCountLabel.setText("Word Count: " + words.length);
            }
        });

        // Clear Button
        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                inputArea.setText("");
                outputArea.setText("");
                wordCountLabel.setText("Word Count: 0");

            }
        });

        // Copy Button
        copyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String summary = outputArea.getText();

                StringSelection selection = new StringSelection(summary);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);

                JOptionPane.showMessageDialog(frame,"Summary Copied!");

            }
        });

        // Save Button
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try{

                    FileWriter writer = new FileWriter("summary.txt");
                    writer.write(outputArea.getText());
                    writer.close();

                    JOptionPane.showMessageDialog(frame,"Summary Saved!");

                }

                catch(Exception ex){

                    JOptionPane.showMessageDialog(frame,"Error saving file");

                }

            }
        });

        // Open File
        openButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();
                int result = chooser.showOpenDialog(frame);

                if(result == JFileChooser.APPROVE_OPTION){

                    try{

                        File file = chooser.getSelectedFile();
                        Scanner sc = new Scanner(file);

                        String data = "";

                        while(sc.hasNextLine()){
                            data += sc.nextLine() + "\n";
                        }

                        inputArea.setText(data);
                        sc.close();

                    }

                    catch(Exception ex){

                        JOptionPane.showMessageDialog(frame,"Error opening file");

                    }

                }

            }
        });

        // Exit
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                System.exit(0);

            }
        });

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}