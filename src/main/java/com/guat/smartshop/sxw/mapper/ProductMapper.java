package com.guat.smartshop.sxw.mapper;

import com.guat.smartshop.sxw.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {

    // 查询所有（分页用）
    @Select("SELECT p.*, c.name AS category_name " +
            "FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id")
    List<Product> findAllWithCategory();

    // 搜索（带条件）
    @Select("<script>" +
            "SELECT p.*, c.name AS category_name " +
            "FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id " +
            "<where>" +
            "  <if test='keyword != null and keyword != \"\"'>" +
            "    AND p.name LIKE CONCAT('%', #{keyword}, '%') " +
            "  </if>" +
            "  <if test='categoryId != null and categoryId != 0'>" +
            "    AND p.cat_id = #{categoryId} " +
            "  </if>" +
            "  <if test='minPrice != null'>" +
            "    AND p.price &gt;= #{minPrice} " +
            "  </if>" +
            "  <if test='maxPrice != null'>" +
            "    AND p.price &lt;= #{maxPrice} " +
            "  </if>" +
            "</where>" +
            "</script>")
    List<Product> searchProducts(@Param("keyword") String keyword,
                                 @Param("categoryId") Integer categoryId,
                                 @Param("minPrice") Double minPrice,
                                 @Param("maxPrice") Double maxPrice);

    // ========== 增删改方法 ==========

    // 根据ID查询单个商品
    @Select("SELECT * FROM product WHERE id = #{id}")
    Product findById(Integer id);

    // 插入商品（不含日期）
    @Insert("INSERT INTO product(name, price, descp, cat_id) " +
            "VALUES(#{name}, #{price}, #{descp}, #{catId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    // 更新商品（不含日期）
    @Update("UPDATE product SET name=#{name}, price=#{price}, " +
            "descp=#{descp}, cat_id=#{catId} WHERE id=#{id}")
    int update(Product product);

    // 删除商品
    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(Integer id);
}