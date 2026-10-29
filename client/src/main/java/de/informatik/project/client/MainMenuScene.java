package de.informatik.project.client;

import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JPanel;

public class MainMenuScene extends JPanel {

    private final ClientApp app;

    private final JButton startLocalButton;

    public MainMenuScene(ClientApp app) {
        this.app = app;

        startLocalButton = new JButton("Lokal spielen");
        startLocalButton.addActionListener(this::onLokalSpielen);
        this.add(startLocalButton);
    }

    public void onLokalSpielen(ActionEvent e) {
        app.setScene(null);
    }

}
