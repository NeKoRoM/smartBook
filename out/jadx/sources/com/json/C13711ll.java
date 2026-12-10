package com.json;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ll */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u001a\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/ironsource/ll;", "Lcom/ironsource/n;", "Lcom/ironsource/zl;", "Lcom/ironsource/f2;", "Lcom/ironsource/k1;", "tools", "Lcom/ironsource/vl;", "adProperties", "Lcom/ironsource/xl;", "a", "", "c", "Lcom/ironsource/il;", "nativeAdBinder", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/p1;", "adUnitCallback", TtmlNode.TAG_P, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "f", CampaignEx.JSON_KEY_AD_Q, "o", "Lcom/ironsource/ol;", "Lcom/ironsource/ol;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/k1;", "adTools", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/vl;", "nativeAdProperties", "e", "Lcom/ironsource/xl;", "nativeAdUnit", "<init>", "(Lcom/ironsource/ol;Lcom/ironsource/k1;Lcom/ironsource/vl;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13711ll extends AbstractC13820n implements InterfaceC14331zl, InterfaceC13464f2 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13879ol listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C14183vl nativeAdProperties;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private C14257xl nativeAdUnit;

    public C13711ll(@NotNull InterfaceC13879ol listener, @NotNull C13647k1 adTools, @NotNull C14183vl nativeAdProperties) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(nativeAdProperties, "nativeAdProperties");
        this.listener = listener;
        this.adTools = adTools;
        this.nativeAdProperties = nativeAdProperties;
    }

    /* JADX INFO: renamed from: a */
    private final C14257xl m95944a(C13647k1 tools, C14183vl adProperties) {
        IronLog.INTERNAL.verbose();
        return new C14257xl(tools, NativeAdUnitData.INSTANCE.m99086a(adProperties, getSdkConfigService().mo94069a()), this);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo94523a(AdUnitCallback adUnitCallback, IronSourceError ironSourceError) {
        m95948f(adUnitCallback, ironSourceError);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: a */
    public final void m95945a(@NotNull C13594il nativeAdBinder) {
        Intrinsics.m151744j(nativeAdBinder, "nativeAdBinder");
        C14257xl c14257xl = this.nativeAdUnit;
        if (c14257xl == null) {
            Intrinsics.m151734B("nativeAdUnit");
            c14257xl = null;
        }
        c14257xl.m95796a(new C13953ql(nativeAdBinder));
    }

    /* JADX INFO: renamed from: b */
    public final void m95946b() {
        C14257xl c14257xl = this.nativeAdUnit;
        if (c14257xl == null) {
            Intrinsics.m151734B("nativeAdUnit");
            c14257xl = null;
        }
        c14257xl.m95798d();
    }

    /* JADX INFO: renamed from: c */
    public final void m95947c() {
        C14257xl c14257xlM95944a = m95944a(this.adTools, this.nativeAdProperties);
        this.nativeAdUnit = c14257xlM95944a;
        if (c14257xlM95944a == null) {
            Intrinsics.m151734B("nativeAdUnit");
            c14257xlM95944a = null;
        }
        c14257xlM95944a.m95797a(this);
    }

    /* JADX INFO: renamed from: f */
    public void m95948f(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.listener.onNativeAdLoadFailed(error);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo94524i(AdUnitCallback adUnitCallback) {
        AbstractC13457ew.m94504a(this, adUnitCallback);
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ Unit mo94173j(AdUnitCallback adUnitCallback) {
        m95949o(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Unit mo94525l(AdUnitCallback adUnitCallback) {
        m95950p(adUnitCallback);
        return Unit.f175455a;
    }

    @Override // com.json.InterfaceC13383d2
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ Unit mo94174m(AdUnitCallback adUnitCallback) {
        m95951q(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public void m95949o(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c != null) {
            this.listener.mo95227j(levelPlayAdInfoM97353c);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m95950p(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoM97353c = adUnitCallback.m97353c();
        if (levelPlayAdInfoM97353c != null) {
            this.listener.mo95219b(levelPlayAdInfoM97353c);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m95951q(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
    }
}
