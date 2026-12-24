package com.fuib.rutherford.dto;

import java.util.List;

public record ResponseWrapperDto<T>(String Result,
                                    Object data,
                                    long count) {

    public ResponseWrapperDto(List<T> data) {
        this("OK", data, data.size());
    }
    public ResponseWrapperDto(T data) {
        this("OK", data, 1);
    }

}

