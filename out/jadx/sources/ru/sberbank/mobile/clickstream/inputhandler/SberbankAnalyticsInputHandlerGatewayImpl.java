package ru.sberbank.mobile.clickstream.inputhandler;

import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsInputHandlerGateway;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnTextInputCallback;
import ru.sberbank.mobile.clickstream.inputhandler.processor.SberbankAnalyticsTextInputHandlerStorage;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public class SberbankAnalyticsInputHandlerGatewayImpl implements SberbankAnalyticsInputHandlerGateway {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsTextInputHandlerStorage f187922a;

    public SberbankAnalyticsInputHandlerGatewayImpl(SberbankAnalyticsTextInputHandlerStorage sberbankAnalyticsTextInputHandlerStorage) {
        this.f187922a = (SberbankAnalyticsTextInputHandlerStorage) Preconditions.m165884a(sberbankAnalyticsTextInputHandlerStorage);
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsInputHandlerGateway
    /* JADX INFO: renamed from: a */
    public void mo165762a(SberbankAnalyticsOnTextInputCallback sberbankAnalyticsOnTextInputCallback) {
        this.f187922a.m165776c(sberbankAnalyticsOnTextInputCallback);
    }
}
