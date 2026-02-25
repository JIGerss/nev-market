package team.glhf.nev.service;

import com.baomidou.mybatisplus.extension.service.IService;
import team.glhf.nev.dto.user.*;
import team.glhf.nev.entity.User;
import team.glhf.nev.vo.user.UserPageVo;
import team.glhf.nev.vo.user.UserVo;

/**
 * User service interface
 *
 * @author Steveny
 * @since 2023/9/22
 */
public interface UserService extends IService<User> {

    /**
     * 用户登录
     */
    UserLoginRes loginUser(UserLoginReq loginUserDto);

    /**
     * 查询用户详细信息
     */
    UserVo getUser(Long userId);

    /**
     * 查询用户列表
     */
    UserPageVo getUsers(GetUserListReq getUserListReq);

    /**
     * 添加用户
     */
    void addUser(AddUserReq addUserReq);

    /**
     * 修改用户信息
     */
    void updateUser(UpdateUserReq updateDto);

    /**
     * 删除用户
     */
    void deleteUser(UserReq userReq);
}
