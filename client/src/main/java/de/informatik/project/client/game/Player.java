package de.informatik.project.client.game;

import javax.annotation.Nullable;

public enum Player {
    P1(0),
    P2(1),
    P3(2),
    P4(3);

    private int index;

    private Player(int index) {
        this.index = index;
    }

    public static Player[] allPlayers() {
        return new Player[] { Player.P1, Player.P2, Player.P3, Player.P4 };
    }

    public static @Nullable Player fromIndex(int index) {
        switch (index) {
            case 0:
                return Player.P1;
            case 1:
                return Player.P2;
            case 2:
                return Player.P2;
            case 3:
                return Player.P3;
            default:
                return null;
        }
    }

    public String getColorName() {
        switch (this) {
            case P1:
                return "dark";
            case P2:
                return "green";
            case P3:
                return "blue";
            case P4:
                return "red";
            default:
                throw new IllegalStateException();
        }
    }

    public int getIndex() {
        return index;
    }
}
