package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class mh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jh0 f155526a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mh0$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC22070a {
        /* JADX INFO: renamed from: a */
        void mo137487a(@NotNull ArrayList arrayList);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mh0$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C22071b implements sj1<C22577uq> {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22070a f155527a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final AtomicInteger f155528b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final ArrayList f155529c;

        public C22071b(@NotNull InterfaceC22070a instreamAdBreaksLoadListener, @NotNull AtomicInteger instreamAdCounter) {
            Intrinsics.m151744j(instreamAdBreaksLoadListener, "instreamAdBreaksLoadListener");
            Intrinsics.m151744j(instreamAdCounter, "instreamAdCounter");
            this.f155527a = instreamAdBreaksLoadListener;
            this.f155528b = instreamAdCounter;
            this.f155529c = new ArrayList();
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135243a(@NotNull b42 error) {
            Intrinsics.m151744j(error, "error");
            if (this.f155528b.decrementAndGet() == 0) {
                this.f155527a.mo137487a(this.f155529c);
            }
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135244a(C22577uq c22577uq) {
            C22577uq coreInstreamAdBreak = c22577uq;
            Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
            this.f155529c.add(coreInstreamAdBreak);
            if (this.f155528b.decrementAndGet() == 0) {
                this.f155527a.mo137487a(this.f155529c);
            }
        }
    }

    public mh0(@NotNull lo1 sdkEnvironmentModule, @NotNull o42 videoAdLoader) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(videoAdLoader, "videoAdLoader");
        this.f155526a = new jh0(sdkEnvironmentModule, videoAdLoader);
    }

    /* JADX INFO: renamed from: a */
    public final void m138893a(@NotNull Context context, @NotNull ArrayList adBreaks, @NotNull InterfaceC22070a instreamAdBreaksLoadListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreaks, "adBreaks");
        Intrinsics.m151744j(instreamAdBreaksLoadListener, "instreamAdBreaksLoadListener");
        C22071b c22071b = new C22071b(instreamAdBreaksLoadListener, new AtomicInteger(adBreaks.size()));
        Iterator it = adBreaks.iterator();
        while (it.hasNext()) {
            this.f155526a.m137781a(context, (C21764i2) it.next(), c22071b);
        }
    }
}
