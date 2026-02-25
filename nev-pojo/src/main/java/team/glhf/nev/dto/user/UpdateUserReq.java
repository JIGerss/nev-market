package team.glhf.nev.dto.user;

import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
@Builder
public class UpdateUserReq implements Serializable {

    private Long userId;

    @Pattern(regexp = "^(?:0|86|\\+?86)?1[3-9]\\d{9}$", message = "please enter the right phone number")
    private String phone;

    @Pattern(regexp = "^\\d{17}[\\dXx]$", message = "please enter the right identification number")
    private String identification;

    @Pattern(regexp = "^.{0,128}$", message = "param cannot be longer than 128 characters")
    private String userName;

    @Pattern(regexp = "^.{0,255}$", message = "param cannot be longer than 255 characters")
    private String address;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;

}
