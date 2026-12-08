package Vistas;

import Clases.*;
import Controladores.GestorAvisos;
import Controladores.GestorExpensas;
import Enumeradores.EstadoExpensas;
import Enumeradores.Mes;
import Enumeradores.MetodoPago;
import Interfaces.PersistenciaLogExpensas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

public class VistasExpensa extends JFrame{
    private GestorExpensas gestorExpensas;
    private GestorAvisos gestorAvisos;
    private PersistenciaTXTLogs persistenciaTXTLogs;
    private PersistenciaTXTExpensas persistenciaTXTExpensas;
    private Lote lote;
    private Expensas expensas;
    private JPanel panelPrincipal;
    private JTextField txtLoteNum;
    private JButton btnBuscarDeuda;
    private JPanel panelBuscarDeuda;
    private JPanel panelPago;
    private JTextArea textArea1;
    private JButton btnPagoDirecto;
    private JButton btnPagoCuotas;
    private JTextField txtImporte;
    private JComboBox<MetodoPago> cmbMetodoPago;
    private JButton btn_publicarAvisoButton;
    private JButton btn_buscarDeuda;
    private JButton btn_calcularExpensasButton;
    private JPanel CalcularInteres;
    private JButton btn3_buscarDeudaButton;
    private JButton btn3_publicarAvisoButton;
    private JButton btn3_calcularExpensasButton;
    private JButton btn3_calcularExpensasDelMesButton;
    private JTextField txt_titulo;
    private JTextField txt_texto;
    private JButton publicarMensajeButton;
    private JButton bt2_buscarDeudaButton;
    private JButton bt2_publicarAvisoButton;
    private JButton btn2_calcularExpensas;
    private JPanel PublicarAvisos;
    private JTextField txt_doubleImportTotal;

    public void inicializar(){
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        GestorExpensas gestorExpensas1=new GestorExpensas();
        PersistenciaTXTAvisos persistenciaTXTAvisos=new PersistenciaTXTAvisos();
        GestorAvisos gestorAvisos1=new GestorAvisos(persistenciaTXTAvisos);
        PersistenciaTXTLote persistenciaTXTLote=new PersistenciaTXTLote();
        PersistenciaTXTExpensas persistenciaTXTExpensas=new PersistenciaTXTExpensas();
        PersistenciaTXTLogs persistenciaTXTLogs1=new PersistenciaTXTLogs();

        List<Lote> lotesGuardados=persistenciaTXTLote.cargarLotes();
        for(Lote lote1:lotesGuardados){
            gestorExpensas1.agregarLotes(lote1);
        }
        List<Expensas> expensasGuardadas=persistenciaTXTExpensas.cargarExpensas(gestorExpensas1);
        gestorExpensas1.setExpensasSistema(expensasGuardadas);
        if(lotesGuardados.isEmpty()){
            Persona persona=new Persona("javier","melian","47563445","1139198867","javier.melian@gmail.com");
            Lote loteParaPrueba=new Lote(persona,100,1);
            LocalDate fechaParaPrueba=LocalDate.of(2026,1,12);
            Expensas expensasParaPrueba=new Expensas(Mes.ENERO,15000.00,fechaParaPrueba,loteParaPrueba);
            loteParaPrueba.getExpensasPendientes().offer(expensasParaPrueba);
            gestorExpensas1.agregarLotes(loteParaPrueba);
            persistenciaTXTLote.guardarLote(loteParaPrueba);
            persistenciaTXTExpensas.guardarExpensa(expensasParaPrueba);
        }

        SwingUtilities.invokeLater(() -> {
            VistasExpensa ventana = new VistasExpensa(gestorExpensas1,gestorAvisos1,persistenciaTXTLogs1,persistenciaTXTExpensas);
            ventana.setVisible(true);
        });
    }

