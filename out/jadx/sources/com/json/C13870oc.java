package com.json;

import android.app.Activity;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.json.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.oc */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b+\u0010,J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013J\b\u0010\u0015\u001a\u00020\u0004H\u0014J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016R$\u0010\"\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006-"}, m150671d2 = {"Lcom/ironsource/oc;", "Lcom/ironsource/x;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/InterstitialAdListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdRewardListener;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "K", "H", "L", "J", "", "errorCode", "", "errorMessage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "Lcom/ironsource/f0;", "adInstancePresenter", "a", "Landroid/app/Activity;", "activity", "y", C13337bt.f99460g, C13337bt.f99458e, "onAdShowSuccess", "onAdVisible", "onAdStarted", "onAdEnded", C13337bt.f99462i, "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/pc;", "kotlin.jvm.PlatformType", "v", "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/ta;", "w", "Lcom/ironsource/ta;", "rewardDurationAfterClose", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/y;", "instanceData", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/y;Lcom/ironsource/pc;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13870oc extends AbstractC14235x implements InterstitialAdListener, AdapterAdRewardListener {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private WeakReference<InterfaceC13907pc> listener;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    private C14098ta rewardDurationAfterClose;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13870oc(@NotNull C13897p2 adTools, @NotNull AdInstanceData instanceData, @NotNull InterfaceC13907pc listener) {
        super(adTools, instanceData, listener);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(instanceData, "instanceData");
        Intrinsics.m151744j(listener, "listener");
        this.listener = new WeakReference<>(listener);
    }

    /* JADX INFO: renamed from: G */
    private final void m97218G() {
        this.rewardDurationAfterClose = new C14098ta();
        IronLog.INTERNAL.verbose(AbstractC14235x.m98831a(this, (String) null, 1, (Object) null));
        getAdTools().getEventSender().getAdInteraction().m95428a(m98861j(), "");
        InterfaceC13907pc interfaceC13907pc = this.listener.get();
        if (interfaceC13907pc != null) {
            interfaceC13907pc.mo97422c(this);
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m97220H() {
        IronLog.INTERNAL.verbose(AbstractC14235x.m98831a(this, (String) null, 1, (Object) null));
        getAdTools().getEventSender().getAdInteraction().m95435d(m98861j());
    }

    /* JADX INFO: renamed from: I */
    private final void m97222I() {
        if (m98860i() == null) {
            IronLog.INTERNAL.verbose(m98850a("placement is null "));
            getAdTools().getEventSender().getTroubleshoot().m98579f("mCurrentPlacement is null");
            return;
        }
        IronLog.INTERNAL.verbose(m98850a("placement name = " + m98861j()));
        HashMap map = new HashMap();
        Map<String, String> mapM97363l = getAdTools().m97363l();
        if (mapM97363l != null) {
            for (String str : mapM97363l.keySet()) {
                map.put("custom_" + str, mapM97363l.get(str));
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM97356a = getAdTools().m97356a(jCurrentTimeMillis, getInstanceName());
        long jM98377a = C14098ta.m98377a(this.rewardDurationAfterClose);
        C13609j0 adInteraction = getAdTools().getEventSender().getAdInteraction();
        String strM98861j = m98861j();
        Placement placementM98860i = m98860i();
        String str2 = placementM98860i != null ? placementM98860i.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String() : null;
        Placement placementM98860i2 = m98860i();
        adInteraction.m95429a(strM98861j, str2, placementM98860i2 != null ? placementM98860i2.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_AMOUNT java.lang.String() : 0, jCurrentTimeMillis, strM97356a, jM98377a, map, getAdTools().m97362k());
        InterfaceC13907pc interfaceC13907pc = this.listener.get();
        if (interfaceC13907pc != null) {
            interfaceC13907pc.mo97420a(this);
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m97224J() {
        IronLog.INTERNAL.verbose(AbstractC14235x.m98831a(this, (String) null, 1, (Object) null));
        getAdTools().getEventSender().getAdInteraction().m95443l(m98861j());
        InterfaceC13907pc interfaceC13907pc = this.listener.get();
        if (interfaceC13907pc != null) {
            interfaceC13907pc.mo97421b(this);
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m97226K() {
        IronLog.INTERNAL.verbose(AbstractC14235x.m98831a(this, (String) null, 1, (Object) null));
        getAdTools().getEventSender().getAdInteraction().m95440i(m98861j());
    }

    /* JADX INFO: renamed from: L */
    private final void m97228L() {
        IronLog.INTERNAL.verbose(AbstractC14235x.m98831a(this, (String) null, 1, (Object) null));
        getAdTools().getEventSender().getAdInteraction().m95442k(m98861j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97231a(C13870oc this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97218G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97232a(C13870oc this$0, int i3, String str) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97233b(i3, str);
    }

    /* JADX INFO: renamed from: b */
    private final void m97233b(int errorCode, String errorMessage) {
        IronLog.INTERNAL.verbose(m98850a("error = " + errorCode + ", " + errorMessage));
        getAdTools().getEventSender().getAdInteraction().m95427a(m98861j(), errorCode, errorMessage, "");
        m98852a(C13728m1.a.FailedToShow);
        IronSourceError ironSourceError = new IronSourceError(errorCode, errorMessage);
        InterfaceC13907pc interfaceC13907pc = this.listener.get();
        if (interfaceC13907pc != null) {
            interfaceC13907pc.mo97419a(ironSourceError, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97234b(C13870oc this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97220H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m97235c(C13870oc this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97222I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m97236d(C13870oc this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97224J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m97237e(C13870oc this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97226K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m97238f(C13870oc this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m97228L();
    }

    /* JADX INFO: renamed from: a */
    public final void m97239a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m98850a("placementName = " + m98861j()));
        try {
            getAdTools().getEventSender().getAdInteraction().m95425a(activity, m98861j());
            if (m98857f() instanceof AdapterAdFullScreenInterface) {
                Object objM98857f = m98857f();
                Intrinsics.m151742h(objM98857f, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
                ((AdapterAdFullScreenInterface) objM98857f).showAd(getCurrentAdData(), this);
            } else {
                ironLog.error(m98850a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                getAdTools().getEventSender().getTroubleshoot().m98579f("showAd - adapter not instance of AdapterAdFullScreenInterface");
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "showAd - exception = " + th.getMessage();
            IronLog.INTERNAL.error(m98850a(str));
            getAdTools().getEventSender().getTroubleshoot().m98579f(str);
            m97233b(C14089t1.m98322h(getInstanceData().getAdFormat()), str);
        }
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: a */
    public void mo97240a(@NotNull InterfaceC13462f0 adInstancePresenter) {
        Intrinsics.m151744j(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.mo94509a(this);
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        m98853a(new Runnable() { // from class: com.ironsource.uy
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97231a(this.f103938b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        m98853a(new Runnable() { // from class: com.ironsource.vy
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97234b(this.f104392b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        m98853a(new Runnable() { // from class: com.ironsource.yy
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97235c(this.f104793b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowFailed(final int errorCode, @Nullable final String errorMessage) {
        m98853a(new Runnable() { // from class: com.ironsource.sy
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97232a(this.f103608b, errorCode, errorMessage);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowSuccess() {
        m98853a(new Runnable() { // from class: com.ironsource.wy
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97236d(this.f104480b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        m98853a(new Runnable() { // from class: com.ironsource.xy
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97237e(this.f104622b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        m98853a(new Runnable() { // from class: com.ironsource.ty
            @Override // java.lang.Runnable
            public final void run() {
                C13870oc.m97238f(this.f103763b);
            }
        });
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: y */
    protected void mo97241y() {
        if (!(m98857f() instanceof AdapterAdFullScreenInterface)) {
            IronLog.INTERNAL.error(m98850a("adapter not instance of AdapterAdFullScreenInterface"));
            return;
        }
        Object objM98857f = m98857f();
        Intrinsics.m151742h(objM98857f, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterAdFullScreenInterface) objM98857f).loadAd(getInstanceData().getAdData(), ContextProvider.getInstance().getCurrentActiveActivity(), this);
    }
}
