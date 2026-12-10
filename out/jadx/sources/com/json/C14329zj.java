package com.json;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;
import com.json.sdk.mediation.C14062R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.zj */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\b\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b7\u00108J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0007J\u0006\u0010\u0015\u001a\u00020\u0007J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b\u001e\u0010)R(\u0010-\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b+\u0010,R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010.\u001a\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u00104¨\u00069"}, m150671d2 = {"Lcom/ironsource/zj;", "Lcom/ironsource/xj;", "Lcom/ironsource/p5;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "a", "Lcom/ironsource/o5;", "e", CampaignEx.JSON_KEY_AD_K, "f", "Lcom/unity3d/mediation/banner/LevelPlayBannerAdViewListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/mediation/LevelPlayAdSize;", C14170v8.h.f104151O, "", C13633jo.f100855d, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "l", "m", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "isReload", "Lcom/unity3d/mediation/LevelPlayAdError;", "error", "c", "g", "Lcom/ironsource/p6;", "Lcom/ironsource/p6;", "bannerContainer", "Lcom/ironsource/pg;", "Lcom/ironsource/pg;", "j", "()Lcom/ironsource/pg;", "testSuiteLoadConfigService", "<set-?>", "Lcom/unity3d/mediation/LevelPlayAdSize;", "()Lcom/unity3d/mediation/LevelPlayAdSize;", "Lcom/unity3d/mediation/banner/LevelPlayBannerAdViewListener;", "h", "()Lcom/unity3d/mediation/banner/LevelPlayBannerAdViewListener;", "bannerListener", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Lcom/ironsource/o5;", "bannerAdController", "Lcom/ironsource/mediationsdk/model/Placement;", "Lcom/ironsource/mediationsdk/model/Placement;", "bannerPlacement", "attributeSet", "<init>", "(Lcom/ironsource/p6;Landroid/util/AttributeSet;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14329zj extends AbstractC14255xj implements InterfaceC13900p5 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13901p6 bannerContainer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13911pg testSuiteLoadConfigService;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private LevelPlayAdSize adSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private LevelPlayBannerAdViewListener bannerListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private String placementName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private C13863o5 bannerAdController;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Placement bannerPlacement;

    /* JADX INFO: renamed from: com.ironsource.zj$a */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"com/ironsource/zj$a", "Lcom/ironsource/yp;", "", "a", "", "t", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class a extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104879a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f104880b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C14329zj f104881c;

        a(String str, String str2, C14329zj c14329zj) {
            this.f104879a = str;
            this.f104880b = str2;
            this.f104881c = c14329zj;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            String str = this.f104879a;
            if (str != null) {
                this.f104881c.m98951a(str);
            }
            String str2 = this.f104880b;
            if (str2 != null) {
                this.f104881c.adSize = LevelPlayAdSize.INSTANCE.createAdSize$mediationsdk_release(str2);
            }
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo97152a(@NotNull Throwable t2) throws Throwable {
            Intrinsics.m151744j(t2, "t");
            if (t2 instanceof IllegalArgumentException) {
                throw t2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14329zj(@NotNull C13901p6 bannerContainer, @Nullable AttributeSet attributeSet) {
        super(new C13647k1(IronSource.AD_UNIT.BANNER, C14237x1.b.MEDIATION));
        Intrinsics.m151744j(bannerContainer, "bannerContainer");
        this.bannerContainer = bannerContainer;
        this.testSuiteLoadConfigService = C13439el.INSTANCE.m94448d().mo94430n();
        this.adSize = LevelPlayAdSize.BANNER;
        this.placementName = "";
        if (attributeSet != null) {
            Context context = bannerContainer.getContext();
            Intrinsics.m151743i(context, "bannerContainer.context");
            m99146a(context, attributeSet);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m99146a(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C14062R.styleable.LevelPlayBannerAdView);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…le.LevelPlayBannerAdView)");
        getAdTools().m97288d(new a(typedArrayObtainStyledAttributes.getString(C14062R.styleable.LevelPlayBannerAdView_adUnitId), typedArrayObtainStyledAttributes.getString(C14062R.styleable.LevelPlayBannerAdView_adSize), this));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99147a(final C14329zj this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        if (!this$0.getIsLoadAdCalled()) {
            IronLog.INTERNAL.warning(C13647k1.m95593a(this$0.getAdTools(), "Banner not loaded", (String) null, 2, (Object) null));
            return;
        }
        if (this$0.bannerAdController == null) {
            IronLog.INTERNAL.warning(C13647k1.m95593a(this$0.getAdTools(), "Banner already destroyed", (String) null, 2, (Object) null));
            return;
        }
        C13878ok.m97267a(this$0.getAdTools(), new Runnable() { // from class: com.ironsource.x10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99153b(this.f104527b);
            }
        }, 0L, 2, (Object) null);
        C13863o5 c13863o5 = this$0.bannerAdController;
        if (c13863o5 != null) {
            c13863o5.m97196c();
        }
        this$0.bannerAdController = null;
        this$0.bannerListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99148a(C14329zj this$0, LevelPlayAdError it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "$it");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoadFailed(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99149a(C14329zj this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdClicked(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99151a(C14329zj this$0, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.bannerListener = levelPlayBannerAdViewListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99152a(C14329zj this$0, String placementName) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(placementName, "$placementName");
        if (this$0.getIsLoadAdCalled()) {
            return;
        }
        this$0.placementName = placementName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m99153b(C14329zj this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.bannerContainer.removeAllViews();
        ViewParent parent = this$0.bannerContainer.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this$0.bannerContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m99154b(C14329zj this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayed(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m99155b(C14329zj this$0, LevelPlayAdSize adSize) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adSize, "$adSize");
        if (this$0.getIsLoadAdCalled()) {
            return;
        }
        this$0.adSize = adSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m99156c(C14329zj this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        if (this$0.getIsLoadAdCalled()) {
            IronLog.INTERNAL.warning(C13647k1.m95593a(this$0.getAdTools(), "Banner load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.m98952a(true);
        if (this$0.mo95221d()) {
            C13863o5 c13863o5M99160e = this$0.m99160e();
            c13863o5M99160e.m97197d();
            this$0.bannerAdController = c13863o5M99160e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m99157c(C14329zj this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLeftApplication(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m99158d(C14329zj this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        C13863o5 c13863o5 = this$0.bannerAdController;
        if (c13863o5 != null) {
            c13863o5.m97198e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m99159d(C14329zj this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoaded(adInfo);
        }
    }

    /* JADX INFO: renamed from: e */
    private final C13863o5 m99160e() {
        Placement placement;
        this.bannerPlacement = getAdTools().m95595a(this.placementName);
        Context context = this.bannerContainer.getContext();
        if (context instanceof Activity) {
            ContextProvider.getInstance().updateActivity((Activity) context);
        }
        String adUnitId = getAdUnitId();
        Placement placement2 = this.bannerPlacement;
        Placement placement3 = null;
        if (placement2 == null) {
            Intrinsics.m151734B("bannerPlacement");
            placement = null;
        } else {
            placement = placement2;
        }
        C13350c6 c13350c6 = new C13350c6(adUnitId, placement, this.adSize, null, null, this.testSuiteLoadConfigService.getTestSuiteLoadAdConfigInternal(), 24, null);
        m98949a(c13350c6);
        ISBannerSize iSBannerSizeM95594a = getAdTools().m95594a(c13350c6.getCom.ironsource.v8.h.O java.lang.String());
        C13694lb eventSender = getAdTools().getEventSender();
        C13647k1 adTools = getAdTools();
        Placement placement4 = this.bannerPlacement;
        if (placement4 == null) {
            Intrinsics.m151734B("bannerPlacement");
        } else {
            placement3 = placement4;
        }
        eventSender.m95860a(new C14012s6(adTools, iSBannerSizeM95594a, placement3.getPlacementName()));
        return new C13863o5(this, getAdTools(), c13350c6, this.bannerContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m99161e(C14329zj this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        C13863o5 c13863o5 = this$0.bannerAdController;
        if (c13863o5 != null) {
            c13863o5.m97199f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m99162e(C14329zj this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdCollapsed(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m99164f(C14329zj this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.bannerListener;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdExpanded(adInfo);
        }
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: a */
    public void mo97371a(@Nullable final LevelPlayAdError error) {
        if (error != null) {
            m98954b(new Runnable() { // from class: com.ironsource.u10
                @Override // java.lang.Runnable
                public final void run() {
                    C14329zj.m99148a(this.f103856b, error);
                }
            });
        }
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: a */
    public void mo97372a(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.q10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99164f(this.f102602b, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: a */
    public void mo97373a(@NotNull final LevelPlayAdInfo adInfo, boolean isReload) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.s10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99159d(this.f102941b, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m99179a(@NotNull final LevelPlayAdSize adSize) {
        Intrinsics.m151744j(adSize, "adSize");
        m98950a(new Runnable() { // from class: com.ironsource.y10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99155b(this.f104650b, adSize);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m99180a(@Nullable final LevelPlayBannerAdViewListener listener) {
        m98950a(new Runnable() { // from class: com.ironsource.z10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99151a(this.f104806b, listener);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m99181b(@NotNull final String placementName) {
        Intrinsics.m151744j(placementName, "placementName");
        m98950a(new Runnable() { // from class: com.ironsource.a20
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99152a(this.f95349b, placementName);
            }
        });
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: c */
    public void mo97374c(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.t10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99154b(this.f103622b, adInfo);
            }
        });
    }

    @Override // com.json.AbstractC14255xj
    /* JADX INFO: renamed from: d */
    public boolean mo95221d() {
        LevelPlayAdError levelPlayAdError;
        if (getAdUnitId().length() == 0) {
            levelPlayAdError = new LevelPlayAdError(getAdUnitId(), LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified");
        } else {
            if (getAdTools().m95610h()) {
                C13291ak c13291akMo94069a = C13439el.INSTANCE.m94448d().mo94434r().mo94069a();
                if (c13291akMo94069a != null && c13291akMo94069a.m93554a(getAdUnitId(), LevelPlay.AdFormat.BANNER)) {
                    return true;
                }
                LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this.bannerListener;
                if (levelPlayBannerAdViewListener != null) {
                    levelPlayBannerAdViewListener.onAdLoadFailed(new LevelPlayAdError(getAdUnitId(), LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id"));
                }
                return false;
            }
            levelPlayAdError = new LevelPlayAdError(getAdUnitId(), LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "load must be called after init success callback");
        }
        mo97371a(levelPlayAdError);
        return false;
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: e */
    public void mo97375e(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.v10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99162e(this.f103950b, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m99182f() {
        m98950a(new Runnable() { // from class: com.ironsource.b20
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99147a(this.f99331b);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final LevelPlayAdSize getAdSize() {
        return this.adSize;
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: g */
    public void mo97376g(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.d20
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99149a(this.f99812b, adInfo);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final LevelPlayBannerAdViewListener getBannerListener() {
        return this.bannerListener;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPlacementName() {
        return this.placementName;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final InterfaceC13911pg getTestSuiteLoadConfigService() {
        return this.testSuiteLoadConfigService;
    }

    /* JADX INFO: renamed from: k */
    public final void m99187k() {
        m98950a(new Runnable() { // from class: com.ironsource.w10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99156c(this.f104395b);
            }
        });
    }

    @Override // com.json.InterfaceC13900p5
    /* JADX INFO: renamed from: k */
    public void mo97377k(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        m98954b(new Runnable() { // from class: com.ironsource.p10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99157c(this.f102468b, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final void m99188l() {
        m98950a(new Runnable() { // from class: com.ironsource.r10
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99158d(this.f102794b);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m99189m() {
        m98950a(new Runnable() { // from class: com.ironsource.c20
            @Override // java.lang.Runnable
            public final void run() {
                C14329zj.m99161e(this.f99486b);
            }
        });
    }
}
