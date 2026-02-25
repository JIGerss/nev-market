package team.glhf.nev.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.dto.user.*;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.result.Result;
import team.glhf.nev.service.UserService;
import team.glhf.nev.service.ViewService;
import team.glhf.nev.vo.user.UserDetailVo;
import team.glhf.nev.vo.user.UserPageVo;

/**
 * User controller for web application
 *
 * @author Steveny
 * @since 2023/9/22
 */
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final ViewService viewService;

    public UserController(UserService userService, ViewService viewService) {
        this.userService = userService;
        this.viewService = viewService;
    }

    @PostMapping("/login")
    public Result<UserLoginRes> loginUser(@RequestBody @Validated UserLoginReq loginDto) {
        return Result.okResult(userService.loginUser(loginDto));
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @GetMapping
    public Result<UserPageVo> getUsers(@Validated GetUserListReq getUserListReq) {
        return Result.okResult(userService.getUsers(getUserListReq));
    }

    @JwtVerify(value = UserTypeEnum.NORMAL_ADMIN, autoFill = true)
    @GetMapping("/")
    public Result<UserDetailVo> getUser(UserReq userReq) {
        return Result.okResult(viewService.getUserDetail(userReq.getUserId()));
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @PostMapping
    public Result<Object> addUser(@RequestBody @Validated AddUserReq addUserReq) {
        userService.addUser(addUserReq);
        return Result.okResult();
    }

    @JwtVerify(value = UserTypeEnum.NORMAL_ADMIN, autoFill = true)
    @PutMapping
    public Result<Object> updateUser(@RequestBody @Validated UpdateUserReq updateDto) {
        userService.updateUser(updateDto);
        return Result.okResult();
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @DeleteMapping
    public Result<Object> deleteUser(@RequestBody UserReq userReq) {
        userService.deleteUser(userReq);
        return Result.okResult();
    }
}
