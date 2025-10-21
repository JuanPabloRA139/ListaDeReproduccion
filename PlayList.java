public class PlayList {

    private Song first;

    public void addSong(String name, int time) {
        Song newSong = new Song(name, time);
        if (first == null) {
            first = newSong;
        } else {
            Song current = first;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newSong;
        }
    }

    public void removeSong(String name) {
        if (first == null) {
            System.out.println("La lista esta vacia");
            return;
        }

        if (first.name.equals(name)) {
            first = first.next;
            System.out.println("Cancion eliminada: " + name);
            return;
        }

        Song current = first;
        while (current.next != null && !current.next.name.equals(name)) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Canción no encontrada: " + name);
        } else {
            current.next = current.next.next;
            System.out.println("Canción eliminada: " + name);
        }
    }

    public void printPlaylist() {
        if (first == null) {
            System.out.println("La lista está vacía");
            return;
        }

        Song current = first;
        int num = 1;
        System.out.println("Lista actual:");
        while (current != null) {
            System.out.println(num + ". " + current.name + " " + current.time + " segundos");
            current = current.next;
            num++;
        }
    }

    public void getTotalDuration() {
        int total = 0;
        Song current = first;
        while (current != null) {
            total += current.time;
            current = current.next;
        }
        System.out.println("Duración total: " + total + " segundos");
    }
}


