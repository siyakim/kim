/**
 * 
 */
package kr.co.sysoft.myrestfulservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kr.co.sysoft.myrestfulservice.bean.HelloWorldBean;
import kr.co.sysoft.myrestfulservice.bean.User;
import kr.co.sysoft.myrestfulservice.dao.UserDaoService;
import kr.co.sysoft.myrestfulservice.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * 
 */
@RestController
@Tag(name="user-controoooooooller",description="유저컨트롤러입니다아아아")
public class UserController {
    @Autowired
    private UserDaoService userDaoService;

	@GetMapping(path="/users")
	public List<User> retrieveAllUsers() {

		return userDaoService.findAll();
	}

    @Operation(summary = "사용자정보 api입니다다다다", description = "사용자id를 이용해서 사용자정보를 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Bad request 오류입니다."),
            @ApiResponse(responseCode = "404", description = "User not found 오류입니다."),
            @ApiResponse(responseCode = "500", description = "Internal Server 오류입니다.")
    })
    @GetMapping(path="/users/{id}")
    public EntityModel<User> retrieveUser(@Parameter(description = "사용자id", required = true, example = "1") @PathVariable int id) {
        User user = userDaoService.findOne(id);
        if(user==null){
            throw new UserNotFoundException(String.format("ID[%s] not found!!", id));
        }

        EntityModel<User> entityModel = EntityModel.of(user);
        WebMvcLinkBuilder linTo = linkTo(methodOn(this.getClass()).retrieveAllUsers());
        entityModel.add(linTo.withRel("all-users")); // all-users -> http://localhost8088/users
        return entityModel;
    }

    @PostMapping(path="/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User savedUser = userDaoService.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @DeleteMapping(path="/users/{id}")
    public ResponseEntity deleteUser(@PathVariable int id) {
        User deletedUser = userDaoService.deleteById(id);
        if(deletedUser==null){
            throw new UserNotFoundException(String.format("ID[%s] not found!!", id));
        }
        return ResponseEntity.noContent().build();  //지워지고 없다는 204 status return
    }
}
