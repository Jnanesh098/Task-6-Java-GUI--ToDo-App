package pack1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JList;
import javax.swing.JScrollPane;

public class ToDoApp extends JFrame 
{
	private DefaultListModel<String>taskListModel;
	private JList<String>taskList;
	private JTextField taskField;
	private JButton addButton, deleteButton, clearButton;
	private ArrayList<String>tasks;
	
	public ToDoApp()
	{
		setTitle("To-Do List App");
		setSize(400,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
		tasks= new ArrayList<>();
		taskListModel= new DefaultListModel<>();
		taskList = new JList<>(taskListModel);
		taskField = new JTextField();
		
		addButton = new JButton("Add Task");
		deleteButton = new JButton("Delete Task");
		clearButton = new JButton("Clear All");
		
		JPanel inputPanel = new JPanel(new BorderLayout());
		inputPanel.add(taskField, BorderLayout.CENTER);
		inputPanel.add(addButton, BorderLayout.EAST);
		
		JPanel buttonPanel = new JPanel(new FlowLayout());
		buttonPanel.add(deleteButton);
		buttonPanel.add(clearButton);
		
        add(new JScrollPane(taskList), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel,BorderLayout.SOUTH);
        
        addButton.addActionListener(new ActionListener()
        {
        	public void actionPerformed(ActionEvent e)
        	{
        		String task= taskField.getText().trim();
        		if(!task.isEmpty())
        		{
        			tasks.add(task);
        			taskListModel.addElement(task);
        			taskField.setText(" ");
        		}
        		else
        		{
        			JOptionPane.showMessageDialog(ToDoApp.this, "Task cannot be empty!");
        	    }
        	}
        });
        
        deleteButton.addActionListener(new ActionListener()
        {
        	public void actionPerformed(ActionEvent e)
        	{
        		int index = taskList.getSelectedIndex();
        		if(index !=-1)
        		{
        			tasks.remove(index);
        			taskListModel.remove(index);
        		}else
        		{
        			JOptionPane.showMessageDialog(ToDoApp.this, "Select a task to delete");
        		}
        	}
        });
        
        clearButton.addActionListener(new ActionListener()
        {
        	public void actionPerformed(ActionEvent e)
        	{
        		tasks.clear();
        		taskListModel.clear();
        	}
        });
        	
        setVisible(true);
	}
	public static void main(String[] args) 
	{
		SwingUtilities.invokeLater(()-> new ToDoApp());
	}
}