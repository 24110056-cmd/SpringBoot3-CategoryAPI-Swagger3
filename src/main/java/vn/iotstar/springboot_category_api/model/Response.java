package vn.iotstar.springboot_category_api.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Response {
    private Boolean status;
    private String message;
    private Object body;
}
