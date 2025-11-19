/**
 * 
 */
package kr.co.sysoft.myrestfulservice.controller;

import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import jakarta.validation.Valid;
import kr.co.sysoft.myrestfulservice.bean.AdminUser;
import kr.co.sysoft.myrestfulservice.bean.AdminUserV2;
import kr.co.sysoft.myrestfulservice.bean.User;
import kr.co.sysoft.myrestfulservice.dao.UserDaoService;
import kr.co.sysoft.myrestfulservice.exception.UserNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 */
@RestController
@RequestMapping("/admin")
public class AdminUserController {
    @Autowired
    private UserDaoService userDaoService;

    @GetMapping(path="/users")
    public MappingJacksonValue retrieveAllUsers4Admin() {
        List<User> users = userDaoService.findAll();
        List<AdminUser> adminUsers = new ArrayList<AdminUser>();

        for (User user : users) {
            AdminUser adminUser = new AdminUser();
            BeanUtils.copyProperties(user,adminUser);
            adminUsers.add(adminUser);
        }

        SimpleBeanPropertyFilter filter = SimpleBeanPropertyFilter.filterOutAllExcept("id","name","password","ssn");
        FilterProvider filters = new SimpleFilterProvider().addFilter("UserInfo",filter);

        MappingJacksonValue  mapping = new MappingJacksonValue(adminUsers);
        mapping.setFilters(filters);
        return mapping;
    }

//    @GetMapping(path="/v1/users/{id}")
//    @GetMapping(path="/users/{id}",params = "version=1")
//    @GetMapping(path="/users/{id}",headers = "X-API-VERSION=1")
    @GetMapping(path="/users/{id}",produces="application/vnd.company.appv1+json")
    public MappingJacksonValue retrieveUser4AdminV1(@PathVariable int id) {
        User user = userDaoService.findOne(id);
        AdminUser adminUser = new AdminUser();
        if(user==null){
            throw new UserNotFoundException(String.format("ID[%s] not found!!", id));
        }else{
            BeanUtils.copyProperties(user,adminUser);
        }

        SimpleBeanPropertyFilter filter = SimpleBeanPropertyFilter.filterOutAllExcept("id","name","password","ssn");
        FilterProvider filters = new SimpleFilterProvider().addFilter("UserInfo",filter);

        MappingJacksonValue  mapping = new MappingJacksonValue(adminUser);
        mapping.setFilters(filters);
        return mapping;
    }

//    @GetMapping(path="/v2/users/{id}")
//    @GetMapping(path="/users/{id}",params = "version=2")
//    @GetMapping(path="/users/{id}",headers = "X-API-VERSION=2")
    @GetMapping(path="/users/{id}",produces="application/vnd.company.appv2+json")
    public MappingJacksonValue retrieveUser4AdminV2(@PathVariable int id) {
        User user = userDaoService.findOne(id);
        AdminUserV2 adminUser = new AdminUserV2();
        if(user==null){
            throw new UserNotFoundException(String.format("ID[%s] not found!!", id));
        }else{
            BeanUtils.copyProperties(user,adminUser);
            adminUser.setGrade("VIP");
        }

        SimpleBeanPropertyFilter filter = SimpleBeanPropertyFilter.filterOutAllExcept("id","name","grade","ssn");
        FilterProvider filters = new SimpleFilterProvider().addFilter("UserInfoV2",filter);

        MappingJacksonValue  mapping = new MappingJacksonValue(adminUser);
        mapping.setFilters(filters);
        return mapping;
    }
}
