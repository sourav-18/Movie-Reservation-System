package com.ms.backend.dtos.request;

import com.ms.backend.data.ConstantData;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Range;

@Getter
@Setter
public class PageLimitSortDto {

    @Min(ConstantData.PAGINATION_DEFAULT_PAGE)
    @Positive
    private Integer page= ConstantData.PAGINATION_DEFAULT_PAGE;

    @Min(ConstantData.PAGINATION_DEFAULT_MINIMUM_PAGE_SIZE_LIMIT)
    @Max(ConstantData.PAGINATION_DEFAULT_MAXIMUM_PAGE_SIZE_LIMIT)
    @Positive
    private Integer limit=ConstantData.PAGINATION_DEFAULT_PAGE_SIZE;

    @Positive
    @Range(min = 1 ,max = 2 ,message = "sort should be 1 or 2")
    private Integer sort=ConstantData.DEFAULT_SORT;
}
