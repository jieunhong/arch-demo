package com.example.clean.usecase.get;

import com.example.clean.usecase.DeliveryResponseModel;

import java.util.List;

public interface GetDeliveryOutputBoundary {
    void presentOne(DeliveryResponseModel response);
    void presentAll(List<DeliveryResponseModel> responses);
    void notFound(Long id);
}
