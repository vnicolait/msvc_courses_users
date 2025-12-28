package org.atorr.springcloud.msvc.courses.client;

import org.atorr.springcloud.msvc.courses.model.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="msvc-users", url="localhost:8001")
public interface UserFeignClient {

    @GetMapping("/{id}")
    UserDto detail(@PathVariable Long id);

    @PostMapping
    UserDto create(@RequestBody UserDto userDto);

}
