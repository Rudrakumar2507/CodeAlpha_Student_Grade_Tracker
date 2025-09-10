import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTrackerGUI {

    private ArrayList<Student> students = new ArrayList<>();
    private JTextArea reportArea;
    private JTextField nameField, gradeField;

    public void createAndShowGUI() {
        JFrame frame = new JFrame("Student Grade Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        // Top Panel for input
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        inputPanel.add(addButton);
        inputPanel.add(reportButton);

        // Center Panel for report
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(reportArea);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addStudent());
        reportButton.addActionListener(e -> showReport());

        // Show frame
        frame.setVisible(true);
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter both name and grade.");
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            students.add(new Student(name, grade));
            nameField.setText("");
            gradeField.setText("");
            JOptionPane.showMessageDialog(null, "Student added successfully.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Grade must be a number.");
        }
    }

    private void showReport() {
        if (students.isEmpty()) {
            reportArea.setText("No students added yet.");
            return;
        }

        double total = 0, highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;
        String highestName = "", lowestName = "";

        StringBuilder report = new StringBuilder("=== Student Grades ===\n");
        for (Student s : students) {
            report.append(s.name).append(": ").append(s.grade).append("\n");
            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
                highestName = s.name;
            }

            if (s.grade < lowest) {
                lowest = s.grade;
                lowestName = s.name;
            }
        }

        double avg = total / students.size();
        report.append("\nAverage Score: ").append(String.format("%.2f", avg));
        report.append("\nHighest Score: ").append(highest).append(" (by ").append(highestName).append(")");
        report.append("\nLowest Score: ").append(lowest).append(" (by ").append(lowestName).append(")");

        reportArea.setText(report.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGradeTrackerGUI().createAndShowGUI());
    }
}
