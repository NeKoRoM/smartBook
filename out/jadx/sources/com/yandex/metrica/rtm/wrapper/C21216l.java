package com.yandex.metrica.rtm.wrapper;

import android.content.Context;
import android.os.Bundle;
import com.yandex.metrica.rtm.service.EventToReporterProxy;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.rtm.wrapper.l */
/* JADX INFO: loaded from: classes8.dex */
public class C21216l implements InterfaceC21210f {

    /* JADX INFO: renamed from: a */
    private final EventToReporterProxy f149493a;

    C21216l(EventToReporterProxy eventToReporterProxy) {
        this.f149493a = eventToReporterProxy;
    }

    public C21216l(InterfaceC21213i interfaceC21213i, Context context, Executor executor, InterfaceC21214j interfaceC21214j) {
        this(new EventToReporterProxy(new C21205a(interfaceC21213i), context, executor, new C21207c(interfaceC21214j)));
    }

    @Override // com.yandex.metrica.rtm.wrapper.InterfaceC21210f
    public void reportData(Bundle bundle) {
        try {
            this.f149493a.reportData(bundle);
        } catch (Throwable unused) {
        }
    }
}
