package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.gp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001f\u0012\u0006\u0010(\u001a\u00020$\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020 ¢\u0006\u0004\b/\u00100J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0006\u0010\f\u001a\u00020\u000bJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J#\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\n\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u001a\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\"\u0010(\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010$0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010.\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010-¨\u00061"}, m150671d2 = {"Lcom/ironsource/gp;", "Lcom/ironsource/n;", "Lcom/ironsource/tc;", "Lcom/ironsource/f2;", "Lcom/ironsource/o2;", "Lcom/ironsource/k1;", "tools", "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/rc;", "a", "", "c", "Landroid/app/Activity;", "activity", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/p1;", "adUnitCallback", CampaignEx.JSON_KEY_AD_Q, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "(Lcom/ironsource/p1;Lcom/ironsource/mediationsdk/logger/IronSourceError;)Lkotlin/Unit;", "o", "r", "t", "f", TtmlNode.TAG_P, "s", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/lp;", "Lcom/ironsource/lp;", "rewardedVideoAdProperties", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/hp;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "e", "Lcom/ironsource/rc;", "rewardedVideoAdUnit", "Lcom/ironsource/f1;", "()Lcom/ironsource/f1;", "adReadyStatus", "<init>", "(Lcom/ironsource/hp;Lcom/ironsource/k1;Lcom/ironsource/lp;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13524gp extends AbstractC13820n implements InterfaceC14100tc, InterfaceC13464f2, InterfaceC13860o2 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13715lp rewardedVideoAdProperties;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<InterfaceC13561hp> listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private C13981rc rewardedVideoAdUnit;

    public C13524gp(@NotNull InterfaceC13561hp listener, @NotNull C13647k1 adTools, @NotNull C13715lp rewardedVideoAdProperties) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(rewardedVideoAdProperties, "rewardedVideoAdProperties");
        this.adTools = adTools;
        this.rewardedVideoAdProperties = rewardedVideoAdProperties;
        this.listener = new WeakReference<>(listener);
    }

    /* JADX INFO: renamed from: a */
    private final C13981rc m94931a(C13647k1 tools, C13309b1 adProperties) {
        IronLog.INTERNAL.verbose();
        return new C13981rc(tools, RewardedAdUnitData.INSTANCE.m94724a(adProperties, getSdkConfigService().mo94069a()), this);
    }

    @Override // com.json.InterfaceC14100tc
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo94932a(AdUnitCallback adUnitCallback) {
        m94941p(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13464f2
    @Nullable
    /* JADX INFO: renamed from: a */
    public Unit mo94523a(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        InterfaceC13561hp interfaceC13561hp = this.listener.get();
        if (interfaceC13561hp == null) {
            return null;
        }
        interfaceC13561hp.mo95251a(error);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: a */
    public final void m94933a(@NotNull Activity activity, @Nullable Placement placement) {
        Intrinsics.m151744j(activity, "activity");
        this.rewardedVideoAdProperties.m93610a(placement);
        C13981rc c13981rc = this.rewardedVideoAdUnit;
        if (c13981rc == null) {
            Intrinsics.m151734B("rewardedVideoAdUnit");
            c13981rc = null;
        }
        c13981rc.m97728a(activity, this);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC13463f1 m94934b() {
        C13981rc c13981rc = this.rewardedVideoAdUnit;
        if (c13981rc == null) {
            Intrinsics.m151734B("rewardedVideoAdUnit");
            c13981rc = null;
        }
        return c13981rc.m95799e();
    }

    @Override // com.json.InterfaceC13860o2
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ Unit mo94935b(AdUnitCallback adUnitCallback, IronSourceError ironSourceError) {
        m94938f(adUnitCallback, ironSourceError);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m94936c() {
        C13981rc c13981rcM94931a = m94931a(this.adTools, this.rewardedVideoAdProperties);
        this.rewardedVideoAdUnit = c13981rcM94931a;
        if (c13981rcM94931a == null) {
            Intrinsics.m151734B("rewardedVideoAdUnit");
            c13981rcM94931a = null;
        }
        c13981rcM94931a.m95797a(this);
    }

    @Override // com.json.InterfaceC13860o2
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Unit mo94937d(AdUnitCallback adUnitCallback) {
        m94945t(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public void m94938f(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        interfaceC13561hp.mo95252a(error, levelPlayAdInfoM97353c);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo94524i(AdUnitCallback adUnitCallback) {
        AbstractC13457ew.m94504a(this, adUnitCallback);
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ Unit mo94173j(AdUnitCallback adUnitCallback) {
        m94940o(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Unit mo94525l(AdUnitCallback adUnitCallback) {
        m94942q(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ Unit mo94174m(AdUnitCallback adUnitCallback) {
        m94943r(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC14100tc
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ Unit mo94939n(AdUnitCallback adUnitCallback) {
        m94944s(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public void m94940o(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        Placement placement = this.rewardedVideoAdProperties.getPlacement();
        Intrinsics.m151741g(placement);
        interfaceC13561hp.mo95253a(placement, levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: p */
    public void m94941p(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        interfaceC13561hp.mo95256d(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: q */
    public void m94942q(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        interfaceC13561hp.mo95258h(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: r */
    public void m94943r(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        interfaceC13561hp.mo95257f(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: s */
    public void m94944s(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        Placement placement = this.rewardedVideoAdProperties.getPlacement();
        Intrinsics.m151741g(placement);
        interfaceC13561hp.mo95255b(placement, levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: t */
    public void m94945t(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13561hp interfaceC13561hp;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13561hp = this.listener.get()) == null) {
            return;
        }
        interfaceC13561hp.mo95259i(levelPlayAdInfoM97353c);
    }
}
