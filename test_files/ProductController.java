import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductController {

    private final List<Product> products = new ArrayList<>();
    private long nextId = 1;

    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", products);
        return "products";
    }


    @GetMapping("/products/add")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/products")
    public String saveProduct(@ModelAttribute("product") Product product) {

        product.setId(nextId);

        nextId = nextId + 1;

        products.add(product);

        return "redirect:/products";
    }


    @GetMapping("/products/{id}")
    public String showDetails(@PathVariable("id") long id, Model model) {

        for (Product product : products) {

            if (product.getId() == id) {

                model.addAttribute("product", product);

                return "product-details";
            }
        }

        return "redirect:/products";
    }
}