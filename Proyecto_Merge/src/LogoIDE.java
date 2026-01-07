import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class LogoIDE extends JFrame {

    private JTextArea editorCodigo;
    private Lienzo panelDibujo;
    private Parser parser;
    private SwingWorker<Void, Void> worker; // Worker para ejecución en segundo plano

    // --- PALETA DE COLORES (Tema Azul Profesional) ---
    private final Color AZUL_FONDO = new Color(30, 40, 60);      // Azul marino oscuro
    private final Color AZUL_EDITOR = new Color(45, 55, 80);     // Azul grisáceo para escribir
    private final Color AZUL_ACENTO = new Color(70, 160, 240);   // Azul brillante para bordes/botones
    private final Color BLANCO_TEXTO = new Color(230, 230, 230);
    private final Color BLANCO_LIENZO = Color.WHITE;

    public LogoIDE() {
        super("Logo IDE - Proyecto Final - Merge");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        
        // Panel principal con el color de fondo
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10)); // Espacio entre componentes
        mainPanel.setBackground(AZUL_FONDO);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15)); // Margen externo
        setContentPane(mainPanel);

        // --- 1. EL EDITOR DE CÓDIGO (Izquierda) ---
        editorCodigo = new JTextArea();
        editorCodigo.setBackground(AZUL_EDITOR);
        editorCodigo.setForeground(BLANCO_TEXTO);
        editorCodigo.setCaretColor(AZUL_ACENTO);
        editorCodigo.setFont(new Font("Consolas", Font.PLAIN, 14));
        editorCodigo.setTabSize(4);
        editorCodigo.setText("// Bienvenido a tu Logo IDE Mejordado\n// Símbolos soportados: for, while, if, procedure, etc.\n// Escribe tu código aquí...\n\n");
        
        JScrollPane scrollEditor = new JScrollPane(editorCodigo);
        scrollEditor.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, AZUL_ACENTO)); // Borde sutil
        scrollEditor.getVerticalScrollBar().setBackground(AZUL_FONDO);

        // --- 2. EL LIENZO DE DIBUJO (Derecha) ---
        panelDibujo = new Lienzo();
        panelDibujo.setBackground(BLANCO_LIENZO);
        // Efecto de sombra/elevación con un borde compuesto
        panelDibujo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AZUL_ACENTO, 2),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        // --- 3. PANEL DE BOTONES (Abajo) ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBackground(AZUL_FONDO);
        
        JButton btnEjecutar = crearBoton("EJECUTAR CÓDIGO", AZUL_ACENTO, Color.WHITE);
        JButton btnLimpiar = crearBoton("LIMPIAR / DETENER", new Color(200, 60, 60), Color.WHITE); // Rojo suave

        panelBotones.add(btnLimpiar);
        panelBotones.add(Box.createHorizontalStrut(10)); // Espacio
        panelBotones.add(btnEjecutar);

        // --- Lógica de Botones ---
        btnEjecutar.addActionListener(e -> ejecutarCodigo());
        
        btnLimpiar.addActionListener(e -> {
            detenerYLimpiar();
        });

        // --- 4. ARMADO DE LA VENTANA (Split Pane) ---
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollEditor, panelDibujo);
        split.setDividerLocation(400); 
        split.setResizeWeight(0.3);
        split.setBorder(null); // Sin bordes feos del split
        split.setDividerSize(5); // Separador delgado
        split.setBackground(AZUL_FONDO);

        mainPanel.add(split, BorderLayout.CENTER);
        mainPanel.add(panelBotones, BorderLayout.SOUTH);
    }

