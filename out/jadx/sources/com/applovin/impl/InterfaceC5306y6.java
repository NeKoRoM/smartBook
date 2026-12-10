package com.applovin.impl;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.y6 */
/* JADX INFO: loaded from: classes13.dex */
public interface InterfaceC5306y6 {

    /* JADX INFO: renamed from: com.applovin.impl.y6$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a extends IOException {

        /* JADX INFO: renamed from: a */
        public final int f60626a;

        public a(Throwable th, int i3) {
            super(th);
            this.f60626a = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo52573a(InterfaceC5343z6.a aVar);

    /* JADX INFO: renamed from: a */
    boolean mo52574a(String str);

    /* JADX INFO: renamed from: b */
    int mo52575b();

    /* JADX INFO: renamed from: b */
    void mo52576b(InterfaceC5343z6.a aVar);

    /* JADX INFO: renamed from: c */
    boolean mo52577c();

    /* JADX INFO: renamed from: d */
    Map mo52578d();

    /* JADX INFO: renamed from: e */
    UUID mo52579e();

    /* JADX INFO: renamed from: f */
    InterfaceC5304y4 mo52580f();

    a getError();
}
