package com.json;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.o5 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010$\u001a\u00020!\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001f\u001a\u00020\b\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\b\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0010\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001a\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\"\u0010$\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010!0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&¨\u0006,"}, m150671d2 = {"Lcom/ironsource/o5;", "Lcom/ironsource/n;", "Lcom/ironsource/h6;", "Lcom/ironsource/d7;", "Lcom/ironsource/g6;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/k1;", "tools", "Lcom/ironsource/c6;", "adProperties", "", "isPublisherLoad", "Lcom/ironsource/e6;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "e", "f", "Lcom/ironsource/p1;", "adUnitCallback", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", CampaignEx.JSON_KEY_AD_Q, "o", "s", "r", TtmlNode.TAG_P, "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/c6;", "bannerAdProperties", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/p5;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/c7;", "Lcom/ironsource/c7;", "bannerStrategy", "Lcom/ironsource/p6;", "bannerViewContainer", "<init>", "(Lcom/ironsource/p5;Lcom/ironsource/k1;Lcom/ironsource/c6;Lcom/ironsource/p6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13863o5 extends AbstractC13820n implements InterfaceC13542h6, InterfaceC13388d7 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13350c6 bannerAdProperties;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<InterfaceC13900p5> listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final AbstractC13351c7 bannerStrategy;

    public C13863o5(@NotNull InterfaceC13900p5 listener, @NotNull C13647k1 adTools, @NotNull C13350c6 bannerAdProperties, @NotNull C13901p6 bannerViewContainer) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(bannerAdProperties, "bannerAdProperties");
        Intrinsics.m151744j(bannerViewContainer, "bannerViewContainer");
        this.adTools = adTools;
        this.bannerAdProperties = bannerAdProperties;
        this.listener = new WeakReference<>(listener);
        this.bannerStrategy = AbstractC13351c7.INSTANCE.m93867a(adTools, bannerViewContainer, adTools.m95598b(bannerAdProperties.getAdUnitId()), bannerAdProperties, this, m97195b());
    }

    /* JADX INFO: renamed from: a */
    private final C13424e6 m97192a(C13647k1 tools, C13350c6 adProperties, boolean isPublisherLoad) {
        IronLog.INTERNAL.verbose();
        return new C13424e6(tools, BannerAdUnitData.INSTANCE.m94625a(adProperties, getSdkConfigService().mo94069a(), isPublisherLoad), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final C13424e6 m97193a(C13863o5 this$0, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        return this$0.m97192a(this$0.adTools, this$0.bannerAdProperties, z2);
    }

    /* JADX INFO: renamed from: b */
    private final InterfaceC13505g6 m97195b() {
        return new InterfaceC13505g6() { // from class: com.ironsource.ry
            @Override // com.json.InterfaceC13505g6
            /* JADX INFO: renamed from: a */
            public final C13424e6 mo94782a(boolean z2) {
                return C13863o5.m97193a(this.f102916a, z2);
            }
        };
    }

    @Override // com.json.InterfaceC13388d7
    /* JADX INFO: renamed from: b */
    public void mo94204b(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13900p5 interfaceC13900p5;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13900p5 = this.listener.get()) == null) {
            return;
        }
        interfaceC13900p5.mo97373a(levelPlayAdInfoM97353c, false);
    }

    @Override // com.json.InterfaceC13542h6
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ Unit mo94996c(AdUnitCallback adUnitCallback) {
        m97203r(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m97196c() {
        this.adTools.getEventSender().getLoad().m98246a(this.adTools.m95608g());
        this.bannerStrategy.mo93861a();
    }

    /* JADX INFO: renamed from: d */
    public final void m97197d() {
        this.bannerStrategy.mo93864d();
    }

    /* JADX INFO: renamed from: e */
    public final void m97198e() {
        this.bannerStrategy.mo93865e();
    }

    @Override // com.json.InterfaceC13388d7
    /* JADX INFO: renamed from: e */
    public void mo94205e(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        InterfaceC13900p5 interfaceC13900p5 = this.listener.get();
        if (interfaceC13900p5 != null) {
            interfaceC13900p5.mo97371a(new LevelPlayAdError(error, this.bannerAdProperties.getAdUnitId()));
        }
    }

    @Override // com.json.InterfaceC13542h6
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ Unit mo94997f(AdUnitCallback adUnitCallback) {
        m97204s(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public final void m97199f() {
        this.bannerStrategy.mo93866f();
    }

    @Override // com.json.InterfaceC13542h6
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ Unit mo94998h(AdUnitCallback adUnitCallback) {
        m97201p(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ Unit mo94173j(AdUnitCallback adUnitCallback) {
        m97200o(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ Unit mo94174m(AdUnitCallback adUnitCallback) {
        m97202q(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public void m97200o(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13900p5 interfaceC13900p5;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13900p5 = this.listener.get()) == null) {
            return;
        }
        interfaceC13900p5.mo97376g(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: p */
    public void m97201p(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13900p5 interfaceC13900p5;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13900p5 = this.listener.get()) == null) {
            return;
        }
        interfaceC13900p5.mo97377k(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: q */
    public void m97202q(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13900p5 interfaceC13900p5;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13900p5 = this.listener.get()) == null) {
            return;
        }
        interfaceC13900p5.mo97374c(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: r */
    public void m97203r(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13900p5 interfaceC13900p5;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13900p5 = this.listener.get()) == null) {
            return;
        }
        interfaceC13900p5.mo97375e(levelPlayAdInfoM97353c);
    }

    /* JADX INFO: renamed from: s */
    public void m97204s(@NotNull AdUnitCallback adUnitCallback) {
        InterfaceC13900p5 interfaceC13900p5;
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c == null || (interfaceC13900p5 = this.listener.get()) == null) {
            return;
        }
        interfaceC13900p5.mo97372a(levelPlayAdInfoM97353c);
    }
}
