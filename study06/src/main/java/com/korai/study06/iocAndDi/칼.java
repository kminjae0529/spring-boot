package com.korai.study06.iocAndDi;

public class 칼 implements 무기{

    @Override
    public void 무기사용() {
        System.out.println("칼 무기사용을 하셨습니다");
    }

    @Override
    public void 무기수리() {
        System.out.println("칼 무기수리를 하셨습니");
    }
}
