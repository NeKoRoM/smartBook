package com.json;

import android.content.Context;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.nk */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J2\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\"\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\"\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001e"}, m150671d2 = {"Lcom/ironsource/nk;", "", "Landroid/content/Context;", "context", "Lcom/unity3d/mediation/LevelPlayInitRequest;", "initRequest", "Lcom/unity3d/mediation/LevelPlayInitListener;", "initializationListener", "", "c", "Lcom/ironsource/bq;", "sdkConfig", "Lcom/ironsource/ta;", "initDuration", "a", "Lcom/ironsource/ak;", "levelPlayConfig", "Lcom/unity3d/mediation/LevelPlay$AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "", "Lcom/ironsource/dq;", "error", "Lcom/ironsource/ok;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/ok;", "tools", "Z", "ENABLE_STANDALONE_INIT", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13841nk {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13841nk f102324a = new C13841nk();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final C13878ok tools = new C13878ok();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final boolean ENABLE_STANDALONE_INIT = false;

    /* JADX INFO: renamed from: com.ironsource.nk$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/nk$a", "Lcom/ironsource/hq;", "Lcom/ironsource/bq;", "sdkConfig", "", "a", "Lcom/ironsource/dq;", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13562hq {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LevelPlayInitRequest f102327a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f102328b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C14098ta f102329c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LevelPlayInitListener f102330d;

        a(LevelPlayInitRequest levelPlayInitRequest, Context context, C14098ta c14098ta, LevelPlayInitListener levelPlayInitListener) {
            this.f102327a = levelPlayInitRequest;
            this.f102328b = context;
            this.f102329c = c14098ta;
            this.f102330d = levelPlayInitListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97135a(LevelPlayInitListener levelPlayInitListener, C14098ta initDuration, SdkError error) {
            Intrinsics.m151744j(initDuration, "$initDuration");
            Intrinsics.m151744j(error, "$error");
            C13841nk.f102324a.m97125a(levelPlayInitListener, initDuration, error);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97136a(LevelPlayInitRequest initRequest, C13334bq sdkConfig, Context context, C14098ta initDuration, LevelPlayInitListener levelPlayInitListener) {
            Intrinsics.m151744j(initRequest, "$initRequest");
            Intrinsics.m151744j(sdkConfig, "$sdkConfig");
            Intrinsics.m151744j(context, "$context");
            Intrinsics.m151744j(initDuration, "$initDuration");
            C13841nk.f102324a.m97127a(initRequest, sdkConfig, context, initDuration, levelPlayInitListener);
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95260a(@NotNull final C13334bq sdkConfig) {
            Intrinsics.m151744j(sdkConfig, "sdkConfig");
            C13878ok c13878ok = C13841nk.tools;
            final LevelPlayInitRequest levelPlayInitRequest = this.f102327a;
            final Context context = this.f102328b;
            final C14098ta c14098ta = this.f102329c;
            final LevelPlayInitListener levelPlayInitListener = this.f102330d;
            c13878ok.m97279a(new Runnable() { // from class: com.ironsource.ly
                @Override // java.lang.Runnable
                public final void run() {
                    C13841nk.a.m97136a(levelPlayInitRequest, sdkConfig, context, c14098ta, levelPlayInitListener);
                }
            });
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95261a(@NotNull final SdkError error) {
            Intrinsics.m151744j(error, "error");
            C13878ok c13878ok = C13841nk.tools;
            final LevelPlayInitListener levelPlayInitListener = this.f102330d;
            final C14098ta c14098ta = this.f102329c;
            c13878ok.m97279a(new Runnable() { // from class: com.ironsource.ky
                @Override // java.lang.Runnable
                public final void run() {
                    C13841nk.a.m97135a(levelPlayInitListener, c14098ta, error);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ironsource.nk$b */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/nk$b", "Lcom/ironsource/hq;", "Lcom/ironsource/bq;", "sdkConfig", "", "a", "Lcom/ironsource/dq;", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13562hq {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LevelPlayInitRequest f102331a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f102332b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C14098ta f102333c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LevelPlayInitListener f102334d;

        b(LevelPlayInitRequest levelPlayInitRequest, Context context, C14098ta c14098ta, LevelPlayInitListener levelPlayInitListener) {
            this.f102331a = levelPlayInitRequest;
            this.f102332b = context;
            this.f102333c = c14098ta;
            this.f102334d = levelPlayInitListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97139a(LevelPlayInitListener levelPlayInitListener, C14098ta initDuration, SdkError error) {
            Intrinsics.m151744j(initDuration, "$initDuration");
            Intrinsics.m151744j(error, "$error");
            C13841nk.f102324a.m97125a(levelPlayInitListener, initDuration, error);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m97140a(LevelPlayInitRequest initRequest, C13334bq sdkConfig, Context context, C14098ta initDuration, LevelPlayInitListener levelPlayInitListener) {
            Intrinsics.m151744j(initRequest, "$initRequest");
            Intrinsics.m151744j(sdkConfig, "$sdkConfig");
            Intrinsics.m151744j(context, "$context");
            Intrinsics.m151744j(initDuration, "$initDuration");
            C13841nk.f102324a.m97127a(initRequest, sdkConfig, context, initDuration, levelPlayInitListener);
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95260a(@NotNull final C13334bq sdkConfig) {
            Intrinsics.m151744j(sdkConfig, "sdkConfig");
            C13878ok c13878ok = C13841nk.tools;
            final LevelPlayInitRequest levelPlayInitRequest = this.f102331a;
            final Context context = this.f102332b;
            final C14098ta c14098ta = this.f102333c;
            final LevelPlayInitListener levelPlayInitListener = this.f102334d;
            c13878ok.m97279a(new Runnable() { // from class: com.ironsource.my
                @Override // java.lang.Runnable
                public final void run() {
                    C13841nk.b.m97140a(levelPlayInitRequest, sdkConfig, context, c14098ta, levelPlayInitListener);
                }
            });
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95261a(@NotNull final SdkError error) {
            Intrinsics.m151744j(error, "error");
            C13878ok c13878ok = C13841nk.tools;
            final LevelPlayInitListener levelPlayInitListener = this.f102334d;
            final C14098ta c14098ta = this.f102333c;
            c13878ok.m97279a(new Runnable() { // from class: com.ironsource.ny
                @Override // java.lang.Runnable
                public final void run() {
                    C13841nk.b.m97139a(levelPlayInitListener, c14098ta, error);
                }
            });
        }
    }

    private C13841nk() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m97120a(C13841nk c13841nk, Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            levelPlayInitListener = null;
        }
        c13841nk.m97134a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97123a(LevelPlayInitListener levelPlayInitListener, C13291ak config) {
        Intrinsics.m151744j(config, "$config");
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitSuccess(new LevelPlayConfiguration(config.m93562k()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97124a(LevelPlayInitListener levelPlayInitListener, SdkError error) {
        Intrinsics.m151744j(error, "$error");
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitFailed(new LevelPlayError(error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97125a(final LevelPlayInitListener initializationListener, C14098ta initDuration, final SdkError error) {
        long jM98377a = C14098ta.m98377a(initDuration);
        C13878ok c13878ok = tools;
        c13878ok.m97276a(error, jM98377a);
        c13878ok.m97289e(new Runnable() { // from class: com.ironsource.jy
            @Override // java.lang.Runnable
            public final void run() {
                C13841nk.m97124a(initializationListener, error);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final void m97126a(LevelPlayInitRequest initRequest, C13291ak levelPlayConfig) {
        LevelPlay.AdFormat adFormat = LevelPlay.AdFormat.INTERSTITIAL;
        if (m97128a(initRequest, adFormat) && levelPlayConfig.m93766d().m94103c().getInterstitialConfigurations() != null) {
            InterstitialAdUnitData c13399diM94285a = InterstitialAdUnitData.INSTANCE.m94285a(new C14327zh(), levelPlayConfig, true);
            List<C13991rm> listM93557b = levelPlayConfig.m93557b(adFormat);
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            C14237x1.b bVar = C14237x1.b.MEDIATION;
            new C13845no(new C13897p2(new C13647k1(ad_unit, bVar), c13399diM94285a, bVar), adFormat, listM93557b, c13399diM94285a).m97151a();
        }
        LevelPlay.AdFormat adFormat2 = LevelPlay.AdFormat.BANNER;
        if (!m97128a(initRequest, adFormat2) || levelPlayConfig.m93766d().m94103c().getBannerConfigurations() == null) {
            return;
        }
        BannerAdUnitData c13468f6M94625a = BannerAdUnitData.INSTANCE.m94625a(new C13350c6(), levelPlayConfig, true);
        List<C13991rm> listM93557b2 = levelPlayConfig.m93557b(adFormat2);
        IronSource.AD_UNIT ad_unit2 = IronSource.AD_UNIT.BANNER;
        C14237x1.b bVar2 = C14237x1.b.MEDIATION;
        new C13845no(new C13897p2(new C13647k1(ad_unit2, bVar2), c13468f6M94625a, bVar2), adFormat2, listM93557b2, c13468f6M94625a).m97151a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97127a(LevelPlayInitRequest initRequest, C13334bq sdkConfig, Context context, C14098ta initDuration, final LevelPlayInitListener initializationListener) {
        C13439el.Companion companion = C13439el.INSTANCE;
        InterfaceC13589ig.a aVarMo94442z = companion.m94447a().mo94442z();
        final C13291ak c13291ak = new C13291ak(sdkConfig);
        if (c13291ak.m93563l()) {
            tools.m97275a(context);
        }
        InterfaceC13872oe.a aVarMo94417a = companion.m94447a().mo94417a();
        C13878ok c13878ok = tools;
        c13291ak.m93555b(c13878ok).m94483a(aVarMo94417a);
        c13291ak.m93552a(c13878ok).mo94383a(companion.m94447a().mo94437u());
        c13878ok.m97274a(C14098ta.m98377a(initDuration), sdkConfig.m93768f());
        f102324a.m97126a(initRequest, c13291ak);
        companion.m94447a().mo94442z().mo94073d();
        c13878ok.m97289e(new Runnable() { // from class: com.ironsource.iy
            @Override // java.lang.Runnable
            public final void run() {
                C13841nk.m97123a(initializationListener, c13291ak);
            }
        });
        aVarMo94442z.mo94070a(c13291ak);
        if (sdkConfig.m93763a().getShouldRegisterTrigger()) {
            new C14149uo(null, null, null, IronSourceThreadManager.INSTANCE.getThreadPoolExecutor(), 7, null).m98558c(context);
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m97128a(LevelPlayInitRequest initRequest, LevelPlay.AdFormat adFormat) {
        return !initRequest.getLegacyAdFormats().contains(adFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m97129b(Context context, LevelPlayInitRequest initRequest, LevelPlayInitListener levelPlayInitListener) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(initRequest, "$initRequest");
        f102324a.m97131c(context, initRequest, levelPlayInitListener);
    }

    /* JADX INFO: renamed from: c */
    private final void m97131c(Context context, LevelPlayInitRequest initRequest, LevelPlayInitListener initializationListener) {
        C14098ta c14098ta = new C14098ta();
        C13878ok c13878ok = tools;
        LevelPlay.AdFormat[] adFormatArr = (LevelPlay.AdFormat[]) initRequest.getLegacyAdFormats().toArray(new LevelPlay.AdFormat[0]);
        SdkInitRequest c13599iq = new SdkInitRequest(initRequest.getAppKey(), initRequest.getUserId(), ArraysKt.m150937H1(c13878ok.m97284a((LevelPlay.AdFormat[]) Arrays.copyOf(adFormatArr, adFormatArr.length))));
        c13599iq.m95402e().isEmpty();
        C13921pq.f102566a.m97526a(context, c13599iq, new a(initRequest, context, c14098ta, initializationListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m97134a(@NotNull final Context context, @NotNull final LevelPlayInitRequest initRequest, @Nullable final LevelPlayInitListener initializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initRequest, "initRequest");
        tools.m97288d(new Runnable() { // from class: com.ironsource.hy
            @Override // java.lang.Runnable
            public final void run() {
                C13841nk.m97129b(context, initRequest, initializationListener);
            }
        });
    }
}
