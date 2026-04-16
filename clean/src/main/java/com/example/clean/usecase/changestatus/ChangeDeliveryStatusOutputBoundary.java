package com.example.clean.usecase.changestatus;

import com.example.clean.usecase.DeliveryResponseModel;

public interface ChangeDeliveryStatusOutputBoundary {
    void present(DeliveryResponseModel response);
    void notFound(Long id);
}
