package com.json;

import android.app.Activity;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.vh */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\b\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006\""}, m150671d2 = {"Lcom/ironsource/vh;", "Lcom/ironsource/ci;", "Lcom/ironsource/f1;", "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "loadInterval", "", "a", IronSourceConstants.EVENTS_DURATION, "isExpired", "", "loadAd", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "onAdInfoChanged", "Lcom/ironsource/ck;", "Lcom/ironsource/ck;", "adInternal", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "currentTimeProvider", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "expiredDurationInMillis", "e", "loadSuccessTimestamp", "<init>", "(Lcom/ironsource/ck;Lcom/unity3d/mediation/LevelPlayAdInfo;Lcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14179vh implements InterfaceC13362ci {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13364ck adInternal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private LevelPlayAdInfo adInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long expiredDurationInMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long loadSuccessTimestamp;

    public C14179vh(@NotNull C13364ck adInternal, @NotNull LevelPlayAdInfo adInfo, @NotNull InterfaceC13655k9 currentTimeProvider) {
        Intrinsics.m151744j(adInternal, "adInternal");
        Intrinsics.m151744j(adInfo, "adInfo");
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        this.adInternal = adInternal;
        this.adInfo = adInfo;
        this.currentTimeProvider = currentTimeProvider;
        this.expiredDurationInMillis = adInternal.getAdTools().m95606f();
        this.loadSuccessTimestamp = currentTimeProvider.mo95675a();
    }

    /* JADX INFO: renamed from: a */
    private final void m98690a(long duration, boolean isExpired) {
        long j3 = this.expiredDurationInMillis;
        this.adInternal.getAdTools().getEventSender().getTroubleshoot().m98566a(Long.valueOf(duration), j3 >= 0 ? TimeUnit.MILLISECONDS.toMinutes(j3) : -1L, isExpired);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m98691a(long loadInterval) {
        long j3 = this.expiredDurationInMillis;
        return 0 <= j3 && j3 <= loadInterval;
    }

    /* JADX INFO: renamed from: b */
    private final long m98692b() {
        return this.currentTimeProvider.mo95675a() - this.loadSuccessTimestamp;
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC13463f1 m98693c() {
        CappingStatus cappingStatusMo93663a = this.adInternal.getAdUnitCappingProvider().mo93663a(this.adInternal.getAdUnitId());
        return cappingStatusMo93663a.m94641d() ? InterfaceC13463f1.NotReady.INSTANCE.m94519a(cappingStatusMo93663a.m94642e()) : new InterfaceC13463f1.Ready(false, 1, null);
    }

    @Override // com.json.InterfaceC13362ci
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC13463f1 mo93543a() {
        InterfaceC13463f1 interfaceC13463f1M98693c = m98693c();
        return ((interfaceC13463f1M98693c instanceof InterfaceC13463f1.Ready) && m98691a(m98692b()) && this.expiredDurationInMillis > 0) ? InterfaceC13463f1.NotReady.INSTANCE.m94518a() : interfaceC13463f1M98693c;
    }

    @Override // com.json.InterfaceC13362ci
    /* JADX INFO: renamed from: a */
    public void mo93544a(@NotNull Activity activity, @Nullable String placementName) {
        Intrinsics.m151744j(activity, "activity");
        Placement placementM95603d = this.adInternal.getAdTools().m95603d(placementName);
        C13626jh c13626jhM94013a = this.adInternal.getAdController();
        if (c13626jhM94013a == null) {
            this.adInternal.m94024b(new LevelPlayAdError(this.adInternal.getAdUnitId(), IronSourceError.ERROR_IS_SHOW_EXCEPTION, "Internal Error, Illegal state"), this.adInfo);
            return;
        }
        C13364ck c13364ck = this.adInternal;
        c13364ck.m94015a(new C13289ai(c13364ck, this.adInfo));
        c13626jhM94013a.m95507a(activity, placementM95603d);
    }

    @Override // com.json.InterfaceC13362ci
    public void loadAd() {
    }

    @Override // com.json.InterfaceC13362ci
    public void onAdInfoChanged(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        this.adInfo = adInfo;
    }
}
