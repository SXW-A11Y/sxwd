package com.guat.smartshop.sxw.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.guat.smartshop.sxw.entity.Product;
import com.guat.smartshop.sxw.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    // 原有方法：无搜索条件分页
    public PageInfo<Product> findPage(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> products = productMapper.findAllWithCategory();
        return new PageInfo<>(products);
    }

    // 新增：带搜索条件的分页
    public PageInfo<Product> searchPage(int pageNum, int pageSize,
                                        String keyword, Integer categoryId,
                                        Double minPrice, Double maxPrice) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> products = productMapper.searchProducts(
                keyword, categoryId, minPrice, maxPrice);
        return new PageInfo<>(products);
    }
}