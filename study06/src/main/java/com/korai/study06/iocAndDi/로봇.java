package com.korai.study06.iocAndDi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class 로봇 {
    //로봇이 무기를 의존
    //로봇이 공격할려면 무기가 필요함 ->
    private 무기 w = new 칼();

    public 로봇(무기 w) {
        this.w = w;
    }

    public void 공격() {
        w.무기사용();
    }


}
