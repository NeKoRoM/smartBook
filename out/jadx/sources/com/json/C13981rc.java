package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.rc */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\t$B\u001f\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u001c\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\t\u001a\u00020\u0012H\u0014R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u00060\u0019R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017¨\u0006%"}, m150671d2 = {"Lcom/ironsource/rc;", "Lcom/ironsource/l1;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "o", "", C13832nb.f102296q, "l", "m", "error", "a", "Lcom/unity3d/mediation/LevelPlayAdInfo;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/oc;", C13467f5.f100128o, "Landroid/app/Activity;", "activity", "Lcom/ironsource/o2;", "showListener", "Lcom/ironsource/a0;", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/tc;", "kotlin.jvm.PlatformType", "h", "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/rc$b;", "i", "Lcom/ironsource/rc$b;", "adInstanceListener", "j", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/s1;", "adUnitData", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/s1;Lcom/ironsource/tc;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13981rc extends AbstractC13684l1 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<InterfaceC14100tc> listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final b adInstanceListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private WeakReference<InterfaceC13860o2> showListener;

    /* JADX INFO: renamed from: com.ironsource.rc$a */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/rc$a;", "", "Lcom/ironsource/k1;", "tools", "Lcom/ironsource/b1;", "adProperties", "", "isPublisherLoad", "Lcom/ironsource/tc;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/ak;", "levelPlayConfig", "Lcom/ironsource/rc;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13981rc m97729a(@NotNull C13647k1 tools, @NotNull C13309b1 adProperties, boolean isPublisherLoad, @NotNull InterfaceC14100tc listener, @Nullable C13291ak levelPlayConfig) {
            Intrinsics.m151744j(tools, "tools");
            Intrinsics.m151744j(adProperties, "adProperties");
            Intrinsics.m151744j(listener, "listener");
            IronLog.INTERNAL.verbose();
            return new C13981rc(tools, InterstitialAdUnitData.INSTANCE.m94285a(adProperties, levelPlayConfig, isPublisherLoad), listener);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.rc$b */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/rc$b;", "Lcom/ironsource/l1$a;", "Lcom/ironsource/l1;", "Lcom/ironsource/pc;", "Lcom/ironsource/oc;", "fullscreenInstance", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "a", "c", "<init>", "(Lcom/ironsource/rc;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    private final class b extends AbstractC13684l1.a implements InterfaceC13907pc {
        public b() {
            super();
        }

        @Override // com.json.InterfaceC13907pc
        /* JADX INFO: renamed from: a */
        public void mo97419a(@NotNull IronSourceError error, @NotNull C13870oc fullscreenInstance) {
            Intrinsics.m151744j(error, "error");
            Intrinsics.m151744j(fullscreenInstance, "fullscreenInstance");
            IronLog.INTERNAL.verbose(C13981rc.this.m95794a(fullscreenInstance.getInstanceSignature() + " - error = " + error));
            C13981rc.this.m97715a(error, fullscreenInstance);
        }

        @Override // com.json.InterfaceC13907pc
        /* JADX INFO: renamed from: a */
        public void mo97420a(@NotNull C13870oc fullscreenInstance) {
            Intrinsics.m151744j(fullscreenInstance, "fullscreenInstance");
            IronLog.INTERNAL.verbose(C13981rc.this.m95794a(fullscreenInstance.getInstanceSignature()));
            InterfaceC14100tc interfaceC14100tc = (InterfaceC14100tc) C13981rc.this.listener.get();
            if (interfaceC14100tc != null) {
                interfaceC14100tc.mo94939n(new AdUnitCallback(C13981rc.this, fullscreenInstance.mo97586d()));
            }
        }

        @Override // com.json.InterfaceC13907pc
        /* JADX INFO: renamed from: b */
        public void mo97421b(@NotNull C13870oc fullscreenInstance) {
            Intrinsics.m151744j(fullscreenInstance, "fullscreenInstance");
            IronLog.INTERNAL.verbose(C13981rc.this.m95794a(fullscreenInstance.getInstanceSignature()));
            C13981rc.this.getAdUnitTools().getEventSender().getAdInteraction().m95443l(C13981rc.this.m95803i());
            C13981rc.this.m97726n();
            C13981rc.this.m97725m();
            C13981rc.this.m97724l();
            WeakReference weakReference = C13981rc.this.showListener;
            if (weakReference == null) {
                Intrinsics.m151734B("showListener");
                weakReference = null;
            }
            InterfaceC13860o2 interfaceC13860o2 = (InterfaceC13860o2) weakReference.get();
            if (interfaceC13860o2 != null) {
                interfaceC13860o2.mo94937d(new AdUnitCallback(C13981rc.this, fullscreenInstance.mo97586d()));
            }
        }

        @Override // com.json.InterfaceC13907pc
        /* JADX INFO: renamed from: c */
        public void mo97422c(@NotNull C13870oc fullscreenInstance) {
            Intrinsics.m151744j(fullscreenInstance, "fullscreenInstance");
            IronLog.INTERNAL.verbose(C13981rc.this.m95794a(fullscreenInstance.getInstanceSignature()));
            C13981rc.this.getAdUnitTools().getEventSender().getAdInteraction().m95432b(C13981rc.this.m95803i());
            InterfaceC14100tc interfaceC14100tc = (InterfaceC14100tc) C13981rc.this.listener.get();
            if (interfaceC14100tc != null) {
                interfaceC14100tc.mo94932a(new AdUnitCallback(C13981rc.this, fullscreenInstance.mo97586d()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13981rc(@NotNull C13647k1 adTools, @NotNull AbstractC14007s1 adUnitData, @NotNull InterfaceC14100tc listener) {
        super(adTools, adUnitData, listener);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(listener, "listener");
        this.listener = new WeakReference<>(listener);
        this.adInstanceListener = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final AbstractC14235x m97712a(C13981rc this$0, AdInstanceData instanceData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(instanceData, "instanceData");
        return new C13870oc(new C13897p2(this$0.getAdUnitTools(), C14237x1.b.PROVIDER), instanceData, this$0.adInstanceListener);
    }

    /* JADX INFO: renamed from: a */
    private final void m97714a(IronSourceError error) {
        getAdUnitTools().getEventSender().getAdInteraction().m95427a(m95803i(), error.getErrorCode(), error.getErrorMessage(), "");
        WeakReference<InterfaceC13860o2> weakReference = this.showListener;
        if (weakReference == null) {
            Intrinsics.m151734B("showListener");
            weakReference = null;
        }
        InterfaceC13860o2 interfaceC13860o2 = weakReference.get();
        if (interfaceC13860o2 != null) {
            interfaceC13860o2.mo94935b(new AdUnitCallback(this, m97723k()), error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m97715a(IronSourceError error, C13870oc instance) {
        getAdUnitTools().getEventSender().getAdInteraction().m95427a(m95803i(), error.getErrorCode(), error.getErrorMessage(), "");
        WeakReference<InterfaceC13860o2> weakReference = this.showListener;
        if (weakReference == null) {
            Intrinsics.m151734B("showListener");
            weakReference = null;
        }
        InterfaceC13860o2 interfaceC13860o2 = weakReference.get();
        if (interfaceC13860o2 != null) {
            interfaceC13860o2.mo94935b(new AdUnitCallback(this, instance != null ? instance.mo97586d() : null), error);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m97717a(C13981rc c13981rc, IronSourceError ironSourceError, C13870oc c13870oc, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            c13870oc = null;
        }
        c13981rc.m97715a(ironSourceError, c13870oc);
    }

    /* JADX INFO: renamed from: k */
    private final LevelPlayAdInfo m97723k() {
        Map mapK = MapsKt.m151206k();
        if (m95803i().length() > 0) {
            mapK = MapsKt.m151196g(TuplesKt.m150704a("placement", m95803i()));
        }
        return new LevelPlayAdInfo(getAdUnitData().getAdProperties().getAdUnitId(), getAdUnitData().getAdProperties().m93612c().getValue(), new ImpressionData(new JSONObject(mapK)), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m97724l() {
        if (m95803i().length() == 0) {
            return;
        }
        CappingStatus cappingStatusMo94311a = C13439el.INSTANCE.m94448d().mo94439w().mo94311a(m95803i(), getAdUnitData().getAdProperties().m93612c());
        if (cappingStatusMo94311a.m94641d()) {
            getAdUnitTools().getEventSender().getAdInteraction().m95433b(m95803i(), cappingStatusMo94311a.m94642e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m97725m() {
        C13439el.INSTANCE.m94447a().mo94437u().mo93665b(getAdUnitData().getAdProperties().getAdUnitId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m97726n() {
        if (m95803i().length() > 0) {
            C13439el.INSTANCE.m94447a().mo94417a().mo94313b(m95803i(), getAdUnitData().getAdProperties().m93612c());
        }
    }

    /* JADX INFO: renamed from: o */
    private final IronSourceError m97727o() {
        IronSourceError ironSourceError;
        if (!super.m95799e().getIsReady()) {
            return new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while ad unit is not ready to show");
        }
        if (m95803i().length() > 0 && C13439el.INSTANCE.m94448d().mo94439w().mo94311a(m95803i(), getAdUnitData().getAdProperties().m93612c()).m94641d()) {
            ironSourceError = new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, "placement " + m95803i() + " is capped");
        } else {
            if (!C13439el.INSTANCE.m94448d().mo94435s().mo93663a(getAdUnitData().getAdProperties().getAdUnitId()).m94641d()) {
                return null;
            }
            ironSourceError = new IronSourceError(IronSourceError.ERROR_AD_UNIT_CAPPED, "adUnitId " + getAdUnitData().getAdProperties().getAdUnitId() + " is capped");
        }
        return ironSourceError;
    }

    @Override // com.json.AbstractC13684l1
    @NotNull
    /* JADX INFO: renamed from: a */
    protected InterfaceC12905a0 mo94373a() {
        return new InterfaceC12905a0() { // from class: com.ironsource.k00
            @Override // com.json.InterfaceC12905a0
            /* JADX INFO: renamed from: a */
            public final AbstractC14235x mo90654a(AdInstanceData adInstanceData) {
                return C13981rc.m97712a(this.f100894a, adInstanceData);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m97728a(@NotNull Activity activity, @NotNull InterfaceC13860o2 showListener) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(showListener, "showListener");
        this.showListener = new WeakReference<>(showListener);
        IronLog.INTERNAL.verbose(m95794a("showAd called"));
        getAdUnitTools().getEventSender().getAdInteraction().m95425a(activity, m95803i());
        IronSourceError ironSourceErrorM97727o = m97727o();
        if (ironSourceErrorM97727o == null) {
            m95796a(new C13944qc(activity));
        } else {
            IronLog.API.error(m95794a(ironSourceErrorM97727o.getErrorMessage()));
            m97714a(ironSourceErrorM97727o);
        }
    }
}
