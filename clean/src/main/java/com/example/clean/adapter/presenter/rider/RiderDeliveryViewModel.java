package com.example.clean.adapter.presenter.rider;

public record RiderDeliveryViewModel(
        Long id,
        String orderRef,
        String roadAddress,
        String statusLabel
) {
}
