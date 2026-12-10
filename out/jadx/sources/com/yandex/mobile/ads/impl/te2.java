package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.nativeads.C22920e;
import com.yandex.mobile.ads.nativeads.NativeBulkAdLoadListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class te2 implements InterfaceC22206or {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final NativeBulkAdLoadListener f158749a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.te2$a */
    static final class C22496a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f158751c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22496a(AdRequestError adRequestError) {
            super(0);
            this.f158751c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            te2.this.f158749a.onAdsFailedToLoad(this.f158751c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.te2$b */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C22497b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List<C22920e> f158753c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22497b(ArrayList arrayList) {
            super(0);
            this.f158753c = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            te2.this.f158749a.onAdsLoaded(this.f158753c);
            return Unit.f175455a;
        }
    }

    public te2(@NotNull NativeBulkAdLoadListener loadListener) {
        Intrinsics.m151744j(loadListener, "loadListener");
        this.f158749a = loadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22206or
    /* JADX INFO: renamed from: a */
    public final void mo139523a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C22496a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22206or
    public final void onAdsLoaded(@NotNull List<? extends k11> nativeAds) {
        Intrinsics.m151744j(nativeAds, "nativeAds");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(nativeAds, 10));
        Iterator<T> it = nativeAds.iterator();
        while (it.hasNext()) {
            arrayList.add(new C22920e((k11) it.next()));
        }
        new CallbackStackTraceMarker(new C22497b(arrayList));
    }
}