    public VistasExpensa(GestorExpensas gestorExpensas,GestorAvisos gestorAvisos,PersistenciaTXTLogs persistenciaTXTLogs,PersistenciaTXTExpensas persistenciaTXTExpensas) {
        this.gestorExpensas=gestorExpensas;
        this.gestorAvisos=gestorAvisos;
        this.persistenciaTXTLogs=persistenciaTXTLogs;
        this.persistenciaTXTExpensas=persistenciaTXTExpensas;
        setContentPane(panelPrincipal);
        setTitle("Formulario de gestión de acceso");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        inicializar();
        btnBuscarDeuda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String textoLote=txtLoteNum.getText().trim();
                    if(textoLote.isEmpty()){
                        JOptionPane.showMessageDialog(panelPrincipal,"no se ingreso nada");
                        return;
                    }
                    int numLote=Integer.parseInt(textoLote);
                    lote=gestorExpensas.buscarLoteEnElSistema(numLote);
                    if(lote==null){
                        JOptionPane.showMessageDialog(panelPrincipal,"no se encontro el lote");
                        return;
                    }
                    expensas=gestorExpensas.obtenerDeudaMasAntigua(lote);
                    if(expensas==null){
                        JOptionPane.showMessageDialog(panelPrincipal,"no se encontro expensas");
                        return;
                    }
                    double montoInteres=gestorExpensas.calcularMontoTotalAPagar(expensas);
                    textArea1.setText("Detalles de la deuda\n"+"Numero de lote: "+lote.getNumLote()+"\n"+"Importe original: "+expensas.getImporte()+"\n"+"Importe restante: "+expensas.getImportePendiente()+"\n"+"Total a pagar con intereses: "+montoInteres);
                    CardLayout cardLayout=(CardLayout) panelPrincipal.getLayout();
                    cardLayout.show(panelPrincipal,"Pago");
                } catch(NumberFormatException f){
                    JOptionPane.showMessageDialog(panelPrincipal,"error de tipeo en el numero de lote");
                }

            }
        });
        btnPagoDirecto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String importeExpesnsas=txtImporte.getText().trim();
                    String textoParaMetodoPago=cmbMetodoPago.getSelectedItem().toString();
                    MetodoPago metodoPago=MetodoPago.valueOf(textoParaMetodoPago);
                    if(importeExpesnsas.isEmpty()){
                        JOptionPane.showMessageDialog(panelPrincipal,"no se ingreso nada");
                    }
                    double importeNumero=Double.parseDouble(importeExpesnsas);
                    int respuestaUsuario=JOptionPane.showConfirmDialog(panelPrincipal,"Confirmacion de pago de: "+importeNumero);
                    if(respuestaUsuario==JOptionPane.YES_OPTION){
                        Pago pago=new PagoDirecto(expensas,metodoPago,importeNumero);
                        pago.realizarPago(importeNumero);
                        if(expensas.getEstadoExpensas()== EstadoExpensas.PAGO){
                            gestorExpensas.registrarPago(lote,importeNumero);
                        }
                        boolean moroso=gestorExpensas.verificarMorosidad(lote);
                        PersistenciaTXTExpensas persistenciaTXTExpensas=new PersistenciaTXTExpensas();
                        persistenciaTXTExpensas.guardarTodasLasExpensas(gestorExpensas.getExpensasSistema());
                        JOptionPane.showMessageDialog(panelPrincipal,"pago registrado");
                        CardLayout cardLayout=(CardLayout) panelPrincipal.getLayout();
                        cardLayout.show(panelPrincipal,"BuscarDeuda");
                    } else {
                        JOptionPane.showMessageDialog(panelPrincipal,"operacion cancelada");
                        CardLayout cardLayout=(CardLayout) panelPrincipal.getLayout();
                        cardLayout.show(panelPrincipal,"BuscarDeuda");
                    }
                } catch (NumberFormatException f){
                    JOptionPane.showMessageDialog(panelPrincipal,"El importe debe ser un valor numerico");
                } catch (IllegalArgumentException f){
                    JOptionPane.showMessageDialog(panelPrincipal,"El importe debe ser numerico y se debe seleccionar un campo en la caja de selección");
                }
            }
        });
        btnPagoCuotas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String importeExpesnsasCuota=txtImporte.getText().trim();
                    String textoParaMetodoPagoCuota=cmbMetodoPago.getSelectedItem().toString();
                    MetodoPago metodoPagoCuota =MetodoPago.valueOf(textoParaMetodoPagoCuota);
                    if(importeExpesnsasCuota.isEmpty()){
                        JOptionPane.showMessageDialog(panelPrincipal,"no se ingreso nada");
                    }
                    double importeNumeroCuota=Double.parseDouble(importeExpesnsasCuota);
                    int respuestaUsuarioCuota=JOptionPane.showConfirmDialog(panelPrincipal,"Confirmacion de pago de: "+importeNumeroCuota);
                    if(respuestaUsuarioCuota==JOptionPane.YES_OPTION){
                        Pago pagoCuota=new PagoCuotas(expensas,metodoPagoCuota,importeNumeroCuota);
                        pagoCuota.realizarPago(importeNumeroCuota);
                        if(expensas.getEstadoExpensas()== EstadoExpensas.PAGO){
                            gestorExpensas.registrarPago(lote,importeNumeroCuota);
                        }
                        boolean morosoCuota=gestorExpensas.verificarMorosidad(lote);
                        PersistenciaTXTExpensas persistenciaTXTExpensas=new PersistenciaTXTExpensas();
                        persistenciaTXTExpensas.guardarTodasLasExpensas(gestorExpensas.getExpensasSistema());
                        JOptionPane.showMessageDialog(panelPrincipal,"pago registrado");
                        CardLayout cardLayout=(CardLayout) panelPrincipal.getLayout();
                        cardLayout.show(panelPrincipal,"BuscarDeuda");
                    } else {
                        JOptionPane.showMessageDialog(panelPrincipal,"operacion cancelada");
                        CardLayout cardLayout=(CardLayout) panelPrincipal.getLayout();
                        cardLayout.show(panelPrincipal,"BuscarDeuda");
                    }
                } catch (NumberFormatException f){
                    JOptionPane.showMessageDialog(panelPrincipal,"El importe debe ser un valor numerico");
                } catch (IllegalArgumentException f){
                    JOptionPane.showMessageDialog(panelPrincipal,"El importe debe ser numerico y se debe seleccionar un campo en la caja de selección");
                }
            }
        });

        btn_buscarDeuda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"BuscarDeuda");
            }
        });
        btn_publicarAvisoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"PublicarAvisosPanel");
            }
        });
        btn_calcularExpensasButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"CalularInteres");
            }
        });

        btn3_buscarDeudaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"BuscarDeuda");
            }
        });
        btn3_publicarAvisoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"PublicarAvisosPanel");
            }
        });
        btn3_calcularExpensasButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"CalularInteres");
            }
        });
        bt2_buscarDeudaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"BuscarDeuda");
            }
        });
        bt2_publicarAvisoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"PublicarAvisosPanel");
            }
        });
        btn2_calcularExpensas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) panelPrincipal.getLayout()).show(panelPrincipal,"CalularInteres");
            }
        });
        publicarMensajeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    String titulo=txt_titulo.getText();
                    String texto=txt_texto.getText();
                    if(titulo==null || texto==null || titulo.isEmpty() || texto.isEmpty()){
                        throw new IllegalArgumentException("error, campo vacio o nulo");
                    }
                    gestorAvisos.publicarAviso(titulo,texto);
                } catch (IllegalArgumentException r){
                    JOptionPane.showMessageDialog(panelPrincipal,"error en el tipo de dato puesto");
                }
            }
        });
        btn3_calcularExpensasDelMesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    double importeTotal=Double.parseDouble(txt_doubleImportTotal.getText());
                    gestorExpensas.calcularExpensas(importeTotal);
                } catch (IllegalArgumentException z){
                    JOptionPane.showMessageDialog(panelPrincipal,"error en el tipo de dato puesto");
                }

            }
        });
        btn3_calcularExpensasDelMesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double total = Double.parseDouble(txt_doubleImportTotal.getText().trim());
                    gestorExpensas.generarExpensa(total,persistenciaTXTLogs,persistenciaTXTExpensas);
                    JOptionPane.showMessageDialog(panelPrincipal, "expensas generadas para todos los lotes");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(panelPrincipal, "el presupuesto debe ser un número");
                }
            }
        });
    }
}
