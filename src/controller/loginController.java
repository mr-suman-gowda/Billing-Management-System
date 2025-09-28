package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import view.login;

public class loginController implements ActionListener {
    private login view;

    public loginController(login view) {
        this.view = view;
        // Example hookup, adjust based on view implementation
        // this.view.add[Button]Listener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO: Implement logic to handle events
    }
}
