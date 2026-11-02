package de.informatik.project.client;

import java.awt.event.ActionEvent;

import javax.swing.JButton;

public class MainMenuScene extends Scene {

    private final ClientApp app;

    private final JButton startLocalButton;

    public MainMenuScene(ClientApp app) {
        this.app = app;

        startLocalButton = new JButton("Lokal spielen");
        startLocalButton.addActionListener(this::onLokalSpielen);
        this.add(startLocalButton);
    }

    public void onLokalSpielen(ActionEvent e) {
        Utils.logInfo("Lokal Spielen gedrückt");

        GameScene scene = new GameScene(app);
        app.setScene(scene);
    }

    @Override
    public void destroy() {

    }

}
