package team.glhf.nev.enumeration;

/**
 * Http Errors
 *
 * @author Steveny
 * @since 2023/6/24
 */
public enum HttpCodeEnum {
    // Success ==> 200
    SUCCESS(200, "操作成功"),

    // Timeout ==> 400
    TIME_OUT(400, "系统超时"),

    // Login Error ==> 1~50
    NEED_LOGIN_AFTER(1, "需要登录后操作"),
    LOGIN_PASSWORD_ERROR(2, "密码错误"),
    ACCOUNT_NOT_FOUND(3, "账号不存在"),
    ACCOUNT_DISABLED(4, "账号被禁用"),
    NUMBER_CODE_NOT_EQUAL(4, "验证码不匹配"),
    NUMBER_CODE_NOT_EXIST(5, "请先发送验证码"),
    ACCOUNT_PASSWORD_ERROR(6, "账号或密码错误"),

    // Token ==> 50~100
    TOKEN_INVALID(50, "无效的TOKEN"),
    TOKEN_REQUIRE(51, "TOKEN是必须的"),
    TOKEN_EXPIRED_TIME(52, "TOKEN已过期"),
    TOKEN_ALGORITHM_SIGNATURE_INVALID(53, "TOKEN的算法或签名不对"),
    TOKEN_CANT_EMPTY(54, "TOKEN不能为空"),

    // Sign Verification ==> 100~120
    SIGN_INVALID(100, "无效的SIGN"),
    SIG_TIMEOUT(101, "SIGN已过期"),

    // Args Error ==> 500~1000
    PARAM_REQUIRE(500, "缺少参数"),
    PARAM_INVALID(501, "无效参数"),
    PARAM_IMAGE_FORMAT_ERROR(502, "图片格式有误"),
    INVALID_ID(503, "该ID查无数据"),
    SERVER_ERROR(503, "服务器内部错误"),
    SERVER_BUSY(504, "服务器繁忙"),
    USER_NOT_REGISTERED(505, "用户未注册"),
    USER_REGISTERED(506, "用户已注册"),
    REQUEST_ERROR(507, "请求出错"),

    // Data Error ==> 1000~2000
    RIGHT_ERROR(1000, "您无使用该功能的权限"),
    DATA_ERROR(1001, "数据操作失败"),
    DATA_NOT_EXIST(1002, "数据不存在"),
    GOODS_NOT_ENOUGH(1003, "库存不足"),
    NOT_MY_DATA_ERROR(1004, "不能访问别人的数据");

    private final Integer code;
    private final String message;

    HttpCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
