/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientes_spring_aa3_ev01.controller;

import clientes_spring_aa3_ev01.model.Cliente;
import clientes_spring_aa3_ev01.service.ClienteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*") 
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    
    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clienteService.listarClientes();
    }

    
    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable Long id) {
        return clienteService.obtenerClientePorId(id);
    }

    
    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteService.guardarCliente(cliente);
    }

    
    @PutMapping("/{id}")
    public Cliente actualizarCliente(@PathVariable Long id, @RequestBody Cliente clienteDetalles) {
        Cliente clienteExistente = clienteService.obtenerClientePorId(id);
        if (clienteExistente != null) {
            clienteExistente.setNombre(clienteDetalles.getNombre());
            clienteExistente.setCorreo(clienteDetalles.getCorreo());
            clienteExistente.setTelefono(clienteDetalles.getTelefono());
            return clienteService.guardarCliente(clienteExistente);
        }
        return null;
    }

    
    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
    }
}
