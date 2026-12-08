package Vistas;

import Clases.*;
import Controladores.*;
import Enumeradores.EspacioComun;
import Enumeradores.TipoReclamo;
import Interfaces.Notificador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VistaReclamo extends JFrame{
    private Lote lote;
    private Administrador administrador;
    private GestorReclamos gestor;
    private GestorAutorizaciones gestorAutorizaciones;
    private GestorAvisos gestorAvisos;
    private GestorReservas gestorReservas;
    private Notificador notificador;
    private static int contadorReclamos=0;
    private List<Reclamos> reclamosLista=new ArrayList<>();
    private List<HistorialReclamos> historialReclamos=new ArrayList<>();
    private JPanel panelPrincipal;
    private JPanel vistaReclamo;
    private JButton registradorDeReclamosButton;
    private JButton foroHogarSeguraButton;
    private JButton autorizarButton;
    private JButton amenitiesButton;
    private JTextField txtTipoReclamo;
    private JTextField txtDescripcion;
    private JButton btnRegistrarReclamo;
    private JPanel Autorizar;
    private JPanel Amenities;
    private JPanel ForoHogarSegura;
    private JButton registradorDeReclamosButton1;
    private JButton foroHogarSeguraButton1;
    private JButton autorizarButton1;
    private JButton amenitiesButton1;
    private JTextField txtNombre;
    private JTextField txtDocumento;
    private JTextField txtNumeroLote;
    private JTextField txtFranjaHoraria;
    private JButton btnRegistrarAutorizacion;
    private JButton registradorDeReclamosButton2;
    private JButton foroHogarSeguraButton2;
    private JButton autorizarButton2;
    private JButton amenitiesButton2;
    private JButton registradorDeReclamosButton3;
    private JButton foroHogarSeguraButton3;
    private JButton autorizarButton3;
    private JButton amenitiesButton3;
    private JTextArea textArea1;
    private JComboBox<EspacioComun> comboBoxTipaAmenitie;
    private JTextField txt_numLote;
    private JTextArea textArea2;
    private JButton reservarButton;
    private JButton reglamentoButton;

    public void registrarReclamos(Lote lote, Administrador administrador, GestorReclamos gestor){
        TipoReclamo tipoReclamo1=null;
        String descripcionReclamo=null;
        try {
            String tipo = txtTipoReclamo.getText();
            tipoReclamo1 = TipoReclamo.valueOf(tipo);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,"ingreso no valido");
        }
        try {
            descripcionReclamo = txtDescripcion.getText().trim();
            if (descripcionReclamo.isEmpty()){
                descripcionReclamo=null;
                throw new IllegalArgumentException("no puede estar vacia la descripcion");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,"ingreso no valido");
        }
        String mensaje=(gestor.registrarReclamos(tipoReclamo1,descripcionReclamo,lote,administrador));
        if (mensaje!=null){
            JOptionPane.showMessageDialog(this,mensaje);
        }
    }
    public VistaReclamo(Lote lote, Administrador administrador, GestorReclamos gestor, GestorAutorizaciones gestorAutorizaciones,GestorAvisos gestorAvisos,GestorReservas gestorReservas) {
        this.lote=lote;
        this.administrador=administrador;
        this.gestor=gestor;
        this.gestorAutorizaciones=gestorAutorizaciones;
        this.gestorAvisos=gestorAvisos;
        this.gestorReservas=gestorReservas;
        setContentPane(panelPrincipal);
        setTitle("Formulario de inicio de sesión");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        inicializar();
        btnRegistrarReclamo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarReclamos(lote,administrador,gestor);
            }
        });
        registradorDeReclamosButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"vistaReclamo");
            }
        });
        foroHogarSeguraButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"ForoHogarSegura");
                escribirAvisos();
            }
        });
        autorizarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Autorizar");
            }
        });
        amenitiesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Amenities");
            }
        });
        registradorDeReclamosButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"vistaReclamo");
            }
        });
        foroHogarSeguraButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"ForoHogarSegura");
                escribirAvisos();
            }
        });
        autorizarButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Autorizar");
            }
        });
        amenitiesButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Amenities");
            }
        });
        registradorDeReclamosButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"vistaReclamo");
            }
        });
        foroHogarSeguraButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"ForoHogarSegura");
                escribirAvisos();
            }
        });
        autorizarButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Autorizar");
            }
        });
        amenitiesButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Amenities");
            }
        });
        registradorDeReclamosButton3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"vistaReclamo");
            }
        });
        foroHogarSeguraButton3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"ForoHogarSegura");
                escribirAvisos();
            }
        });
        autorizarButton3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Autorizar");
            }
        });
        amenitiesButton3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"Amenities");
            }
        });
        reservarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    EspacioComun espacioComun=EspacioComun.valueOf(comboBoxTipaAmenitie.getSelectedItem().toString());
                    int numLote=Integer.parseInt(txt_numLote.getText());
                    gestorReservas.reservar(espacioComun,numLote);
                    JOptionPane.showMessageDialog(panelPrincipal, "Reserva confirmada");
                    refrescarReservas();
                } catch (IllegalArgumentException exe) {
                    JOptionPane.showMessageDialog(panelPrincipal, "Numero lote vacio");
                }

            }
        });
        reglamentoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea1.append(GestorReglamento.leerReglamento());
            }
        });
    }
    public void refrescarReservas(){
        textArea2.setText("");
        for(Reservas reservas1: gestorReservas.resrvasDia()){
            textArea2.append(reservas1.getEspacioComun()+"\n");
        }
    }
    public void escribirAvisos(){
        textArea1.setText("");
        List<Aviso> listaDeAvisos=new ArrayList<>(gestorAvisos.listarAvisos());
        if (!(listaDeAvisos.size()==0)){
            for (Aviso avisos1: listaDeAvisos)
                textArea1.append(avisos1.toString());
        } else {
            textArea1.setText("No hay comunicados");
        }
    }
    public void llamarRegistrarAutorizaciones(){
        try {
            String nombre=txtNombre.getText().trim();
            String documento=txtDocumento.getText().trim();
            int numLote=Integer.parseInt(txtNumeroLote.getText());
            LocalDate fecha=LocalDate.now();
            String franjaHoraria=txtFranjaHoraria.getText();
            boolean realizado=gestorAutorizaciones.registrarAutorizaciones(nombre,documento,numLote,fecha,franjaHoraria);
            if(realizado){
                JOptionPane.showMessageDialog(panelPrincipal,"Se registro la autorizacion");
            } else {
                JOptionPane.showMessageDialog(panelPrincipal,"Error: no se puedo registrar la autorizacion");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(panelPrincipal,"ingreso no valido");
        }
    }
    private void inicializar() {
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        Lote lote1=new Lote(new Persona("javier","melian","47563445","1139198867","javier.melian@gmail.com"),100,1);
        Administrador administrador1=new Administrador();
        GestorReclamos gestorReclamos=new GestorReclamos();
        GestorExpensas gestorExpensas=new GestorExpensas();
        GestorAutorizaciones gestorAutorizaciones=new GestorAutorizaciones(gestorExpensas);
        PersistenciaTXTLote persistenciaTXTLote=new PersistenciaTXTLote();
        List<Lote> lotesGuardados=persistenciaTXTLote.cargarLotes();
        PersistenciaTXTAvisos persistenciaTXTAvisos=new PersistenciaTXTAvisos();
        GestorAvisos gestorAvisos=new GestorAvisos(persistenciaTXTAvisos);
        PersistenciaTXTReservas persistenciaTXTReservas=new PersistenciaTXTReservas();
        GestorReservas gestorReservas1=new GestorReservas(persistenciaTXTReservas,gestorExpensas);
        for(Lote lote:lotesGuardados){
            gestorExpensas.agregarLotes(lote);
        }
        SwingUtilities.invokeLater(() -> {
            VistaReclamo ventana = new VistaReclamo(lote1,administrador1,gestorReclamos,gestorAutorizaciones,gestorAvisos,gestorReservas1);
            ventana.setVisible(true);
        });
    }
}

