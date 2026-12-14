/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import model.Obra;
import model.Pelicula;
import model.Serie;
import model.Formato;
import model.Ejemplar;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import java.util.regex.Pattern;

/**
 *
 * @author torao
 */
public class AdminObras extends javax.swing.JFrame {

    /**
     * Creates new form AdminObras
     */
    public AdminObras() {
        initComponents();
        cargarPeliculas();
        cargarSeries();
        cargarEjemplares();
        cargarComboObras();
        cargarComboFormatos();
        configurarSeleccionPeliculas();
        configurarSeleccionSeries();
        configurarSeleccionEjemplares();
        configurarBuscadores();
        
    }
    private void configurarBuscadores() {
        tblPeliculas.setAutoCreateRowSorter(true);
        tblSeries.setAutoCreateRowSorter(true);
        tblEjemplares.setAutoCreateRowSorter(true);
        }
    
    private void cargarPeliculas() {

    DefaultTableModel modelo =
            (DefaultTableModel) tblPeliculas.getModel();

    modelo.setRowCount(0);

    for (Obra o : Obra.listarObras("Pelicula")) {

        if (o instanceof Pelicula) {

            Pelicula p = (Pelicula) o;

            modelo.addRow(new Object[]{
                p.getId_obra(),
                p.getNombre(),
                p.getAnio(),
                p.getGenero(),
                p.getDuracion()
                });
            }
        }
    }
    private void cargarSeries() {

    DefaultTableModel modelo =
            (DefaultTableModel) tblSeries.getModel();

    modelo.setRowCount(0);

    for (Obra o : Obra.listarObras("Serie")) {

        if (o instanceof Serie) {

            Serie s = (Serie) o;

            modelo.addRow(new Object[]{
                s.getId_obra(),
                s.getNombre(),
                s.getAnio(),
                s.getGenero(),
                s.getTemporadas(),
                s.getEpisodios()
                });
            }
        }
    }
    private void cargarEjemplares() {

    DefaultTableModel modelo =
            (DefaultTableModel) tblEjemplares.getModel();

    modelo.setRowCount(0);

    for (Ejemplar e : Ejemplar.listarEjemplares()) {

        modelo.addRow(new Object[]{
            e.getId_ejemplar(),
            e.getObra().getNombre(),
            e.getFormato().getNombre_formato(),
            e.getEstado()
            });
        }
    }
    private void cargarComboObras() {
        tblEjemplares.clearSelection();

        cmbObraEjemplar.removeAllItems();

        for (Obra o : Obra.listarObras()) {

            cmbObraEjemplar.addItem(o);
        }
    }
    
    private void cargarComboFormatos() {

    cmbFormatoEjemplar.removeAllItems();

    for (Formato f : Formato.listarFormatos()) {

        cmbFormatoEjemplar.addItem(f);
        }
    }
    
    private void configurarSeleccionPeliculas() {

    tblPeliculas.getSelectionModel().addListSelectionListener(e -> {

        int fila = tblPeliculas.getSelectedRow();
        
        if (fila == -1) {
            txtIdPelicula.setText("");
        }

        if (fila != -1) {

            txtIdPelicula.setText(
                    tblPeliculas.getValueAt(fila, 0).toString());

            txtNombrePelicula.setText(
                    tblPeliculas.getValueAt(fila, 1).toString());

            txtAnioPelicula.setText(
                    tblPeliculas.getValueAt(fila, 2).toString());

            txtGeneroPelicula.setText(
                    tblPeliculas.getValueAt(fila, 3).toString());

            txtDuracionPelicula.setText(
                    tblPeliculas.getValueAt(fila, 4).toString());
            }
        });
    }
    private void configurarSeleccionSeries() {
        
        tblSeries.getSelectionModel().addListSelectionListener(e -> {

        int fila = tblSeries.getSelectedRow();
        
        if (fila == -1) {
            txtIdSerie.setText("");
        }

        if (fila != -1) {

            txtIdSerie.setText(
                    tblSeries.getValueAt(fila, 0).toString());

            txtNombreSerie.setText(
                    tblSeries.getValueAt(fila, 1).toString());

            txtAnioSerie.setText(
                    tblSeries.getValueAt(fila, 2).toString());

            txtGeneroSerie.setText(
                    tblSeries.getValueAt(fila, 3).toString());

            txtTemporadasSerie.setText(
                    tblSeries.getValueAt(fila, 4).toString());

            txtEpisodiosSerie.setText(
                    tblSeries.getValueAt(fila, 5).toString());
            }
        });
    }
    
