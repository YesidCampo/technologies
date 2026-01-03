package co.com.talentpool.routereactive.api.dtos.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaseResponse<T> {
    private int status;
    private String message;
    private String path;
    private LocalDateTime timestamp;
    private T data;
}
