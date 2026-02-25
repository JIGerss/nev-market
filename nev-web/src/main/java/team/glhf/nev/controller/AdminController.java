package team.glhf.nev.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.dto.StatisticQueryReq;
import team.glhf.nev.dto.user.AdminLoginReq;
import team.glhf.nev.dto.user.AdminLoginRes;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.result.Result;
import team.glhf.nev.service.AdminService;
import team.glhf.nev.vo.StatisticVo;

/**
 * Admin controller for web application
 *
 * @author Steveny
 * @since 2026/1/19
 */
@RestController
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/admin/login")
    public Result<AdminLoginRes> loginAdmin(@RequestBody @Validated AdminLoginReq adminLoginReq) {
        return Result.okResult(adminService.loginAdmin(adminLoginReq));
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @PostMapping("/analysis")
    public Result<StatisticVo> getStatisticAnalysis(@Validated @RequestBody StatisticQueryReq queryDTO) {
        StatisticVo result = adminService.getStatisticAnalysis(queryDTO);
        return Result.okResult(result);
    }
}
