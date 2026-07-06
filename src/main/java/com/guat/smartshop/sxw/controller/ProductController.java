package com.guat.smartshop.sxw.controller;

import com.github.pagehelper.PageInfo;
import com.guat.smartshop.sxw.entity.Category;
import com.guat.smartshop.sxw.entity.Product;
import com.guat.smartshop.sxw.mapper.CategoryMapper;
import com.guat.smartshop.sxw.mapper.ProductMapper;
import com.guat.smartshop.sxw.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private ProductMapper productMapper;

    // ========== 商品列表（分页 + 搜索） ==========
    @GetMapping("/list")
    public String list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "3") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            Model model) {

        PageInfo<Product> pageInfo = productService.searchPage(
                pageNum, pageSize, keyword, categoryId, minPrice, maxPrice);

        List<Category> categories = categoryMapper.findAll();

        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("products", pageInfo.getList());
        model.addAttribute("currentPage", pageNum);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("categories", categories);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);

        return "list";
    }

    // ========== 跳转到添加商品页面 ==========
    @GetMapping("/add")
    public String addPage(Model model) {
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("product", new Product());
        return "product_add";
    }

    // ========== 执行添加商品 ==========
    @PostMapping("/add")
    public String addProduct(Product product, RedirectAttributes redirectAttributes) {
        try {
            productMapper.insert(product);
            redirectAttributes.addFlashAttribute("success", "✅ 商品添加成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ 添加失败：" + e.getMessage());
        }
        return "redirect:/product/list";
    }

    // ========== 跳转到编辑商品页面 ==========
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Product product = productMapper.findById(id);
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        return "product_edit";
    }

    // ========== 执行编辑商品 ==========
    @PostMapping("/edit")
    public String editProduct(Product product, RedirectAttributes redirectAttributes) {
        try {
            productMapper.update(product);
            redirectAttributes.addFlashAttribute("success", "✅ 商品修改成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ 修改失败：" + e.getMessage());
        }
        return "redirect:/product/list";
    }

    // ========== 删除商品 ==========
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            productMapper.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "✅ 商品删除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ 删除失败：" + e.getMessage());
        }
        return "redirect:/product/list";
    }
}