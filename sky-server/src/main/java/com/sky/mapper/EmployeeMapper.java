package com.sky.mapper;

import com.sky.entity.Employee;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);


    /**
     * 插入员工操作
     * @param employee 员工实体对象，包含待插入的员工信息
     * @return 插入操作影响的数据库行数（1 表示插入成功，0 表示插入失败）
     */
    @Insert("insert into employee (name, username, password, phone, sex, id_number, status, create_time, update_time, create_user, update_user) " +
            "values (#{name}, #{username}, #{password}, #{phone}, #{sex}, #{idNumber}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
// 可选：若需要获取自增主键，添加以下注解（假设主键字段为 id）
// @Options(useGeneratedKeys = true, keyProperty = "employee.id")
    int insert(Employee employee);
}
