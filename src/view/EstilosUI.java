package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.io.File;
import java.util.Enumeration;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicButtonUI;

public class EstilosUI {
    // Paleta institucional de CONDOADMIN
    public static final Color AZUL_OSCURO = new Color(27, 54, 93);
    public static final Color AZUL_MENU = new Color(44, 75, 115);
    public static final Color AZUL_GUARDAR = new Color(56, 89, 130);
    public static final Color VERDE_ACTUALIZAR = new Color(76, 154, 142);
    public static final Color ROJO_ELIMINAR = new Color(201, 101, 103);
    public static final Color GRIS_LIMPIAR = new Color(130, 138, 146);
    public static final Color FONDO_GENERAL = new Color(244, 246, 249);
    public static final Color BORDE_CARD = new Color(218, 223, 230);

    private static Font poppinsRegular;
    private static Font poppinsBold;

    public static void inicializarTema() {
        poppinsRegular = cargarFuente("resources/fonts/Poppins-Regular.ttf", Font.PLAIN, 13f);
        poppinsBold = cargarFuente("resources/fonts/Poppins-Bold.ttf", Font.BOLD, 13f);

        FontUIResource fontResource = new FontUIResource(poppinsRegular);
        Enumeration<Object> keys = UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = UIManager.get(key);
            if (value instanceof FontUIResource) {
                UIManager.put(key, fontResource);
            }
        }
    }

    private static Font cargarFuente(String ruta, int estilo, float tamano) {
        try {
            File archivo = new File(ruta);
            if (archivo.exists()) {
                Font fuente = Font.createFont(Font.TRUETYPE_FONT, archivo).deriveFont(estilo, tamano);
                GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(fuente);
                return fuente;
            }
        } catch (Exception e) {
            System.err.println("No se pudo cargar " + ruta + ", usando fuente alternativa.");
        }
        return new Font("Poppins", estilo, (int) tamano);
    }

    public static Font regular(float tamano) {
        if (poppinsRegular == null) {
            inicializarTema();
        }
        return poppinsRegular.deriveFont(Font.PLAIN, tamano);
    }

    public static Font bold(float tamano) {
        if (poppinsBold == null) {
            inicializarTema();
        }
        return poppinsBold.deriveFont(Font.BOLD, tamano);
    }

    public static Border bordeTarjeta() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE_CARD, 1),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        );
    }

    public static void estilizarBoton(JButton btn, Color fondo) {
        btn.setUI(new BasicButtonUI());
        btn.setFont(bold(12f));
        btn.setBackground(fondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
    }

    public static Icon crearIconoEdificio() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
           
                g2.setColor(AZUL_OSCURO);
                g2.fillRect(x + 6, y + 4, 22, 38);
                
                g2.setColor(VERDE_ACTUALIZAR);
                g2.fillRect(x + 28, y + 14, 14, 28);

                g2.setColor(Color.WHITE);
                for (int row = 9; row <= 31; row += 7) {
                    g2.fillRect(x + 10, y + row, 4, 4);
                    g2.fillRect(x + 19, y + row, 4, 4);
                }
                for (int row = 19; row <= 33; row += 7) {
                    g2.fillRect(x + 33, y + row, 4, 4);
                }

                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return 48;
            }

            @Override
            public int getIconHeight() {
                return 46;
            }
        };
    }
}    