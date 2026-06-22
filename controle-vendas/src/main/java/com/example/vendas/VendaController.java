package com.example.vendas;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class VendaController {

    private final VendaRepository repositorio;

    public VendaController(VendaRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/vendas";
    }

    @GetMapping("/vendas")
    public String listar(Model model) {
        model.addAttribute("vendas", repositorio.findAll());
        return "lista";
    }

    @GetMapping("/vendas/nova")
    public String nova(Model model) {
        model.addAttribute("venda", new Venda());
        return "form";
    }

    @GetMapping("/vendas/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Venda venda = repositorio.findById(id).orElse(new Venda());
        model.addAttribute("venda", venda);
        return "form";
    }

    @PostMapping("/vendas/salvar")
    public String salvar(@ModelAttribute Venda venda, RedirectAttributes ra) {
        venda.setTotal(venda.getPrecoUnitario() * venda.getQuantidade());
        repositorio.save(venda);
        ra.addFlashAttribute("mensagem", "Venda salva com sucesso!");
        return "redirect:/vendas";
    }

    @GetMapping("/vendas/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes ra) {
        repositorio.deleteById(id);
        ra.addFlashAttribute("mensagem", "Venda excluida com sucesso!");
        return "redirect:/vendas";
    }
}
