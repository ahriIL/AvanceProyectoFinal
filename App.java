import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<libro> registarLibros = new ArrayList<>();
        ArrayList<usuario> usuarios = new ArrayList<>();

        while (true) {

            System.out.println();
            System.out.println("━━━━━━━━ Avance Del Proyecto ━━━━━━━━");
            System.out.println("¿Qué desea hacer?");
            System.out.println(
                    "1. Registrar libros \n2. Consultar libros \n3. Usuarios \n4. Registrar Usario\n5. Préstamos \n6. Devolver Libro");
            System.out.print("Ingrese un número: ");
            int numUsuario = sc.nextInt();
            sc.nextLine();

            System.out.println();

            switch (numUsuario) {
                case 1:
                    System.out.println("━━━━ 𝐫𝐞𝐠𝐢𝐬𝐭𝐫𝐚𝐫 𝐥𝐢𝐛𝐫𝐨 ━━━━");

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();

                    System.out.print("Genero: ");
                    String genero = sc.nextLine();

                    System.out.print("Ejemplares: ");
                    int ejemplares = sc.nextInt();

                    registarLibros.add(new libro(titulo, autor, editorial, genero, ejemplares));

                    break;
                case 2:
                    for (int i = 0; i < registarLibros.size(); i++) {
                        System.out.println("━━━━ 𝐥𝐢𝐛𝐫𝐨 " + ((i + 1)) + " ━━━━");
                        libro l = registarLibros.get(i);
                        l.getTtitulo();
                        l.getAutor();
                        l.getEditorial();
                        l.getGenero();
                        l.getEjemplares();
                        l.getPrestados();
                        l.getDisponibles();
                        System.out.println();

                    }
                    break;
                case 3:
                    for (int i = 0; i < usuarios.size(); i++) {
                        System.out.println("━━━━ 𝐮𝐬𝐮𝐚𝐫𝐢𝐨𝐬" + (i + 1) + " ━━━━");
                        usuario u = usuarios.get(i);
                        u.getInfo();
                        System.out.println();

                    }
                    break;

                case 4:
                    System.out.println("━━━━ 𝐑𝐞𝐠𝐢𝐬𝐭𝐫𝐚𝐫 𝐮𝐬𝐮𝐚𝐫𝐢𝐨 ━━━━");
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Id: ");
                    int id = sc.nextInt();

                    usuarios.add(new usuario(nombre, id));

                    break;

                case 5:
                    System.out.println("━━━━ 𝐏𝐫𝐞𝐬𝐭𝐚𝐦𝐨𝐬 ━━━━");
                    for (int i = 0; i < usuarios.size(); i++) {
                        System.out.println("━━━━ 𝐮𝐬𝐮𝐚𝐫𝐢𝐨" + (i + 1) + " ━━━━");
                        usuario u = usuarios.get(i);
                        u.getInfo();
                        System.out.println();
                    }

                    System.out.println("Ingrese el ID del usuario: ");
                    System.out.print("ID: ");
                    int ID = sc.nextInt();

                    usuario usuarioEncontrado = null;

                    for (usuario u : usuarios) {
                        if (u.getId() == ID) {
                            usuarioEncontrado = u;
                            break;
                        }
                    }

                    if (usuarioEncontrado == null) {
                        System.out.println("Usuario no encontrado");
                        break;
                    }

                    if (!usuarioEncontrado.pedir()) {
                        System.out.println("Este usuario ya tiene 2 libros prestados.");
                    } else {

                        if (usuarioEncontrado != null) {
                            for (int i = 0; i < registarLibros.size(); i++) {
                                System.out.println("━━━━ 𝐥𝐢𝐛𝐫𝐨 " + ((i + 1)) + " ━━━━");
                                libro l = registarLibros.get(i);
                                l.getTtitulo();
                                l.getEjemplares();
                                l.getPrestados();
                                l.getDisponibles();
                                System.out.println();

                            }

                            System.out.print("Ingrese en número del libro que desea ser prestado: ");
                            int noLibro = sc.nextInt();
                            noLibro = noLibro - 1;

                            if (noLibro >= 0 && noLibro < registarLibros.size()) {

                                libro l = registarLibros.get(noLibro);

                                if (l.prestar()) {
                                    usuarioEncontrado.sumarPrestamo();
                                    System.out.println("¡Préstamo realizado!");
                                } else {
                                    System.out.println("No se encuentran ejemplares disponibles");

                                }

                            } else {
                                System.out.println();
                                System.out.println("Libro no existente");
                            }

                        } else {

                            System.out.println("Usuario no econtrado");
                        }

                    }
                break;

                case 6:

                    System.out.println("━━━━ 𝐃𝐞𝐯𝐨𝐥𝐮𝐜𝐢𝐨𝐧 ━━━━");

                    for (usuario u : usuarios) {
                        u.getInfo();
                        System.out.println();
                    }

                    System.out.print("ID del usuario: ");
                    int idDevo = sc.nextInt();

                    usuario usuarioEncontradoDevo = null;

                    for (usuario u : usuarios) {
                        if (u.getId() == idDevo) {
                            usuarioEncontradoDevo = u;
                            break;
                        }
                    }

                    if (usuarioEncontradoDevo == null) {
                        System.out.println("Usuario no encontrado.");
                        break;
                    }

                    for (int i = 0; i < registarLibros.size(); i++) {
                        System.out.println("━━━━ 𝐥𝐢𝐛𝐫𝐨 " + ((i + 1)) + " ━━━━");
                        registarLibros.get(i).getTtitulo();
                        registarLibros.get(i).getPrestados();
                        System.out.println();
                    }

                    System.out.print("Número del libro a devolver: ");
                    int noLibro = sc.nextInt() - 1;

                    if (noLibro >= 0 && noLibro < registarLibros.size()) {

                        libro l = registarLibros.get(noLibro);

                        if (l.devolver()) {
                            usuarioEncontradoDevo.devolverLibro();
                            System.out.println("Libro devuelto correctamente.");
                        } else {
                            System.out.println("Ese libro no estaba prestado.");
                        }

                    } else {
                        System.out.println("Libro inválido.");
                    }

                default:
                    break;
            }
        }

    }

    static class libro {

        private String titulo, autor, editorial, genero;

        private int ejemplares, prestados;

        public libro(String titulo, String autor, String editorial, String genero, int ejemplares) {
            this.titulo = titulo;
            this.autor = autor;
            this.editorial = editorial;
            this.genero = genero;
            this.ejemplares = ejemplares;
            this.prestados = 0;

        }

        public boolean prestar() {
            if (prestados < ejemplares) {
                prestados++;
                return true;
            } else {
                return false;
            }
        }

        public boolean devolver() {
            if (prestados > 0) {
                prestados--;
                return true;
            } else {
                return false;
            }
        }

        public void getTtitulo() {
            System.out.println("Titulo: " + titulo);
        }

        public void getAutor() {
            System.out.println("Autor: " + autor);
        }

        public void getEditorial() {
            System.out.println("Editorial: " + editorial);
        }

        public void getGenero() {
            System.out.println("Genero: " + genero);
        }

        public void getEjemplares() {
            System.out.println("Ejemplares: " + ejemplares);
        }

        public void getPrestados() {
            System.out.println("Pestados: " + prestados);
        }

        public void getDisponibles() {
            System.out.println("Disponibles: " + (ejemplares - prestados));
        }

    }

    static class usuario {

        private String nombre;
        private int id;
        private int librosPrestados = 0;

        public usuario(String nombre, int id) {
            this.nombre = nombre;
            this.id = id;
        }

        public int getId() {
            return id;
        }

        public int getlibrosPrestados() {
            return librosPrestados;
        }

        public boolean pedir() {
            return librosPrestados < 2;
        }

        public void sumarPrestamo() {
            librosPrestados++;
        }

        public void devolverLibro() {
            if (librosPrestados > 0)
                librosPrestados--;
        }

        public int getLibrosPrestados() {
            return librosPrestados;
        }

        public void getInfo() {
            System.out.println("Nombre: " + nombre);
            System.out.println("Id: " + id);
        }

    }

}
