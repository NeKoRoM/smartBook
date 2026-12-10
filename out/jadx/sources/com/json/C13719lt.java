package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.lt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\bB7\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\bB\u0010CJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J#\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00101\u001a\b\u0018\u00010.R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00103\u001a\u00060.R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006D"}, m150671d2 = {"Lcom/ironsource/lt;", "Lcom/ironsource/c7;", "Lcom/ironsource/f2;", "", "h", "", "Lcom/ironsource/xn;", "triggers", "a", "([Lcom/ironsource/xn;)V", "j", "g", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/p1;", "adUnitCallback", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "f", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/p6;", "Lcom/ironsource/p6;", "bannerContainer", "Lcom/ironsource/d7;", "Lcom/ironsource/d7;", "bannerStrategyListener", "Lcom/ironsource/g6;", "Lcom/ironsource/g6;", "bannerAdUnitFactory", "Lcom/ironsource/tt;", "Lcom/ironsource/tt;", "taskScheduler", "Lcom/ironsource/p3;", "Lcom/ironsource/p3;", "appLifecycleTrigger", "Lcom/ironsource/gu;", "Lcom/ironsource/gu;", "viewVisibilityTrigger", "Lcom/ironsource/cl;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/cl;", "manualTrigger", "Lcom/ironsource/lt$a;", "l", "Lcom/ironsource/lt$a;", "currentBanner", "m", "nextBanner", "", C13832nb.f102296q, "Z", "isShowCountdownFinished", "o", "isFirstShow", TtmlNode.TAG_P, "Lcom/ironsource/p1;", CampaignEx.JSON_KEY_AD_Q, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "Lcom/ironsource/c7$b;", "config", "Lcom/ironsource/c6;", "bannerAdProperties", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/p6;Lcom/ironsource/c7$b;Lcom/ironsource/c6;Lcom/ironsource/d7;Lcom/ironsource/g6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13719lt extends AbstractC13351c7 implements InterfaceC13464f2 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13901p6 bannerContainer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13388d7 bannerStrategyListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13505g6 bannerAdUnitFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private C14117tt taskScheduler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final C13898p3 appLifecycleTrigger;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final C13529gu viewVisibilityTrigger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final C13365cl manualTrigger;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private a currentBanner;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private a nextBanner;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isShowCountdownFinished;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean isFirstShow;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private AdUnitCallback adUnitCallback;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private IronSourceError error;

    /* JADX INFO: renamed from: com.ironsource.lt$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0004\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0004\u0010\u0015¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/lt$a;", "", "", "f", "a", "", "e", "Lcom/ironsource/e6;", "Lcom/ironsource/e6;", "c", "()Lcom/ironsource/e6;", "bannerAdUnit", "Lcom/ironsource/p1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/p1;", "()Lcom/ironsource/p1;", "(Lcom/ironsource/p1;)V", "adUnitCallback", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "(Z)V", "isLoading", "Lcom/ironsource/g6;", "bannerAdUnitFactory", "isPublisherLoad", "<init>", "(Lcom/ironsource/lt;Lcom/ironsource/g6;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    private final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final C13424e6 bannerAdUnit;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public AdUnitCallback adUnitCallback;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean isLoading;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C13719lt f101173d;

        public a(C13719lt c13719lt, @NotNull InterfaceC13505g6 bannerAdUnitFactory, boolean z2) {
            Intrinsics.m151744j(bannerAdUnitFactory, "bannerAdUnitFactory");
            this.f101173d = c13719lt;
            this.bannerAdUnit = bannerAdUnitFactory.mo94782a(z2);
            this.isLoading = true;
        }

        /* JADX INFO: renamed from: a */
        public final void m95986a() {
            this.bannerAdUnit.m95798d();
        }

        /* JADX INFO: renamed from: a */
        public final void m95987a(@NotNull AdUnitCallback adUnitCallback) {
            Intrinsics.m151744j(adUnitCallback, "<set-?>");
            this.adUnitCallback = adUnitCallback;
        }

        /* JADX INFO: renamed from: a */
        public final void m95988a(boolean z2) {
            this.isLoading = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AdUnitCallback m95989b() {
            AdUnitCallback adUnitCallback = this.adUnitCallback;
            if (adUnitCallback != null) {
                return adUnitCallback;
            }
            Intrinsics.m151734B("adUnitCallback");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final C13424e6 getBannerAdUnit() {
            return this.bannerAdUnit;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m95992e() {
            return this.bannerAdUnit.m95799e().getIsReady();
        }

        /* JADX INFO: renamed from: f */
        public final void m95993f() {
            this.bannerAdUnit.m95797a(this.f101173d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13719lt(@NotNull C13647k1 adTools, @NotNull C13901p6 bannerContainer, @NotNull AbstractC13351c7.Config config, @NotNull C13350c6 bannerAdProperties, @NotNull InterfaceC13388d7 bannerStrategyListener, @NotNull InterfaceC13505g6 bannerAdUnitFactory) {
        super(config, bannerAdProperties);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(bannerContainer, "bannerContainer");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(bannerAdProperties, "bannerAdProperties");
        Intrinsics.m151744j(bannerStrategyListener, "bannerStrategyListener");
        Intrinsics.m151744j(bannerAdUnitFactory, "bannerAdUnitFactory");
        this.adTools = adTools;
        this.bannerContainer = bannerContainer;
        this.bannerStrategyListener = bannerStrategyListener;
        this.bannerAdUnitFactory = bannerAdUnitFactory;
        IronLog.INTERNAL.verbose(C13647k1.m95593a(adTools, "refresh interval: " + m93862b() + ", auto refresh: " + m93863c(), (String) null, 2, (Object) null));
        this.appLifecycleTrigger = new C13898p3(adTools.m95599b());
        this.viewVisibilityTrigger = new C13529gu(bannerContainer);
        this.manualTrigger = new C13365cl(m93863c() ^ true);
        this.nextBanner = new a(this, bannerAdUnitFactory, true);
        this.isFirstShow = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95973a(C13719lt this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.isShowCountdownFinished = true;
        if (this$0.nextBanner.m95992e()) {
            this$0.m95983j();
            return;
        }
        this$0.m95981i();
        if (this$0.nextBanner.getIsLoading()) {
            return;
        }
        this$0.m95977g();
        this$0.m95975a(this$0.appLifecycleTrigger, this$0.manualTrigger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95974a(final C13719lt this$0, AbstractC14259xn[] triggers) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(triggers, "$triggers");
        this$0.isShowCountdownFinished = false;
        C14117tt c14117tt = this$0.taskScheduler;
        if (c14117tt != null) {
            c14117tt.m98475c();
        }
        this$0.taskScheduler = new C14117tt(this$0.adTools, new Runnable() { // from class: com.ironsource.vx
            @Override // java.lang.Runnable
            public final void run() {
                C13719lt.m95976b(this.f104391b);
            }
        }, this$0.m93862b(), ArraysKt.m151013y1(triggers));
    }

    /* JADX INFO: renamed from: a */
    private final void m95975a(final AbstractC14259xn... triggers) {
        this.adTools.m97287c(new Runnable() { // from class: com.ironsource.wx
            @Override // java.lang.Runnable
            public final void run() {
                C13719lt.m95974a(this.f104478b, triggers);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95976b(C13719lt this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m95979h();
    }

    /* JADX INFO: renamed from: g */
    private final void m95977g() {
        if (m93863c()) {
            a aVar = new a(this, this.bannerAdUnitFactory, false);
            this.nextBanner = aVar;
            aVar.m95993f();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m95979h() {
        this.adTools.m97279a(new Runnable() { // from class: com.ironsource.xx
            @Override // java.lang.Runnable
            public final void run() {
                C13719lt.m95973a(this.f104621b);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    private final void m95981i() {
        AdUnitCallback adUnitCallback = this.adUnitCallback;
        if (adUnitCallback != null) {
            this.bannerStrategyListener.mo94205e(adUnitCallback, this.error);
            this.adUnitCallback = null;
            this.error = null;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m95983j() {
        this.isFirstShow = false;
        this.nextBanner.getBannerAdUnit().m94374a(this.bannerContainer.getViewBinder());
        this.bannerStrategyListener.mo94204b(this.nextBanner.m95989b());
        a aVar = this.currentBanner;
        if (aVar != null) {
            aVar.m95986a();
        }
        this.currentBanner = this.nextBanner;
        m95977g();
        m95975a(this.viewVisibilityTrigger, this.appLifecycleTrigger, this.manualTrigger);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo94523a(AdUnitCallback adUnitCallback, IronSourceError ironSourceError) {
        m95985b(adUnitCallback, ironSourceError);
        return Unit.f175455a;
    }

    @Override // com.json.AbstractC13351c7
    /* JADX INFO: renamed from: a */
    public void mo93861a() {
        this.appLifecycleTrigger.m97366e();
        this.viewVisibilityTrigger.m94951e();
        C14117tt c14117tt = this.taskScheduler;
        if (c14117tt != null) {
            c14117tt.m98475c();
        }
        this.taskScheduler = null;
        a aVar = this.currentBanner;
        if (aVar != null) {
            aVar.m95986a();
        }
        this.nextBanner.m95986a();
    }

    /* JADX INFO: renamed from: a */
    public void m95984a(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.nextBanner.m95987a(adUnitCallback);
        this.nextBanner.m95988a(false);
        if (this.isShowCountdownFinished || this.isFirstShow) {
            m95983j();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m95985b(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.nextBanner.m95988a(false);
        this.adUnitCallback = adUnitCallback;
        this.error = error;
        if (this.isFirstShow) {
            m95981i();
            m95975a(this.appLifecycleTrigger, this.manualTrigger);
        } else if (this.isShowCountdownFinished) {
            m95981i();
            m95977g();
            m95975a(this.appLifecycleTrigger, this.manualTrigger);
        }
    }

    @Override // com.json.AbstractC13351c7
    /* JADX INFO: renamed from: d */
    public void mo93864d() {
        this.nextBanner.m95993f();
    }

    @Override // com.json.AbstractC13351c7
    /* JADX INFO: renamed from: e */
    public void mo93865e() {
        if (m93863c()) {
            this.manualTrigger.m94041e();
        }
    }

    @Override // com.json.AbstractC13351c7
    /* JADX INFO: renamed from: f */
    public void mo93866f() {
        if (m93863c()) {
            this.manualTrigger.m94042f();
        }
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo94524i(AdUnitCallback adUnitCallback) {
        AbstractC13457ew.m94504a(this, adUnitCallback);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Unit mo94525l(AdUnitCallback adUnitCallback) {
        m95984a(adUnitCallback);
        return Unit.f175455a;
    }
}
