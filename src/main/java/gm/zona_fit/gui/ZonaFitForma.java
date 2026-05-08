package gm.zona_fit.gui;

import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.modelo.TipoMembresia;
import gm.zona_fit.servicio.ClienteServicio;
import gm.zona_fit.servicio.IClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

//@Component
public class ZonaFitForma extends JFrame {
    private JPanel panelPrincipal;
    private JTable clientesTabla;
    private JTextField nombreTexto;
    private JTextField apellidoTexto;
    private JComboBox<TipoMembresia> membresiaCombo; // ✅ reemplaza JTextField
    private JButton guardarButton;
    private JButton eliminarButton;
    private JButton limpiarButton;
    IClienteServicio clienteServicio;
    private DefaultTableModel tablaModeloClientes;
    private Integer idCliente;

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
    }

    private void iniciarForma() {
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
    }

    private void createUIComponents() {
        this.tablaModeloClientes = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        String[] cabeceros = {"Id", "Nombre", "Apellidos", "Membresia"};
        this.tablaModeloClientes.setColumnIdentifiers(cabeceros);
        this.clientesTabla = new JTable(tablaModeloClientes);
        this.clientesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // ✅ Inicializar el combo con las opciones del enum
        this.membresiaCombo = new JComboBox<>(TipoMembresia.values());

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
                    cliente.getMembresia().getEtiqueta() // ✅ muestra "Mensual" o "Anual"
            };
            this.tablaModeloClientes.addRow(renglon);
        });
    }

    private void guardarCliente() {
        if (nombreTexto.getText().equals("")) {
            mostrarMensaje("Proporciona un nombre");
            nombreTexto.requestFocusInWindow();
            return;
        }
        // ✅ Validación de membresía eliminada — el combo siempre tiene una opción

        var nombre = nombreTexto.getText();
        var apellido = apellidoTexto.getText();
        TipoMembresia membresia = (TipoMembresia) membresiaCombo.getSelectedItem(); // ✅
        var cliente = new Cliente(this.idCliente, nombre, apellido, membresia);
        this.clienteServicio.guardarCliente(cliente);
        if (this.idCliente == null) {
            mostrarMensaje("Se agrego el nuevo cliente con exito");
        } else {
            mostrarMensaje("Se ha actualizado el cliente con exito");
        }
        limpiarFormualrio();
        listarClientes();
    }

    private void cargarClienteSelecc() {
        var renglon = clientesTabla.getSelectedRow();
        if (renglon != -1) {
            var id = clientesTabla.getModel().getValueAt(renglon, 0).toString();
            this.idCliente = Integer.parseInt(id);
            var nombre = clientesTabla.getModel().getValueAt(renglon, 1).toString();
            this.nombreTexto.setText(nombre);
            var apellido = clientesTabla.getModel().getValueAt(renglon, 2).toString();
            this.apellidoTexto.setText(apellido);
            // ✅ Cargar el enum seleccionado en el combo
            TipoMembresia membresia = (TipoMembresia) clientesTabla.getModel().getValueAt(renglon, 3);
            this.membresiaCombo.setSelectedItem(membresia);
        }
    }

    private void limpiarFormualrio() {
        nombreTexto.setText("");
        apellidoTexto.setText("");
        membresiaCombo.setSelectedIndex(0); // ✅ resetea al primer elemento
        this.idCliente = null;
        this.clientesTabla.getSelectionModel().clearSelection();
    }

    private void eliminarCliente() {
        var renglon = clientesTabla.getSelectedRow();
        if (renglon != -1) {
            var idClienteStr = clientesTabla.getModel().getValueAt(renglon, 0).toString();
            this.idCliente = Integer.parseInt(idClienteStr);
            var cliente = new Cliente();
            cliente.setId(this.idCliente);
            clienteServicio.borrarCliente(cliente);
            mostrarMensaje("Cliente con Id: " + this.idCliente + " borrado");
            limpiarFormualrio();
            listarClientes();
        } else {
            mostrarMensaje("Seleccione un cliente");
        }
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}