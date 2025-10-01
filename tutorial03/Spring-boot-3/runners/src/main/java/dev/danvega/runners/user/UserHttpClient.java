package dev.danvega.runners.user;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange("/users")
public interface UserHttpClient {

    @GetExchange
    List<User> findAll();

    @GetExchange("/{id}")
    User findById(Integer id);
}
