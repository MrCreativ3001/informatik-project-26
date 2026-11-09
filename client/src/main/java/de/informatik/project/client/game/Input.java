package de.informatik.project.client.game;

import de.informatik.project.client.Consts;

public interface Input {
    public Player player();

    public void applyInput(Tank tank);

    public record KeyboardInput(Player player, boolean forward, boolean backward, boolean turnClockwise,
            boolean turnCounterClockwise, boolean shooting)
            implements Input {
        @Override
        public void applyInput(Tank tank) {
            // Geschwindigkeit setzen
            float throttle = 0.0f;
            if (forward && !backward) {
                throttle = 1.0f;
            }
            if (backward && !forward) {
                throttle = -1.0f;
            }
            tank.setThrottle(throttle);

            // Rotationsgeschwindigkeit setzen
            float turnDirection = 0.0f;
            if (turnClockwise && !turnCounterClockwise) {
                turnDirection = 1.0f;
            }
            if (turnCounterClockwise && !turnClockwise) {
                turnDirection = -1.0f;
            }
            tank.setRotationSpeed(turnDirection * Consts.KEYBOARD_TURN_SPEED_RADIANS_PER_SECOND);

            // Set shooting
            tank.setShooting(shooting);
        }
    }
}
