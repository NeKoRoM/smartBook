package com.yandex.metrica.impl.p356ob;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.AppMetricaDeviceIDListener;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d1 */
/* JADX INFO: loaded from: classes12.dex */
public interface InterfaceC20578d1 extends InterfaceC21091w1, ResultReceiverC20847n0.a, InterfaceC20443Y0 {
    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: a */
    InterfaceC20393W0 mo130965a(@NonNull C19817i c19817i);

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: a */
    String mo130966a();

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo130967a(@NonNull AppMetricaDeviceIDListener appMetricaDeviceIDListener);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo130968a(DeferredDeeplinkListener deferredDeeplinkListener);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo130969a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo130970a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo130971a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull C21199l c21199l);

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: c */
    String mo130972c();

    @WorkerThread
    /* JADX INFO: renamed from: c */
    void mo130973c(@NonNull C19817i c19817i);

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: d */
    C21010t1 mo130974d();
}
