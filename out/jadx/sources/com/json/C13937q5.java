package com.json;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.json.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.q5 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u0005H\u0014J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R$\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006+"}, m150671d2 = {"Lcom/ironsource/q5;", "Lcom/ironsource/x;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/BannerAdListener;", "Lcom/ironsource/mediationsdk/ISBannerSize;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "", "J", "I", "H", "Lcom/unity3d/mediation/LevelPlayAdInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/f0;", "adInstancePresenter", "a", "Lcom/ironsource/du;", "viewBinder", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "adView", "Landroid/widget/FrameLayout$LayoutParams;", "frameLayoutParams", "onAdLoadSuccess", C13337bt.f99464k, C13337bt.f99465l, C13337bt.f99466m, "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/s5;", "kotlin.jvm.PlatformType", "v", "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "w", "Landroid/view/View;", "x", "Landroid/widget/FrameLayout$LayoutParams;", "bannerLayoutParams", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/y;", "instanceData", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/y;Lcom/ironsource/s5;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13937q5 extends AbstractC14235x implements BannerAdListener {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private WeakReference<InterfaceC14011s5> listener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    private View adView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    private FrameLayout.LayoutParams bannerLayoutParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13937q5(@NotNull C13897p2 adTools, @NotNull AdInstanceData instanceData, @NotNull InterfaceC14011s5 listener) {
        super(adTools, instanceData, listener);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(instanceData, "instanceData");
        Intrinsics.m151744j(listener, "listener");
        this.listener = new WeakReference<>(listener);
    }

    /* JADX INFO: renamed from: G */
    private final ISBannerSize m97567G() {
        C13897p2 adTools = getAdTools();
        AbstractC14007s1 abstractC14007s1M98983i = getInstanceData().m98983i();
        Intrinsics.m151742h(abstractC14007s1M98983i, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return adTools.m95594a(((BannerAdUnitData) abstractC14007s1M98983i).mo94277b().getAdSize());
    }

    /* JADX INFO: renamed from: H */
    private final void m97569H() {
        Placement placementM98860i = m98860i();
        if (placementM98860i != null) {
            getAdTools().getEventSender().getAdInteraction().m95437f(placementM98860i.getPlacementName());
        }
        InterfaceC14011s5 interfaceC14011s5 = this.listener.get();
        if (interfaceC14011s5 != null) {
            interfaceC14011s5.mo94376a(this);
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m97571I() {
        Placement placementM98860i = m98860i();
        if (placementM98860i != null) {
            getAdTools().getEventSender().getAdInteraction().m95434c(placementM98860i.getPlacementName());
        }
        InterfaceC14011s5 interfaceC14011s5 = this.listener.get();
        if (interfaceC14011s5 != null) {
            interfaceC14011s5.mo94377b(this);
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m97573J() {
        Placement placementM98860i = m98860i();
        if (placementM98860i != null) {
            getAdTools().getEventSender().getAdInteraction().m95439h(placementM98860i.getPlacementName());
        }
        InterfaceC14011s5 interfaceC14011s5 = this.listener.get();
        if (interfaceC14011s5 != null) {
            interfaceC14011s5.mo94378c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97578a(C13937q5 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.adView = null;
        this$0.bannerLayoutParams = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97579a(C13937q5 this$0, View adView, FrameLayout.LayoutParams frameLayoutParams) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adView, "$adView");
        Intrinsics.m151744j(frameLayoutParams, "$frameLayoutParams");
        this$0.adView = adView;
        this$0.bannerLayoutParams = frameLayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97580a(final C13937q5 this$0, InterfaceC13411du viewBinder) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(viewBinder, "$viewBinder");
        View view = this$0.adView;
        if (view == null || (layoutParams = this$0.bannerLayoutParams) == null) {
            return;
        }
        viewBinder.mo94335a(view, layoutParams);
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this$0.getAdTools(), "Bind banner view", (String) null, 2, (Object) null));
        this$0.getAdTools().m97288d(new Runnable() { // from class: com.ironsource.g00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97584e(this.f100277b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97581b(C13937q5 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97569H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m97582c(C13937q5 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97571I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m97583d(C13937q5 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97573J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m97584e(C13937q5 this$0) {
        String placementName;
        Intrinsics.m151744j(this$0, "this$0");
        C13609j0 c13609j0M95859a = this$0.getAdTools().getEventSender().getAdInteraction();
        Placement placementM98860i = this$0.m98860i();
        if (placementM98860i == null || (placementName = placementM98860i.getPlacementName()) == null) {
            placementName = "";
        }
        c13609j0M95859a.m95441j(placementName);
    }

    /* JADX INFO: renamed from: a */
    public final void m97585a(@NotNull final InterfaceC13411du viewBinder) {
        Intrinsics.m151744j(viewBinder, "viewBinder");
        C13878ok.m97267a(getAdTools(), new Runnable() { // from class: com.ironsource.d00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97580a(this.f99808b, viewBinder);
            }
        }, 0L, 2, (Object) null);
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: a */
    public void mo97240a(@NotNull InterfaceC13462f0 adInstancePresenter) {
        Intrinsics.m151744j(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.mo94511a(this);
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: b */
    public void mo97483b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(getInstanceSignature());
        C13878ok.m97267a(getAdTools(), new Runnable() { // from class: com.ironsource.f00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97578a(this.f100088b);
            }
        }, 0L, 2, (Object) null);
        if (m98857f() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (m98857f() instanceof AdapterBannerInterface) {
                Object objM98857f = m98857f();
                Intrinsics.m151742h(objM98857f, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<*>");
                ((AdapterBannerInterface) objM98857f).destroyAd(getCurrentAdData());
            } else {
                ironLog.error(m98850a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m98850a(str));
            getAdTools().getEventSender().getTroubleshoot().m98579f(str);
        }
        super.mo97483b();
    }

    @Override // com.json.AbstractC14235x
    @NotNull
    /* JADX INFO: renamed from: d */
    public LevelPlayAdInfo mo97586d() {
        String adUnitId = getInstanceData().m98983i().getAdProperties().getAdUnitId();
        String string = getInstanceData().getAdFormat().toString();
        Intrinsics.m151743i(string, "instanceData.adFormat.toString()");
        ImpressionData impressionDataM94602a = getInstanceData().m98988n().m94602a(m98861j());
        AbstractC14007s1 abstractC14007s1M98983i = getInstanceData().m98983i();
        Intrinsics.m151742h(abstractC14007s1M98983i, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return new LevelPlayAdInfo(adUnitId, string, impressionDataM94602a, ((BannerAdUnitData) abstractC14007s1M98983i).mo94277b().getAdSize());
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        m98853a(new Runnable() { // from class: com.ironsource.i00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97581b(this.f100610b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.listener.BannerAdListener, com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(@NotNull final View adView, @NotNull final FrameLayout.LayoutParams frameLayoutParams) {
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(frameLayoutParams, "frameLayoutParams");
        C13878ok.m97267a(getAdTools(), new Runnable() { // from class: com.ironsource.j00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97579a(this.f100767b, adView, frameLayoutParams);
            }
        }, 0L, 2, (Object) null);
        super.onAdLoadSuccess();
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        m98853a(new Runnable() { // from class: com.ironsource.h00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97582c(this.f100436b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        m98853a(new Runnable() { // from class: com.ironsource.e00
            @Override // java.lang.Runnable
            public final void run() {
                C13937q5.m97583d(this.f99960b);
            }
        });
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: y */
    protected void mo97241y() {
        if (!(m98857f() instanceof AdapterBannerInterface)) {
            IronLog.INTERNAL.error(m98850a("adapter not instance of AdapterBannerInterface"));
            return;
        }
        AdData currentAdData = getCurrentAdData();
        ISBannerSize iSBannerSizeM97567G = m97567G();
        Map<String, Object> adUnitData = currentAdData.getAdUnitData();
        Intrinsics.m151743i(adUnitData, "adData.adUnitData");
        adUnitData.put("bannerLayout", new IronSourceBannerLayout(ContextProvider.getInstance().getCurrentActiveActivity(), iSBannerSizeM97567G));
        Object objM98857f = m98857f();
        Intrinsics.m151742h(objM98857f, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterBannerInterface) objM98857f).loadAd(currentAdData, ContextProvider.getInstance().getCurrentActiveActivity(), iSBannerSizeM97567G, this);
    }
}
