package br.com.controledegastos.controller;

import br.com.controledegastos.model.Lancamento;
import br.com.controledegastos.model.TipoLancamento;
import br.com.controledegastos.repository.LancamentoRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
public class LancamentoController {

    private final LancamentoRepository lancamentoRepository;

    public LancamentoController(LancamentoRepository lancamentoRepository) {
        this.lancamentoRepository = lancamentoRepository;
    }

    private void carregarLancamentos(Model model) {
        List<Lancamento> lancamentos = lancamentoRepository.findAll();
        lancamentos.sort(Comparator.comparing(Lancamento::getData, Comparator.nullsLast(Comparator.reverseOrder())));
        model.addAttribute("lancamentos", lancamentos);
    }

    private void carregarTipos(Model model) {
        model.addAttribute("tipos", TipoLancamento.values());
    }

    @GetMapping("/")
    public String index(Model model) {
        carregarLancamentos(model);
        carregarTipos(model);
        model.addAttribute("novoLancamento", new Lancamento());
        model.addAttribute("lancamentoParaEditar", new Lancamento());
        return "index";
    }

    @PostMapping("/lancamentos")
    public String addLancamento(@Valid @ModelAttribute Lancamento novoLancamento,
                                BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("erro", bindingResult.getAllErrors().get(0).getDefaultMessage());
        } else {
            lancamentoRepository.save(novoLancamento);
        }
        carregarLancamentos(model);
        return "index :: lista-lancamentos";
    }

    @DeleteMapping("/lancamentos/{id}")
    public String deleteLancamento(@PathVariable Long id, Model model) {
        if (lancamentoRepository.existsById(id)) {
            lancamentoRepository.deleteById(id);
        }
        carregarLancamentos(model);
        return "index :: lista-lancamentos";
    }

    @GetMapping("/lancamentos")
    public String getLancamentos(Model model) {
        carregarLancamentos(model);
        return "index :: lista-lancamentos";
    }

    @GetMapping("/lancamentos/editar/{id}")
    public String editLancamento(@PathVariable Long id, Model model) {
        return lancamentoRepository.findById(id)
                .map(lancamento -> {
                    model.addAttribute("lancamentoParaEditar", lancamento);
                    carregarTipos(model);
                    return "index :: form-edicao";
                })
                .orElseGet(() -> {
                    carregarLancamentos(model);
                    return "index :: lista-lancamentos";
                });
    }

    @PutMapping("/lancamentos/{id}")
    public String updateLancamento(@PathVariable Long id,
                                   @Valid @ModelAttribute Lancamento lancamentoAtualizado,
                                   BindingResult bindingResult, Model model) {
        var existente = lancamentoRepository.findById(id);
        if (existente.isEmpty()) {
            carregarLancamentos(model);
            return "index :: lista-lancamentos";
        }

        if (bindingResult.hasErrors()) {
            lancamentoAtualizado.setId(id);
            model.addAttribute("lancamentoParaEditar", lancamentoAtualizado);
            model.addAttribute("erroEdicao", bindingResult.getAllErrors().get(0).getDefaultMessage());
            carregarTipos(model);
            return "index :: form-edicao";
        }

        Lancamento lancamentoExistente = existente.get();
        lancamentoExistente.setDescricao(lancamentoAtualizado.getDescricao());
        lancamentoExistente.setValor(lancamentoAtualizado.getValor());
        lancamentoExistente.setTipo(lancamentoAtualizado.getTipo());
        lancamentoExistente.setData(lancamentoAtualizado.getData());
        lancamentoRepository.save(lancamentoExistente);

        carregarLancamentos(model);
        return "index :: lista-lancamentos";
    }
}
