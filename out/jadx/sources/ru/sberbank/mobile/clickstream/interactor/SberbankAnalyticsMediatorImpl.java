package ru.sberbank.mobile.clickstream.interactor;

import android.util.Log;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsInputHandlerGateway;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsMetaAndProfileGateway;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsNetworkGateway;
import ru.sberbank.mobile.clickstream.handler.ITimerHandler;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnTextInputCallback;
import ru.sberbank.mobile.clickstream.meta.callbacks.OnMetaOrProfileChangedCallback;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.models.data.SberbankAnalyticsEntity;
import ru.sberbank.mobile.clickstream.models.data.SberbankAnalyticsEvent;
import ru.sberbank.mobile.clickstream.models.data.callbacks.ReadyToSendToNetworkCallback;
import ru.sberbank.mobile.clickstream.network.callbacks.OnEventsSendedCallback;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public class SberbankAnalyticsMediatorImpl implements SberbankAnalyticsMediator {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsEntity f187937a;

    /* JADX INFO: renamed from: b */
    private final SberbankAnalyticsNetworkGateway f187938b;

    /* JADX INFO: renamed from: c */
    private final SberbankAnalyticsDBGateway f187939c;

    /* JADX INFO: renamed from: d */
    private final SberbankAnalyticsMetaAndProfileGateway f187940d;

    /* JADX INFO: renamed from: e */
    private final SberbankAnalyticsInputHandlerGateway f187941e;

    /* JADX INFO: renamed from: f */
    private final SberbankAnalyticsConfigurator f187942f;

    /* JADX INFO: renamed from: g */
    private final ITimerHandler f187943g;

    private class OnEventsSendedCallbackImpl implements OnEventsSendedCallback {
        private OnEventsSendedCallbackImpl() {
        }

        @Override // ru.sberbank.mobile.clickstream.network.callbacks.OnEventsSendedCallback
        /* JADX INFO: renamed from: a */
        public void mo165791a(AnalyticsRequestBean analyticsRequestBean) {
            List listM165882f = CollectionUtils.m165882f(analyticsRequestBean.getData(), new C26088d());
            Log.d("ClickstreamMediator", "Сбой отправки событий: " + listM165882f);
            SberbankAnalyticsMediatorImpl.this.f187939c.mo165651a(listM165882f);
        }

        @Override // ru.sberbank.mobile.clickstream.network.callbacks.OnEventsSendedCallback
        /* JADX INFO: renamed from: b */
        public void mo165792b(AnalyticsRequestBean analyticsRequestBean) {
            List listM165882f = CollectionUtils.m165882f(analyticsRequestBean.getData(), new C26088d());
            Log.d("ClickstreamMediator", "Успешная отправка событий: " + listM165882f);
            SberbankAnalyticsMediatorImpl.this.f187939c.mo165656f(listM165882f);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class ReadyToSendToNetworkCallbackImpl implements ReadyToSendToNetworkCallback {
        private ReadyToSendToNetworkCallbackImpl() {
        }

        @Override // ru.sberbank.mobile.clickstream.models.data.callbacks.ReadyToSendToNetworkCallback
        /* JADX INFO: renamed from: a */
        public synchronized void mo165793a(AnalyticsRequestBean analyticsRequestBean) {
            SberbankAnalyticsMediatorImpl.this.m165788l(analyticsRequestBean);
        }

        @Override // ru.sberbank.mobile.clickstream.models.data.callbacks.ReadyToSendToNetworkCallback
        /* JADX INFO: renamed from: b */
        public synchronized void mo165794b(AnalyticsRequestBean analyticsRequestBean) {
            try {
                if (analyticsRequestBean != null) {
                    List listM165882f = CollectionUtils.m165882f(analyticsRequestBean.getData(), new C26088d());
                    if (listM165882f.size() < SberbankAnalyticsMediatorImpl.this.f187942f.mo165613i()) {
                        List listMo165654d = SberbankAnalyticsMediatorImpl.this.f187939c.mo165654d(listM165882f, SberbankAnalyticsMediatorImpl.this.f187942f.mo165613i() - listM165882f.size());
                        if (CollectionUtils.m165879c(listMo165654d)) {
                            analyticsRequestBean.getData().addAll(listMo165654d);
                        }
                    }
                    SberbankAnalyticsMediatorImpl.this.m165788l(analyticsRequestBean);
                } else {
                    SberbankAnalyticsMediatorImpl.this.m165787k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SberbankAnalyticsMediatorImpl(SberbankAnalyticsNetworkGateway sberbankAnalyticsNetworkGateway, SberbankAnalyticsDBGateway sberbankAnalyticsDBGateway, SberbankAnalyticsMetaAndProfileGateway sberbankAnalyticsMetaAndProfileGateway, SberbankAnalyticsInputHandlerGateway sberbankAnalyticsInputHandlerGateway, SberbankAnalyticsEntity sberbankAnalyticsEntity, SberbankAnalyticsConfigurator sberbankAnalyticsConfigurator, ITimerHandler iTimerHandler) {
        this.f187938b = (SberbankAnalyticsNetworkGateway) Preconditions.m165884a(sberbankAnalyticsNetworkGateway);
        this.f187939c = (SberbankAnalyticsDBGateway) Preconditions.m165884a(sberbankAnalyticsDBGateway);
        this.f187940d = (SberbankAnalyticsMetaAndProfileGateway) Preconditions.m165884a(sberbankAnalyticsMetaAndProfileGateway);
        this.f187941e = (SberbankAnalyticsInputHandlerGateway) Preconditions.m165884a(sberbankAnalyticsInputHandlerGateway);
        this.f187937a = (SberbankAnalyticsEntity) Preconditions.m165884a(sberbankAnalyticsEntity);
        this.f187942f = (SberbankAnalyticsConfigurator) Preconditions.m165884a(sberbankAnalyticsConfigurator);
        this.f187943g = (ITimerHandler) Preconditions.m165884a(iTimerHandler);
        m165789m();
        m165786j();
        m165790n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m165784h(Map map) {
        this.f187939c.mo165659i(this.f187937a.m165830b(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m165785i(Map map) {
        this.f187939c.mo165657g(this.f187937a.m165831d(map));
    }

    /* JADX INFO: renamed from: j */
    private void m165786j() {
        Map mapMo165660j = this.f187939c.mo165660j(this.f187942f.mo165610f());
        if (CollectionUtils.m165880d(mapMo165660j)) {
            this.f187937a.m165831d(mapMo165660j);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -this.f187942f.mo165612h());
        this.f187939c.mo165652b(calendar.getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m165787k() {
        AnalyticsRequestBean analyticsRequestBeanMo165658h = this.f187939c.mo165658h(this.f187942f.mo165613i());
        if (analyticsRequestBeanMo165658h == null) {
            m165790n();
            return;
        }
        Log.d("ClickstreamMediator", "События подготовленны для повторной отправки: " + CollectionUtils.m165882f(analyticsRequestBeanMo165658h.getData(), new C26088d()));
        this.f187937a.m165832j(analyticsRequestBeanMo165658h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m165788l(AnalyticsRequestBean analyticsRequestBean) {
        if (analyticsRequestBean != null) {
            this.f187939c.mo165653c(CollectionUtils.m165882f(analyticsRequestBean.getData(), new C26088d()));
            this.f187938b.mo165766b(analyticsRequestBean);
        }
        m165790n();
    }

    /* JADX INFO: renamed from: m */
    private void m165789m() {
        this.f187940d.mo165764b(new OnMetaOrProfileChangedCallback() { // from class: ru.sberbank.mobile.clickstream.interactor.a
            @Override // ru.sberbank.mobile.clickstream.meta.callbacks.OnMetaOrProfileChangedCallback
            /* JADX INFO: renamed from: a */
            public final void mo165795a(Map map) {
                this.f187946a.m165784h(map);
            }
        });
        this.f187940d.mo165763a(new OnMetaOrProfileChangedCallback() { // from class: ru.sberbank.mobile.clickstream.interactor.b
            @Override // ru.sberbank.mobile.clickstream.meta.callbacks.OnMetaOrProfileChangedCallback
            /* JADX INFO: renamed from: a */
            public final void mo165795a(Map map) {
                this.f187947a.m165785i(map);
            }
        });
        this.f187937a.m165834l(new ReadyToSendToNetworkCallbackImpl());
        SberbankAnalyticsInputHandlerGateway sberbankAnalyticsInputHandlerGateway = this.f187941e;
        final SberbankAnalyticsEntity sberbankAnalyticsEntity = this.f187937a;
        sberbankAnalyticsEntity.getClass();
        sberbankAnalyticsInputHandlerGateway.mo165762a(new SberbankAnalyticsOnTextInputCallback() { // from class: ru.sberbank.mobile.clickstream.interactor.c
            @Override // ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnTextInputCallback
            /* JADX INFO: renamed from: a */
            public final void mo165771a(AnalyticsData analyticsData) {
                sberbankAnalyticsEntity.m165829a(analyticsData);
            }
        });
        this.f187938b.mo165765a(new OnEventsSendedCallbackImpl());
    }

    /* JADX INFO: renamed from: n */
    private void m165790n() {
        this.f187943g.mo165767b();
    }

    @Override // ru.sberbank.mobile.clickstream.interactor.SberbankAnalyticsMediator
    /* JADX INFO: renamed from: a */
    public void mo165777a(SberbankAnalyticsEvent sberbankAnalyticsEvent) {
        AnalyticsData analyticsDataM165837b = sberbankAnalyticsEvent.m165837b();
        analyticsDataM165837b.m165817p(this.f187939c.mo165655e(analyticsDataM165837b));
        this.f187937a.m165829a(analyticsDataM165837b);
    }
}
