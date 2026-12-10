package ru.sberbank.mobile.clickstream.meta;

import java.util.Map;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsMetaAndProfileGateway;
import ru.sberbank.mobile.clickstream.meta.callbacks.OnMetaOrProfileChangedCallback;
import ru.sberbank.mobile.clickstream.models.data.reactive.SberbankAnalyticsObservable;
import ru.sberbank.mobile.clickstream.models.data.reactive.SberbankAnalyticsObservableSubscribeCallback;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public class SberbankAnalyticsMetaAndProfileGatewayImpl implements SberbankAnalyticsMetaAndProfileGateway {

    /* JADX INFO: renamed from: a */
    private OnMetaOrProfileChangedCallback f187952a;

    /* JADX INFO: renamed from: b */
    private OnMetaOrProfileChangedCallback f187953b;

    public SberbankAnalyticsMetaAndProfileGatewayImpl(AnalyticsMetaCollector analyticsMetaCollector, AnalyticsProfileCollector analyticsProfileCollector) {
        SberbankAnalyticsObservable sberbankAnalyticsObservable = new SberbankAnalyticsObservable();
        SberbankAnalyticsObservable sberbankAnalyticsObservable2 = new SberbankAnalyticsObservable();
        ((AnalyticsMetaCollector) Preconditions.m165884a(analyticsMetaCollector)).m165798c(sberbankAnalyticsObservable);
        ((AnalyticsProfileCollector) Preconditions.m165884a(analyticsProfileCollector)).m165799a(sberbankAnalyticsObservable2);
        sberbankAnalyticsObservable.m165850a(new SberbankAnalyticsObservableSubscribeCallback() { // from class: j2.b
            @Override // ru.sberbank.mobile.clickstream.models.data.reactive.SberbankAnalyticsObservableSubscribeCallback
            /* JADX INFO: renamed from: a */
            public final void mo150651a(Object obj) {
                this.f175381a.m165802e((Map) obj);
            }
        });
        sberbankAnalyticsObservable2.m165850a(new SberbankAnalyticsObservableSubscribeCallback() { // from class: j2.c
            @Override // ru.sberbank.mobile.clickstream.models.data.reactive.SberbankAnalyticsObservableSubscribeCallback
            /* JADX INFO: renamed from: a */
            public final void mo150651a(Object obj) {
                this.f175382a.m165803f((Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m165802e(Map map) {
        OnMetaOrProfileChangedCallback onMetaOrProfileChangedCallback = this.f187952a;
        if (onMetaOrProfileChangedCallback != null) {
            onMetaOrProfileChangedCallback.mo165795a(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m165803f(Map map) {
        OnMetaOrProfileChangedCallback onMetaOrProfileChangedCallback = this.f187953b;
        if (onMetaOrProfileChangedCallback != null) {
            onMetaOrProfileChangedCallback.mo165795a(map);
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsMetaAndProfileGateway
    /* JADX INFO: renamed from: a */
    public void mo165763a(OnMetaOrProfileChangedCallback onMetaOrProfileChangedCallback) {
        this.f187953b = (OnMetaOrProfileChangedCallback) Preconditions.m165884a(onMetaOrProfileChangedCallback);
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsMetaAndProfileGateway
    /* JADX INFO: renamed from: b */
    public void mo165764b(OnMetaOrProfileChangedCallback onMetaOrProfileChangedCallback) {
        this.f187952a = (OnMetaOrProfileChangedCallback) Preconditions.m165884a(onMetaOrProfileChangedCallback);
    }
}
