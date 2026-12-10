package com.yandex.metrica.rtm.wrapper;

import com.yandex.metrica.rtm.client.DataSender;
import com.yandex.metrica.rtm.client.ReporterDescriptor;

/* JADX INFO: renamed from: com.yandex.metrica.rtm.wrapper.g */
/* JADX INFO: loaded from: classes2.dex */
public class C21211g implements InterfaceC21208d {

    /* JADX INFO: renamed from: a */
    private final DataSender f149491a;

    C21211g(C21206b c21206b) {
        this.f149491a = c21206b.m133638a();
    }

    public C21211g(InterfaceC21215k interfaceC21215k, String str, boolean z2) {
        this(new C21206b(new DataSender(new C21217m(interfaceC21215k), new ReporterDescriptor(str, z2))));
    }
}
