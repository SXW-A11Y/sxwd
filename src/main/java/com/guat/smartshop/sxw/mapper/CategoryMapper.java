package com.guat.smartshop.sxw.mapper;

import com.guat.smartshop.sxw.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    // 查询所有分类
    @Select("SELECT * FROM category")
    List<Category> findAll();

    // 根据ID查询
    @Select("SELECT * FROM category WHERE id = #{id}")
    Category findById(Integer id);

    // 添加分类
    @Insert("INSERT INTO category(name, descp) VALUES(#{name}, #{descp})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);

    // 编辑分类
    @Update("UPDATE category SET name=#{name}, descp=#{descp} WHERE id=#{id}")
    int update(Category category);

    // 删除分类
    @Delete("DELETE FROM category WHERE id = #{id}")
    int deleteById(Integer id);
}