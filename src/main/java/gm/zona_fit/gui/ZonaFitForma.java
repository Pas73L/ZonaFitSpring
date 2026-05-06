package gm.zona_fit.gui;

import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.ClienteServicio;
import gm.zona_fit.servicio.IClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

//@Component
public class ZonaFitForma extends JFrame {
    private JPanel panelPrincipal;
    private JTable clientesTabla;
    private JTextField nombreTexto;
    private JTextField apellidoTexto;
    private JTextField membresiaTexto;
    private JButton guardarButton;
    private JButton eliminarButton;
    private JButton limpiarButton;
    IClienteServicio clienteServicio;
    private DefaultTableModel tablaModeloClientes;
    private Integer idCliente; // Se crea un Objeto de tipo Integer para tener la posibilidad de tener el valor "null"

    @Autowired
    public ZonaFitForma(ClienteServicio clienteServicio) {
        this.clienteServicio = clienteServicio;
        iniciarForma();
        guardarButton.addActionListener(e -> guardarCliente());
        limpiarButton.addActionListener(e -> limpiarFormualrio());
        clientesTabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                cargarClienteSelecc();
            }
        });
        eliminarButton.addActionListener(e -> eliminarCliente());
        limpiarButton.addActionListener(e -> limpiarFormualrio());
    }

    private void iniciarForma() {
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,700);
        setLocationRelativeTo(null); // centra la ventana
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        //this.tablaModeloClientes = new DefaultTableModel(0, 4);
        this.tablaModeloClientes = new DefaultTableModel(){
            // Sobreescribimos el metodo isCellEditable para que no nos deje editar los datos del cliente desde la propia tabla
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        String[] cabeceros = {"Id", "Nombre", "Apellidos", "Membresia"};
        this.tablaModeloClientes.setColumnIdentifiers(cabeceros);
        this.clientesTabla = new JTable(tablaModeloClientes);
        // Retringimos la seleccion de la tabla a un solo registro
        this.clientesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Cargar listado de clientes
        listarClientes();

    }

    private void listarClientes() {
        this.tablaModeloClientes.setRowCount(0);
        var clientes = this.clienteServicio.ListarClientes();
        clientes.forEach(cliente -> {
            Object[] renglon = {
                    cliente.getId(),
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getMembresia()
            };
            this.tablaModeloClientes.addRow(renglon);
        });

    }

    private void guardarCliente() {
        if(nombreTexto.getText().equals("")){
            mostrarMensaje("Proporciona un nombre");
            nombreTexto.requestFocusInWindow();
            return;
        }
        if(membresiaTexto.getText().equals("")){
            mostrarMensaje("Proporciona una membresia");
            nombreTexto.requestFocusInWindow();
            return;
        }
        // Recuperamos los valores del formulario
        var nombre =  nombreTexto.getText();
        var apellido =  apellidoTexto.getText();
        var membresia =  Integer.parseInt(membresiaTexto.getText());
        var cliente = new Cliente(this.idCliente,nombre,apellido,membresia); // Creamos un objeto Cliente para almacenar los datos y asi pasarlos a la bbdd
        this.clienteServicio.guardarCliente(cliente); // Inserta el cliente a la bbdd o la modifica si el Id existe
        if(this.idCliente == null){
            mostrarMensaje("Se agrego el nuevo cliente con exito");
        }else {
            mostrarMensaje("Se ha actualizado el cliente con exito");
        }
        limpiarFormualrio();
        listarClientes();


    }

    private void cargarClienteSelecc() {
        var renglon = clientesTabla.getSelectedRow();
        if(renglon != -1){ // "-1" Significa que  no se ha seleccionado ningun registro
             var id = clientesTabla.getModel().getValueAt(renglon,0).toString();
             this.idCliente = Integer.parseInt(id);
             var nombre = clientesTabla.getModel().getValueAt(renglon,1).toString();
             this.nombreTexto.setText(nombre);
             var apellido = clientesTabla.getModel().getValueAt(renglon,2).toString();
             this.apellidoTexto.setText(apellido);
             var membresia = clientesTabla.getModel().getValueAt(renglon,3).toString();
             this.membresiaTexto.setText(membresia);
        }
    }

    private void limpiarFormualrio() {
        nombreTexto.setText("");
        apellidoTexto.setText("");
        membresiaTexto.setText("");
        // Limpiamos el id del cliente seleccionado
        this.idCliente = null;
        // Deseleccionamos el registro de la tabla
        this.clientesTabla.getSelectionModel().clearSelection();
    }

    private void eliminarCliente() {
        var renglon = clientesTabla.getSelectedRow();
        if(renglon != -1){
            var idClienteStr = clientesTabla.getModel().getValueAt(renglon,0).toString();
            this.idCliente = Integer.parseInt(idClienteStr);
            var cliente = new Cliente();
            cliente.setId(this.idCliente);
            clienteServicio.borrarCliente(cliente);
            mostrarMensaje("Cliente con Id: " + this.idCliente + " borrado");
            limpiarFormualrio();
            listarClientes();
        }else {
            mostrarMensaje("Seleccione un cliente");
        }

    }

    private void mostrarMensaje(String mensaje){
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
