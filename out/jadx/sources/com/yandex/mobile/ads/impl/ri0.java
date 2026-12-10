package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ri0 {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty<Object>[] f157763c = {C22170o9.m139387a(ri0.class, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView()Lcom/monetization/ads/instream/view/ExtendedInstreamAdView;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<g42> f157764a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh1 f157765b;

    public ri0(@NotNull a40 instreamAdView, @NotNull List<g42> friendlyOverlays) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        this.f157764a = friendlyOverlays;
        this.f157765b = wh1.m142438a(instreamAdView);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<g42> m140342a() {
        return this.f157764a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final a40 m140343b() {
        return (a40) this.f157765b.getValue(this, f157763c[0]);
    }
}
