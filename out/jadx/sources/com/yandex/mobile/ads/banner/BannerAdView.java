package com.yandex.mobile.ads.banner;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.MainThread;
import com.json.C14170v8;
import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.VideoController;
import com.yandex.mobile.ads.impl.C21341bh;
import com.yandex.mobile.ads.impl.C21409ch;
import com.yandex.mobile.ads.impl.C21479dh;
import com.yandex.mobile.ads.impl.C21546eh;
import com.yandex.mobile.ads.impl.C21645g3;
import com.yandex.mobile.ads.impl.C22141nq;
import com.yandex.mobile.ads.impl.C22874z4;
import com.yandex.mobile.ads.impl.EnumC21747hq;
import com.yandex.mobile.ads.impl.id2;
import com.yandex.mobile.ads.impl.oc0;
import com.yandex.mobile.ads.impl.od2;
import com.yandex.mobile.ads.impl.s62;
import com.yandex.mobile.ads.impl.ze2;
import com.yandex.mobile.ads.impl.zk0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#B\u001b\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\"\u0010&B#\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b\"\u0010)J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006*"}, m150671d2 = {"Lcom/yandex/mobile/ads/banner/BannerAdView;", "Lcom/yandex/mobile/ads/impl/zk0;", "Lcom/yandex/mobile/ads/common/AdRequest;", "adRequest", "", "loadAd", "(Lcom/yandex/mobile/ads/common/AdRequest;)V", "Lcom/yandex/mobile/ads/banner/BannerAdEventListener;", "bannerAdEventListener", "setBannerAdEventListener", "(Lcom/yandex/mobile/ads/banner/BannerAdEventListener;)V", "Lcom/yandex/mobile/ads/banner/BannerAdSize;", C14170v8.h.f104151O, "setAdSize", "(Lcom/yandex/mobile/ads/banner/BannerAdSize;)V", "", "adUnitId", "setAdUnitId", "(Ljava/lang/String;)V", "destroy", "()V", "Lcom/yandex/mobile/ads/common/VideoController;", "l", "Lcom/yandex/mobile/ads/common/VideoController;", "getVideoController", "()Lcom/yandex/mobile/ads/common/VideoController;", "videoController", "getAdSize", "()Lcom/yandex/mobile/ads/banner/BannerAdSize;", "getInfo", "()Ljava/lang/String;", "info", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
@SourceDebugExtension
public final class BannerAdView extends zk0 {

    /* JADX INFO: renamed from: j */
    @NotNull
    private final id2 f149553j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private String f149554k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final VideoController videoController;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerAdView(@NotNull Context context) {
        this(context, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerAdView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerAdView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3, new C21645g3(EnumC21747hq.f153291d, new ze2(context)), null, null, null, null, null, 496, null);
        Intrinsics.m151744j(context, "context");
        this.f149553j = new id2();
        this.videoController = new VideoController(m143589d());
    }

    @Override // com.yandex.mobile.ads.impl.zk0
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final C21409ch mo133640a(@NotNull Context context, @NotNull C21341bh bannerAdListener, @NotNull C22874z4 phasesManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bannerAdListener, "bannerAdListener");
        Intrinsics.m151744j(phasesManager, "phasesManager");
        return new C21409ch(context, this, bannerAdListener, phasesManager, new s62(), new C21546eh(), new C21479dh(getAdConfiguration$mobileads_externalRelease().m136573q()), new oc0());
    }

    @Override // com.yandex.mobile.ads.impl.zk0
    public void destroy() {
        super.destroy();
    }

    @Nullable
    public final BannerAdSize getAdSize() {
        C22141nq coreBannerAdSize = m143587b();
        if (coreBannerAdSize == null) {
            return null;
        }
        Intrinsics.m151744j(coreBannerAdSize, "coreBannerAdSize");
        return new BannerAdSize(coreBannerAdSize.m135467a());
    }

    @Nullable
    public final String getInfo() {
        return m143588c();
    }

    @NotNull
    public final VideoController getVideoController() {
        return this.videoController;
    }

    public final void loadAd(@NotNull AdRequest adRequest) {
    }

    public final void setAdSize(@NotNull BannerAdSize adSize) {
        Intrinsics.m151744j(adSize, "adSize");
        m143584a(C21222a.m133641a(adSize));
    }

    @Override // com.yandex.mobile.ads.impl.zk0
    public void setAdUnitId(@Nullable String adUnitId) {
        this.f149554k = adUnitId;
        super.setAdUnitId(adUnitId);
    }

    public final void setBannerAdEventListener(@Nullable BannerAdEventListener bannerAdEventListener) {
        m143585a(new od2(bannerAdEventListener));
    }
}
