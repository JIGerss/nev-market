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
public class AddUserReq implements Serializable {

    @Pattern(regexp = "^(?:0|86|\\+?86)?1[3-9]\\d{9}$", message = "please enter the right phone number")
    private String phone;

    private String password;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;

}
