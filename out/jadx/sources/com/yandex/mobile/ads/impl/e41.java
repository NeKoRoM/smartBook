package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.AnyThread;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x31 f151826a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v61 f151827b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final q51 f151828c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e41$a */
    /* JADX INFO: loaded from: classes.dex */
    @AnyThread
    public interface InterfaceC21519a {
        /* JADX INFO: renamed from: a */
        void mo135687a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e41$b */
    /* JADX INFO: loaded from: classes.dex */
    static final class C21520b implements x31.InterfaceC22728a, y62, l32, v61.InterfaceC22608a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC21519a f151829a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final AtomicInteger f151830b;

        public C21520b(@NotNull InterfaceC21519a mediaLoadListener, @NotNull AtomicInteger callbackCounter) {
            Intrinsics.m151744j(mediaLoadListener, "mediaLoadListener");
            Intrinsics.m151744j(callbackCounter, "callbackCounter");
            this.f151829a = mediaLoadListener;
            this.f151830b = callbackCounter;
        }

        @Override // com.yandex.mobile.ads.impl.x31.InterfaceC22728a
        /* JADX INFO: renamed from: a */
        public final void mo135688a() {
            if (this.f151830b.decrementAndGet() == 0) {
                this.f151829a.mo135687a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.l32
        /* JADX INFO: renamed from: b */
        public final void mo135689b() {
            if (this.f151830b.decrementAndGet() == 0) {
                this.f151829a.mo135687a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.v61.InterfaceC22608a
        /* JADX INFO: renamed from: c */
        public final void mo135690c() {
            if (this.f151830b.decrementAndGet() == 0) {
                this.f151829a.mo135687a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.y62
        /* JADX INFO: renamed from: d */
        public final void mo135691d() {
            if (this.f151830b.decrementAndGet() == 0) {
                this.f151829a.mo135687a();
            }
        }
    }

    public /* synthetic */ e41(Context context, C22874z4 c22874z4, a01 a01Var) {
        this(context, c22874z4, a01Var, new x31(context, c22874z4), new v61(c22874z4));
    }

    public e41(@NotNull Context context, @NotNull C22874z4 adLoadingPhasesManager, @NotNull a01 nativeAdControllers, @NotNull x31 nativeImagesLoader, @NotNull v61 webViewLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(nativeImagesLoader, "nativeImagesLoader");
        Intrinsics.m151744j(webViewLoader, "webViewLoader");
        this.f151826a = nativeImagesLoader;
        this.f151827b = webViewLoader;
        this.f151828c = nativeAdControllers.m133664a();
    }

    /* JADX INFO: renamed from: a */
    public final void m135685a() {
        this.f151828c.m139960a();
        this.f151826a.getClass();
        this.f151827b.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m135686a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull we1 imageProvider, @NotNull InterfaceC21519a nativeMediaLoadListener, @NotNull C22339qt debugEventsReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeMediaLoadListener, "nativeMediaLoadListener");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        C21520b c21520b = new C21520b(nativeMediaLoadListener, new AtomicInteger(3));
        this.f151828c.m139962a(context, nativeAdBlock, c21520b, debugEventsReporter);
        this.f151826a.m142608a(nativeAdBlock, imageProvider, c21520b);
        this.f151827b.m141917a(context, nativeAdBlock, c21520b);
    }
}
