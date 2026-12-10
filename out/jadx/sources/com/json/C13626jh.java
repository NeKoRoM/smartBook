package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.jh */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B3\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\b\b\u0002\u0010,\u001a\u00020+\u0012\b\b\u0002\u0010!\u001a\u00020\u001f¢\u0006\u0004\b-\u0010.J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\"\u0010&\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006/"}, m150671d2 = {"Lcom/ironsource/jh;", "Lcom/ironsource/n;", "Lcom/ironsource/ei;", "Lcom/ironsource/wc;", "Lcom/ironsource/sc;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "Landroid/app/Activity;", "activity", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "a", "Lcom/ironsource/p1;", "adUnitCallback", "e", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", CampaignEx.JSON_KEY_AD_K, "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", CampaignEx.JSON_KEY_AD_Q, TtmlNode.TAG_P, "r", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/zh;", "Lcom/ironsource/zh;", "interstitialAdProperties", "Lcom/ironsource/rc$a;", "Lcom/ironsource/rc$a;", "fullscreenAdUnitFactory", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/lh;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/uc;", "f", "Lcom/ironsource/uc;", "interstitialStrategy", "Lcom/ironsource/uc$b;", "interstitialStrategyFactory", "<init>", "(Lcom/ironsource/lh;Lcom/ironsource/k1;Lcom/ironsource/zh;Lcom/ironsource/uc$b;Lcom/ironsource/rc$a;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13626jh extends AbstractC13820n implements InterfaceC13436ei, InterfaceC14211wc {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C14327zh interstitialAdProperties;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13981rc.a fullscreenAdUnitFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<InterfaceC13700lh> listener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14137uc interstitialStrategy;

    public C13626jh(@NotNull InterfaceC13700lh listener, @NotNull C13647k1 adTools, @NotNull C14327zh interstitialAdProperties, @NotNull AbstractC14137uc.b interstitialStrategyFactory, @NotNull C13981rc.a fullscreenAdUnitFactory) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(interstitialAdProperties, "interstitialAdProperties");
        Intrinsics.m151744j(interstitialStrategyFactory, "interstitialStrategyFactory");
        Intrinsics.m151744j(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        this.adTools = adTools;
        this.interstitialAdProperties = interstitialAdProperties;
        this.fullscreenAdUnitFactory = fullscreenAdUnitFactory;
        this.listener = new WeakReference<>(listener);
        this.interstitialStrategy = interstitialStrategyFactory.m98513a(adTools, adTools.m95600c(interstitialAdProperties.getAdUnitId()), interstitialAdProperties, this, m95506b());
    }

    public /* synthetic */ C13626jh(InterfaceC13700lh interfaceC13700lh, C13647k1 c13647k1, C14327zh c14327zh, AbstractC14137uc.b bVar, C13981rc.a aVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC13700lh, c13647k1, c14327zh, (i3 & 8) != 0 ? new AbstractC14137uc.b() : bVar, (i3 & 16) != 0 ? new C13981rc.a() : aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final C13981rc m95504a(C13626jh this$0, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        return this$0.fullscreenAdUnitFactory.m97729a(this$0.adTools, this$0.interstitialAdProperties, z2, this$0, this$0.getSdkConfigService().mo94069a());
    }

    /* JADX INFO: renamed from: b */
    private final InterfaceC14018sc m95506b() {
        return new InterfaceC14018sc() { // from class: com.ironsource.bx
            @Override // com.json.InterfaceC14018sc
            /* JADX INFO: renamed from: a */
            public final C13981rc mo93773a(boolean z2) {
                return C13626jh.m95504a(this.f99472a, z2);
            }
        };
    }

    @Override // com.json.InterfaceC14100tc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo94932a(AdUnitCallback adUnitCallback) {
        m95515p(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: a */
    public final void m95507a(@NotNull Activity activity, @Nullable Placement placement) {
        Intrinsics.m151744j(activity, "activity");
        this.interstitialAdProperties.m93610a(placement);
        this.interstitialStrategy.mo98508a(activity);
    }

    /* JADX INFO: renamed from: c */
    public final void m95508c() {
        this.interstitialStrategy.mo98507a();
    }

    @Override // com.json.InterfaceC14211wc
    /* JADX INFO: renamed from: c */
    public void mo95509c(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        InterfaceC13700lh interfaceC13700lh = this.listener.get();
        if (interfaceC13700lh != null) {
            interfaceC13700lh.mo94017a(new LevelPlayAdError(error, this.interstitialAdProperties.getAdUnitId()));
        }
    }

    @Override // com.json.InterfaceC14211wc
    /* JADX INFO: renamed from: d */
    public void mo95510d(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        InterfaceC13700lh interfaceC13700lh;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13700lh = this.listener.get()) == null) {
            return;
        }
        interfaceC13700lh.mo94018a(new LevelPlayAdError(error, this.interstitialAdProperties.getAdUnitId()), levelPlayAdInfoM97353c);
    }

    @Override // com.json.InterfaceC14211wc
    /* JADX INFO: renamed from: e */
    public void mo95511e(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13700lh interfaceC13700lh;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13700lh = this.listener.get()) == null) {
            return;
        }
        interfaceC13700lh.mo94030d(levelPlayAdInfoM97353c);
    }

    @Override // com.json.InterfaceC14211wc
    /* JADX INFO: renamed from: g */
    public void mo95512g(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13700lh interfaceC13700lh;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13700lh = this.listener.get()) == null) {
            return;
        }
        interfaceC13700lh.onAdInfoChanged(levelPlayAdInfoM97353c);
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ Unit mo94173j(AdUnitCallback adUnitCallback) {
        m95514o(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC14211wc
    /* JADX INFO: renamed from: k */
    public void mo95513k(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13700lh interfaceC13700lh;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13700lh = this.listener.get()) == null) {
            return;
        }
        interfaceC13700lh.mo94028c(levelPlayAdInfoM97353c);
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ Unit mo94174m(AdUnitCallback adUnitCallback) {
        m95516q(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC14100tc
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ Unit mo94939n(AdUnitCallback adUnitCallback) {
        m95517r(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public void m95514o(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13700lh interfaceC13700lh;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13700lh = this.listener.get()) == null) {
            return;
        }
        interfaceC13700lh.mo94019a(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: p */
    public void m95515p(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13700lh interfaceC13700lh;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13700lh = this.listener.get()) == null) {
            return;
        }
        interfaceC13700lh.mo94025b(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: q */
    public void m95516q(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
    }

    /* JADX INFO: renamed from: r */
    public void m95517r(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
    }
}
