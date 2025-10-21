public class App {
    public static void main(String[] args) {
        PlayList list = new PlayList();
        list.addSong("Numb", 186);
        list.addSong("Last Resort", 244);

        list.printPlaylist();
        list.getTotalDuration();

        list.removeSong("Last Resort");
        list.printPlaylist();
        list.getTotalDuration();
    }
}
