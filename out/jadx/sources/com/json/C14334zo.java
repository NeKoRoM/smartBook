package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ironsourceads.rewarded.RewardedAdInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.zo */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001Be\b\u0000\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010%\u001a\u00020#\u0012\b\b\u0002\u0010)\u001a\u00020&\u0012\b\b\u0002\u0010-\u001a\u00020*\u0012\b\b\u0002\u00101\u001a\u00020.\u0012\b\b\u0002\u00105\u001a\u000202\u0012\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000006¢\u0006\u0004\bF\u0010GJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0005\u0010\u000bJ\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0004R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010?\u001a\u00020:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b\u001c\u0010=\"\u0004\b\u0005\u0010>R$\u0010E\u001a\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b \u0010C\"\u0004\b\u0005\u0010D¨\u0006H"}, m150671d2 = {"Lcom/ironsource/zo;", "Lcom/ironsource/nc;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Landroid/app/Activity;", "activity", "(Landroid/app/Activity;)V", "onAdInstanceDidShow", "", "description", "onAdInstanceDidBecomeVisible", "()V", "onAdInstanceDidClick", "onAdInstanceDidDismiss", "demandSourceId", "", "amount", "onAdInstanceDidReward", "finalize", "Lcom/ironsource/mi;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/w0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/w0;", "adNetworkShow", "Lcom/ironsource/q4;", "c", "Lcom/ironsource/q4;", "auctionDataReporter", "Lcom/ironsource/j3;", "Lcom/ironsource/j3;", "analytics", "Lcom/ironsource/em;", "e", "Lcom/ironsource/em;", "networkDestroyAPI", "Lcom/ironsource/jt;", "f", "Lcom/ironsource/jt;", "threadManager", "Lcom/ironsource/mg;", "g", "Lcom/ironsource/mg;", "sessionDepthService", "Lcom/ironsource/mg$a;", "h", "Lcom/ironsource/mg$a;", "sessionDepthServiceEditor", "", "i", "Ljava/util/Map;", "retainer", "Lcom/unity3d/ironsourceads/rewarded/RewardedAdInfo;", "j", "Lcom/unity3d/ironsourceads/rewarded/RewardedAdInfo;", "()Lcom/unity3d/ironsourceads/rewarded/RewardedAdInfo;", "(Lcom/unity3d/ironsourceads/rewarded/RewardedAdInfo;)V", "adInfo", "Lcom/ironsource/ap;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/ap;", "()Lcom/ironsource/ap;", "(Lcom/ironsource/ap;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/mi;Lcom/ironsource/w0;Lcom/ironsource/q4;Lcom/ironsource/j3;Lcom/ironsource/em;Lcom/ironsource/jt;Lcom/ironsource/mg;Lcom/ironsource/mg$a;Ljava/util/Map;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14334zo implements InterfaceC13833nc {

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
    private final Map<String, C14334zo> retainer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private RewardedAdInfo adInfo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13296ap listener;

    public C14334zo(@NotNull C13802mi adInstance, @NotNull InterfaceC14199w0 adNetworkShow, @NotNull InterfaceC13936q4 auctionDataReporter, @NotNull InterfaceC13612j3 analytics, @NotNull InterfaceC13440em networkDestroyAPI, @NotNull InterfaceC13638jt threadManager, @NotNull InterfaceC13800mg sessionDepthService, @NotNull InterfaceC13800mg.a sessionDepthServiceEditor, @NotNull Map<String, C14334zo> retainer) {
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
        this.adInfo = new RewardedAdInfo(strM96967f, strM96966e);
        C13695lc c13695lc = new C13695lc();
        this.adInstance.m96961a(c13695lc);
        c13695lc.m95869a(this);
    }

    public /* synthetic */ C14334zo(C13802mi c13802mi, InterfaceC14199w0 interfaceC14199w0, InterfaceC13936q4 interfaceC13936q4, InterfaceC13612j3 interfaceC13612j3, InterfaceC13440em interfaceC13440em, InterfaceC13638jt interfaceC13638jt, InterfaceC13800mg interfaceC13800mg, InterfaceC13800mg.a aVar, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13802mi, interfaceC14199w0, interfaceC13936q4, interfaceC13612j3, (i3 & 16) != 0 ? new C13484fm() : interfaceC13440em, (i3 & 32) != 0 ? C14176ve.f104298a : interfaceC13638jt, (i3 & 64) != 0 ? C13439el.INSTANCE.m94448d().mo94427k() : interfaceC13800mg, (i3 & 128) != 0 ? C13439el.INSTANCE.m94447a().mo94421e() : aVar, map);
    }

    /* JADX INFO: renamed from: a */
    private final void m99204a(final IronSourceError error) {
        this.retainer.remove(this.adInfo.getAdId());
        InterfaceC13347c3.a.INSTANCE.m93806a(new C13465f3.ErrorCode(error.getErrorCode()), new C13465f3.ErrorReason(error.getErrorMessage())).mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.f20
            @Override // java.lang.Runnable
            public final void run() {
                C14334zo.m99206a(this.f100097b, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99205a(C14334zo this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13347c3.d.INSTANCE.m93839b().mo93795a(this$0.analytics);
        this$0.networkDestroyAPI.mo94464a(this$0.adInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99206a(C14334zo this$0, IronSourceError error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        InterfaceC13296ap interfaceC13296ap = this$0.listener;
        if (interfaceC13296ap != null) {
            interfaceC13296ap.onRewardedAdFailedToShow(error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m99207b(C14334zo this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13296ap interfaceC13296ap = this$0.listener;
        if (interfaceC13296ap != null) {
            interfaceC13296ap.onRewardedAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m99208c(C14334zo this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13296ap interfaceC13296ap = this$0.listener;
        if (interfaceC13296ap != null) {
            interfaceC13296ap.onRewardedAdDismissed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m99209d(C14334zo this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13296ap interfaceC13296ap = this$0.listener;
        if (interfaceC13296ap != null) {
            interfaceC13296ap.onUserEarnedReward();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m99210e(C14334zo this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC13296ap interfaceC13296ap = this$0.listener;
        if (interfaceC13296ap != null) {
            interfaceC13296ap.onRewardedAdShown();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m99217a() {
        AbstractC13377cx.m94144a(this.threadManager, new Runnable() { // from class: com.ironsource.g20
            @Override // java.lang.Runnable
            public final void run() {
                C14334zo.m99205a(this.f100291b);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m99218a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.retainer.put(this.adInfo.getAdId(), this);
        if (!this.adNetworkShow.mo98744a(this.adInstance)) {
            m99204a(C13547hb.f100549a.m95143t());
        } else {
            InterfaceC13347c3.a.INSTANCE.m93811d(new InterfaceC13502g3[0]).mo93795a(this.analytics);
            this.adNetworkShow.mo98743a(activity, this.adInstance);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m99219a(@Nullable InterfaceC13296ap interfaceC13296ap) {
        this.listener = interfaceC13296ap;
    }

    /* JADX INFO: renamed from: a */
    public final void m99220a(@NotNull RewardedAdInfo rewardedAdInfo) {
        Intrinsics.m151744j(rewardedAdInfo, "<set-?>");
        this.adInfo = rewardedAdInfo;
    }

    @Override // com.json.InterfaceC13833nc
    /* JADX INFO: renamed from: a */
    public void mo97097a(@Nullable String description) {
        m99204a(C13547hb.f100549a.m95124c(new IronSourceError(0, description)));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final RewardedAdInfo getAdInfo() {
        return this.adInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC13296ap getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m99223d() {
        boolean zMo98744a = this.adNetworkShow.mo98744a(this.adInstance);
        InterfaceC13347c3.a.INSTANCE.m93807a(zMo98744a).mo93795a(this.analytics);
        return zMo98744a;
    }

    protected final void finalize() {
        m99217a();
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidBecomeVisible() {
        InterfaceC13347c3.a.INSTANCE.m93813f(new InterfaceC13502g3[0]).mo93795a(this.analytics);
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidClick() {
        InterfaceC13347c3.a.INSTANCE.m93805a().mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.j20
            @Override // java.lang.Runnable
            public final void run() {
                C14334zo.m99207b(this.f100777b);
            }
        });
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidDismiss() {
        this.retainer.remove(this.adInfo.getAdId());
        InterfaceC13347c3.a.INSTANCE.m93808a(new InterfaceC13502g3[0]).mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.e20
            @Override // java.lang.Runnable
            public final void run() {
                C14334zo.m99208c(this.f99965b);
            }
        });
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidReward(@Nullable String demandSourceId, int amount) {
        C13465f3.RewardName uVar = new C13465f3.RewardName("Virtual Item");
        C13465f3.RewardAmount tVar = new C13465f3.RewardAmount(1);
        C13465f3.Placement qVar = new C13465f3.Placement("DefaultRewardedVideo");
        String transId = IronSourceUtils.getTransId(System.currentTimeMillis(), this.adInstance.m96968g());
        Intrinsics.m151743i(transId, "getTransId(System.curren…illis(), adInstance.name)");
        InterfaceC13347c3.a.INSTANCE.m93810c(uVar, tVar, qVar, new C13465f3.TransId(transId)).mo93795a(this.analytics);
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.i20
            @Override // java.lang.Runnable
            public final void run() {
                C14334zo.m99209d(this.f100627b);
            }
        });
    }

    @Override // com.json.InterfaceC13833nc
    public void onAdInstanceDidShow() {
        InterfaceC13800mg interfaceC13800mg = this.sessionDepthService;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        InterfaceC13347c3.a.INSTANCE.m93809b(new C13465f3.SessionDepth(interfaceC13800mg.mo95405a(ad_unit))).mo93795a(this.analytics);
        this.sessionDepthServiceEditor.mo95406b(ad_unit);
        this.auctionDataReporter.mo97370c("onAdInstanceDidShow");
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.h20
            @Override // java.lang.Runnable
            public final void run() {
                C14334zo.m99210e(this.f100453b);
            }
        });
    }
}
