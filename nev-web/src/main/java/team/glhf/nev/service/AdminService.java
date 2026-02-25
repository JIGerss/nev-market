package team.glhf.nev.service;

import team.glhf.nev.dto.StatisticQueryReq;
import team.glhf.nev.dto.user.AdminLoginReq;
import team.glhf.nev.dto.user.AdminLoginRes;
import team.glhf.nev.vo.StatisticVo;

/**
 * @author Steveny
 * @since 2026/1/19
 */
public interface AdminService {

    /**
     * 管理员登录
     */
    AdminLoginRes loginAdmin(AdminLoginReq loginAdminDto);

    StatisticVo getStatisticAnalysis(StatisticQueryReq queryDTO);
}
