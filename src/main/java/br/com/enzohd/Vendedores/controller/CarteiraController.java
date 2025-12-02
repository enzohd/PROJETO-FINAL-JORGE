package br.com.enzohd.Vendedores.controller;

import br.com.enzohd.Vendedores.exceptions.ResourceNotFoundException;
import br.com.enzohd.Vendedores.model.CarteiraModel;
import br.com.enzohd.Vendedores.repository.CarteiraRepository;
import br.com.enzohd.Vendedores.repository.VendedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/carteira")
public class CarteiraController {
    @Autowired
    private CarteiraRepository carteiraRepository;

    @Autowired
    private VendedorRepository vendedorRepository;

    @GetMapping
    public ModelAndView index(@RequestParam(defaultValue = "") String search,
                              @PageableDefault(size = 5, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {
        // Cria uma instância de Page - se o parâmetro search estiver em branco,
        // retorna todos os resultados, caso contrário realiza a busca
        Page<CarteiraModel> page = search.isBlank() ? carteiraRepository.findAll(pageable) :
                carteiraRepository.findByNomeContainsIgnoreCase(search, pageable);

        // Cria uma instância de ModelAndView
        ModelAndView mv = new ModelAndView("carteira/index");

        // Adiciona a página (contém os dados recuperados)
        mv.addObject("page", page);

        // Adiciona o parâmetro de busca
        mv.addObject("search", search);

        return mv;
    }

    @GetMapping("/create")
    public ModelAndView create() {
        ModelAndView mv = new ModelAndView("carteira/create");
        CarteiraModel carteiraModel = new CarteiraModel();
        mv.addObject("carteira", carteiraModel);
        mv.addObject("vendedores", vendedorRepository.findAll());
        return mv;
    }

    @PostMapping
    public String save(@ModelAttribute("carteira") CarteiraModel carteiraModel,
                       RedirectAttributes redirectAttributes) {
        carteiraRepository.save(carteiraModel);
        redirectAttributes.addFlashAttribute("message", "Carteira salva com sucesso!");
        return "redirect:/carteira";
    }

    @GetMapping("/{id}/edit")
    public ModelAndView edit(@PathVariable long id){
        CarteiraModel carteiraModel = carteiraRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Carteira não encontrada!")
        );
        ModelAndView mv = new ModelAndView("carteira/edit");
        mv.addObject("carteira", carteiraModel);
        mv.addObject("vendedores", vendedorRepository.findAll());
        return mv;
    }

    @PutMapping("/{id}")
    public String update(@PathVariable long id,
                         @ModelAttribute("carteira") CarteiraModel carteiraModel,
                         RedirectAttributes redirectAttributes){
        var found = carteiraRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Carteira não encontrada!")
        );
        found.setNome(carteiraModel.getNome());
        found.setVendedor(carteiraModel.getVendedor());
        carteiraRepository.save(found);
        redirectAttributes.addFlashAttribute("message", "Carteira atualizada com sucesso!");
        return "redirect:/carteira";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable long id, RedirectAttributes redirectAttributes){
        var found = carteiraRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Carteira não encontrada!")
        );
        carteiraRepository.delete(found);
        redirectAttributes.addFlashAttribute("message", "Carteira excluída com sucesso!");
        return "redirect:/carteira";
    }
}