package com.ms.backend.data;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EmailDetailsFormat {
    private String to;
    private String msgBody;
    private String subject;
    private String attachment;
}
