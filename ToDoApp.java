import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ToDoApp{
    public static void main(String[] args){
    JFrame frame = new JFrame("TO-DO-APP");
    frame.setSize(400, 500);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);
    frame.setLayout(new BorderLayout());

    

    JTextField taskField = new JTextField();
    JButton addButton = new JButton("Add Task");
    JButton deleteButton = new JButton("Delete Selected");

    DefaultListModel<String> taskModel = new DefaultListModel<>();
    JList<String> taskList = new JList<>(taskModel);
    JScrollPane scrollPane = new JScrollPane(taskList);


    JPanel topPanel = new JPanel(new BorderLayout());
   // topPanel.setLayout(new BorderLayout());
    topPanel.add(taskField, BorderLayout.CENTER);

    JPanel bottonPanel = new JPanel(new FlowLayout());
    //bottonPanel.setLayout(new FlowLayout());
    bottonPanel.add(addButton);
    bottonPanel.add(deleteButton);

    topPanel.add(bottonPanel, BorderLayout.SOUTH);

    frame.add(topPanel, BorderLayout.NORTH);
    frame.add(scrollPane, BorderLayout.CENTER);


    addButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e){
            String task = taskField.getText().trim();
            if(!task.isEmpty()){
                taskModel.addElement(task);
                taskField.setText("");
            }
        }
    });

    deleteButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e){
            int selectedIndex = taskList.getSelectedIndex();
            if(selectedIndex != -1){
                taskModel.remove(selectedIndex);
            }
        }
    });

    frame.setVisible(true);
    }
}