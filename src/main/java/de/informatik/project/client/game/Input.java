package de.informatik.project.client.game;

import java.awt.event.KeyEvent;

import de.informatik.project.client.Consts;

public interface Input {
    public Player player();

    public void applyInput(Tank tank);

    public class KeyboardInput implements Input {
        private static final int FORWARD_INDEX = 0;
        private static final int BACKWARD_INDEX = 1;
        private static final int TURN_CLOCKWISE_INDEX = 2;
        private static final int TURN_COUNTER_CLOCKWISE_INDEX = 3;
        private static final int SHOOTING_INDEX = 4;
        private static final int SECOND_SHOOTING_INDEX = 5;

        private final Player player;

        private final int[] keys;
        private final boolean[] keyStates;

        public KeyboardInput(Player player, int forwardKey, int backwardKey, int turnClockwiseKey,
                int turnCounterClockwiseKey,
                int shootKey) {
            // Nur eine Schuss-Taste -> sie wird einfach für beide Schuss-Plätze benutzt
            this(player, forwardKey, backwardKey, turnClockwiseKey, turnCounterClockwiseKey, shootKey, shootKey);
        }

        public KeyboardInput(Player player, int forwardKey, int backwardKey, int turnClockwiseKey,
                int turnCounterClockwiseKey,
                int shootKey, int secondShootKey) {
            this.player = player;

            keys = new int[] { forwardKey, backwardKey, turnClockwiseKey, turnCounterClockwiseKey, shootKey,
                    secondShootKey };
            keyStates = new boolean[6];

            assert keys.length == keyStates.length;
        }

        public void onKeyEvent(KeyEvent event, boolean isDown) {
            for (int i = 0; i < keys.length; i++) {
                if (event.getKeyCode() != keys[i]) {
                    continue;
                }

                keyStates[i] = isDown;
            }
        }

        @Override
        public void applyInput(Tank tank) {
            // Geschwindigkeit setzen
            float throttle = 0.0f;
            if (keyStates[FORWARD_INDEX] && !keyStates[BACKWARD_INDEX]) {
                throttle = 1.0f;
            }
            if (keyStates[BACKWARD_INDEX] && !keyStates[FORWARD_INDEX]) {
                throttle = -1.0f;
            }
            tank.setThrottle(throttle);

            // Rotationsgeschwindigkeit setzen
            float turnDirection = 0.0f;
            if (keyStates[TURN_CLOCKWISE_INDEX] && !keyStates[TURN_COUNTER_CLOCKWISE_INDEX]) {
                turnDirection = 1.0f;
            }
            if (keyStates[TURN_COUNTER_CLOCKWISE_INDEX] && !keyStates[TURN_CLOCKWISE_INDEX]) {
                turnDirection = -1.0f;
            }
            tank.setRotationSpeed(turnDirection * Consts.KEYBOARD_TURN_SPEED_RADIANS_PER_SECOND);

            // Set shooting
            tank.setShooting(keyStates[SHOOTING_INDEX] || keyStates[SECOND_SHOOTING_INDEX]);
        }

        @Override
        public Player player() {
            return this.player;
        }
    }
}