    private void configurarSeleccionEjemplares() {
        
        btnArrendar.setEnabled(false);
        btnDevolver.setEnabled(false);

        tblEjemplares.getSelectionModel().addListSelectionListener(e -> {

            int fila = tblEjemplares.getSelectedRow();

            if (fila == -1) {
                btnArrendar.setEnabled(false);
                btnDevolver.setEnabled(false);
                txtIdEjemplar.setText("");
                txtEstadoEjemplar.setText("");
            }

            if (fila != -1) {

                txtIdEjemplar.setText(
                        tblEjemplares.getValueAt(fila, 0).toString());

                txtEstadoEjemplar.setText(
                        tblEjemplares.getValueAt(fila, 3).toString());

                int id = Integer.parseInt(txtIdEjemplar.getText());

                for (Ejemplar ej : Ejemplar.listarEjemplares()) {

                    if (ej.getId_ejemplar() == id) {

                        btnArrendar.setEnabled(ej.puedeArrendar());
                        btnDevolver.setEnabled(ej.puedeDevolver());

                        for (int i = 0; i < cmbObraEjemplar.getItemCount(); i++) {

                            if (cmbObraEjemplar.getItemAt(i).getId_obra()
                                    == ej.getObra().getId_obra()) {

                                cmbObraEjemplar.setSelectedIndex(i);
                                break;
                            }
                        }

                        for (int i = 0; i < cmbFormatoEjemplar.getItemCount(); i++) {

                            if (cmbFormatoEjemplar.getItemAt(i).getId_formato()
                                    == ej.getFormato().getId_formato()) {

                                cmbFormatoEjemplar.setSelectedIndex(i);
                                break;
                            }
                        }

                        break;
                    }
                }
            }
        });
   
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtIdPelicula = new javax.swing.JTextField();
        txtNombrePelicula = new javax.swing.JTextField();
        txtAnioPelicula = new javax.swing.JTextField();
        txtGeneroPelicula = new javax.swing.JTextField();
        txtDuracionPelicula = new javax.swing.JTextField();
        btnAgregarPelicula = new javax.swing.JButton();
        btnModificarPelicula = new javax.swing.JButton();
        btnEliminarPelicula = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPeliculas = new javax.swing.JTable();
        buscarPelicula = new javax.swing.JLabel();
        txtBuscarPelicula = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtIdSerie = new javax.swing.JTextField();
        txtNombreSerie = new javax.swing.JTextField();
        txtAnioSerie = new javax.swing.JTextField();
        txtGeneroSerie = new javax.swing.JTextField();
        txtTemporadasSerie = new javax.swing.JTextField();
        btnAgregarSerie = new javax.swing.JButton();
        btnModificarSeries = new javax.swing.JButton();
        btnEliminarSerie = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblSeries = new javax.swing.JTable();
        buscarPelicula1 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtBuscarSerie = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtEpisodiosSerie = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        txtIdEjemplar = new javax.swing.JTextField();
        cmbObraEjemplar = new javax.swing.JComboBox<>();
        cmbFormatoEjemplar = new javax.swing.JComboBox<>();
        txtEstadoEjemplar = new javax.swing.JTextField();
        btnAgregarEjemplar = new javax.swing.JButton();
        btnModificarEjemplar = new javax.swing.JButton();
        btnEliminarEjemplar = new javax.swing.JButton();
        btnArrendar = new javax.swing.JButton();
        btnDevolver = new javax.swing.JButton();
        BuscarEjemplar = new javax.swing.JLabel();
        txtBuscarEjemplar = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblEjemplares = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID:");

        jLabel2.setText("Nombre:");

        jLabel3.setText("Año:");

        jLabel4.setText("Genero:");

        jLabel5.setText("Duración (min):");

        txtIdPelicula.setEditable(false);

        btnAgregarPelicula.setText("Agregar");
        btnAgregarPelicula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarPeliculaActionPerformed(evt);
            }
        });

        btnModificarPelicula.setText("Modificar");
        btnModificarPelicula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarPeliculaActionPerformed(evt);
            }
        });

        btnEliminarPelicula.setText("Eliminar");
        btnEliminarPelicula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarPeliculaActionPerformed(evt);
            }
        });

        tblPeliculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Año", "Genero", "Duración"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPeliculas.setColumnSelectionAllowed(true);
        tblPeliculas.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblPeliculas);
        tblPeliculas.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        buscarPelicula.setText("Buscar:");

        txtBuscarPelicula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarPeliculaActionPerformed(evt);
            }
        });
        txtBuscarPelicula.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarPeliculaKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 498, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(60, 60, 60)
                                .addComponent(txtGeneroPelicula))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(76, 76, 76)
                                .addComponent(txtAnioPelicula))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1))
                                .addGap(54, 54, 54)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNombrePelicula)
                                    .addComponent(txtIdPelicula)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDuracionPelicula)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnAgregarPelicula)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnModificarPelicula)
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminarPelicula))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(buscarPelicula)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscarPelicula)))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombrePelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtAnioPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtGeneroPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDuracionPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarPelicula)
                    .addComponent(btnModificarPelicula)
                    .addComponent(btnEliminarPelicula))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buscarPelicula)
                    .addComponent(txtBuscarPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jTabbedPane1.addTab("Películas", jPanel1);

        jLabel6.setText("Temporadas");

        txtIdSerie.setEditable(false);

        txtTemporadasSerie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTemporadasSerieActionPerformed(evt);
            }
        });

        btnAgregarSerie.setText("Agregar");
        btnAgregarSerie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarSerieActionPerformed(evt);
            }
        });

        btnModificarSeries.setText("Modificar");
        btnModificarSeries.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarSeriesActionPerformed(evt);
            }
        });

        btnEliminarSerie.setText("Eliminar");
        btnEliminarSerie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarSerieActionPerformed(evt);
            }
        });

        jLabel7.setText("ID:");

        jLabel8.setText("Nombre:");

        jLabel9.setText("Año:");

        tblSeries.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Año", "Genero", "Temporadas", "Episodios"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSeries.setColumnSelectionAllowed(true);
        tblSeries.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(tblSeries);
        tblSeries.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        buscarPelicula1.setText("Buscar:");

        jLabel10.setText("Genero:");

        txtBuscarSerie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarSerieActionPerformed(evt);
            }
        });
        txtBuscarSerie.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarSerieKeyReleased(evt);
            }
        });

        jLabel11.setText("Episodios");

        txtEpisodiosSerie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEpisodiosSerieActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(buscarPelicula1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtBuscarSerie, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel9))
                                .addGap(51, 51, 51)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtGeneroSerie, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                                    .addComponent(txtTemporadasSerie)
                                    .addComponent(txtEpisodiosSerie)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(btnAgregarSerie)
                                .addGap(18, 18, 18)
                                .addComponent(btnModificarSeries)
                                .addGap(18, 18, 18)
                                .addComponent(btnEliminarSerie)))
                        .addGap(0, 61, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addGap(34, 34, 34))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtAnioSerie, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel7))
                                .addGap(54, 54, 54)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNombreSerie, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                                    .addComponent(txtIdSerie))))
                        .addContainerGap(293, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtIdSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtNombreSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtAnioSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtGeneroSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTemporadasSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEpisodiosSerie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarSerie)
                    .addComponent(btnModificarSeries)
                    .addComponent(btnEliminarSerie))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(buscarPelicula1)
                    .addComponent(txtBuscarSerie, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        jTabbedPane1.addTab("Series", jPanel2);

        jLabel12.setText("ID:");

        jLabel13.setText("Obra:");

        jLabel14.setText("Formato:");

        jLabel15.setText("Estado:");

        txtIdEjemplar.setEditable(false);

        cmbObraEjemplar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbObraEjemplarActionPerformed(evt);
            }
        });

        txtEstadoEjemplar.setEditable(false);

        btnAgregarEjemplar.setText("Agregar");
        btnAgregarEjemplar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarEjemplarActionPerformed(evt);
            }
        });

        btnModificarEjemplar.setText("Modificar");
        btnModificarEjemplar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarEjemplarActionPerformed(evt);
            }
        });

        btnEliminarEjemplar.setText("Eliminar");
        btnEliminarEjemplar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEjemplarActionPerformed(evt);
            }
        });

        btnArrendar.setText("Arrendar");
        btnArrendar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArrendarActionPerformed(evt);
            }
        });

        btnDevolver.setText("Devolver");
        btnDevolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDevolverActionPerformed(evt);
            }
        });

        BuscarEjemplar.setText("Buscar:");

        txtBuscarEjemplar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarEjemplarActionPerformed(evt);
            }
        });
        txtBuscarEjemplar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarEjemplarKeyReleased(evt);
            }
        });

        tblEjemplares.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Obra", "Formato", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblEjemplares.setColumnSelectionAllowed(true);
        tblEjemplares.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tblEjemplares);
        tblEjemplares.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnArrendar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDevolver, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(213, 213, 213))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                                .addComponent(txtEstadoEjemplar, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel13))
                                .addGap(40, 40, 40)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtIdEjemplar)
                                    .addComponent(cmbObraEjemplar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addGap(21, 21, 21)
                                .addComponent(cmbFormatoEjemplar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(43, 43, 43)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnModificarEjemplar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnEliminarEjemplar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAgregarEjemplar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(194, 194, 194))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(BuscarEjemplar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtBuscarEjemplar))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 508, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtIdEjemplar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAgregarEjemplar)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(cmbObraEjemplar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificarEjemplar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(cmbFormatoEjemplar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminarEjemplar))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtEstadoEjemplar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnArrendar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDevolver, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BuscarEjemplar)
                    .addComponent(txtBuscarEjemplar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Ejemplares", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(440, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(160, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnModificarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarPeliculaActionPerformed
        try {
         if (txtIdPelicula.getText().trim().isEmpty()) {
             JOptionPane.showMessageDialog(this, "Seleccione una película de la tabla para modificar.");
             return;
         }
         int id = Integer.parseInt(txtIdPelicula.getText().trim());
         String nombre = txtNombrePelicula.getText().trim();
         int anio = Integer.parseInt(txtAnioPelicula.getText().trim());
         String genero = txtGeneroPelicula.getText().trim();
         int duracion = Integer.parseInt(txtDuracionPelicula.getText().trim());

         if (nombre.isEmpty() || genero.isEmpty() || anio <= 0 || duracion <= 0) {
             JOptionPane.showMessageDialog(this, "Ingrese datos válidos.");
             return;
         }

         String resultado = Pelicula.actualizarPelicula(id, nombre, anio, genero, duracion);
         JOptionPane.showMessageDialog(this, resultado);

         cargarPeliculas();
         cargarComboObras();
         cargarEjemplares();
     } catch (NumberFormatException e) {
         JOptionPane.showMessageDialog(this, "El ID, año y duración deben ser números.");
     }
        
    }//GEN-LAST:event_btnModificarPeliculaActionPerformed

    private void btnModificarSeriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarSeriesActionPerformed
        try {
            if (txtIdSerie.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione una serie de la tabla para modificar.");
                return;
            }
            int id = Integer.parseInt(txtIdSerie.getText().trim());
            String nombre = txtNombreSerie.getText().trim();
            int anio = Integer.parseInt(txtAnioSerie.getText().trim());
            String genero = txtGeneroSerie.getText().trim();
            int temporadas = Integer.parseInt(txtTemporadasSerie.getText().trim());
            int episodios = Integer.parseInt(txtEpisodiosSerie.getText().trim());

            if (nombre.isEmpty() || genero.isEmpty() || anio <= 0 || temporadas <= 0 || episodios <= 0) {
                JOptionPane.showMessageDialog(this, "Ingrese datos válidos para la serie.");
                return;
            }

            String resultado = Serie.actualizarSerie(id, nombre, anio, genero, temporadas, episodios);
            JOptionPane.showMessageDialog(this, resultado);

            cargarSeries();
            cargarComboObras();
            cargarEjemplares();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID, año, temporadas y episodios deben ser números.");
        }
    }//GEN-LAST:event_btnModificarSeriesActionPerformed

    private void txtTemporadasSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTemporadasSerieActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTemporadasSerieActionPerformed

    private void txtEpisodiosSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEpisodiosSerieActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEpisodiosSerieActionPerformed

    private void cmbObraEjemplarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbObraEjemplarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbObraEjemplarActionPerformed

    private void btnAgregarSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarSerieActionPerformed
        // TODO add your handling code here:
        try {

        String nombre = txtNombreSerie.getText().trim();
        int anio = Integer.parseInt(txtAnioSerie.getText());
        String genero = txtGeneroSerie.getText().trim();
        int temporadas = Integer.parseInt(txtTemporadasSerie.getText());
        int episodios = Integer.parseInt(txtEpisodiosSerie.getText());

        if (nombre.isEmpty() || genero.isEmpty()
                || anio <= 0 || temporadas <= 0 || episodios <= 0) {

            JOptionPane.showMessageDialog(this,
                    "Ingrese datos validos");

            return;
        }

        String resultado = Serie.insertSerie(
                nombre, anio, genero, temporadas, episodios);

        JOptionPane.showMessageDialog(this, resultado);

        cargarSeries();
        cargarComboObras();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "El año, temporadas y episodios deben ser numeros");
    }
        
    }//GEN-LAST:event_btnAgregarSerieActionPerformed

    private void btnAgregarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarPeliculaActionPerformed
        // TODO add your handling code here:
        try {

        String nombre = txtNombrePelicula.getText().trim();
        int anio = Integer.parseInt(txtAnioPelicula.getText());
        String genero = txtGeneroPelicula.getText().trim();
        int duracion = Integer.parseInt(txtDuracionPelicula.getText());

        if (nombre.isEmpty() || genero.isEmpty() 
            || anio <= 0 || duracion <= 0) {

            JOptionPane.showMessageDialog(this,
                    "Ingrese datos validos");

            return;
        }

        String resultado = Pelicula.insertPelicula(
                nombre, anio, genero, duracion);

        JOptionPane.showMessageDialog(this, resultado);

        cargarPeliculas();
        cargarComboObras();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "El año y la duracion deben ser numeros");
    }
    }//GEN-LAST:event_btnAgregarPeliculaActionPerformed

    private void btnAgregarEjemplarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEjemplarActionPerformed
        // TODO add your handling code here:
        Obra o = (Obra) cmbObraEjemplar.getSelectedItem();
        Formato f = (Formato) cmbFormatoEjemplar.getSelectedItem();

        if (o == null || f == null) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione una obra y un formato");

            return;
        }

        String resultado = Ejemplar.insertEjemplar(
                o.getId_obra(), f.getId_formato());

        JOptionPane.showMessageDialog(this, resultado);

        cargarEjemplares();
    }//GEN-LAST:event_btnAgregarEjemplarActionPerformed

    private void btnEliminarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarPeliculaActionPerformed
        try {
         if (txtIdPelicula.getText().trim().isEmpty()) {
             JOptionPane.showMessageDialog(this, "Seleccione una película de la tabla para eliminar.");
             return;
         }
         int id = Integer.parseInt(txtIdPelicula.getText().trim());

         int confirmar = JOptionPane.showConfirmDialog(this,
                 "¿Seguro que desea eliminar esta película?", "Confirmar", JOptionPane.YES_NO_OPTION);
         if (confirmar != JOptionPane.YES_OPTION) {
             return;
         }

         String resultado = Obra.borraPorId(id);
         JOptionPane.showMessageDialog(this, resultado);

         txtIdPelicula.setText("");
         txtNombrePelicula.setText("");
         txtAnioPelicula.setText("");
         txtGeneroPelicula.setText("");
         txtDuracionPelicula.setText("");

         cargarPeliculas();
         cargarComboObras();
     } catch (NumberFormatException e) {
         JOptionPane.showMessageDialog(this, "ID inválido.");
     
    }//GEN-LAST:event_btnEliminarPeliculaActionPerformed
    }
    private void btnEliminarSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarSerieActionPerformed
        try {
            if (txtIdSerie.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione una serie de la tabla para eliminar.");
                return;
            }
            int id = Integer.parseInt(txtIdSerie.getText().trim());

            int confirmar = JOptionPane.showConfirmDialog(this,
                    "¿Seguro que desea eliminar esta serie?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            String resultado = Obra.borraPorId(id);
            JOptionPane.showMessageDialog(this, resultado);

            txtIdSerie.setText("");
            txtNombreSerie.setText("");
            txtAnioSerie.setText("");
            txtGeneroSerie.setText("");
            txtTemporadasSerie.setText("");
            txtEpisodiosSerie.setText("");

            cargarSeries();
            cargarComboObras();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID inválido.");
        }
    }//GEN-LAST:event_btnEliminarSerieActionPerformed

    private void btnModificarEjemplarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarEjemplarActionPerformed
        try {
            if (txtIdEjemplar.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un ejemplar de la tabla para modificar.");
                return;
            }
            int id = Integer.parseInt(txtIdEjemplar.getText().trim());
            Obra o = (Obra) cmbObraEjemplar.getSelectedItem();
            Formato f = (Formato) cmbFormatoEjemplar.getSelectedItem();

            if (o == null || f == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una obra y un formato.");
                return;
            }

            String resultado = Ejemplar.actualizarEjemplar(id, o.getId_obra(), f.getId_formato());
            JOptionPane.showMessageDialog(this, resultado);

            cargarEjemplares();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID de ejemplar inválido.");
        }
    }//GEN-LAST:event_btnModificarEjemplarActionPerformed

    private void btnEliminarEjemplarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEjemplarActionPerformed
        try {
            if (txtIdEjemplar.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un ejemplar de la tabla para eliminar.");
                return;
            }
            int id = Integer.parseInt(txtIdEjemplar.getText().trim());

            int confirmar = JOptionPane.showConfirmDialog(this,
                    "¿Seguro que desea eliminar este ejemplar?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            String resultado = Ejemplar.borraPorId(id);
            JOptionPane.showMessageDialog(this, resultado);

            txtIdEjemplar.setText("");
            txtEstadoEjemplar.setText("");
            cargarEjemplares();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID de ejemplar inválido.");
        }
    }//GEN-LAST:event_btnEliminarEjemplarActionPerformed

    private void btnArrendarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArrendarActionPerformed
        try {
            if (txtIdEjemplar.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un ejemplar disponible de la tabla para arrendar.");
                return;
            }
            int id = Integer.parseInt(txtIdEjemplar.getText().trim());

            String resultado = Ejemplar.arrendarEjemplar(id);
            JOptionPane.showMessageDialog(this, resultado);

            txtIdEjemplar.setText("");
            txtEstadoEjemplar.setText("");
            cargarEjemplares();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID de ejemplar inválido.");
        }
    }//GEN-LAST:event_btnArrendarActionPerformed

    private void btnDevolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolverActionPerformed
        try {
            if (txtIdEjemplar.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un ejemplar arrendado de la tabla para devolver.");
                return;
            }
            int id = Integer.parseInt(txtIdEjemplar.getText().trim());

            String resultado = Ejemplar.devolverEjemplar(id);
            JOptionPane.showMessageDialog(this, resultado);

            txtIdEjemplar.setText("");
            txtEstadoEjemplar.setText("");
            cargarEjemplares();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID de ejemplar inválido.");
        }
    }//GEN-LAST:event_btnDevolverActionPerformed

    private void txtBuscarPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarPeliculaActionPerformed
        // TODO add your handling code here: 
    }//GEN-LAST:event_txtBuscarPeliculaActionPerformed

    private void txtBuscarSerieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarSerieActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarSerieActionPerformed

    private void txtBuscarEjemplarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarEjemplarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarEjemplarActionPerformed

    private void txtBuscarPeliculaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarPeliculaKeyReleased
        // TODO add your handling code here:
        String texto = txtBuscarPelicula.getText();

          TableRowSorter sorter = (TableRowSorter) tblPeliculas.getRowSorter();

          sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto)));
    }//GEN-LAST:event_txtBuscarPeliculaKeyReleased

    private void txtBuscarSerieKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarSerieKeyReleased
        // TODO add your handling code here:
        String texto = txtBuscarSerie.getText();

        TableRowSorter sorter = (TableRowSorter) tblSeries.getRowSorter();

        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto)));
    }//GEN-LAST:event_txtBuscarSerieKeyReleased

    private void txtBuscarEjemplarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarEjemplarKeyReleased
        // TODO add your handling code here:
        String texto = txtBuscarEjemplar.getText();

        TableRowSorter sorter = (TableRowSorter) tblEjemplares.getRowSorter();

        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto)));
    }//GEN-LAST:event_txtBuscarEjemplarKeyReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AdminObras.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminObras.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminObras.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminObras.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminObras().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BuscarEjemplar;
    private javax.swing.JButton btnAgregarEjemplar;
    private javax.swing.JButton btnAgregarPelicula;
    private javax.swing.JButton btnAgregarSerie;
    private javax.swing.JButton btnArrendar;
    private javax.swing.JButton btnDevolver;
    private javax.swing.JButton btnEliminarEjemplar;
    private javax.swing.JButton btnEliminarPelicula;
    private javax.swing.JButton btnEliminarSerie;
    private javax.swing.JButton btnModificarEjemplar;
    private javax.swing.JButton btnModificarPelicula;
    private javax.swing.JButton btnModificarSeries;
    private javax.swing.JLabel buscarPelicula;
    private javax.swing.JLabel buscarPelicula1;
    private javax.swing.JComboBox<Formato> cmbFormatoEjemplar;
    private javax.swing.JComboBox<Obra> cmbObraEjemplar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblEjemplares;
    private javax.swing.JTable tblPeliculas;
    private javax.swing.JTable tblSeries;
    private javax.swing.JTextField txtAnioPelicula;
    private javax.swing.JTextField txtAnioSerie;
    private javax.swing.JTextField txtBuscarEjemplar;
    private javax.swing.JTextField txtBuscarPelicula;
    private javax.swing.JTextField txtBuscarSerie;
    private javax.swing.JTextField txtDuracionPelicula;
    private javax.swing.JTextField txtEpisodiosSerie;
    private javax.swing.JTextField txtEstadoEjemplar;
    private javax.swing.JTextField txtGeneroPelicula;
    private javax.swing.JTextField txtGeneroSerie;
    private javax.swing.JTextField txtIdEjemplar;
    private javax.swing.JTextField txtIdPelicula;
    private javax.swing.JTextField txtIdSerie;
    private javax.swing.JTextField txtNombrePelicula;
    private javax.swing.JTextField txtNombreSerie;
    private javax.swing.JTextField txtTemporadasSerie;
    // End of variables declaration//GEN-END:variables
}
