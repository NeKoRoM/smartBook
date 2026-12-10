package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class qc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mc2 f157254a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayList f157255b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private sj1<List<v32>> f157256c;

    /* JADX INFO: renamed from: d */
    private int f157257d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qc2$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class C22310a implements sj1<List<? extends v32>> {
        public C22310a() {
        }

        /* JADX INFO: renamed from: a */
        private final void m140037a() {
            sj1 sj1Var = qc2.this.f157256c;
            if (qc2.this.f157257d != 0 || sj1Var == null) {
                return;
            }
            sj1Var.mo135244a(qc2.this.f157255b);
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135243a(@NotNull b42 error) {
            Intrinsics.m151744j(error, "error");
            qc2.this.f157257d--;
            m140037a();
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135244a(List<? extends v32> list) {
            List<? extends v32> wrapperAds = list;
            Intrinsics.m151744j(wrapperAds, "wrapperAds");
            qc2.this.f157257d--;
            qc2.this.f157255b.addAll(wrapperAds);
            m140037a();
        }
    }

    public qc2(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull s52 reportParametersProvider, @NotNull mc2 loader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(loader, "loader");
        this.f157254a = loader;
        this.f157255b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m140036a(@NotNull Context context, @NotNull List<v32> wrapperAds, @NotNull sj1<List<v32>> listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(wrapperAds, "wrapperAds");
        Intrinsics.m151744j(listener, "listener");
        if (wrapperAds.isEmpty()) {
            listener.mo135244a(this.f157255b);
            return;
        }
        this.f157256c = listener;
        for (v32 v32Var : wrapperAds) {
            this.f157257d++;
            this.f157254a.m138841a(context, v32Var, new C22310a());
        }
    }
}
