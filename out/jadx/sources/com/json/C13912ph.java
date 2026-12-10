package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ironsourceads.interstitial.InterstitialAdInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ph */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001Be\b\u0000\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010%\u001a\u00020#\u0012\b\b\u0002\u0010)\u001a\u00020&\u0012\b\b\u0002\u0010-\u001a\u00020*\u0012\b\b\u0002\u00101\u001a\u00020.\u0012\b\b\u0002\u00105\u001a\u000202\u0012\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000006¢\u0006\u0004\bF\u0010GJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0005\u0010\u000bJ\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0004R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010?\u001a\u00020:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b\u001c\u0010=\"\u0004\b\u0005\u0010>R$\u0010E\u001a\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b \u0010C\"\u0004\b\u0005\u0010D¨\u0006H"}, m150671d2 = {"Lcom/ironsource/ph;", "Lcom/ironsource/nc;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Landroid/app/Activity;", "activity", "(Landroid/app/Activity;)V", "onAdInstanceDidShow", "", "description", "onAdInstanceDidBecomeVisible", "()V", "onAdInstanceDidClick", "onAdInstanceDidDismiss", "demandSourceId", "", "amount", "onAdInstanceDidReward", "finalize", "Lcom/ironsource/mi;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/w0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/w0;", "adNetworkShow", "Lcom/ironsource/q4;", "c", "Lcom/ironsource/q4;", "auctionDataReporter", "Lcom/ironsource/j3;", "Lcom/ironsource/j3;", "analytics", "Lcom/ironsource/em;", "e", "Lcom/ironsource/em;", "networkDestroyAPI", "Lcom/ironsource/jt;", "f", "Lcom/ironsource/jt;", "threadManager", "Lcom/ironsource/mg;", "g", "Lcom/ironsource/mg;", "sessionDepthService", "Lcom/ironsource/mg$a;", "h", "Lcom/ironsource/mg$a;", "sessionDepthServiceEditor", "", "i", "Ljava/util/Map;", "retainer", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdInfo;", "j", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdInfo;", "()Lcom/unity3d/ironsourceads/interstitial/InterstitialAdInfo;", "(Lcom/unity3d/ironsourceads/interstitial/InterstitialAdInfo;)V", "adInfo", "Lcom/ironsource/qh;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/qh;", "()Lcom/ironsource/qh;", "(Lcom/ironsource/qh;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/mi;Lcom/ironsource/w0;Lcom/ironsource/q4;Lcom/ironsource/j3;Lcom/ironsource/em;Lcom/ironsource/jt;Lcom/ironsource/mg;Lcom/ironsource/mg$a;Ljava/util/Map;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13912ph implements InterfaceC13833nc {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private C13802mi adInstance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private InterfaceC14199w0 adNetworkShow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13936q4 auctionDataReporter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13612j3 analytics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13440em networkDestroyAPI;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13638jt threadManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13800mg sessionDepthService;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13800mg.a sessionDepthServiceEditor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13912ph> retainer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private InterstitialAdInfo adInfo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13949qh listener;

    public C13912ph(@NotNull C13802mi adInstance, @NotNull InterfaceC14199w0 adNetworkShow, @NotNull InterfaceC13936q4 auctionDataReporter, @NotNull InterfaceC13612j3 analytics, @NotNull InterfaceC13440em networkDestroyAPI, @NotNull InterfaceC13638jt threadManager, @NotNull InterfaceC13800mg sessionDepthService, @NotNull InterfaceC13800mg.a sessionDepthServiceEditor, @NotNull Map<String, C13912ph> retainer) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(adNetworkShow, "adNetworkShow");
        Intrinsics.m151744j(auctionDataReporter, "auctionDataReporter");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(networkDestroyAPI, "networkDestroyAPI");
        Intrinsics.m151744j(threadManager, "threadManager");
        Intrinsics.m151744j(sessionDepthService, "sessionDepthService");
        Intrinsics.m151744j(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        Intrinsics.m151744j(retainer, "retainer");
        this.adInstance = adInstance;
        this.adNetworkShow = adNetworkShow;
        this.auctionDataReporter = auctionDataReporter;
        this.analytics = analytics;
        this.networkDestroyAPI = networkDestroyAPI;
        this.threadManager = threadManager;
        this.sessionDepthService = sessionDepthService;
        this.sessionDepthServiceEditor = sessionDepthServiceEditor;
        this.retainer = retainer;
        String strM96967f = adInstance.m96967f();
        Intrinsics.m151743i(strM96967f, "adInstance.instanceId");
        String strM96966e = this.adInstance.m96966e();
        Intrinsics.m151743i(strM96966e, "adInstance.id");
        this.adInfo = new InterstitialAdInfo(strM96967f, strM96966e);
        C13695lc c13695lc = new C13695lc();
        this.adInstance.m96961a(c13695lc);
        c13695lc.m95869a(this);
    }

    public /* synthetic */ C13912ph(C13802mi c13802mi, InterfaceC14199w0 interfaceC14199w0, InterfaceC13936q4 interfaceC13936q4, InterfaceC13612j3 interfaceC13612j3, InterfaceC13440em interfaceC13440em, InterfaceC13638jt interfaceC13638jt, InterfaceC13800mg interfaceC13800mg, InterfaceC13800mg.a aVar, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13802mi, interfaceC14199w0, interfaceC13936q4, interfaceC13612j3, (i3 & 16) != 0 ? new C13484fm() : interfaceC13440em, (i3 & 32) != 0 ? C14176ve.f104298a : interfaceC13638jt, (i3 & 64) != 0 ? C13439el.INSTANCE.m94448d().mo94427k() : interfaceC13800mg, (i3 & 128) != 0 ? C13439el.INSTANCE.m94447a().mo94421e() : aVar, map);
    }

    /* JADX INFO: renamed from: a */
    private final void m97438a(final IronSourceError error) {
        this.retainer.remove(this.adInfo.getAdId());
        InterfaceC13347c3.a.INSTANCE.m93806a(new C13465f3.ErrorCode(error.getErrorCode()), new C13465f3.ErrorReason(error.getErrorMessage())).mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.pz
            @Override // java.lang.Runnable
            public final void run() {
                C13912ph.m97440a(this.f102576b, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97439a(C13912ph this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13347c3.d.INSTANCE.m93839b().mo93795a(this$0.analytics);
        this$0.networkDestroyAPI.mo94464a(this$0.adInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97440a(C13912ph this$0, IronSourceError error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        InterfaceC13949qh interfaceC13949qh = this$0.listener;
        if (interfaceC13949qh != null) {
            interfaceC13949qh.onAdInstanceDidFailedToShow(error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97441b(C13912ph this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13949qh interfaceC13949qh = this$0.listener;
        if (interfaceC13949qh != null) {
            interfaceC13949qh.onAdInstanceDidClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m97442c(C13912ph this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13949qh interfaceC13949qh = this$0.listener;
        if (interfaceC13949qh != null) {
            interfaceC13949qh.onAdInstanceDidDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m97443d(C13912ph this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13949qh interfaceC13949qh = this$0.listener;
        if (interfaceC13949qh != null) {
            interfaceC13949qh.onAdInstanceDidShow();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m97449a() {
        AbstractC13377cx.m94144a(this.threadManager, new Runnable() { // from class: com.ironsource.oz
            @Override // java.lang.Runnable
            public final void run() {
                C13912ph.m97439a(this.f102462b);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m97450a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.retainer.put(this.adInfo.getAdId(), this);
        if (!this.adNetworkShow.mo98744a(this.adInstance)) {
            m97438a(C13547hb.f100549a.m95143t());
        } else {
            InterfaceC13347c3.a.INSTANCE.m93811d(new InterfaceC13502g3[0]).mo93795a(this.analytics);
            this.adNetworkShow.mo98743a(activity, this.adInstance);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m97451a(@Nullable InterfaceC13949qh interfaceC13949qh) {
        this.listener = interfaceC13949qh;
    }

    /* JADX INFO: renamed from: a */
    public final void m97452a(@NotNull InterstitialAdInfo interstitialAdInfo) {
        Intrinsics.m151744j(interstitialAdInfo, "<set-?>");
        this.adInfo = interstitialAdInfo;
    }

    @Override // com.json.InterfaceC13833nc
    /* JADX INFO: renamed from: a */
    public void mo97097a(@Nullable String description) {
        m97438a(C13547hb.f100549a.m95124c(new IronSourceError(0, description)));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterstitialAdInfo getAdInfo() {
        return this.adInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC13949qh getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m97455d() {
        boolean zMo98744a = this.adNetworkShow.mo98744a(this.adInstance);
        InterfaceC13347c3.a.INSTANCE.m93807a(zMo98744a).mo93795a(this.analytics);
        return zMo98744a;
    }

    protected final void finalize() {
        m97449a();
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidBecomeVisible() {
        InterfaceC13347c3.a.INSTANCE.m93813f(new InterfaceC13502g3[0]).mo93795a(this.analytics);
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidClick() {
        InterfaceC13347c3.a.INSTANCE.m93805a().mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.mz
            @Override // java.lang.Runnable
            public final void run() {
                C13912ph.m97441b(this.f102205b);
            }
        });
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidDismiss() {
        this.retainer.remove(this.adInfo.getAdId());
        InterfaceC13347c3.a.INSTANCE.m93808a(new InterfaceC13502g3[0]).mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.qz
            @Override // java.lang.Runnable
            public final void run() {
                C13912ph.m97442c(this.f102782b);
            }
        });
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidReward(@Nullable String demandSourceId, int amount) {
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidShow() {
        InterfaceC13800mg interfaceC13800mg = this.sessionDepthService;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        InterfaceC13347c3.a.INSTANCE.m93809b(new C13465f3.SessionDepth(interfaceC13800mg.mo95405a(ad_unit))).mo93795a(this.analytics);
        this.sessionDepthServiceEditor.mo95406b(ad_unit);
        this.auctionDataReporter.mo97370c("onAdInstanceDidShow");
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.nz
            @Override // java.lang.Runnable
            public final void run() {
                C13912ph.m97443d(this.f102365b);
            }
        });
    }
}
