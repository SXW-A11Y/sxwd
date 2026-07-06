package com.guat.smartshop.sxw.controller;

import com.guat.smartshop.sxw.entity.Category;
import com.guat.smartshop.sxw.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryMapper categoryMapper;

    // ========== 分类列表 ==========
    @GetMapping("/list")
    public String list(Model model) {
        List<Category> categories = categoryMapper.findAll();
        model.addAttribute("categories", categories);
        return "category_list";
    }

    // ========== 跳转到添加分类页面 ==========
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("category", new Category());
        return "category_add";
    }

    // ========== 执行添加分类 ==========
    @PostMapping("/add")
    public String addCategory(Category category, RedirectAttributes redirectAttributes) {
        try {
            categoryMapper.insert(category);
            redirectAttributes.addFlashAttribute("success", "✅ 分类添加成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ 添加失败：" + e.getMessage());
        }
        return "redirect:/category/list";
    }

    // ========== 跳转到编辑分类页面 ==========
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Category category = categoryMapper.findById(id);
        model.addAttribute("category", category);
        return "category_edit";
    }

    // ========== 执行编辑分类 ==========
    @PostMapping("/edit")
    public String editCategory(Category category, RedirectAttributes redirectAttributes) {
        try {
            categoryMapper.update(category);
            redirectAttributes.addFlashAttribute("success", "✅ 分类修改成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ 修改失败：" + e.getMessage());
        }
        return "redirect:/category/list";
    }

    // ========== 删除分类 ==========
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            categoryMapper.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "✅ 分类删除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ 删除失败：" + e.getMessage());
        }
        return "redirect:/category/list";
    }
}