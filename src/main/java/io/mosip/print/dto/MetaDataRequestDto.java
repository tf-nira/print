package io.mosip.print.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class MetaDataRequestDto {

    private String id;
    private String source;
    private String process;
    private Boolean bypassCache;
}
