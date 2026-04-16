package com.example.clean.usecase.create;

import com.example.clean.usecase.DeliveryResponseModel;

// Output Boundary: UseCase가 결과를 "밖으로" 보낼 때 쓰는 계약.
// 구현체는 Presenter가 맡는다. 덕분에 UseCase는 HTTP Response를 모르고,
// ViewModel 포맷도 모른다. 순수 결과(ResponseModel)만 출력한다.
public interface CreateDeliveryOutputBoundary {
    void present(DeliveryResponseModel response);
}
