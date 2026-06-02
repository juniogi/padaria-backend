package com.fatec.padaria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class PedidoController {

    @Autowired
    PedidoRepository bdPedido;
    @Autowired
    ItemPedidoRepository bdItem;

    @PostMapping("/api/pedido")
    public Pedido gravar(@RequestBody Pedido obj) {
        bdPedido.save(obj);
        for (ItemPedido item : obj.getItens()) {
            item.setCodigoPedido(obj.getCodigo());
            bdItem.save(item);
        }
        return obj;
    }

    @GetMapping("/api/pedido/{codigo}")
    public Pedido carregar(@PathVariable("codigo") int codigo) {
        if (bdPedido.existsById(codigo)) {
            return bdPedido.findById(codigo).get();
        } else {
            return new Pedido();
        }
    }

}