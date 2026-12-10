package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.p1, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/p1;", "", "Lcom/ironsource/l1;", "a", "Lcom/unity3d/mediation/LevelPlayAdInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "adUnit", "adInfo", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/l1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/l1;", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "c", "()Lcom/unity3d/mediation/LevelPlayAdInfo;", "<init>", "(Lcom/ironsource/l1;Lcom/unity3d/mediation/LevelPlayAdInfo;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AdUnitCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final AbstractC13684l1 adUnit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final LevelPlayAdInfo adInfo;

    public AdUnitCallback(@NotNull AbstractC13684l1 adUnit, @Nullable LevelPlayAdInfo levelPlayAdInfo) {
        Intrinsics.m151744j(adUnit, "adUnit");
        this.adUnit = adUnit;
        this.adInfo = levelPlayAdInfo;
    }

    public /* synthetic */ AdUnitCallback(AbstractC13684l1 abstractC13684l1, LevelPlayAdInfo levelPlayAdInfo, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC13684l1, (i3 & 2) != 0 ? null : levelPlayAdInfo);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AdUnitCallback m97349a(AdUnitCallback adUnitCallback, AbstractC13684l1 abstractC13684l1, LevelPlayAdInfo levelPlayAdInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            abstractC13684l1 = adUnitCallback.adUnit;
        }
        if ((i3 & 2) != 0) {
            levelPlayAdInfo = adUnitCallback.adInfo;
        }
        return adUnitCallback.m97351a(abstractC13684l1, levelPlayAdInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AbstractC13684l1 getAdUnit() {
        return this.adUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdUnitCallback m97351a(@NotNull AbstractC13684l1 adUnit, @Nullable LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adUnit, "adUnit");
        return new AdUnitCallback(adUnit, adInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final LevelPlayAdInfo getAdInfo() {
        return this.adInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final LevelPlayAdInfo m97353c() {
        return this.adInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final AbstractC13684l1 m97354d() {
        return this.adUnit;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnitCallback)) {
            return false;
        }
        AdUnitCallback adUnitCallback = (AdUnitCallback) other;
        return Intrinsics.m151739e(this.adUnit, adUnitCallback.adUnit) && Intrinsics.m151739e(this.adInfo, adUnitCallback.adInfo);
    }

    public int hashCode() {
        int iHashCode = this.adUnit.hashCode() * 31;
        LevelPlayAdInfo levelPlayAdInfo = this.adInfo;
        return iHashCode + (levelPlayAdInfo == null ? 0 : levelPlayAdInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "AdUnitCallback(adUnit=" + this.adUnit + ", adInfo=" + this.adInfo + ')';
    }
}
