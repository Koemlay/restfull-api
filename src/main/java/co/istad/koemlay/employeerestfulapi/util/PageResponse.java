package co.istad.koemlay.employeerestfulapi.util;

import lombok.Builder;

import java.util.List;

@Builder
public record PageResponse<T>(

        List<T> content,

        long pageNumber,

        long size,

        long totalElement,

        long totalPages

) {
}
