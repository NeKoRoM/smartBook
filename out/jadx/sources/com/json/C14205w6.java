package com.json;

import android.content.Context;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AdapterUtils;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.w6 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Ba\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020$\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(\u0012\u0006\u00100\u001a\u00020-\u0012\b\b\u0002\u00104\u001a\u000201\u0012\b\b\u0002\u00108\u001a\u000205¢\u0006\u0004\bI\u0010JJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, m150671d2 = {"Lcom/ironsource/w6;", "Lcom/ironsource/tk;", "Lcom/ironsource/t5;", "", "start", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/jf;", "adContainer", "onBannerLoadSuccess", "", "description", "onBannerLoadFail", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "a", "(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V", "Lcom/unity3d/ironsourceads/banner/BannerAdRequest;", "Lcom/unity3d/ironsourceads/banner/BannerAdRequest;", "adRequest", "Lcom/unity3d/ironsourceads/AdSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/AdSize;", "size", "Lcom/ironsource/e5;", "c", "Lcom/ironsource/e5;", "auctionResponseFetcher", "Lcom/ironsource/uk;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/uk;", "loadTaskConfig", "Lcom/ironsource/nm;", "e", "Lcom/ironsource/nm;", "networkLoadApi", "Lcom/ironsource/j3;", "f", "Lcom/ironsource/j3;", "analytics", "Lcom/ironsource/p0;", "Lcom/unity3d/ironsourceads/banner/BannerAdView;", "g", "Lcom/ironsource/p0;", "adLoadTaskListener", "Lcom/ironsource/w5;", "h", "Lcom/ironsource/w5;", "adLayoutFactory", "Lcom/ironsource/mt$c;", "i", "Lcom/ironsource/mt$c;", "timerFactory", "Ljava/util/concurrent/Executor;", "j", "Ljava/util/concurrent/Executor;", "taskFinishedExecutor", "Lcom/ironsource/ta;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/ta;", "taskStartedTime", "Lcom/ironsource/mt;", "l", "Lcom/ironsource/mt;", "loadTimeoutTimer", "Lcom/ironsource/p4;", "m", "Lcom/ironsource/p4;", "auctionDataReporter", "", C13832nb.f102296q, "Z", "isTaskFinished", "<init>", "(Lcom/unity3d/ironsourceads/banner/BannerAdRequest;Lcom/unity3d/ironsourceads/AdSize;Lcom/ironsource/e5;Lcom/ironsource/uk;Lcom/ironsource/nm;Lcom/ironsource/j3;Lcom/ironsource/p0;Lcom/ironsource/w5;Lcom/ironsource/mt$c;Ljava/util/concurrent/Executor;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14205w6 implements InterfaceC14108tk, InterfaceC14093t5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BannerAdRequest adRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AdSize size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13423e5 auctionResponseFetcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final LoadTaskConfig loadTaskConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13843nm networkLoadApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13895p0<BannerAdView> adLoadTaskListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14204w5 adLayoutFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13813mt.c timerFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Executor taskFinishedExecutor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private C14098ta taskStartedTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13813mt loadTimeoutTimer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private C13899p4 auctionDataReporter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isTaskFinished;

    /* JADX INFO: renamed from: com.ironsource.w6$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/w6$a", "Lcom/ironsource/mt$a;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13813mt.a {
        a() {
        }

        @Override // com.json.InterfaceC13813mt.a
        /* JADX INFO: renamed from: a */
        public void mo93659a() {
            C14205w6.this.m98760a(C13547hb.f100549a.m95142s());
        }
    }

    public C14205w6(@NotNull BannerAdRequest adRequest, @NotNull AdSize size, @NotNull InterfaceC13423e5 auctionResponseFetcher, @NotNull LoadTaskConfig loadTaskConfig, @NotNull InterfaceC13843nm networkLoadApi, @NotNull InterfaceC13612j3 analytics, @NotNull InterfaceC13895p0<BannerAdView> adLoadTaskListener, @NotNull InterfaceC14204w5 adLayoutFactory, @NotNull InterfaceC13813mt.c timerFactory, @NotNull Executor taskFinishedExecutor) {
        Intrinsics.m151744j(adRequest, "adRequest");
        Intrinsics.m151744j(size, "size");
        Intrinsics.m151744j(auctionResponseFetcher, "auctionResponseFetcher");
        Intrinsics.m151744j(loadTaskConfig, "loadTaskConfig");
        Intrinsics.m151744j(networkLoadApi, "networkLoadApi");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.m151744j(adLayoutFactory, "adLayoutFactory");
        Intrinsics.m151744j(timerFactory, "timerFactory");
        Intrinsics.m151744j(taskFinishedExecutor, "taskFinishedExecutor");
        this.adRequest = adRequest;
        this.size = size;
        this.auctionResponseFetcher = auctionResponseFetcher;
        this.loadTaskConfig = loadTaskConfig;
        this.networkLoadApi = networkLoadApi;
        this.analytics = analytics;
        this.adLoadTaskListener = adLoadTaskListener;
        this.adLayoutFactory = adLayoutFactory;
        this.timerFactory = timerFactory;
        this.taskFinishedExecutor = taskFinishedExecutor;
    }

    public /* synthetic */ C14205w6(BannerAdRequest bannerAdRequest, AdSize adSize, InterfaceC13423e5 interfaceC13423e5, LoadTaskConfig loadTaskConfig, InterfaceC13843nm interfaceC13843nm, InterfaceC13612j3 interfaceC13612j3, InterfaceC13895p0 interfaceC13895p0, InterfaceC14204w5 interfaceC14204w5, InterfaceC13813mt.c cVar, Executor executor, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(bannerAdRequest, adSize, interfaceC13423e5, loadTaskConfig, interfaceC13843nm, interfaceC13612j3, interfaceC13895p0, interfaceC14204w5, (i3 & 256) != 0 ? new InterfaceC13813mt.d() : cVar, (i3 & 512) != 0 ? C14176ve.f104298a.m98657c() : executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98756a(C14205w6 this$0, IronSourceError error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        if (this$0.isTaskFinished) {
            return;
        }
        this$0.isTaskFinished = true;
        InterfaceC13813mt interfaceC13813mt = this$0.loadTimeoutTimer;
        if (interfaceC13813mt != null) {
            interfaceC13813mt.cancel();
        }
        InterfaceC13347c3.c.Companion companion = InterfaceC13347c3.c.INSTANCE;
        C13465f3.ErrorCode errorCode = new C13465f3.ErrorCode(error.getErrorCode());
        C13465f3.ErrorReason errorReason = new C13465f3.ErrorReason(error.getErrorMessage());
        C14098ta c14098ta = this$0.taskStartedTime;
        if (c14098ta == null) {
            Intrinsics.m151734B("taskStartedTime");
            c14098ta = null;
        }
        companion.m93820a(errorCode, errorReason, new C13465f3.Duration(C14098ta.m98377a(c14098ta))).mo93795a(this$0.analytics);
        C13899p4 c13899p4 = this$0.auctionDataReporter;
        if (c13899p4 != null) {
            c13899p4.mo97368a("onBannerLoadFail");
        }
        this$0.adLoadTaskListener.onAdLoadFailed(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98757a(C14205w6 this$0, C13802mi adInstance, C13624jf adContainer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInstance, "$adInstance");
        Intrinsics.m151744j(adContainer, "$adContainer");
        if (this$0.isTaskFinished) {
            return;
        }
        this$0.isTaskFinished = true;
        InterfaceC13813mt interfaceC13813mt = this$0.loadTimeoutTimer;
        if (interfaceC13813mt != null) {
            interfaceC13813mt.cancel();
        }
        C14098ta c14098ta = this$0.taskStartedTime;
        if (c14098ta == null) {
            Intrinsics.m151734B("taskStartedTime");
            c14098ta = null;
        }
        InterfaceC13347c3.c.INSTANCE.m93821a(new C13465f3.Duration(C14098ta.m98377a(c14098ta))).mo93795a(this$0.analytics);
        C13899p4 c13899p4 = this$0.auctionDataReporter;
        if (c13899p4 != null) {
            c13899p4.mo97369b("onBannerLoadSuccess");
        }
        InterfaceC14204w5 interfaceC14204w5 = this$0.adLayoutFactory;
        C13899p4 c13899p5 = this$0.auctionDataReporter;
        Intrinsics.m151741g(c13899p5);
        this$0.adLoadTaskListener.mo94318a(interfaceC14204w5.mo98755a(adInstance, adContainer, c13899p5));
    }

    /* JADX INFO: renamed from: a */
    public final void m98760a(@NotNull final IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        this.taskFinishedExecutor.execute(new Runnable() { // from class: com.ironsource.a10
            @Override // java.lang.Runnable
            public final void run() {
                C14205w6.m98756a(this.f95346b, error);
            }
        });
    }

    @Override // com.json.InterfaceC14093t5
    public void onBannerLoadFail(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        m98760a(C13547hb.f100549a.m95125c(description));
    }

    @Override // com.json.InterfaceC14093t5
    public void onBannerLoadSuccess(@NotNull final C13802mi adInstance, @NotNull final C13624jf adContainer) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(adContainer, "adContainer");
        this.taskFinishedExecutor.execute(new Runnable() { // from class: com.ironsource.z00
            @Override // java.lang.Runnable
            public final void run() {
                C14205w6.m98757a(this.f104803b, adInstance, adContainer);
            }
        });
    }

    @Override // com.json.InterfaceC14108tk
    public void start() {
        this.taskStartedTime = new C14098ta();
        this.analytics.mo93625a(new C13465f3.Provider(this.loadTaskConfig.m98532f()), new C13465f3.InstanceType(this.loadTaskConfig.m98533g().getValue()), new C13465f3.c(this.size), new C13465f3.AdIdentifier(this.adRequest.getCom.ironsource.sdk.controller.f.b.c java.lang.String()));
        InterfaceC13347c3.c.INSTANCE.m93819a().mo93795a(this.analytics);
        long jM98534h = this.loadTaskConfig.m98534h();
        InterfaceC13813mt.c cVar = this.timerFactory;
        InterfaceC13813mt.b bVar = new InterfaceC13813mt.b();
        bVar.m97029b(jM98534h);
        Unit unit = Unit.f175455a;
        InterfaceC13813mt interfaceC13813mtMo97030a = cVar.mo97030a(bVar);
        this.loadTimeoutTimer = interfaceC13813mtMo97030a;
        if (interfaceC13813mtMo97030a != null) {
            interfaceC13813mtMo97030a.mo97025a(new a());
        }
        Object objMo94190a = this.auctionResponseFetcher.mo94190a();
        Throwable thM150688e = Result.m150688e(objMo94190a);
        if (thM150688e != null) {
            Intrinsics.m151742h(thM150688e, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.error.ISException");
            m98760a(((C13433ef) thM150688e).getError());
            objMo94190a = null;
        }
        C13313b5 c13313b5 = (C13313b5) objMo94190a;
        if (c13313b5 == null) {
            return;
        }
        InterfaceC13612j3 interfaceC13612j3 = this.analytics;
        String auctionId = c13313b5.getAuctionId();
        if (auctionId != null) {
            interfaceC13612j3.mo93625a(new C13465f3.AuctionId(auctionId));
        }
        JSONObject genericParams = c13313b5.getGenericParams();
        if (genericParams != null) {
            interfaceC13612j3.mo93625a(new C13465f3.GenericParams(genericParams));
        }
        String strM93629a = c13313b5.m93629a();
        if (strM93629a != null) {
            interfaceC13612j3.mo93625a(new C13465f3.DynamicDemandSourceId(strM93629a));
        }
        EnumC13516gh enumC13516ghM98533g = this.loadTaskConfig.m98533g();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        C13551hf c13551hf = new C13551hf(AdapterUtils.dpToPixels(applicationContext, this.size.getWidth()), AdapterUtils.dpToPixels(applicationContext, this.size.getHeight()), this.size.getSizeDescription());
        C13367cn c13367cn = new C13367cn();
        c13367cn.m94056a(this);
        C13802mi adInstance = new C13839ni(this.adRequest.getProviderName().value(), c13367cn).m97108a(enumC13516ghM98533g.m94906b(EnumC13516gh.Bidder)).m97105a(c13551hf).m97110b(this.loadTaskConfig.m98535i()).m97106a(this.adRequest.getCom.ironsource.sdk.controller.f.b.c java.lang.String()).m97107a(new C13521gm().m94928a()).m97104a();
        C13917pm c13917pm = new C13917pm(c13313b5, this.loadTaskConfig.m98536j());
        this.auctionDataReporter = new C13899p4(new InstanceInformation(this.adRequest.getInstanceId(), enumC13516ghM98533g.getValue(), c13313b5.m93629a()), new C13748d(), c13313b5.getAuctionReportUrls());
        InterfaceC13347c3.d.INSTANCE.m93841c().mo93795a(this.analytics);
        InterfaceC13843nm interfaceC13843nm = this.networkLoadApi;
        Intrinsics.m151743i(adInstance, "adInstance");
        interfaceC13843nm.mo97144a(adInstance, c13917pm);
    }
}
