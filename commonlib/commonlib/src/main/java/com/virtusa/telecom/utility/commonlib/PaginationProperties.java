package com.virtusa.telecom.utility.commonlib;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@ConfigurationProperties(prefix = "app.pagination")
@Getter
@Setter
public class PaginationProperties {

    private int defaultSize;
    private int maxSize;
    private SortConfig defaultSort;

    @Getter
    @Setter
    public static class SortConfig {
        private String field;
        private String direction;
    }
}
