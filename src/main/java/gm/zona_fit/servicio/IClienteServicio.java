package gm.zona_fit.servicio;

import gm.zona_fit.modelo.Cliente;

import java.util.List;


public interface IClienteServicio {
    public List<Cliente> ListarClientes();

    public Cliente BuscarClientePorId(Integer idCliente);

    public void guardarCliente(Cliente cliente);

    public void borrarCliente(Cliente cliente);



}
