package com.example.clean.usecase.create;

// Input Boundary: Controller가 UseCase를 부를 때 쓰는 계약.
// Controller는 이 인터페이스만 안다 — 구현체(Interactor)와 디커플.
public interface CreateDeliveryUseCase {
    void execute(CreateDeliveryRequestModel request);
}
