package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ox */
/* JADX INFO: loaded from: classes2.dex */
public final class C22215ox {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f156510a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l51 f156511b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final e61 f156512c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Object f156513d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ox$a */
    private static final class a implements g62 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22874z4 f156514a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final y62 f156515b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final InterfaceC22269pt f156516c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final AtomicInteger f156517d;

        public a(@NotNull C22874z4 adLoadingPhasesManager, int i3, @NotNull y62 videoLoadListener, @NotNull C22339qt debugEventsReporter) {
            Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
            Intrinsics.m151744j(videoLoadListener, "videoLoadListener");
            Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
            this.f156514a = adLoadingPhasesManager;
            this.f156515b = videoLoadListener;
            this.f156516c = debugEventsReporter;
            this.f156517d = new AtomicInteger(i3);
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: a */
        public final void mo136612a() {
            if (this.f156517d.decrementAndGet() == 0) {
                this.f156514a.m143497a(EnumC22809y4.f161268o);
                this.f156515b.mo135691d();
            }
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: b */
        public final void mo136613b() {
            if (this.f156517d.getAndSet(0) > 0) {
                this.f156514a.m143497a(EnumC22809y4.f161268o);
                this.f156516c.mo139862a(EnumC22209ot.f156460f);
                this.f156515b.mo135691d();
            }
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: c */
        public final void mo136614c() {
        }
    }

    public /* synthetic */ C22215ox(Context context, C22874z4 c22874z4) {
        this(context, c22874z4, new l51(context), new e61());
    }

    public C22215ox(@NotNull Context context, @NotNull C22874z4 adLoadingPhasesManager, @NotNull l51 nativeVideoCacheManager, @NotNull e61 nativeVideoUrlsProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(nativeVideoCacheManager, "nativeVideoCacheManager");
        Intrinsics.m151744j(nativeVideoUrlsProvider, "nativeVideoUrlsProvider");
        this.f156510a = adLoadingPhasesManager;
        this.f156511b = nativeVideoCacheManager;
        this.f156512c = nativeVideoUrlsProvider;
        this.f156513d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m139715a() {
        synchronized (this.f156513d) {
            this.f156511b.m138383a();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139716a(@NotNull rz0 nativeAdBlock, @NotNull y62 videoLoadListener, @NotNull C22339qt debugEventsReporter) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(videoLoadListener, "videoLoadListener");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        synchronized (this.f156513d) {
            try {
                SortedSet<String> sortedSetM135703b = this.f156512c.m135703b(nativeAdBlock.m140588c());
                if (sortedSetM135703b.isEmpty()) {
                    videoLoadListener.mo135691d();
                } else {
                    a videoCacheListener = new a(this.f156510a, sortedSetM135703b.size(), videoLoadListener, debugEventsReporter);
                    C22874z4 c22874z4 = this.f156510a;
                    EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161268o;
                    c22874z4.getClass();
                    Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
                    c22874z4.m143499a(adLoadingPhaseType, null);
                    for (String url : sortedSetM135703b) {
                        l51 l51Var = this.f156511b;
                        l51Var.getClass();
                        Intrinsics.m151744j(url, "url");
                        Intrinsics.m151744j(videoCacheListener, "videoCacheListener");
                        l51Var.m138385a(url, videoCacheListener, String.valueOf(oe0.m139413a()));
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
