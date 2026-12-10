package com.json;

import android.app.Activity;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.vc */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\r\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006("}, m150671d2 = {"Lcom/ironsource/vc;", "Lcom/ironsource/uc;", "Lcom/ironsource/f2;", "Lcom/ironsource/o2;", "", "a", "Landroid/app/Activity;", "activity", "Lcom/ironsource/p1;", "adUnitCallback", "i", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "()Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/uc$a;", "Lcom/ironsource/uc$a;", "()Lcom/ironsource/uc$a;", "config", "Lcom/ironsource/wc;", "e", "Lcom/ironsource/wc;", "fullscreenStrategyListener", "Lcom/ironsource/sc;", "f", "Lcom/ironsource/sc;", "fullscreenAdUnitFactory", "Lcom/ironsource/rc;", "g", "Lcom/ironsource/rc;", "fullscreenAdUnit", "Lcom/ironsource/b1;", "adProperties", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/uc$a;Lcom/ironsource/b1;Lcom/ironsource/wc;Lcom/ironsource/sc;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14174vc extends AbstractC14137uc implements InterfaceC13464f2, InterfaceC13860o2 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14137uc.Config config;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14211wc fullscreenStrategyListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14018sc fullscreenAdUnitFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private C13981rc fullscreenAdUnit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14174vc(@NotNull C13647k1 adTools, @NotNull AbstractC14137uc.Config config, @NotNull C13309b1 adProperties, @NotNull InterfaceC14211wc fullscreenStrategyListener, @NotNull InterfaceC14018sc fullscreenAdUnitFactory) {
        super(config, adProperties);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(fullscreenStrategyListener, "fullscreenStrategyListener");
        Intrinsics.m151744j(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        this.adTools = adTools;
        this.config = config;
        this.fullscreenStrategyListener = fullscreenStrategyListener;
        this.fullscreenAdUnitFactory = fullscreenAdUnitFactory;
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo94523a(AdUnitCallback adUnitCallback, IronSourceError ironSourceError) {
        m98645c(adUnitCallback, ironSourceError);
        return Unit.f175455a;
    }

    @Override // com.json.AbstractC14137uc
    /* JADX INFO: renamed from: a */
    public void mo98507a() {
        C13981rc c13981rcMo93773a = this.fullscreenAdUnitFactory.mo93773a(true);
        this.fullscreenAdUnit = c13981rcMo93773a;
        if (c13981rcMo93773a == null) {
            Intrinsics.m151734B("fullscreenAdUnit");
            c13981rcMo93773a = null;
        }
        c13981rcMo93773a.m95797a(this);
    }

    @Override // com.json.AbstractC14137uc
    /* JADX INFO: renamed from: a */
    public void mo98508a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        C13981rc c13981rc = this.fullscreenAdUnit;
        if (c13981rc == null) {
            Intrinsics.m151734B("fullscreenAdUnit");
            c13981rc = null;
        }
        c13981rc.m97728a(activity, this);
    }

    /* JADX INFO: renamed from: a */
    public void m98641a(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.fullscreenStrategyListener.mo95511e(adUnitCallback);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C13647k1 getAdTools() {
        return this.adTools;
    }

    @Override // com.json.InterfaceC13860o2
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ Unit mo94935b(AdUnitCallback adUnitCallback, IronSourceError ironSourceError) {
        m98646d(adUnitCallback, ironSourceError);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public void m98643b(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.fullscreenStrategyListener.mo95513k(adUnitCallback);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AbstractC14137uc.Config getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: c */
    public void m98645c(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.fullscreenStrategyListener.mo95509c(adUnitCallback, error);
    }

    @Override // com.json.InterfaceC13860o2
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Unit mo94937d(AdUnitCallback adUnitCallback) {
        m98643b(adUnitCallback);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public void m98646d(@NotNull AdUnitCallback adUnitCallback, @Nullable IronSourceError error) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.fullscreenStrategyListener.mo95510d(adUnitCallback, error);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: i */
    public void mo94524i(@NotNull AdUnitCallback adUnitCallback) {
        Intrinsics.m151744j(adUnitCallback, "adUnitCallback");
        this.fullscreenStrategyListener.mo95512g(adUnitCallback);
    }

    @Override // com.json.InterfaceC13464f2
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Unit mo94525l(AdUnitCallback adUnitCallback) {
        m98641a(adUnitCallback);
        return Unit.f175455a;
    }
}