// --- Lógica de Conexión con el Compilador ---
    private String normalizarEntrada(String src) {
        // Tokeniza conservando operadores compuestos y separadores.
        // Nota: el lexer (yylex) espera ver tokens como "==", "<=", "&&", "||" completos.
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(
            "(==|!=|<=|>=|&&|\\|\\||[(){}\\[\\];,]|\\+|\\-|\\*|/|%|=|<|>|!|&|\\||\\^|\\$[0-9]+|" +
            "\\d+\\.\\d+|\\d+|[A-Za-z_][A-Za-z0-9_]*|\\\"[^\\\"]*\\\")"
        );
        java.util.regex.Matcher m = p.matcher(src);
        StringBuilder out = new StringBuilder();
        while (m.find()) out.append(m.group()).append(' ');
        return out.toString();
    }

    private void ejecutarCodigo() {
        if (worker != null && !worker.isDone()) {
            JOptionPane.showMessageDialog(this, "Ya hay una ejecución en curso. Detenla primero.");
            return;
        }

        String rawTexto = editorCodigo.getText();
        if (rawTexto.trim().isEmpty()) return;

        // Limpieza previa
        String texto = rawTexto.replaceAll("//.*", ""); 
        texto = normalizarEntrada(texto);

        // Preparamos UI
        panelDibujo.limpiar();
        
        final String codigoFinal = texto;

        worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    parser = new Parser();
                    // Instanciamos el parser y configuramos
                    parser.limpiar(); 
                    
                    if (parser.compilar(codigoFinal)) {
                        // Si compila, ejecutamos
                        parser.ejecutar();
                    } else {
                        // Error de sintaxis
                         throw new Exception("Error de sintaxis detectado por el parser.");
                    }
                } catch (Throwable ex) {
                    if (!isCancelled()) {
                        ex.printStackTrace(); // Imprimir en consola también
                        SwingUtilities.invokeLater(() -> 
                            JOptionPane.showMessageDialog(LogoIDE.this, 
                                "Error CRÍTICO: " + ex.getClass().getSimpleName() + "\n" + ex.getMessage(), 
                                "Error de Ejecución", JOptionPane.ERROR_MESSAGE)
                        );
                    }
                }
                return null;
            }

            @Override
            protected void done() {
                try {
                    get(); // Lanza excepción si ocurrió alguna no manejada
                } catch (Exception e) {
                     e.printStackTrace();
                }

                if (!isCancelled() && parser != null) {
                    CurrentState estado = parser.getCurrentState();
                    if (estado != null) {
                        panelDibujo.setLineas(estado.getLineas());
                        panelDibujo.repaint();
                    }
                }
            }
        };

        worker.execute();
    }

    private void detenerYLimpiar() {
        // 1. Detener ejecución si existe
        if (worker != null && !worker.isDone()) {
            worker.cancel(true);
            if (parser != null) {
                parser.detener(); // Detener bucle forzoso
            }
        }
        // 2. Limpiar UI
        // editorCodigo.setText(""); // Opcional: ¿queremos borrar el código? Mejor solo limpiar output.
        panelDibujo.limpiar();
    }

    // --- Helper para estilo de botones moderno ---
    private JButton crearBoton(String texto, Color fondo, Color textoColor) {
        JButton btn = new JButton(texto);
        btn.setBackground(fondo);
        btn.setForeground(textoColor);
        btn.setFocusPainted(false); // Quita el recuadro de foco al hacer click
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // Padding interno
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // --- Clase interna para el Panel de Dibujo ---
    class Lienzo extends JPanel {
        private java.util.List<Linea> lineas;
        private BufferedImage pincelIcon;

        public Lienzo() {
            lineas = new ArrayList<>();
            try {
                // Intento cargar imagen pincel, si falla no pasa nada
                pincelIcon = ImageIO.read(getClass().getResourceAsStream("Media/pincel.png"));
            } catch (Exception e) {
                // Ignorar si no existe
            }
        }

        public void setLineas(java.util.List<Linea> nuevasLineas) {
            this.lineas = new ArrayList<>(nuevasLineas);
        }

        public void limpiar() {
            lineas.clear();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            
            // Activar Antialiasing para calidad HD
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Origen de coordenadas: En "Proyecto" original era (300, 300).
            // Pero aquí el panel puede ser de cualquier tamaño. Vamos a centrarlo.
            int cx = getWidth() / 2;
            int cy = getHeight() / 2;

            // Dibujar Ejes (opcional, para referencia)
            g2.setColor(new Color(240, 240, 240));
            g2.drawLine(0, cy, getWidth(), cy);
            g2.drawLine(cx, 0, cx, getHeight());

            for (Linea l : lineas) {
                g2.setColor(l.getColor());
                // Transformar coordenadas: en "Proyecto" Code.java usa x0, y0 relativos a 0,0
                // JPanelDibujo original hacía: int x0 = 300 + l.getX0(); int y0 = 300 - l.getY0();
                // Nosotros usaremos (cx, cy)
                
                int x0 = cx + l.getX0();
                int y0 = cy - l.getY0(); // Invertir Y
                int x1 = cx + l.getX1();
                int y1 = cy - l.getY1();
                
                g2.drawLine(x0, y0, x1, y1);
            }
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(() -> {
            new LogoIDE().setVisible(true);
        });
    }
}
