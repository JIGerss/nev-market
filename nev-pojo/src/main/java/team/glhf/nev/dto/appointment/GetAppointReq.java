package team.glhf.nev.dto.appointment;

import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
public class GetAppointReq implements Serializable {

    @Positive(message = "param cannot be negative or zero")
    private Integer page;

    @Positive(message = "param cannot be negative or zero")
    private Integer pageSize;

    // 通过无参构造函数可以在Spring填充字段前设定默认值
    public GetAppointReq() {
        this.page = 1;
        this.pageSize = 10;
    }

    @Serial
    private static final long serialVersionUID = 1919081114514233L;

}
