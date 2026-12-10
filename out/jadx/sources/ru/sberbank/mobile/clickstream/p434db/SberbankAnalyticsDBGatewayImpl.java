package ru.sberbank.mobile.clickstream.p434db;

import android.util.Log;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import ru.sberbank.mobile.clickstream.AppMetricaDataSender;
import ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.p434db.SberbankAnalyticsDBGatewayImpl;
import ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDBInteractor;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes12.dex */
public class SberbankAnalyticsDBGatewayImpl implements SberbankAnalyticsDBGateway {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsDBInteractor f187873a;

    /* JADX INFO: renamed from: b */
    private final ExecutorService f187874b = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: h2.e
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return SberbankAnalyticsDBGatewayImpl.m165630B(runnable);
        }
    });

    /* JADX INFO: renamed from: c */
    private final AppMetricaDataSender f187875c;

    public SberbankAnalyticsDBGatewayImpl(SberbankAnalyticsDBInteractor sberbankAnalyticsDBInteractor, AppMetricaDataSender appMetricaDataSender) {
        this.f187873a = (SberbankAnalyticsDBInteractor) Preconditions.m165884a(sberbankAnalyticsDBInteractor);
        this.f187875c = (AppMetricaDataSender) Preconditions.m165884a(appMetricaDataSender);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void m165629A(List list) {
        Log.d("ClickstreamDBGateway", "Текущий поток: " + Thread.currentThread());
        this.f187873a.mo165664c(list);
        Log.d("ClickstreamDBGateway", "Событиям " + list + " установлен статус текущей отправки");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static /* synthetic */ Thread m165630B(Runnable runnable) {
        return new Thread(runnable, "Analytics DB Worker");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void m165631C(Date date) {
        this.f187873a.mo165663b(date);
        Log.d("ClickstreamDBGateway", "БД подготовлена к работе");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public /* synthetic */ Long m165632D(AnalyticsData analyticsData) {
        return Long.valueOf(this.f187873a.mo165672k(analyticsData));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void m165633E(Map map) {
        this.f187873a.mo165666e(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public /* synthetic */ void m165634F(Map map) {
        this.f187873a.mo165669h(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void m165646v(List list) {
        Log.d("ClickstreamDBGateway", "Текущий поток: " + Thread.currentThread());
        this.f187873a.mo165670i(list);
        Log.d("ClickstreamDBGateway", "События " + list + " успешно удалены из БД");
        this.f187875c.m165597a(true, list.size(), this.f187873a.mo165671j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ List m165647w(List list, int i3) {
        return this.f187873a.mo165665d(list, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public /* synthetic */ AnalyticsRequestBean m165648x(int i3) {
        return this.f187873a.mo165667f(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public /* synthetic */ Map m165649y(List list) {
        return this.f187873a.mo165668g(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public /* synthetic */ void m165650z(List list) {
        Log.d("ClickstreamDBGateway", "Текущий поток: " + Thread.currentThread());
        this.f187873a.mo165662a(list);
        Log.d("ClickstreamDBGateway", "У событий " + list + " снят статус текущей отправки");
        this.f187875c.m165597a(false, list.size(), this.f187873a.mo165671j());
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: a */
    public void mo165651a(final List list) {
        if (CollectionUtils.m165879c(list)) {
            this.f187874b.execute(new Runnable() { // from class: h2.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f162521b.m165650z(list);
                }
            });
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: b */
    public void mo165652b(final Date date) {
        this.f187874b.execute(new Runnable() { // from class: h2.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f162528b.m165631C(date);
            }
        });
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: c */
    public void mo165653c(final List list) {
        if (CollectionUtils.m165879c(list)) {
            this.f187874b.execute(new Runnable() { // from class: h2.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f162532b.m165629A(list);
                }
            });
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: d */
    public List mo165654d(final List list, final int i3) {
        try {
            return (List) this.f187874b.submit(new Callable() { // from class: h2.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f162525b.m165647w(list, i3);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: e */
    public long mo165655e(final AnalyticsData analyticsData) {
        try {
            return ((Long) this.f187874b.submit(new Callable() { // from class: h2.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f162519b.m165632D(analyticsData);
                }
            }).get()).longValue();
        } catch (InterruptedException | ExecutionException e3) {
            e3.printStackTrace();
            return 0L;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: f */
    public void mo165656f(final List list) {
        if (CollectionUtils.m165879c(list)) {
            this.f187874b.execute(new Runnable() { // from class: h2.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f162538b.m165646v(list);
                }
            });
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: g */
    public void mo165657g(final Map map) {
        this.f187874b.execute(new Runnable() { // from class: h2.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f162534b.m165634F(map);
            }
        });
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: h */
    public AnalyticsRequestBean mo165658h(final int i3) {
        try {
            return (AnalyticsRequestBean) this.f187874b.submit(new Callable() { // from class: h2.j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f162536b.m165648x(i3);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: i */
    public void mo165659i(final Map map) {
        this.f187874b.execute(new Runnable() { // from class: h2.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f162530b.m165633E(map);
            }
        });
    }

    @Override // ru.sberbank.mobile.clickstream.gateways.SberbankAnalyticsDBGateway
    /* JADX INFO: renamed from: j */
    public Map mo165660j(final List list) {
        if (CollectionUtils.m165879c(list)) {
            try {
                return (Map) this.f187874b.submit(new Callable() { // from class: h2.c
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f162523b.m165649y(list);
                    }
                }).get();
            } catch (InterruptedException | ExecutionException e3) {
                e3.printStackTrace();
            }
        }
        return null;
    }
}
