package controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import view.billing;

public class billingController implements ActionListener {
    private billing view;

    public billingController(billing view) {
        this.view = view;
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }
}
