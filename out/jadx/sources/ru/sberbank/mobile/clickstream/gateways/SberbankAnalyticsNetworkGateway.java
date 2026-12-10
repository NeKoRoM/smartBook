package ru.sberbank.mobile.clickstream.gateways;

import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.network.callbacks.OnEventsSendedCallback;

/* JADX INFO: loaded from: classes6.dex */
public interface SberbankAnalyticsNetworkGateway {
    /* JADX INFO: renamed from: a */
    void mo165765a(OnEventsSendedCallback onEventsSendedCallback);

    /* JADX INFO: renamed from: b */
    void mo165766b(AnalyticsRequestBean analyticsRequestBean);
}
