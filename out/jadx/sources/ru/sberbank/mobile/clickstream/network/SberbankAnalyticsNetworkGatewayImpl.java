package ru.sberbank.mobile.clickstream.network;

import android.util.Log;
import ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsNetworkGateway;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.network.callbacks.OnEventsSendedCallback;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public class SberbankAnalyticsNetworkGatewayImpl implements SberbankAnalyticsNetworkGateway {

    /* JADX INFO: renamed from: a */
    private final AnalyticsEventSender f187998a;

    /* JADX INFO: renamed from: b */
    private OnEventsSendedCallback f187999b;

    /* JADX INFO: renamed from: c */
    private String f188000c;

    public SberbankAnalyticsNetworkGatewayImpl(SberbankAnalyticsConfigurator sberbankAnalyticsConfigurator) {
        this.f187998a = (AnalyticsEventSender) Preconditions.m165884a(sberbankAnalyticsConfigurator.mo165605a());
        this.f188000c = (String) Preconditions.m165884a(sberbankAnalyticsConfigurator.mo165606b());
        m165863e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m165862d(ISberbankAnalyticsNetworkResult iSberbankAnalyticsNetworkResult) {
        Log.d("ClickstreamNetwork", "Current thread is:" + Thread.currentThread());
        if (this.f187999b != null) {
            AnalyticsRequestBean analyticsRequestBeanMo165857b = iSberbankAnalyticsNetworkResult.mo165857b();
            if (iSberbankAnalyticsNetworkResult.mo165856a()) {
                this.f187999b.mo165792b(analyticsRequestBeanMo165857b);
            } else {
                this.f187999b.mo165791a(analyticsRequestBeanMo165857b);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m165863e() {
        this.f187998a.mo165853b(new AnalyticsEventSender.OnEventSentListener() { // from class: ru.sberbank.mobile.clickstream.network.b
            @Override // ru.sberbank.mobile.clickstream.network.AnalyticsEventSender.OnEventSentListener
            /* JADX INFO: renamed from: a */
            public final void mo165854a(ISberbankAnalyticsNetworkResult iSberbankAnalyticsNetworkResult) {
                this.f188014a.m165862d(iSberbankAnalyticsNetworkResult);
            }
        });
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsNetworkGateway
    /* JADX INFO: renamed from: a */
    public void mo165765a(OnEventsSendedCallback onEventsSendedCallback) {
        this.f187999b = onEventsSendedCallback;
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsNetworkGateway
    /* JADX INFO: renamed from: b */
    public void mo165766b(AnalyticsRequestBean analyticsRequestBean) {
        SberbankAnalyticsRequest.Builder builder = new SberbankAnalyticsRequest.Builder(this.f188000c);
        builder.m165872b(analyticsRequestBean);
        this.f187998a.mo165852a(builder.m165871a());
    }
}
