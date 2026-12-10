package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB7\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b8\u00109J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J#\u0010\t\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00101\u001a\b\u0018\u00010.R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00103\u001a\u00060.R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100¨\u0006:"}, m150671d2 = {"Lcom/ironsource/kt;", "Lcom/ironsource/c7;", "Lcom/ironsource/f2;", "", "h", "g", "", "Lcom/ironsource/xn;", "triggers", "a", "([Lcom/ironsource/xn;)V", "Lcom/ironsource/p1;", "adUnitCallback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "e", "f", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/p6;", "Lcom/ironsource/p6;", "bannerContainer", "Lcom/ironsource/d7;", "Lcom/ironsource/d7;", "bannerStrategyListener", "Lcom/ironsource/g6;", "Lcom/ironsource/g6;", "bannerAdUnitFactory", "Lcom/ironsource/tt;", "Lcom/ironsource/tt;", "loadScheduler", "Lcom/ironsource/p3;", "i", "Lcom/ironsource/p3;", "appLifecycleTrigger", "Lcom/ironsource/gu;", "j", "Lcom/ironsource/gu;", "viewVisibilityTrigger", "Lcom/ironsource/cl;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/cl;", "manualTrigger", "Lcom/ironsource/kt$a;", "l", "Lcom/ironsource/kt$a;", "currentBanner", "m", "nextBanner", "Lcom/ironsource/c7$b;", "config", "Lcom/ironsource/c6;", "bannerAdProperties", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/p6;Lcom/ironsource/c7$b;Lcom/ironsource/c6;Lcom/ironsource/d7;Lcom/ironsource/g6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13675kt extends AbstractC13351c7 implements InterfaceC13464f2 {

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
    private C14117tt loadScheduler;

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

    /* JADX INFO: renamed from: com.ironsource.kt$a */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0004\u0010\u0010¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/kt$a;", "", "", "e", "a", "Lcom/ironsource/f1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/e6;", "Lcom/ironsource/e6;", "c", "()Lcom/ironsource/e6;", "bannerAdUnit", "Lcom/ironsource/p1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/p1;", "()Lcom/ironsource/p1;", "(Lcom/ironsource/p1;)V", "adUnitCallback", "Lcom/ironsource/g6;", "bannerAdUnitFactory", "", "isPublisherLoad", "<init>", "(Lcom/ironsource/kt;Lcom/ironsource/g6;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    private final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final C13424e6 bannerAdUnit;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public AdUnitCallback adUnitCallback;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C13675kt f101005c;

        public a(C13675kt c13675kt, @NotNull InterfaceC13505g6 bannerAdUnitFactory, boolean z2) {
            Intrinsics.m151744j(bannerAdUnitFactory, "bannerAdUnitFactory");
            this.f101005c = c13675kt;
            this.bannerAdUnit = bannerAdUnitFactory.mo94782a(z2);
        }

        /* JADX INFO: renamed from: a */
        public final void m95765a() {
            this.bannerAdUnit.m95798d();
        }

        /* JADX INFO: renamed from: a */
        public final void m95766a(@NotNull AdUnitCallback adUnitCallback) {
            Intrinsics.m151744j(adUnitCallback, "<set-?>");
            this.adUnitCallback = adUnitCallback;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AdUnitCallback m95767b() {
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

        @NotNull
        /* JADX INFO: renamed from: d */
        public final InterfaceC13463f1 m95769d() {
            return this.bannerAdUnit.m95799e();
        }

        /* JADX INFO: renamed from: e */
        public final void m95770e() {
            this.bannerAdUnit.m95797a(this.f101005c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13675kt(@NotNull C13647k1 adTools, @NotNull C13901p6 bannerContainer, @NotNull AbstractC13351c7.Config config, @NotNull C13350c6 bannerAdProperties, @NotNull InterfaceC13388d7 bannerStrategyListener, @NotNull InterfaceC13505g6 bannerAdUnitFactory) {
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95753a(C13675kt this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m95758g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m95754a(final C13675kt this$0, AbstractC14259xn[] triggers) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(triggers, "$triggers");
        this$0.loadScheduler = new C14117tt(this$0.adTools, new Runnable() { // from class: com.ironsource.ex
            @Override // java.lang.Runnable
            public final void run() {
                C13675kt.m95756b(this.f100078b);
            }
        }, this$0.m93862b(), ArraysKt.m151013y1(triggers));
    }

    /* JADX INFO: renamed from: a */
    private final void m95755a(final AbstractC14259xn... triggers) {
        this.adTools.m97287c(new Runnable() { // from class: com.ironsource.dx
            @Override // java.lang.Runnable
            public final void run() {
                C13675kt.m95754a(this.f99943b, triggers);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m95756b(C13675kt this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m95760h();
    }

    /* JADX INFO: renamed from: b */
    private final void m95757b(AdUnitCallback adUnitCallback) {
        this.nextBanner.m95766a(adUnitCallback);
        this.nextBanner.getBannerAdUnit().m94374a(this.bannerContainer.getViewBinder());
        this.bannerStrategyListener.mo94204b(this.nextBanner.m95767b());
        a aVar = this.currentBanner;
        if (aVar != null) {
            aVar.m95765a();
        }
        this.currentBanner = null;
    }

    /* JADX INFO: renamed from: g */
    private final void m95758g() {
        this.currentBanner = this.nextBanner;
        a aVar = new a(this, this.bannerAdUnitFactory, false);
        this.nextBanner = aVar;
        aVar.m95770e();
    }

    /* JADX INFO: renamed from: h */
    private final void m95760h() {
        this.adTools.m97279a(new Runnable() { // from class: com.ironsource.fx
            @Override // java.lang.Runnable
            public final void run() {
                C13675kt.m95753a(this.f100272b);
            }
        });
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo94523a(AdUnitCallback adUnitCallback, IronSourceError ironSourceError) {
        m95764b(adUnitCallback, ironSourceError);
        return Unit.f175455a;
    }

    @Override // com.json.AbstractC13351c7
    /* JADX INFO: renamed from: a */
    public void mo93861a() {
        this.appLifecycleTrigger.m97366e();
        this.viewVisibilityTrigger.m94951e();
        C14117tt c14117tt = this.loadScheduler;
        if (c14117tt != null) {
            c14117tt.m98475c();
        }
        this.loadScheduler = null;
        a aVar = this.currentBanner;
        if (aVar != null) {
            aVar.m95765a();
        }
        this.currentBanner = null;
        this.nextBanner.m95765a();
    }

    /* JADX INFO: renamed from: a */
    public void m95763a(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        m95757b(adUnitCallback);
        m95755a(this.viewVisibilityTrigger, this.appLifecycleTrigger, this.manualTrigger);
    }

    /* JADX INFO: renamed from: b */
    public void m95764b(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.bannerStrategyListener.mo94205e(adUnitCallback, error);
        m95755a(this.appLifecycleTrigger, this.manualTrigger);
    }

    @Override // com.json.AbstractC13351c7
    /* JADX INFO: renamed from: d */
    public void mo93864d() {
        this.nextBanner.m95770e();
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
        m95763a(adUnitCallback);
        return Unit.f175455a;
    }
}
