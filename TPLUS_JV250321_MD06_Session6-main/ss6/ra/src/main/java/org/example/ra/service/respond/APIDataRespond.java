package org.example.ra.service.respond;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class APIDataRespond<T> {
    private Boolean success;
    private String message;
    private T data;
    private String errors;
    private HttpStatus status;
}
