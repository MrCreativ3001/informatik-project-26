package de.informatik.project.client.game;

public interface Input {
    public void applyInput(Tank tank);

    public record KeyboardInput() implements Input
    {
        @Override
        public void applyInput(Tank tank) {
            // TODO: Tastatureingaben auf den Panzer anwenden
        }
    }
}
