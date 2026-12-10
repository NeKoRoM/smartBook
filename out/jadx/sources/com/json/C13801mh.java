package com.json;

import android.app.Activity;
import com.json.mediationsdk.IronSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mh */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/mh;", "Lcom/ironsource/ci;", "", "c", "Lcom/ironsource/jh;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "loadAd", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "a", "Lcom/ironsource/f1;", "Lcom/ironsource/ck;", "Lcom/ironsource/ck;", "adInternal", "Lcom/ironsource/pg;", "Lcom/ironsource/pg;", "testSuiteLoadConfigService", "<init>", "(Lcom/ironsource/ck;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13801mh implements InterfaceC13362ci {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13364ck adInternal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13911pg testSuiteLoadConfigService;

    public C13801mh(@NotNull C13364ck adInternal) {
        Intrinsics.m151744j(adInternal, "adInternal");
        this.adInternal = adInternal;
        this.testSuiteLoadConfigService = C13439el.INSTANCE.m94448d().mo94430n();
    }

    /* JADX INFO: renamed from: b */
    private final C13626jh m96958b() {
        C13626jh c13626jhM94013a = this.adInternal.getAdController();
        if (c13626jhM94013a != null) {
            return c13626jhM94013a;
        }
        C14327zh c14327zh = new C14327zh(this.adInternal.getAdUnitId(), this.testSuiteLoadConfigService.getTestSuiteLoadAdConfigInternal());
        this.adInternal.getAdTools().getEventSender().m95860a(new C14163v1(this.adInternal.getAdTools(), c14327zh));
        C13663kh c13663khM94031e = this.adInternal.getInterstitialAdControllerFactory();
        C13364ck c13364ck = this.adInternal;
        C13626jh c13626jhM95709a = c13663khM94031e.m95709a(c13364ck, c13364ck.getAdTools(), c14327zh);
        this.adInternal.m94016a(c13626jhM95709a);
        return c13626jhM95709a;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m96959c() {
        if (this.adInternal.getAdUnitId().length() == 0) {
            this.adInternal.mo94017a(new LevelPlayAdError(this.adInternal.getAdUnitId(), LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified"));
            return false;
        }
        if (!this.adInternal.getAdTools().m95610h()) {
            this.adInternal.mo94017a(new LevelPlayAdError(this.adInternal.getAdUnitId(), LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "Load must be called after init success callback"));
            return false;
        }
        C13291ak c13291akMo94069a = this.adInternal.getMediationServicesProvider().mo94434r().mo94069a();
        if (c13291akMo94069a != null && c13291akMo94069a.m93554a(this.adInternal.getAdUnitId(), LevelPlay.AdFormat.INTERSTITIAL)) {
            return true;
        }
        this.adInternal.m94023b(new LevelPlayAdError(this.adInternal.getAdUnitId(), LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id"));
        return false;
    }

    @Override // com.json.InterfaceC13362ci
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC13463f1 mo93543a() {
        return new InterfaceC13463f1.NotReady(false, "load ad was not called", 1, null);
    }

    @Override // com.json.InterfaceC13362ci
    /* JADX INFO: renamed from: a */
    public void mo93544a(@NotNull Activity activity, @Nullable String placementName) {
        Intrinsics.m151744j(activity, "activity");
        LevelPlayAdError levelPlayAdError = new LevelPlayAdError(this.adInternal.getAdUnitId(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show called before load success");
        String strM94029d = this.adInternal.getAdUnitId();
        String string = IronSource.AD_UNIT.INTERSTITIAL.toString();
        Intrinsics.m151743i(string, "INTERSTITIAL.toString()");
        this.adInternal.mo94018a(levelPlayAdError, new LevelPlayAdInfo(strM94029d, string, null, null, 12, null));
    }

    @Override // com.json.InterfaceC13362ci
    public void loadAd() {
    }

    @Override // com.json.InterfaceC13362ci
    public /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        AbstractC13456ev.m94503a(this, levelPlayAdInfo);
    }
}
