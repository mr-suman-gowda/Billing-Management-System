package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import view.productDelete;

public class productDeleteController implements ActionListener {
    private productDelete view;

    public productDeleteController(productDelete view) {
        this.view = view;
        // Example hookup, adjust based on view implementation
        // this.view.add[Button]Listener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO: Implement logic to handle events
    }
}
