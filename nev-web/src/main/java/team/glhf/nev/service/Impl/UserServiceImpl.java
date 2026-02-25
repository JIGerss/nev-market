package team.glhf.nev.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import team.glhf.nev.dto.user.*;
import team.glhf.nev.entity.User;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.exception.UserException;
import team.glhf.nev.mapper.UserMapper;
import team.glhf.nev.service.UserService;
import team.glhf.nev.utils.JwtUtil;
import team.glhf.nev.utils.NevUtil;
import team.glhf.nev.vo.user.UserPageVo;
import team.glhf.nev.vo.user.UserVo;

import java.util.List;

/**
 * @author Steveny
 * @since 2023/9/22
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public UserLoginRes loginUser(UserLoginReq loginUserDto) {
        User user = getOne(Wrappers.lambdaQuery(User.class)
                .eq(User::getPhone, loginUserDto.getPhone().trim())
                .eq(User::getPassword, loginUserDto.getPassword().trim())
        );
        // if user is NOT exist in the database
        if (null == user) {
            throw new UserException(HttpCodeEnum.ACCOUNT_PASSWORD_ERROR);
        }
        return UserLoginRes.builder()
                .token(JwtUtil.genToken(user.getUserId(), UserTypeEnum.NORMAL))
                .build();
    }

    @Override
    public UserPageVo getUsers(GetUserListReq getUserListReq) {
        IPage<User> iPage = new Page<>(getUserListReq.getPage(), getUserListReq.getPageSize());
        List<User> users = page(iPage, Wrappers.lambdaQuery(User.class)
                .orderByDesc(User::getCreateTime)
        ).getRecords();
        List<UserVo> userVos = BeanUtil.copyToList(users, UserVo.class);
        return UserPageVo.builder()
                .users(userVos)
                .total((int) iPage.getPages())
                .count((int) iPage.getTotal())
                .build();
    }

    @Override
    public void addUser(AddUserReq addUserReq) {
        if (null != getOne(Wrappers.lambdaQuery(User.class).eq(User::getPhone, addUserReq.getPhone()))) {
            throw new UserException(HttpCodeEnum.USER_REGISTERED);
        }
        User user = BeanUtil.copyProperties(addUserReq, User.class);
        user.setUserName(addUserReq.getPhone());
        user.setPreference(NevUtil.genPreference());
        save(user);
    }

    @Override
    public UserVo getUser(Long userId) {
        User user = getById(userId);
        if (null == user) {
            throw new UserException(HttpCodeEnum.ACCOUNT_NOT_FOUND);
        }
        return BeanUtil.copyProperties(user, UserVo.class);
    }

    @Override
    public void updateUser(UpdateUserReq updateDto) {
        if (null == getById(updateDto.getUserId())) {
            throw new UserException(HttpCodeEnum.ACCOUNT_NOT_FOUND);
        }
        if (null != getOne(Wrappers.lambdaQuery(User.class).eq(User::getPhone, updateDto.getPhone()))) {
            throw new UserException(HttpCodeEnum.USER_REGISTERED);
        }
        updateById(User.builder()
                .userId(updateDto.getUserId())
                .userName(updateDto.getUserName())
                .phone(updateDto.getPhone())
                .address(updateDto.getAddress())
                .identification(updateDto.getIdentification())
                .build()
        );
    }

    @Override
    public void deleteUser(UserReq userReq) {
        if (null == getById(userReq.getUserId())) {
            throw new UserException(HttpCodeEnum.ACCOUNT_NOT_FOUND);
        }
        removeById(userReq.getUserId());
        // TODO: 一并删除所有关系表
    }
}
