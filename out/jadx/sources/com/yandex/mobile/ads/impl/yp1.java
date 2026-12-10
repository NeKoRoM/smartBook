package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class yp1 implements hz1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x71 f161525a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ii1 f161526b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final pg0 f161527c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ib1 f161528d;

    public yp1(@NotNull dy0 noticeTrackingManager, @NotNull ii1 renderTrackingManager, @NotNull pg0 indicatorManager, @NotNull ib1 phoneStateTracker) {
        Intrinsics.m151744j(noticeTrackingManager, "noticeTrackingManager");
        Intrinsics.m151744j(renderTrackingManager, "renderTrackingManager");
        Intrinsics.m151744j(indicatorManager, "indicatorManager");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        this.f161525a = noticeTrackingManager;
        this.f161526b = renderTrackingManager;
        this.f161527c = indicatorManager;
        this.f161528d = phoneStateTracker;
    }

    @Override // com.yandex.mobile.ads.impl.hz1
    /* JADX INFO: renamed from: a */
    public final void mo137131a(@NotNull Context context, @NotNull ib1.InterfaceC21783b phoneStateListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(phoneStateListener, "phoneStateListener");
        this.f161526b.m137492c();
        this.f161525a.mo135604a();
        this.f161528d.m137410b(phoneStateListener);
        this.f161527c.m139794a();
    }

    @Override // com.yandex.mobile.ads.impl.hz1
    /* JADX INFO: renamed from: a */
    public final void mo137132a(@NotNull Context context, @NotNull ib1.InterfaceC21783b phoneStateListener, @Nullable a21 a21Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(phoneStateListener, "phoneStateListener");
        this.f161526b.m137491b();
        this.f161525a.mo135609b();
        this.f161528d.m137409a(phoneStateListener);
        if (a21Var != null) {
            this.f161527c.m139795a(context, a21Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hz1
    /* JADX INFO: renamed from: a */
    public final void mo137133a(@NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        this.f161527c.m139796a(nativeAdViewAdapter);
    }

    @Override // com.yandex.mobile.ads.impl.hz1
    /* JADX INFO: renamed from: a */
    public final void mo137134a(@NotNull i41 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f161526b.m137490a(reportParameterManager);
    }

    @Override // com.yandex.mobile.ads.impl.hz1
    /* JADX INFO: renamed from: a */
    public final void mo137135a(@NotNull ig0 impressionTrackingListener) {
        Intrinsics.m151744j(impressionTrackingListener, "impressionTrackingListener");
        this.f161525a.mo135606a(impressionTrackingListener);
    }

    @Override // com.yandex.mobile.ads.impl.hz1
    /* JADX INFO: renamed from: a */
    public final void mo137136a(@NotNull C21976l7<?> adResponse, @NotNull List<kr1> showNotices) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(showNotices, "showNotices");
        this.f161525a.mo135607a(adResponse, showNotices);
    }
}
