package com.centaline.hdc.entity.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
public class PagingResult<T> implements Serializable {
    public PagingResult(Integer resultNo,String message,List<T> ts){
        this.resultNo=resultNo;
        this.message=message;
        this.Data=ts;
    }

    public PagingResult(PagingResult pagingResult){
        this.resultNo=pagingResult.getResultNo();
        this.message=pagingResult.getMessage();
        this.Data=pagingResult.getData();
    }


    private Integer TotalCount ;

    private List<T> Data ;

    private Integer resultNo=0;

    private String message;

    public static PagingResult Fail(String message){
        return new PagingResult(-1,message,null);
    }

    public static <T> PagingResult<T> Success(List<T> ts ){
        return new PagingResult<T>(0,"",ts);
    }

    public static PagingResult Fail(PagingResult pagingResult){
        return new PagingResult(pagingResult);
    }

}
