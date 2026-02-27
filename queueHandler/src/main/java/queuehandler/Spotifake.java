package queuehandler;

import umg.edu.gt.datastructure.queue.CustomQueue;

public class Spotifake {

    private CustomQueue<Song> highPriorityQueue;
    private CustomQueue<Song> normalPriorityQueue;
    private CustomQueue<Song> historyQueue;

    public Spotifake() {
        highPriorityQueue = new CustomQueue<>();
        normalPriorityQueue = new CustomQueue<>();
        historyQueue = new CustomQueue<>();
    }

    public void addSong(Song song) {
        if (song.getPriority() == 1) {
            highPriorityQueue.enqueue(song);
        } else {
            normalPriorityQueue.enqueue(song);
        }
    }

    public boolean hasNext() {
        return !highPriorityQueue.isEmpty() || !normalPriorityQueue.isEmpty();
    }

    public Song getNextSong() {
        if (!highPriorityQueue.isEmpty()) {
            return highPriorityQueue.dequeue();
        }
        return normalPriorityQueue.dequeue();
    }

    public void playAll() throws InterruptedException {
        System.out.println("[LOG] Reproduciendo la playlist 'En Repeticion' en Spotifake...\n");

        while (hasNext()) {
            Song current = getNextSong();

            System.out.printf("[LOG] A Continuacion: %s - %s (%ds) [Prioridad: %d]%n",
                    current.getTitle(), current.getArtist(), current.getDuration(), current.getPriority());

            for (int i = 1; i <= current.getDuration(); i++) {
                Thread.sleep(1000); // Pausa de 1 segundo real
                String progressBar = generateProgressBar(i, current.getDuration());

                System.out.printf("[LOG] Reproduciendo: %s | %ds / %ds %s%n",
                        current.getTitle(), i, current.getDuration(), progressBar);
            }

            System.out.println("[LOG] Finalizo: " + current.getTitle() + "\n");
            historyQueue.enqueue(current); // Agregar al historial
        }

        System.out.println("[LOG] La playlist ha terminado.");
        showHistory();
    }

    private String generateProgressBar(int current, int total) {
        int length = 10;
        int progress = (int) ((double) current / total * length);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < length; i++) {
            if (i < progress) bar.append("#");
            else bar.append("-");
        }
        bar.append("]");
        return bar.toString();
    }

    private void showHistory() {
        System.out.println("\n--- Historial de Reproducción ---");
        int totalSongs = 0;
        int totalTime = 0;

        while(!historyQueue.isEmpty()){
            Song s = historyQueue.dequeue();
            System.out.println("- " + s.getTitle() + " (" + s.getArtist() + ")");
            totalSongs++;
            totalTime += s.getDuration();
        }
        System.out.println("Total reproducidas: " + totalSongs + " canciones.");
        System.out.println("Tiempo total de sesión: " + totalTime + " segundos.");
    }
}