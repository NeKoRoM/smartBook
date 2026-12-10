package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class h80 implements i80 {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ KProperty<Object>[] f153100b = {Reflection.m151771f(new MutablePropertyReference1Impl(h80.class, "forceImpressionTrackingListenerReference", "getForceImpressionTrackingListenerReference()Lcom/monetization/ads/base/impression/ForceImpressionTrackingListener;", 0))};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vh1 f153101a = wh1.m142437a();

    @Override // com.yandex.mobile.ads.impl.i80
    /* JADX INFO: renamed from: a */
    public final void mo135446a() {
        i80 i80Var = (i80) this.f153101a.getValue(this, f153100b[0]);
        if (i80Var != null) {
            i80Var.mo135446a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136914a(@NotNull i80 trackingListener) {
        Intrinsics.m151744j(trackingListener, "trackingListener");
        this.f153101a.setValue(this, f153100b[0], trackingListener);
    }
}
