package com.kshrd.demospringjwtpp.repository;

import com.kshrd.demospringjwtpp.model.entity.AppUser;
import com.kshrd.demospringjwtpp.model.request.AppUserRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AppUserRepository {

    @Results(id = "userMapper", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "fullName", column = "full_name"),
            @Result(property = "roles", column = "user_id",
                many = @Many(select = "getAllRolesByUserId")
            )
    })
    @Select("""
        SELECT * FROM app_users
        WHERE email = #{email}
    """)
    AppUser findUserByEmail(String email);


    @Select("""
        SELECT role_name FROM roles r
        INNER JOIN user_role ur 
        ON r.role_id = ur.role_id
        WHERE user_id = #{userId}
    """)
    List<String> getAllRolesByUserId(Integer userId);


    @Select("""
        INSERT INTO app_users(full_name, email, password)
        VALUES (#{fullName}, #{email}, #{password})
        """)
    AppUser registerUser(AppUserRequest appUserRequest1);
}
