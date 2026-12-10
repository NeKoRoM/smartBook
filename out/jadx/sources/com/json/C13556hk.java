package com.json;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.hk */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b5\u00106J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010+\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*R\u0013\u0010.\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u0010/\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u001d\u0010-R\u0013\u00100\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b \u0010-R\u0013\u00101\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b#\u0010-R\u0013\u00104\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\b\u0013\u00103¨\u00067"}, m150671d2 = {"Lcom/ironsource/hk;", "Lcom/ironsource/xj;", "Lcom/ironsource/ol;", "Lcom/ironsource/ll;", "e", "", "m", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Lcom/ironsource/jk;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "onNativeAdLoadFailed", "j", "", C13633jo.f100855d, "Lcom/ironsource/fk;", "Lcom/ironsource/fk;", C13672kq.f100979i, "Lcom/ironsource/ll;", "nativeAdController", "Ljava/lang/String;", "Lcom/ironsource/mediationsdk/model/Placement;", "g", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "h", "Lcom/ironsource/jk;", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "i", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "<set-?>", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "l", "()Ljava/lang/String;", "title", C14170v8.h.f104136F0, "body", "callToAction", "Lcom/ironsource/gk$a;", "()Lcom/ironsource/gk$a;", "icon", "<init>", "(Lcom/ironsource/fk;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13556hk extends AbstractC14255xj implements InterfaceC13879ol {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13482fk nativeAd;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private C13711ll nativeAdController;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private String placementName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Placement placement;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13629jk listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdData adapterNativeAdData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdViewBinder nativeAdViewBinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13556hk(@NotNull C13482fk nativeAd) {
        super(new C13647k1(IronSource.AD_UNIT.NATIVE_AD, C14237x1.b.MEDIATION));
        Intrinsics.m151744j(nativeAd, "nativeAd");
        this.nativeAd = nativeAd;
        this.placementName = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95203a(C13556hk this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        IronLog.API.info(String.valueOf(this$0));
        try {
            C13711ll c13711ll = this$0.nativeAdController;
            if (c13711ll == null) {
                Intrinsics.m151734B("nativeAdController");
                c13711ll = null;
            }
            c13711ll.m95946b();
            this$0.listener = null;
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95204a(C13556hk this$0, InterfaceC13629jk interfaceC13629jk) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.listener = interfaceC13629jk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95205a(C13556hk this$0, LevelPlayAdError levelPlayError) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(levelPlayError, "$levelPlayError");
        InterfaceC13629jk interfaceC13629jk = this$0.listener;
        if (interfaceC13629jk != null) {
            interfaceC13629jk.m95525a(this$0.nativeAd, levelPlayError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95206a(C13556hk this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13629jk interfaceC13629jk = this$0.listener;
        if (interfaceC13629jk != null) {
            interfaceC13629jk.m95527b(this$0.nativeAd, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95207a(C13556hk this$0, String placementName) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(placementName, "$placementName");
        this$0.placementName = placementName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95208b(C13556hk this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        C13711ll c13711ll = null;
        if (this$0.getIsLoadAdCalled()) {
            IronLog.INTERNAL.warning(C13647k1.m95593a(this$0.getAdTools(), "Native ad load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.m98952a(true);
        if (this$0.mo95221d()) {
            C13711ll c13711ll2 = this$0.nativeAdController;
            if (c13711ll2 == null) {
                Intrinsics.m151734B("nativeAdController");
            } else {
                c13711ll = c13711ll2;
            }
            c13711ll.m95947c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95209b(C13556hk this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        InterfaceC13629jk interfaceC13629jk = this$0.listener;
        if (interfaceC13629jk != null) {
            interfaceC13629jk.m95528c(this$0.nativeAd, adInfo);
        }
    }

    /* JADX INFO: renamed from: e */
    private final C13711ll m95210e() {
        this.placement = getAdTools().m95607f(this.placementName);
        String strM98953b = getAdUnitId();
        Placement placement = this.placement;
        if (placement == null) {
            Intrinsics.m151734B("placement");
            placement = null;
        }
        C14183vl c14183vl = new C14183vl(strM98953b, placement);
        m98949a(c14183vl);
        return new C13711ll(this, getAdTools(), c14183vl);
    }

    /* JADX INFO: renamed from: a */
    public final void m95218a(@Nullable final InterfaceC13629jk listener) {
        m98950a(new Runnable() { // from class: com.ironsource.rw
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95204a(this.f102911b, listener);
            }
        });
    }

    @Override // com.json.InterfaceC13879ol
    /* JADX INFO: renamed from: b */
    public void mo95219b(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.info(String.valueOf(this));
        C13594il c13594il = new C13594il();
        C13711ll c13711ll = this.nativeAdController;
        if (c13711ll == null) {
            Intrinsics.m151734B("nativeAdController");
            c13711ll = null;
        }
        c13711ll.m95945a(c13594il);
        this.adapterNativeAdData = c13594il.getNativeAdData();
        this.nativeAdViewBinder = c13594il.getNativeAdViewBinder();
        m98954b(new Runnable() { // from class: com.ironsource.pw
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95209b(this.f102572b, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m95220b(@NotNull final String placementName) {
        Intrinsics.m151744j(placementName, "placementName");
        m98950a(new Runnable() { // from class: com.ironsource.ow
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95207a(this.f102458b, placementName);
            }
        });
    }

    @Override // com.json.AbstractC14255xj
    /* JADX INFO: renamed from: d */
    public boolean mo95221d() {
        this.nativeAdController = m95210e();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m95222f() {
        m98950a(new Runnable() { // from class: com.ironsource.nw
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95203a(this.f102359b);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final String m95223g() {
        AdapterNativeAdData adapterNativeAdData = this.adapterNativeAdData;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final String m95224h() {
        AdapterNativeAdData adapterNativeAdData = this.adapterNativeAdData;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final String m95225i() {
        AdapterNativeAdData adapterNativeAdData = this.adapterNativeAdData;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final InterfaceC13519gk.a m95226j() {
        NativeAdDataInterface.Image icon;
        AdapterNativeAdData adapterNativeAdData = this.adapterNativeAdData;
        if (adapterNativeAdData == null || (icon = adapterNativeAdData.getIcon()) == null) {
            return null;
        }
        return new InterfaceC13519gk.a(icon.getDrawable(), icon.getUri());
    }

    @Override // com.json.InterfaceC13879ol
    /* JADX INFO: renamed from: j */
    public void mo95227j(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.qw
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95206a(this.f102776b, adInfo);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.nativeAdViewBinder;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final String m95229l() {
        AdapterNativeAdData adapterNativeAdData = this.adapterNativeAdData;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m95230m() {
        m98950a(new Runnable() { // from class: com.ironsource.lw
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95208b(this.f101180b);
            }
        });
    }

    @Override // com.json.InterfaceC13879ol
    public void onNativeAdLoadFailed(@Nullable IronSourceError error) {
        final LevelPlayAdError levelPlayAdError = new LevelPlayAdError(error, null, 2, null);
        m98954b(new Runnable() { // from class: com.ironsource.mw
            @Override // java.lang.Runnable
            public final void run() {
                C13556hk.m95205a(this.f102196b, levelPlayAdError);
            }
        });
    }
}
