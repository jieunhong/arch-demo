package com.example.clean.usecase.get;

// 채널별 Presenter를 인자로 받는 Get 유스케이스.
// Interactor 내부 로직은 "도메인 -> ResponseModel -> boundary.present" 로 동일하지만,
// 어떤 boundary(=어느 채널의 Presenter)에 실어 보낼지는 호출 측에서 정한다.
// 이렇게 두면 UseCase는 표현을 전혀 모르고, Presenter만 채널 수만큼 추가하면 된다.
public interface GetDeliveryByChannelUseCase {
    void execute(Long id, ChannelGetDeliveryOutputBoundary outputBoundary);
}
