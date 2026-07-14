import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentGUI extends JFrame {

    private StudentManagementSystem sms;

    private JTextField txtRollNo;
    private JTextField txtName;
    private JTextField txtGrade;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel lblStatus;

    public StudentGUI() {
        sms = new StudentManagementSystem();

        initializeUI();

        loadTable();

        setVisible(true);
    }

    private void initializeUI() {
        setTitle("Student Management System");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        //---------------- TOP PANEL ----------------//

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Student Details")
        );

        inputPanel.add(new JLabel("Roll No"));
        txtRollNo = new JTextField();
        inputPanel.add(txtRollNo);

        inputPanel.add(new JLabel("Name"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Grade"));
        txtGrade = new JTextField();
        inputPanel.add(txtGrade);

        add(inputPanel, BorderLayout.NORTH);

        //---------------- TABLE ----------------//

        tableModel = new DefaultTableModel(
            new String[] { "Roll No", "Name", "Grade" },
            0
        );

        table = new JTable(tableModel);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        //---------------- BUTTON PANEL ----------------//

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        add(buttonPanel, BorderLayout.SOUTH);

        //---------------- STATUS ----------------//

        lblStatus = new JLabel("Ready");

        add(lblStatus, BorderLayout.PAGE_END);

        //---------------- BUTTON EVENTS ----------------//

        btnAdd.addActionListener(e -> addStudent());

        btnUpdate.addActionListener(e -> updateStudent());

        btnDelete.addActionListener(e -> deleteStudent());

        btnSearch.addActionListener(e -> searchStudent());

        btnClear.addActionListener(e -> clearFields());
    }

    //---------------- LOAD TABLE ----------------//

    private void loadTable() {
        tableModel.setRowCount(0);

        for (Student s : sms.getAllStudents()) {
            tableModel.addRow(new Object[] {
                s.getRollNo(),
                s.getName(),
                s.getGrade(),
            });
        }
    }

    //---------------- ADD ----------------//

    private void addStudent() {
        try {
            int roll = Integer.parseInt(txtRollNo.getText());

            String name = txtName.getText();

            String grade = txtGrade.getText();

            Student student = new Student(roll, name, grade);

            if (sms.addStudent(student)) {
                loadTable();

                clearFields();

                lblStatus.setText("Student Added Successfully");
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Roll Number already exists!"
                );
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input");
        }
    }

    //---------------- UPDATE ----------------//

    private void updateStudent() {
        try {
            int roll = Integer.parseInt(txtRollNo.getText());

            String name = txtName.getText();

            String grade = txtGrade.getText();

            if (sms.updateStudent(roll, name, grade)) {
                loadTable();

                lblStatus.setText("Student Updated");
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input");
        }
    }

    //---------------- DELETE ----------------//

    private void deleteStudent() {
        try {
            int roll = Integer.parseInt(txtRollNo.getText());

            if (sms.deleteStudent(roll)) {
                loadTable();

                clearFields();

                lblStatus.setText("Student Deleted");
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input");
        }
    }

    //---------------- SEARCH ----------------//

    private void searchStudent() {
        try {
            int roll = Integer.parseInt(txtRollNo.getText());

            Student student = sms.searchStudent(roll);

            if (student != null) {
                txtName.setText(student.getName());

                txtGrade.setText(student.getGrade());

                lblStatus.setText("Student Found");
            } else {
                JOptionPane.showMessageDialog(this, "Student Not Found");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input");
        }
    }

    //---------------- CLEAR ----------------//

    private void clearFields() {
        txtRollNo.setText("");

        txtName.setText("");

        txtGrade.setText("");
    }
}
