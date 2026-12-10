package com.json;

import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.rh */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!\u0012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150%\u0012\b\b\u0002\u0010,\u001a\u00020)\u0012\b\b\u0002\u00100\u001a\u00020-¢\u0006\u0004\bA\u0010BJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006C"}, m150671d2 = {"Lcom/ironsource/rh;", "Lcom/ironsource/tk;", "Lcom/ironsource/mc;", "", "start", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "a", "", "description", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdRequest;", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdRequest;", "adRequest", "Lcom/ironsource/uk;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/uk;", "loadTaskConfig", "Lcom/ironsource/p0;", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAd;", "c", "Lcom/ironsource/p0;", "adLoadTaskListener", "Lcom/ironsource/e5;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/e5;", "auctionResponseFetcher", "Lcom/ironsource/nm;", "e", "Lcom/ironsource/nm;", "networkLoadApi", "Lcom/ironsource/j3;", "f", "Lcom/ironsource/j3;", "analytics", "Lcom/ironsource/y0;", "g", "Lcom/ironsource/y0;", "adObjectFactory", "Lcom/ironsource/mt$c;", "h", "Lcom/ironsource/mt$c;", "timerFactory", "Ljava/util/concurrent/Executor;", "i", "Ljava/util/concurrent/Executor;", "taskFinishedExecutor", "Lcom/ironsource/ta;", "j", "Lcom/ironsource/ta;", "taskStartedTime", "Lcom/ironsource/mt;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/mt;", "loadTimeoutTimer", "Lcom/ironsource/p4;", "l", "Lcom/ironsource/p4;", "auctionDataReporter", "", "m", "Z", "isTaskFinished", "<init>", "(Lcom/unity3d/ironsourceads/interstitial/InterstitialAdRequest;Lcom/ironsource/uk;Lcom/ironsource/p0;Lcom/ironsource/e5;Lcom/ironsource/nm;Lcom/ironsource/j3;Lcom/ironsource/y0;Lcom/ironsource/mt$c;Ljava/util/concurrent/Executor;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13986rh implements InterfaceC14108tk, InterfaceC13739mc {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterstitialAdRequest adRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final LoadTaskConfig loadTaskConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13895p0<InterstitialAd> adLoadTaskListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13423e5 auctionResponseFetcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13843nm networkLoadApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14273y0<InterstitialAd> adObjectFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13813mt.c timerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Executor taskFinishedExecutor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private C14098ta taskStartedTime;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13813mt loadTimeoutTimer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private C13899p4 auctionDataReporter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isTaskFinished;

    /* JADX INFO: renamed from: com.ironsource.rh$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/rh$a", "Lcom/ironsource/mt$a;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13813mt.a {
        a() {
        }

        @Override // com.json.InterfaceC13813mt.a
        /* JADX INFO: renamed from: a */
        public void mo93659a() {
            C13986rh.this.m97744a(C13547hb.f100549a.m95142s());
        }
    }

    public C13986rh(@NotNull InterstitialAdRequest adRequest, @NotNull LoadTaskConfig loadTaskConfig, @NotNull InterfaceC13895p0<InterstitialAd> adLoadTaskListener, @NotNull InterfaceC13423e5 auctionResponseFetcher, @NotNull InterfaceC13843nm networkLoadApi, @NotNull InterfaceC13612j3 analytics, @NotNull InterfaceC14273y0<InterstitialAd> adObjectFactory, @NotNull InterfaceC13813mt.c timerFactory, @NotNull Executor taskFinishedExecutor) {
        Intrinsics.m151744j(adRequest, "adRequest");
        Intrinsics.m151744j(loadTaskConfig, "loadTaskConfig");
        Intrinsics.m151744j(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.m151744j(auctionResponseFetcher, "auctionResponseFetcher");
        Intrinsics.m151744j(networkLoadApi, "networkLoadApi");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(adObjectFactory, "adObjectFactory");
        Intrinsics.m151744j(timerFactory, "timerFactory");
        Intrinsics.m151744j(taskFinishedExecutor, "taskFinishedExecutor");
        this.adRequest = adRequest;
        this.loadTaskConfig = loadTaskConfig;
        this.adLoadTaskListener = adLoadTaskListener;
        this.auctionResponseFetcher = auctionResponseFetcher;
        this.networkLoadApi = networkLoadApi;
        this.analytics = analytics;
        this.adObjectFactory = adObjectFactory;
        this.timerFactory = timerFactory;
        this.taskFinishedExecutor = taskFinishedExecutor;
    }

    public /* synthetic */ C13986rh(InterstitialAdRequest interstitialAdRequest, LoadTaskConfig loadTaskConfig, InterfaceC13895p0 interfaceC13895p0, InterfaceC13423e5 interfaceC13423e5, InterfaceC13843nm interfaceC13843nm, InterfaceC13612j3 interfaceC13612j3, InterfaceC14273y0 interfaceC14273y0, InterfaceC13813mt.c cVar, Executor executor, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(interstitialAdRequest, loadTaskConfig, interfaceC13895p0, interfaceC13423e5, interfaceC13843nm, interfaceC13612j3, interfaceC14273y0, (i3 & 128) != 0 ? new InterfaceC13813mt.d() : cVar, (i3 & 256) != 0 ? C14176ve.f104298a.m98657c() : executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97740a(C13986rh this$0, IronSourceError error) {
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
            c13899p4.mo97368a("onAdInstanceDidFailToLoad");
        }
        this$0.adLoadTaskListener.onAdLoadFailed(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97741a(C13986rh this$0, C13802mi adInstance) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInstance, "$adInstance");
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
            c13899p4.mo97369b("onAdInstanceDidLoad");
        }
        InterfaceC14273y0<InterstitialAd> interfaceC14273y0 = this$0.adObjectFactory;
        C13899p4 c13899p5 = this$0.auctionDataReporter;
        Intrinsics.m151741g(c13899p5);
        this$0.adLoadTaskListener.mo94318a(interfaceC14273y0.mo97102a(adInstance, c13899p5));
    }

    /* JADX INFO: renamed from: a */
    public final void m97744a(@NotNull final IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        this.taskFinishedExecutor.execute(new Runnable() { // from class: com.ironsource.l00
            @Override // java.lang.Runnable
            public final void run() {
                C13986rh.m97740a(this.f101028b, error);
            }
        });
    }

    @Override // com.json.InterfaceC13739mc
    /* JADX INFO: renamed from: a */
    public void mo93761a(@NotNull final C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        this.taskFinishedExecutor.execute(new Runnable() { // from class: com.ironsource.m00
            @Override // java.lang.Runnable
            public final void run() {
                C13986rh.m97741a(this.f101193b, adInstance);
            }
        });
    }

    @Override // com.json.InterfaceC13739mc
    /* JADX INFO: renamed from: a */
    public void mo93762a(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        m97744a(C13547hb.f100549a.m95125c(description));
    }

    @Override // com.json.InterfaceC14108tk
    public void start() {
        this.taskStartedTime = new C14098ta();
        this.analytics.mo93625a(new C13465f3.Provider(this.loadTaskConfig.m98532f()), new C13465f3.InstanceType(this.loadTaskConfig.m98533g().getValue()), new C13465f3.AdIdentifier(this.adRequest.getCom.ironsource.sdk.controller.f.b.c java.lang.String()));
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
            m97744a(((C13433ef) thM150688e).getError());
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
        C13695lc c13695lc = new C13695lc();
        c13695lc.m95868a(this);
        C13802mi adInstance = new C13839ni(this.adRequest.getProviderName().value(), c13695lc).m97108a(enumC13516ghM98533g.m94906b(EnumC13516gh.Bidder)).m97110b(this.loadTaskConfig.m98535i()).m97106a(this.adRequest.getCom.ironsource.sdk.controller.f.b.c java.lang.String()).m97107a(MapsKt.m151216u(new C13521gm().m94928a(), C13320bc.f99382a.m93666a(this.adRequest.getExtraParams()))).m97104a();
        InterfaceC13612j3 interfaceC13612j4 = this.analytics;
        String strM96966e = adInstance.m96966e();
        Intrinsics.m151743i(strM96966e, "adInstance.id");
        interfaceC13612j4.mo93625a(new C13465f3.AdIdentifier(strM96966e));
        C13917pm c13917pm = new C13917pm(c13313b5, this.loadTaskConfig.m98536j());
        this.auctionDataReporter = new C13899p4(new InstanceInformation(this.adRequest.getInstanceId(), enumC13516ghM98533g.getValue(), c13313b5.m93629a()), new C13748d(), c13313b5.getAuctionReportUrls());
        InterfaceC13347c3.d.INSTANCE.m93841c().mo93795a(this.analytics);
        InterfaceC13843nm interfaceC13843nm = this.networkLoadApi;
        Intrinsics.m151743i(adInstance, "adInstance");
        interfaceC13843nm.mo97144a(adInstance, c13917pm);
    }
}
