package com.json;

import android.content.Context;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.pi */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/pi;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/cr;", "serverResponse", "Lcom/ironsource/ta;", "initDuration", "Lcom/unity3d/ironsourceads/InitListener;", "initializationListener", "", "a", "Lcom/ironsource/dq;", "error", "Lcom/unity3d/ironsourceads/InitRequest;", "initRequest", "Lcom/ironsource/dh;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/dh;", "tools", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13913pi {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13913pi f102518a = new C13913pi();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final C13398dh tools = new C13398dh();

    /* JADX INFO: renamed from: com.ironsource.pi$a */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, m150671d2 = {"com/ironsource/pi$a", "Lcom/unity3d/ironsourceads/InitListener;", "", "onInitSuccess", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "onInitFailed", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InitListener {
        a() {
        }

        @Override // com.unity3d.ironsourceads.InitListener
        public void onInitFailed(@NotNull IronSourceError error) {
            Intrinsics.m151744j(error, "error");
        }

        @Override // com.unity3d.ironsourceads.InitListener
        public void onInitSuccess() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.pi$b */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/pi$b", "Lcom/ironsource/hq;", "Lcom/ironsource/bq;", "sdkConfig", "", "a", "Lcom/ironsource/dq;", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13562hq {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f102520a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C14098ta f102521b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InitListener f102522c;

        b(Context context, C14098ta c14098ta, InitListener initListener) {
            this.f102520a = context;
            this.f102521b = c14098ta;
            this.f102522c = initListener;
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95260a(@NotNull C13334bq sdkConfig) {
            Intrinsics.m151744j(sdkConfig, "sdkConfig");
            C13913pi.f102518a.m97456a(this.f102520a, sdkConfig.m93766d(), this.f102521b, this.f102522c);
        }

        @Override // com.json.InterfaceC13562hq
        /* JADX INFO: renamed from: a */
        public void mo95261a(@NotNull SdkError error) {
            Intrinsics.m151744j(error, "error");
            C13913pi.f102518a.m97462a(this.f102522c, this.f102521b, error);
        }
    }

    private C13913pi() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97456a(Context context, C13371cr serverResponse, C14098ta initDuration, InitListener initializationListener) {
        String strM96666u = C13784p.m96581m().m96666u();
        InitConfig initConfigM94105f = serverResponse.m94105f();
        Intrinsics.m151743i(initConfigM94105f, "serverResponse.initialConfiguration");
        NetworkSettings networkSettingsM98267b = serverResponse.m94110k().m98267b("IronSource");
        Intrinsics.m151743i(networkSettingsM98267b, "serverResponse.providerS…s.IRONSOURCE_CONFIG_NAME)");
        JSONObject interstitialSettings = networkSettingsM98267b.getInterstitialSettings();
        Intrinsics.m151743i(interstitialSettings, "networkSettings.interstitialSettings");
        initConfigM94105f.m98679a(new InterfaceC13969r0.a(interstitialSettings));
        initConfigM94105f.m98680a(ConfigFile.getConfigFile().getPluginType());
        initConfigM94105f.m98683b(strM96666u);
        new C14088t0(new C13631jm()).mo97789a(context, initConfigM94105f, new a());
        m97457a(serverResponse, initDuration, initializationListener);
    }

    /* JADX INFO: renamed from: a */
    private final void m97457a(C13371cr serverResponse, C14098ta initDuration, final InitListener initializationListener) {
        ApplicationExternalSettings applicationExternalSettingsM98355d;
        C14091t3 applicationConfigurations = serverResponse.m94103c().getApplicationConfigurations();
        new C13483fl().m94706a((applicationConfigurations == null || (applicationExternalSettingsM98355d = applicationConfigurations.m98355d()) == null) ? null : applicationExternalSettingsM98355d.m93845b(), true);
        String sessionId = C13784p.m96581m().m96666u();
        C13366cm c13366cmM94054a = C13366cm.INSTANCE.m94054a();
        c13366cmM94054a.m94047a(serverResponse.m94110k());
        c13366cmM94054a.m94046a(serverResponse.m94103c());
        Intrinsics.m151743i(sessionId, "sessionId");
        c13366cmM94054a.m94048a(sessionId);
        c13366cmM94054a.m94053g();
        long jM98377a = C14098ta.m98377a(initDuration);
        C13398dh c13398dh = tools;
        C13371cr.a aVarM94107h = serverResponse.m94107h();
        Intrinsics.m151743i(aVarM94107h, "serverResponse.origin");
        c13398dh.m94267a(jM98377a, aVarM94107h);
        c13398dh.m94271b(new Runnable() { // from class: com.ironsource.sz
            @Override // java.lang.Runnable
            public final void run() {
                C13913pi.m97460a(initializationListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97460a(InitListener initListener) {
        if (initListener != null) {
            initListener.onInitSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97461a(InitListener initListener, SdkError error) {
        Intrinsics.m151744j(error, "$error");
        if (initListener != null) {
            initListener.onInitFailed(tools.m94266a(error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97462a(final InitListener initializationListener, C14098ta initDuration, final SdkError error) {
        long jM98377a = C14098ta.m98377a(initDuration);
        C13398dh c13398dh = tools;
        c13398dh.m94268a(error, jM98377a);
        c13398dh.m94271b(new Runnable() { // from class: com.ironsource.rz
            @Override // java.lang.Runnable
            public final void run() {
                C13913pi.m97461a(initializationListener, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m97463a(InitRequest initRequest, Context context, InitListener initializationListener) {
        Intrinsics.m151744j(initRequest, "$initRequest");
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(initializationListener, "$initializationListener");
        C14098ta c14098ta = new C14098ta();
        C13921pq.f102566a.m97528c(context, new SdkInitRequest(initRequest.getAppKey(), null, ArraysKt.m150937H1(tools.m94270a(initRequest.getLegacyAdFormats())), 2, null), new b(context, c14098ta, initializationListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m97467a(@NotNull final Context context, @NotNull final InitRequest initRequest, @NotNull final InitListener initializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initRequest, "initRequest");
        Intrinsics.m151744j(initializationListener, "initializationListener");
        tools.m94269a(new Runnable() { // from class: com.ironsource.tz
            @Override // java.lang.Runnable
            public final void run() {
                C13913pi.m97463a(initRequest, context, initializationListener);
            }
        });
    }
}
