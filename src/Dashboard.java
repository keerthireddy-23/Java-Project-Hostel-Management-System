import javax.swing.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Admin Dashboard");
        setSize(500, 400);
        setLayout(null);

        JLabel label = new JLabel("Welcome, Admin!");
        label.setBounds(180, 30, 200, 30);
        add(label);

        JButton addBtn = new JButton("Add Student");
        addBtn.setBounds(150, 80, 200, 40);
        add(addBtn);

        JButton viewBtn = new JButton("View Students");
        viewBtn.setBounds(150, 140, 200, 40);
        add(viewBtn);

        JButton feeBtn = new JButton("Fee Management");
        feeBtn.setBounds(150, 200, 200, 40);
        add(feeBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(150, 260, 200, 40);
        add(logoutBtn);

        addBtn.addActionListener(e -> new AddStudent());
       viewBtn.addActionListener(e -> new ViewStudents());
        feeBtn.addActionListener(e -> new FeeManagement());
        logoutBtn.addActionListener(e -> dispose());

        setLocationRelativeTo(null);
        setVisible(true);
    }
}