package queuehandler;

public class Main {
    public static void main(String[] args) {
        Spotifake simulator = new Spotifake();

        // Canciones agregadas en desorden de prioridad para probar el sistema
        simulator.addSong(new Song("Cherry Waves", "Deftones", 11, 2));
        simulator.addSong(new Song("In The Air Tonight", "Phil Collins", 15, 1)); // Alta prioridad
        simulator.addSong(new Song("Bocanada", "Gustavo Cerati", 24, 2));
        simulator.addSong(new Song("After Hours", "The Weeknd", 28, 1)); // Alta prioridad
        simulator.addSong(new Song("Linger", "The Cranberries", 9, 2));
        simulator.addSong(new Song("When The Sun Hits", "Slowdive", 17, 1)); // Alta prioridad
        simulator.addSong(new Song("Stop Crying Your Hearth Out", "Oasis", 5, 1)); // Alta prioridad
        simulator.addSong(new Song("Aqui No Es Asi", "Caifanes", 8, 2));
        simulator.addSong(new Song("The Less I Know The Better", "Tame Impala", 20, 2));
        simulator.addSong(new Song("Azul", "Zoe", 10, 1)); // Alta prioridad


        try {
            simulator.playAll();
        } catch (InterruptedException e) {
            System.err.println("La reproducción fue interrumpida.");
        }
    }
}