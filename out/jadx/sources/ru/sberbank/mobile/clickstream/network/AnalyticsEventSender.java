package ru.sberbank.mobile.clickstream.network;

/* JADX INFO: loaded from: classes11.dex */
public interface AnalyticsEventSender {

    public interface OnEventSentListener {
        /* JADX INFO: renamed from: a */
        void mo165854a(ISberbankAnalyticsNetworkResult iSberbankAnalyticsNetworkResult);
    }

    /* JADX INFO: renamed from: a */
    void mo165852a(SberbankAnalyticsRequest sberbankAnalyticsRequest);

    /* JADX INFO: renamed from: b */
    void mo165853b(OnEventSentListener onEventSentListener);
}
