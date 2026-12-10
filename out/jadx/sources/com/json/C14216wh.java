package com.json;

import android.app.Activity;
import com.json.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.wh */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/wh;", "Lcom/ironsource/ci;", "", "loadAd", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "a", "Lcom/ironsource/f1;", "Lcom/ironsource/ck;", "Lcom/ironsource/ck;", "adInternal", "<init>", "(Lcom/ironsource/ck;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14216wh implements InterfaceC13362ci {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13364ck adInternal;

    public C14216wh(@NotNull C13364ck adInternal) {
        Intrinsics.m151744j(adInternal, "adInternal");
        this.adInternal = adInternal;
    }

    @Override // com.json.InterfaceC13362ci
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC13463f1 mo93543a() {
        return new InterfaceC13463f1.NotReady(false, "Ad is loading", 1, null);
    }

    @Override // com.json.InterfaceC13362ci
    /* JADX INFO: renamed from: a */
    public void mo93544a(@NotNull Activity activity, @Nullable String placementName) {
        Intrinsics.m151744j(activity, "activity");
        LevelPlayAdError levelPlayAdError = new LevelPlayAdError(this.adInternal.getAdUnitId(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show is called while loading ad");
        String strM94029d = this.adInternal.getAdUnitId();
        String string = IronSource.AD_UNIT.INTERSTITIAL.toString();
        Intrinsics.m151743i(string, "INTERSTITIAL.toString()");
        this.adInternal.m94024b(levelPlayAdError, new LevelPlayAdInfo(strM94029d, string, null, null, 12, null));
    }

    @Override // com.json.InterfaceC13362ci
    public void loadAd() {
    }

    @Override // com.json.InterfaceC13362ci
    public /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
        AbstractC13456ev.m94503a(this, levelPlayAdInfo);
    }
}
