import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EventFrame extends JFrame implements ActionListener {

    private JTextField titleField;
    private JTextField dateField;
    private JTextField venueField;

    private JTextArea displayArea;

    private JButton addButton;
    private JButton refreshButton;

    private EventManager manager;

    public EventFrame() {

        manager = new EventManager();

        setTitle("Events");
        setSize(850,600);
        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(
                new Color(245,248,255)
        );

        JLabel title = new JLabel("Title:");
        title.setBounds(20,20,80,25);

        titleField = new JTextField();
        titleField.setBounds(100,20,200,25);



        JLabel date = new JLabel("Date:");
        date.setBounds(20,60,80,25);

        dateField = new JTextField();
        dateField.setBounds(100,60,200,25);

        JLabel venue = new JLabel("Venue:");
        venue.setBounds(20,100,80,25);

        venueField = new JTextField();
        venueField.setBounds(100,100,200,25);

        addButton = new JButton("Add Event");
        addButton.setBounds(100,140,120,30);

        refreshButton = new JButton("View Events");
        refreshButton.setBounds(230,140,120,30);

        displayArea = new JTextArea();

        displayArea.setFont(
                new Font("Arial",Font.PLAIN,16)
        );

        JScrollPane pane = new JScrollPane(displayArea);
        pane.setBounds(20,200,640,220);

        addButton.setBackground(
                new Color(40,167,69)
        );

        addButton.setForeground(Color.WHITE);

        refreshButton.setBackground(
                new Color(0,102,204)
        );

        refreshButton.setForeground(Color.WHITE);

        add(title);
        add(titleField);
        add(date);
        add(dateField);
        add(venue);
        add(venueField);
        add(addButton);
        add(refreshButton);
        add(pane);

        addButton.addActionListener(this);
        refreshButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==addButton){

            Event event = new Event(
                    titleField.getText(),
                    dateField.getText(),
                    venueField.getText()
            );

            manager.addEvent(event);

            JOptionPane.showMessageDialog(
                    this,
                    "Event Added Successfully"
            );
        }

        if(e.getSource()==refreshButton){

            displayArea.setText("");

            for(Event event : manager.getEvents()){

                displayArea.append(
                        event.toString()
                                + "\n-------------------\n"
                );
            }
        }
    }
}