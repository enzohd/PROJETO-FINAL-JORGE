package br.com.enzohd.Vendedores.controller;

import br.com.enzohd.Vendedores.exceptions.ResourceNotFoundException;
import br.com.enzohd.Vendedores.model.CarteiraModel;
import br.com.enzohd.Vendedores.model.VendedorModel;
import br.com.enzohd.Vendedores.repository.CarteiraRepository;
import br.com.enzohd.Vendedores.repository.VendedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
@Controller
@RequestMapping("/vendedor")
public class VendedorController {
    @Autowired
    private VendedorRepository vendedorRepository;
    @Autowired
    private CarteiraRepository carteiraRepository;
    /* @GetMapping
    public String index(Model model){
        List<VendedorModel> vendedores = vendedorRepository.findAll();
        model.addAttribute("vendedores", vendedores);
        return "vendedor/index";
    }
    */
    @GetMapping
    public ModelAndView index(@RequestParam(defaultValue = "") String search,
                              @PageableDefault(size = 5, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {
    /*  creates an instance of Page - if the request param search is blank,
        return all results, else perform the query using
     */
        Page<VendedorModel> page = search.isBlank() ? vendedorRepository.findAll(pageable) :
                vendedorRepository.findByNomeContainsIgnoreCase(search, pageable);
        //creates an instance of ModelAndView
        ModelAndView mv = new ModelAndView("vendedor/index");
        //add the page (contains the data retrieved)
        mv.addObject("page", page);
        //add the parameter search
        mv.addObject("search", search);
        return mv;
    }

    @GetMapping("/create")
    public ModelAndView create() {
        //create an instance of ModelAndView, object that encapsulate view and data
        //in constructor, we inform the endpoint to show the view
        ModelAndView mv = new ModelAndView("vendedor/create");
        //instantiate a vendedor, with a category
        VendedorModel vendedorModel = new VendedorModel();
        //add the objects in ModelAndView instance
        mv.addObject("vendedor", vendedorModel);

        //return ModelAndView
        return mv;
    }
    @PostMapping
    public String save(@ModelAttribute("vendedor") VendedorModel vendedorModel,
                       RedirectAttributes redirectAttributes) {
        vendedorRepository.save(vendedorModel);
        //the FlashAttributes are available once in response
        redirectAttributes.addFlashAttribute("message", "Vendedor salvo com sucesso!");
        //redirect to main page of vendedors
        return "redirect:/vendedor";
    }
    @GetMapping("/{id}/edit")
    public ModelAndView edit(@PathVariable long id){
        //try to retrieve the Vendedor
        VendedorModel vendedorModel = vendedorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Vendedor não encontrado!")
        );
        //creates an instance of ModelAndView - inform the URL to redirect
        ModelAndView mv = new ModelAndView("vendedor/edit");
        //add the data in Model Object
        mv.addObject("vendedor", vendedorModel);
        //return the ModelAndView Instance
        return mv;
    }
    @PutMapping("/{id}")
    public String update(@PathVariable long id,
                         @ModelAttribute("vendedor") VendedorModel vendedorModel,
                         RedirectAttributes redirectAttributes){
        //try to retrive the Vendedor informed
        var found = vendedorRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Vendedor não encontrado!")
        );
        //update the values
        found.setNome(vendedorModel.getNome());
        //save
        vendedorRepository.save(found);
        //add the flash attributes, available once in response.
        redirectAttributes.addFlashAttribute("message", "Vendedor atualizado com sucesso!");
        //redirects to main page of the vendedors
        return "redirect:/vendedor";
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable long id, RedirectAttributes redirectAttributes){
        //try to retrieve the vendedor
        var found = vendedorRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Vendedor não encontrado!")
        );
        //delete it
        vendedorRepository.delete(found);
        //add the flash attributes
        redirectAttributes.addFlashAttribute("message", "Vendedor excluído com sucesso!");
        //redirects to main page of vendedor
        return "redirect:/vendedor";
    }
    @GetMapping("/{id}/show")
    public ResponseEntity<VendedorModel> show(@PathVariable long id) {
        var found = vendedorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Vendedor não encontrado!")
        );
        return new ResponseEntity<>(found, HttpStatus.OK);

    }
}

