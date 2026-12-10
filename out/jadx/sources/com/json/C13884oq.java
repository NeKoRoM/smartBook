package com.json;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.oq */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b@\u0010AJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u000f\u001a\u00020\u0012H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J \u0010\u000f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J \u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u0010\u0018\u001a\u00020\bH\u0002J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001cJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001c\u0010(\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0013008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, m150671d2 = {"Lcom/ironsource/oq;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/vi;", "globalDataWriter", "Lcom/ironsource/cr;", "serverResponse", "", "a", "Lcom/ironsource/dq;", "error", "applicationContext", "Lcom/ironsource/bq;", "sdkConfig", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "inProgress", "Lcom/ironsource/qq;", "Lcom/ironsource/hq;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/a4;", "config", C13371cr.f99728n, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/iq;", "initRequest", "e", "Lcom/ironsource/jq;", "Lcom/ironsource/fr;", "Lcom/ironsource/fr;", "sessionCalcManager", "Lcom/ironsource/sd;", "c", "Lkotlin/Lazy;", "()Lcom/ironsource/sd;", "applicationLifecycleService", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Lcom/ironsource/sq;", "Lcom/ironsource/sq;", "tools", "Lcom/ironsource/ar;", "f", "Lcom/ironsource/ar;", "serverInit", "", "g", "Ljava/util/List;", "sdkInitListeners", "h", "Lcom/ironsource/bq;", "i", "Lcom/ironsource/dq;", "errorReason", "j", "Z", "initInProgress", "", CampaignEx.JSON_KEY_AD_K, "J", "initStartTime", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13884oq {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static C13489fr sessionCalcManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private static C13334bq sdkConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private static SdkError errorReason;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static boolean initInProgress;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static long initStartTime;

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13884oq f102432a = new C13884oq();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Lazy applicationLifecycleService = LazyKt.m150666b(a.f102443a);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final String TAG = C13884oq.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final C14077sq tools = new C14077sq();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final C13298ar serverInit = new C13298ar();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final List<InterfaceC13562hq> sdkInitListeners = new ArrayList();

    /* JADX INFO: renamed from: com.ironsource.oq$a */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/sd;", "a", "()Lcom/ironsource/sd;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<InterfaceC14019sd> {

        /* JADX INFO: renamed from: a */
        public static final a f102443a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC14019sd invoke() {
            return C13439el.INSTANCE.m94448d().mo94436t();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.oq$b */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/oq$b", "Lcom/ironsource/hq;", "Lcom/ironsource/bq;", "sdkConfig", "", "a", "Lcom/ironsource/dq;", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13562hq {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f102444a;

        b(Context context) {
            this.f102444a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97324a(Context applicationContext, C13334bq sdkConfig) {
            Intrinsics.m151744j(sdkConfig, "$sdkConfig");
            C13884oq c13884oq = C13884oq.f102432a;
            Intrinsics.m151743i(applicationContext, "applicationContext");
            c13884oq.m97291a(applicationContext, sdkConfig);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final void m97326b(SdkError error) {
            Intrinsics.m151744j(error, "$error");
            C13884oq.f102432a.m97296a(error);
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95260a(@NotNull final C13334bq sdkConfig) {
            Intrinsics.m151744j(sdkConfig, "sdkConfig");
            C14077sq c14077sq = C13884oq.tools;
            final Context context = this.f102444a;
            c14077sq.m98281a(new Runnable() { // from class: com.ironsource.jz
                @Override // java.lang.Runnable
                public final void run() {
                    C13884oq.b.m97324a(context, sdkConfig);
                }
            });
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95261a(@NotNull final SdkError error) {
            Intrinsics.m151744j(error, "error");
            C13884oq.tools.m98281a(new Runnable() { // from class: com.ironsource.kz
                @Override // java.lang.Runnable
                public final void run() {
                    C13884oq.b.m97326b(error);
                }
            });
        }
    }

    private C13884oq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97291a(Context applicationContext, C13334bq sdkConfig2) {
        m97305b(sdkConfig2);
        ApplicationGeneralSettings applicationGeneralSettingsM93763a = sdkConfig2.m93763a();
        C13619ja c13619ja = C13619ja.f100803a;
        c13619ja.m95484c(applicationGeneralSettingsM93763a.getShouldUseAppSet());
        C13439el.INSTANCE.m94447a().mo94438v().mo90707a(applicationGeneralSettingsM93763a.getEpConfig());
        c13619ja.m95480a(applicationGeneralSettingsM93763a.getShouldReuseAdvId());
        c13619ja.m95479a(applicationGeneralSettingsM93763a.getUserAgentExpirationThresholdInHours());
        IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(applicationGeneralSettingsM93763a.getShouldUseSharedThreadPool());
        m97309c().mo94596a(applicationGeneralSettingsM93763a);
        C14077sq c14077sq = tools;
        m97293a(applicationContext, c14077sq.getGlobalDataWriter(), sdkConfig2.m93766d());
        c14077sq.m98276a(new Date().getTime() - initStartTime, sdkConfig2.m93768f());
        C13489fr c13489fr = new C13489fr();
        sessionCalcManager = c13489fr;
        c13489fr.m94727a(m97309c());
        IronSourceUtils.saveLastResponse(applicationContext, sdkConfig2.m93766d().toString());
        C13627ji.m95518i().m96100c(true);
        C13994rp.m97779i().m96100c(true);
        C14333zn.f104923P.m96100c(true);
        m97303b(applicationContext, sdkConfig2);
        IronSourceLoggerManager.getLogger(0).setDebugLevel(sdkConfig2.m93767e().getPublisher());
        C14202w3 c14202w3M93764b = sdkConfig2.m93764b();
        if (c14202w3M93764b.getIsCrashReporterEnabled()) {
            c14077sq.m98278a(c14202w3M93764b);
        }
        m97295a(sdkConfig2);
        new C14333zn.a().m99203a();
        m97311d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97292a(Context context, InterfaceC13562hq listener, SdkInitRequest initRequest, Context context2) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(initRequest, "$initRequest");
        C13608j.f100763a.m95422a(context);
        C13334bq c13334bq = sdkConfig;
        if (c13334bq != null) {
            f102432a.m97297a(listener, c13334bq);
            return;
        }
        sdkInitListeners.add(listener);
        if (initInProgress) {
            return;
        }
        errorReason = null;
        f102432a.m97301a(true);
        initStartTime = new Date().getTime();
        serverInit.m93592a(context, initRequest, tools, new b(context2));
    }

    /* JADX INFO: renamed from: a */
    private final void m97293a(Context context, C14180vi globalDataWriter, C13371cr serverResponse) {
        globalDataWriter.m98713i(serverResponse.m94105f().m98689h());
        globalDataWriter.m98703b(serverResponse.m94105f().m98685d());
        C14091t3 applicationConfigurations = serverResponse.m94103c().getApplicationConfigurations();
        Intrinsics.m151741g(applicationConfigurations);
        globalDataWriter.m98699a(applicationConfigurations.m98352a());
        globalDataWriter.m98707c(applicationConfigurations.m98353b().m97673b());
        globalDataWriter.m98704b(applicationConfigurations.m98361j().m98300b());
        globalDataWriter.m98698a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        C14091t3 applicationConfigurations2 = serverResponse.m94103c().getApplicationConfigurations();
        Intrinsics.m151741g(applicationConfigurations2);
        globalDataWriter.m98702b(applicationConfigurations2.m98356e().getCmpId());
    }

    /* JADX INFO: renamed from: a */
    private final void m97294a(C12909a4 config, Context context, C13371cr response) {
        C13627ji.m95518i().mo94819a(config.m90667c(), context);
        C13627ji.m95518i().mo94823b(config.m90668d(), context);
        C13627ji.m95518i().mo94822b(config.m90670f());
        C13627ji.m95518i().mo94817a(config.m90669e());
        C13627ji.m95518i().mo94826c(config.m90665a());
        C13627ji.m95518i().mo94827c(config.m90673i(), context);
        C13627ji.m95518i().mo94821a(config.m90672h(), context);
        C13627ji.m95518i().mo94825b(config.m90674j(), context);
        C13627ji.m95518i().mo94829d(config.m90671g(), context);
        C13627ji c13627jiM95518i = C13627ji.m95518i();
        C14091t3 applicationConfigurations = response.m94103c().getApplicationConfigurations();
        Intrinsics.m151741g(applicationConfigurations);
        c13627jiM95518i.m96089a(applicationConfigurations.m98360i());
        C13627ji.m95518i().mo94820a(config.m90675k());
        C13627ji.m95518i().mo94828d(config.m90666b());
    }

    /* JADX INFO: renamed from: a */
    private final void m97295a(C13334bq sdkConfig2) {
        Iterator<InterfaceC13562hq> it = sdkInitListeners.iterator();
        while (it.hasNext()) {
            m97297a(it.next(), sdkConfig2);
        }
        sdkInitListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97296a(SdkError error) {
        errorReason = error;
        m97301a(false);
        Iterator<InterfaceC13562hq> it = sdkInitListeners.iterator();
        while (it.hasNext()) {
            m97298a(it.next(), error);
        }
        sdkInitListeners.clear();
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: " + error, 1);
    }

    /* JADX INFO: renamed from: a */
    private final void m97297a(final InterfaceC13562hq listener, final C13334bq sdkConfig2) {
        tools.m98294e(new Runnable() { // from class: com.ironsource.ez
            @Override // java.lang.Runnable
            public final void run() {
                C13884oq.m97306b(listener, sdkConfig2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final void m97298a(final InterfaceC13562hq listener, final SdkError error) {
        tools.m98294e(new Runnable() { // from class: com.ironsource.iz
            @Override // java.lang.Runnable
            public final void run() {
                C13884oq.m97307b(listener, error);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final void m97301a(boolean inProgress) {
        initInProgress = inProgress;
        tools.m98277a(m97302b());
    }

    /* JADX INFO: renamed from: b */
    private final EnumC13958qq m97302b() {
        if (sdkConfig != null) {
            return EnumC13958qq.INITIATED;
        }
        if (errorReason != null) {
            return EnumC13958qq.INIT_FAILED;
        }
        return initInProgress ? EnumC13958qq.INIT_IN_PROGRESS : EnumC13958qq.NOT_INIT;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private final void m97303b(Context context, C13334bq sdkConfig2) {
        C12909a4 eventsConfigurations;
        String str;
        boolean pixelEventsEnabled;
        String pixelEventsUrl;
        boolean pixelEventsCompression;
        int pixelEventsCompressionLevel;
        int[] pixelOptOut;
        int[] pixelOptIn;
        C14333zn c14333zn;
        C13630jl nativeAdConfigurations;
        C12909a4 eventsConfigurations2;
        C13827n6 bannerConfigurations;
        C12909a4 c12909a4M97077h;
        C13554hi interstitialConfigurations;
        C12909a4 c12909a4M95190j;
        C13920pp rewardedVideoConfigurations;
        C12909a4 c12909a4M97505n;
        C13371cr c13371crM93766d = sdkConfig2.m93766d();
        C13735m8 c13735m8M94103c = c13371crM93766d.m94103c();
        boolean zM90676l = (c13735m8M94103c == null || (rewardedVideoConfigurations = c13735m8M94103c.getRewardedVideoConfigurations()) == null || (c12909a4M97505n = rewardedVideoConfigurations.m97505n()) == null) ? false : c12909a4M97505n.m90676l();
        C13735m8 c13735m8M94103c2 = c13371crM93766d.m94103c();
        boolean zM90676l2 = (c13735m8M94103c2 == null || (interstitialConfigurations = c13735m8M94103c2.getInterstitialConfigurations()) == null || (c12909a4M95190j = interstitialConfigurations.m95190j()) == null) ? false : c12909a4M95190j.m90676l();
        C13735m8 c13735m8M94103c3 = c13371crM93766d.m94103c();
        boolean zM90676l3 = (c13735m8M94103c3 == null || (bannerConfigurations = c13735m8M94103c3.getBannerConfigurations()) == null || (c12909a4M97077h = bannerConfigurations.m97077h()) == null) ? false : c12909a4M97077h.m90676l();
        C13735m8 c13735m8M94103c4 = c13371crM93766d.m94103c();
        boolean zM90676l4 = (c13735m8M94103c4 == null || (nativeAdConfigurations = c13735m8M94103c4.getNativeAdConfigurations()) == null || (eventsConfigurations2 = nativeAdConfigurations.getEventsConfigurations()) == null) ? false : eventsConfigurations2.m90676l();
        if (zM90676l) {
            C13735m8 c13735m8M94103c5 = c13371crM93766d.m94103c();
            C13920pp rewardedVideoConfigurations2 = c13735m8M94103c5 != null ? c13735m8M94103c5.getRewardedVideoConfigurations() : null;
            Intrinsics.m151741g(rewardedVideoConfigurations2);
            C12909a4 rewardedVideoConfig = rewardedVideoConfigurations2.m97505n();
            Intrinsics.m151743i(rewardedVideoConfig, "rewardedVideoConfig");
            m97304b(rewardedVideoConfig, context, c13371crM93766d);
        } else {
            C13994rp.m97779i().mo94824b(false);
        }
        if (!zM90676l2) {
            if (zM90676l3) {
                C13735m8 c13735m8M94103c6 = c13371crM93766d.m94103c();
                C13827n6 bannerConfigurations2 = c13735m8M94103c6 != null ? c13735m8M94103c6.getBannerConfigurations() : null;
                Intrinsics.m151741g(bannerConfigurations2);
                eventsConfigurations = bannerConfigurations2.m97077h();
                str = "bannerConfig";
            } else if (zM90676l4) {
                C13735m8 c13735m8M94103c7 = c13371crM93766d.m94103c();
                C13630jl nativeAdConfigurations2 = c13735m8M94103c7 != null ? c13735m8M94103c7.getNativeAdConfigurations() : null;
                Intrinsics.m151741g(nativeAdConfigurations2);
                eventsConfigurations = nativeAdConfigurations2.getEventsConfigurations();
                m97294a(eventsConfigurations, context, c13371crM93766d);
            } else {
                C13627ji.m95518i().mo94824b(false);
            }
            C13735m8 c13735m8M94103c8 = c13371crM93766d.m94103c();
            C14091t3 applicationConfigurations = c13735m8M94103c8 != null ? c13735m8M94103c8.getApplicationConfigurations() : null;
            Intrinsics.m151741g(applicationConfigurations);
            PixelSettings pixelSettingsM98359h = applicationConfigurations.m98359h();
            pixelEventsEnabled = pixelSettingsM98359h.getPixelEventsEnabled();
            pixelEventsUrl = pixelSettingsM98359h.getPixelEventsUrl();
            pixelEventsCompression = pixelSettingsM98359h.getPixelEventsCompression();
            pixelEventsCompressionLevel = pixelSettingsM98359h.getPixelEventsCompressionLevel();
            pixelOptOut = pixelSettingsM98359h.getPixelOptOut();
            pixelOptIn = pixelSettingsM98359h.getPixelOptIn();
            c14333zn = C14333zn.f104923P;
            c14333zn.mo94824b(pixelEventsEnabled);
            if (pixelEventsEnabled) {
                c14333zn.mo94823b(pixelEventsUrl, context);
                c14333zn.mo94827c(pixelOptOut, context);
                c14333zn.mo94821a(pixelOptIn, context);
                c14333zn.mo94820a(pixelEventsCompression);
                c14333zn.mo94828d(pixelEventsCompressionLevel);
            }
        }
        C13735m8 c13735m8M94103c9 = c13371crM93766d.m94103c();
        C13554hi interstitialConfigurations2 = c13735m8M94103c9 != null ? c13735m8M94103c9.getInterstitialConfigurations() : null;
        Intrinsics.m151741g(interstitialConfigurations2);
        eventsConfigurations = interstitialConfigurations2.m95190j();
        str = "interstitialConfig";
        Intrinsics.m151743i(eventsConfigurations, str);
        m97294a(eventsConfigurations, context, c13371crM93766d);
        C13735m8 c13735m8M94103c10 = c13371crM93766d.m94103c();
        if (c13735m8M94103c10 != null) {
        }
        Intrinsics.m151741g(applicationConfigurations);
        PixelSettings pixelSettingsM98359h2 = applicationConfigurations.m98359h();
        pixelEventsEnabled = pixelSettingsM98359h2.getPixelEventsEnabled();
        pixelEventsUrl = pixelSettingsM98359h2.getPixelEventsUrl();
        pixelEventsCompression = pixelSettingsM98359h2.getPixelEventsCompression();
        pixelEventsCompressionLevel = pixelSettingsM98359h2.getPixelEventsCompressionLevel();
        pixelOptOut = pixelSettingsM98359h2.getPixelOptOut();
        pixelOptIn = pixelSettingsM98359h2.getPixelOptIn();
        c14333zn = C14333zn.f104923P;
        c14333zn.mo94824b(pixelEventsEnabled);
        if (pixelEventsEnabled) {
            c14333zn.mo94823b(pixelEventsUrl, context);
            c14333zn.mo94827c(pixelOptOut, context);
            c14333zn.mo94821a(pixelOptIn, context);
            c14333zn.mo94820a(pixelEventsCompression);
            c14333zn.mo94828d(pixelEventsCompressionLevel);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m97304b(C12909a4 config, Context context, C13371cr response) {
        C13994rp.m97779i().mo94819a(config.m90667c(), context);
        C13994rp.m97779i().mo94823b(config.m90668d(), context);
        C13994rp.m97779i().mo94822b(config.m90670f());
        C13994rp.m97779i().mo94817a(config.m90669e());
        C13994rp.m97779i().mo94826c(config.m90665a());
        C13994rp.m97779i().mo94827c(config.m90673i(), context);
        C13994rp.m97779i().mo94821a(config.m90672h(), context);
        C13994rp.m97779i().mo94825b(config.m90674j(), context);
        C13994rp.m97779i().mo94829d(config.m90671g(), context);
        C13994rp c13994rpM97779i = C13994rp.m97779i();
        C14091t3 applicationConfigurations = response.m94103c().getApplicationConfigurations();
        Intrinsics.m151741g(applicationConfigurations);
        c13994rpM97779i.m96089a(applicationConfigurations.m98360i());
        C13994rp.m97779i().mo94820a(config.m90675k());
        C13994rp.m97779i().mo94828d(config.m90666b());
    }

    /* JADX INFO: renamed from: b */
    private final void m97305b(C13334bq sdkConfig2) {
        sdkConfig = sdkConfig2;
        m97301a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97306b(InterfaceC13562hq listener, C13334bq sdkConfig2) {
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(sdkConfig2, "$sdkConfig");
        listener.mo95260a(sdkConfig2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97307b(InterfaceC13562hq listener, SdkError error) {
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(error, "$error");
        listener.mo95261a(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97308b(C13635jq serverResponse) {
        Intrinsics.m151744j(serverResponse, "$serverResponse");
        C13334bq c13334bq = new C13334bq(serverResponse);
        C13884oq c13884oq = f102432a;
        c13884oq.m97305b(c13334bq);
        c13884oq.m97295a(c13334bq);
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC14019sd m97309c() {
        return (InterfaceC14019sd) applicationLifecycleService.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m97310c(SdkError error) {
        Intrinsics.m151744j(error, "$error");
        f102432a.m97296a(error);
    }

    /* JADX INFO: renamed from: d */
    private final void m97311d() {
        if (C13439el.INSTANCE.m94448d().mo94420d().mo90708b()) {
            C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.EP_CONFIG_RECEIVED, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m97312f() {
        f102432a.m97301a(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m97319a(@NotNull final Context context, @NotNull final SdkInitRequest initRequest, @NotNull final InterfaceC13562hq listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initRequest, "initRequest");
        Intrinsics.m151744j(listener, "listener");
        final Context applicationContext = context.getApplicationContext();
        tools.m98288c(new Runnable() { // from class: com.ironsource.dz
            @Override // java.lang.Runnable
            public final void run() {
                C13884oq.m97292a(context, listener, initRequest, applicationContext);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m97320a(@NotNull final C13635jq serverResponse) {
        Intrinsics.m151744j(serverResponse, "serverResponse");
        tools.m98288c(new Runnable() { // from class: com.ironsource.gz
            @Override // java.lang.Runnable
            public final void run() {
                C13884oq.m97308b(serverResponse);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m97321b(@NotNull final SdkError error) {
        Intrinsics.m151744j(error, "error");
        tools.m98288c(new Runnable() { // from class: com.ironsource.fz
            @Override // java.lang.Runnable
            public final void run() {
                C13884oq.m97310c(error);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m97322e() {
        tools.m98288c(new Runnable() { // from class: com.ironsource.hz
            @Override // java.lang.Runnable
            public final void run() {
                C13884oq.m97312f();
            }
        });
    }
}
