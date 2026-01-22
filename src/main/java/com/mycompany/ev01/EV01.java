package com.mycompany.ev01;

import com.mycompany.ev01.dao.UsuarioDAO;
import com.mycompany.ev01.model.Usuario;
import com.mycompany.ev01.util.HibernateUtil;

public class EV01 {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        try {
            // ============================================
            // EJEMPLO 1: CREAR UN USUARIO NUEVO
            // ============================================
            System.out.println("=== CREAR USUARIO ===");
            
            // Crear un nuevo objeto Usuario con nombre y contraseña
            Usuario nuevoUsuario = new Usuario("admin", "1234");
            
            // Guardar el usuario en la base de datos
            System.out.println("Guardando usuario en la base de datos...");
            dao.crear(nuevoUsuario);
            
            // Después de crear, el ID se asigna automáticamente
            System.out.println("✓ Usuario creado exitosamente!");
            System.out.println("  ID asignado: " + nuevoUsuario.getId());
            System.out.println("  Nombre de usuario: " + nuevoUsuario.getUsuario());
            System.out.println("  Contraseña: " + nuevoUsuario.getContraseña());
            System.out.println();

            // ============================================
            // VERIFICAR QUE SE GUARDÓ - BUSCAR POR ID
            // ============================================
            System.out.println("=== VERIFICAR USUARIO GUARDADO ===");
            Usuario usuarioEncontrado = dao.buscarPorId(nuevoUsuario.getId());
            if (usuarioEncontrado != null) {
                System.out.println("✓ Usuario encontrado en la base de datos:");
                System.out.println("  ID: " + usuarioEncontrado.getId());
                System.out.println("  Usuario: " + usuarioEncontrado.getUsuario());
                System.out.println("  Contraseña: " + usuarioEncontrado.getContraseña());
            } else {
                System.out.println("❌ ERROR: El usuario no se encontró en la base de datos");
            }
            System.out.println();

            // ============================================
            // EJEMPLO 2: CREAR OTRO USUARIO
            // ============================================
            System.out.println("=== CREAR OTRO USUARIO ===");
            Usuario usuario2 = new Usuario("juan", "password123");
            dao.crear(usuario2);
            System.out.println("✓ Usuario '" + usuario2.getUsuario() + "' creado con ID: " + usuario2.getId());
            System.out.println();

            // ============================================
            // EJEMPLO 3: CREAR TERCER USUARIO
            // ============================================
            System.out.println("=== CREAR TERCER USUARIO ===");
            Usuario usuario3 = new Usuario("maria", "abc123");
            dao.crear(usuario3);
            System.out.println("✓ Usuario '" + usuario3.getUsuario() + "' creado con ID: " + usuario3.getId());
            System.out.println();

            // ============================================
            // MODIFICAR USUARIO (EJEMPLO)
            // ============================================
            System.out.println("=== MODIFICAR USUARIO ===");
            nuevoUsuario.setUsuario("admin_modificado");
            nuevoUsuario.setContraseña("5678");
            dao.modificar(nuevoUsuario);
            System.out.println("✓ Usuario modificado:");
            System.out.println("  ID: " + nuevoUsuario.getId());
            System.out.println("  Nuevo nombre: " + nuevoUsuario.getUsuario());
            System.out.println("  Nueva contraseña: " + nuevoUsuario.getContraseña());
            System.out.println();

            System.out.println("=== RESUMEN ===");
            System.out.println("Se crearon/modificaron usuarios. Revisa tu tabla 'usuarios' en MySQL.");
            System.out.println("NOTA: Los usuarios siguen en la base de datos para que puedas verificarlos.");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.getSessionFactory().close();
            System.out.println("\nConexión cerrada");
        }
    }
}
