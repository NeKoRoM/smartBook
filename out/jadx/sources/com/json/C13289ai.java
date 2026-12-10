package com.json;

import android.app.Activity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ai */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/ai;", "Lcom/ironsource/ci;", "", "loadAd", "Lcom/ironsource/f1;", "a", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "Lcom/ironsource/ck;", "Lcom/ironsource/ck;", "adInternal", "Lcom/unity3d/mediation/LevelPlayAdInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "<init>", "(Lcom/ironsource/ck;Lcom/unity3d/mediation/LevelPlayAdInfo;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13289ai implements InterfaceC13362ci {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13364ck adInternal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final LevelPlayAdInfo adInfo;

    public C13289ai(@NotNull C13364ck adInternal, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInternal, "adInternal");
        Intrinsics.m151744j(adInfo, "adInfo");
        this.adInternal = adInternal;
        this.adInfo = adInfo;
    }

    @Override // com.json.InterfaceC13362ci
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC13463f1 mo93543a() {
        return new InterfaceC13463f1.NotReady(false, "ad is showing", 1, null);
    }

    @Override // com.json.InterfaceC13362ci
    /* JADX INFO: renamed from: a */
    public void mo93544a(@NotNull Activity activity, @Nullable String placementName) {
        Intrinsics.m151744j(activity, "activity");
        this.adInternal.m94024b(new LevelPlayAdError(this.adInternal.getAdUnitId(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already showing"), this.adInfo);
    }

    @Override // com.json.InterfaceC13362ci
    public void loadAd() {
    }

    @Override // com.json.InterfaceC13362ci
    public /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        AbstractC13456ev.m94503a(this, levelPlayAdInfo);
    }
}
