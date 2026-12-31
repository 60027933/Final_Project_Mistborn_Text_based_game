package src.Text;

public class console {
    public static void removeLines(int lines){
        for (int i = 0; i < lines; i++) {
            System.out.print("\033[F\033[J");
        }
        System.out.flush();
    }
}
