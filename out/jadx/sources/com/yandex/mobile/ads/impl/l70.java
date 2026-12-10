package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l70 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f154996a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l51 f154997b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final e61 f154998c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Object f154999d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l70$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C21977a implements g62 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22874z4 f155000a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final y62 f155001b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final C21978b f155002c;

        public C21977a(@NotNull C22874z4 adLoadingPhasesManager, @NotNull y62 videoLoadListener, @NotNull l51 nativeVideoCacheManager, @NotNull Iterator urlToRequests, @NotNull C22339qt debugEventsReporter) {
            Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
            Intrinsics.m151744j(videoLoadListener, "videoLoadListener");
            Intrinsics.m151744j(nativeVideoCacheManager, "nativeVideoCacheManager");
            Intrinsics.m151744j(urlToRequests, "urlToRequests");
            Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
            this.f155000a = adLoadingPhasesManager;
            this.f155001b = videoLoadListener;
            this.f155002c = new C21978b(adLoadingPhasesManager, videoLoadListener, nativeVideoCacheManager, urlToRequests, debugEventsReporter);
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: a */
        public final void mo136612a() {
            this.f155000a.m143497a(EnumC22809y4.f161268o);
            this.f155001b.mo135691d();
            this.f155002c.mo136612a();
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: b */
        public final void mo136613b() {
            this.f155000a.m143497a(EnumC22809y4.f161268o);
            this.f155001b.mo135691d();
            this.f155002c.mo136613b();
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: c */
        public final void mo136614c() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l70$b */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class C21978b implements g62 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22874z4 f155003a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final y62 f155004b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final l51 f155005c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final Iterator<Pair<String, String>> f155006d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final InterfaceC22269pt f155007e;

        public C21978b(@NotNull C22874z4 adLoadingPhasesManager, @NotNull y62 videoLoadListener, @NotNull l51 nativeVideoCacheManager, @NotNull Iterator<Pair<String, String>> urlToRequests, @NotNull InterfaceC22269pt debugEventsReporter) {
            Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
            Intrinsics.m151744j(videoLoadListener, "videoLoadListener");
            Intrinsics.m151744j(nativeVideoCacheManager, "nativeVideoCacheManager");
            Intrinsics.m151744j(urlToRequests, "urlToRequests");
            Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
            this.f155003a = adLoadingPhasesManager;
            this.f155004b = videoLoadListener;
            this.f155005c = nativeVideoCacheManager;
            this.f155006d = urlToRequests;
            this.f155007e = debugEventsReporter;
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: a */
        public final void mo136612a() {
            if (this.f155006d.hasNext()) {
                Pair<String, String> next = this.f155006d.next();
                String str = (String) next.getFirst();
                String str2 = (String) next.getSecond();
                this.f155005c.m138385a(str, new C21978b(this.f155003a, this.f155004b, this.f155005c, this.f155006d, this.f155007e), str2);
            }
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: b */
        public final void mo136613b() {
            this.f155007e.mo139862a(EnumC22209ot.f156460f);
        }

        @Override // com.yandex.mobile.ads.impl.g62
        /* JADX INFO: renamed from: c */
        public final void mo136614c() {
            mo136612a();
        }
    }

    public /* synthetic */ l70(Context context, C22874z4 c22874z4) {
        this(context, c22874z4, new l51(context), new e61());
    }

    @JvmOverloads
    public l70(@NotNull Context context, @NotNull C22874z4 adLoadingPhasesManager, @NotNull l51 nativeVideoCacheManager, @NotNull e61 nativeVideoUrlsProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(nativeVideoCacheManager, "nativeVideoCacheManager");
        Intrinsics.m151744j(nativeVideoUrlsProvider, "nativeVideoUrlsProvider");
        this.f154996a = adLoadingPhasesManager;
        this.f154997b = nativeVideoCacheManager;
        this.f154998c = nativeVideoUrlsProvider;
        this.f154999d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m138482a() {
        synchronized (this.f154999d) {
            this.f154997b.m138383a();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138483a(@NotNull rz0 nativeAdBlock, @NotNull y62 videoLoadListener, @NotNull C22339qt debugEventsReporter) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(videoLoadListener, "videoLoadListener");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        synchronized (this.f154999d) {
            try {
                List<Pair<String, String>> listM135702a = this.f154998c.m135702a(nativeAdBlock.m140588c());
                if (listM135702a.isEmpty()) {
                    videoLoadListener.mo135691d();
                } else {
                    C21977a c21977a = new C21977a(this.f154996a, videoLoadListener, this.f154997b, CollectionsKt.m151132m0(listM135702a, 1).iterator(), debugEventsReporter);
                    C22874z4 c22874z4 = this.f154996a;
                    EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161268o;
                    c22874z4.getClass();
                    Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
                    c22874z4.m143499a(adLoadingPhaseType, null);
                    Pair pair = (Pair) CollectionsKt.m151148u0(listM135702a);
                    this.f154997b.m138385a((String) pair.getFirst(), c21977a, (String) pair.getSecond());
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138484a(@NotNull String requestId) {
        Intrinsics.m151744j(requestId, "requestId");
        synchronized (this.f154999d) {
            this.f154997b.m138384a(requestId);
            Unit unit = Unit.f175455a;
        }
    }
}
