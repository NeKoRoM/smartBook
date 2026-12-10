package com.unity3d.mediation.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13633jo;
import com.json.C13901p6;
import com.json.C14170v8;
import com.json.C14329zj;
import com.unity3d.mediation.LevelPlayAdSize;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\"J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\u0006R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006#"}, m150671d2 = {"Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lcom/ironsource/p6;", "a", "", "loadAd", "destroy", "", "getAdUnitId", "Lcom/unity3d/mediation/LevelPlayAdSize;", C14170v8.h.f104151O, "setAdSize", "getAdSize", "Lcom/unity3d/mediation/banner/LevelPlayBannerAdViewListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBannerListener", "getBannerListener", C13633jo.f100855d, "setPlacementName", "getPlacementName", "pauseAutoRefresh", "resumeAutoRefresh", "Lcom/ironsource/zj;", "Lcom/ironsource/zj;", "bannerViewInternal", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adUnitId", "(Landroid/content/Context;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class LevelPlayBannerAdView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14329zj bannerViewInternal;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LevelPlayBannerAdView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LevelPlayBannerAdView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LevelPlayBannerAdView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        C13901p6 c13901p6M119742a = m119742a(context);
        addView(c13901p6M119742a);
        this.bannerViewInternal = new C14329zj(c13901p6M119742a, attributeSet);
    }

    public /* synthetic */ LevelPlayBannerAdView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(@NotNull Context context, @NotNull String adUnitId) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.bannerViewInternal.m98951a(adUnitId);
    }

    /* JADX INFO: renamed from: a */
    private final C13901p6 m119742a(Context context) {
        C13901p6 c13901p6 = new C13901p6(context);
        c13901p6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return c13901p6;
    }

    public final void destroy() {
        this.bannerViewInternal.m99182f();
    }

    @NotNull
    public final LevelPlayAdSize getAdSize() {
        return this.bannerViewInternal.getCom.ironsource.v8.h.O java.lang.String();
    }

    @NotNull
    public final String getAdUnitId() {
        return this.bannerViewInternal.getAdUnitId();
    }

    @Nullable
    public final LevelPlayBannerAdViewListener getBannerListener() {
        return this.bannerViewInternal.getBannerListener();
    }

    @NotNull
    public final String getPlacementName() {
        return this.bannerViewInternal.getCom.ironsource.jo.d java.lang.String();
    }

    public final void loadAd() {
    }

    public final void pauseAutoRefresh() {
        this.bannerViewInternal.m99188l();
    }

    public final void resumeAutoRefresh() {
        this.bannerViewInternal.m99189m();
    }

    public final void setAdSize(@NotNull LevelPlayAdSize adSize) {
        Intrinsics.m151744j(adSize, "adSize");
        this.bannerViewInternal.m99179a(adSize);
    }

    public final void setBannerListener(@Nullable LevelPlayBannerAdViewListener listener) {
        this.bannerViewInternal.m99180a(listener);
    }

    public final void setPlacementName(@Nullable String placementName) {
        C14329zj c14329zj = this.bannerViewInternal;
        if (placementName == null) {
            placementName = "";
        }
        c14329zj.m99181b(placementName);
    }
}
