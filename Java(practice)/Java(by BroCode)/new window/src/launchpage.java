import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class launchpage implements ActionListener
{
    JFrame frame = new JFrame();
    JButton myButton = new JButton("New Window");
    launchpage()
    {   myButton.setBounds(100,160,200,40);
        myButton.setFocusable(false);
        frame.add(myButton);
        myButton.addActionListener(this);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(null);
        frame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==myButton)
    {   frame.dispose();
        NewWindow myWindow = new NewWindow();
    }
    }
}
