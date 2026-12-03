import contenidos.Directo;
import contenidos.Pelicula;
import contenidos.Podcast;
import contenidos.Serie;
import usuarios.Moderador;
import usuarios.Suscriptor;

public class Main {
    public static void main(String[] args) {
        Pelicula p1 = new Pelicula("Terminator", 1996, 90, true, "Pepito", Pelicula.Genero.ACCION, 8);
        Pelicula p2 = new Pelicula("Aún estoy aquí", 2025, 120, true, "Walter Salles", Pelicula.Genero.DRAMA, 9);
        System.out.println(p1);
        System.out.println(p2);

        Serie s1 = new Serie("Los Serrano", 2003, 70, false, 8, 13, false);
        Serie s2 = new Serie("Aquí no hay quien viva", 2003, 60, false, 5, 20, false);
        System.out.println(s1);
        System.out.println(s2);

        Podcast pc1 = new Podcast("Picole com limao", 2020, 30, false, "Pepinho", "Vida", 2);
        Podcast pc2 = new Podcast("Criminopatía", 2021, 60, true, "Clara Tiscar", "True crime", 3);
        System.out.println(pc1);
        System.out.println(pc2);

        Directo d1 = new Directo("Mis notas de selectividad", 2026, 78, true, "laurita777", 10000, Directo.Categoria.JUST_CHATTING);
        Directo d2 = new Directo("Subiendo nivel en FC", 2026, 182, false, "pablitoRatita", 6, Directo.Categoria.GAMING);
        System.out.println(d1);
        System.out.println(d2);

        Suscriptor sc1 = new Suscriptor("pepito10", "pepitoelmejor", 2010, d1, true, 157);
        Suscriptor sc2 = new Suscriptor("diegomadridista67", "123456", 1967, p1, false, 0);
        System.out.println(sc1);
        System.out.println(sc2);

        Moderador m1 = new Moderador("paco", "jefazopaco", 1992, 10);
        m1.asignarContenido(sc1, d2);
    }
}