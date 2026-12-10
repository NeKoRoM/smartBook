package com.json.mediationsdk;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.b, reason: from toString */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J1\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/mediationsdk/b;", "", "Lcom/ironsource/mediationsdk/s$d;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "sdkState", "isRetryForMoreThan15Secs", "isDemandOnlyInitRequested", "isAdUnitInitRequested", "", "toString", "", "hashCode", "other", "equals", "Lcom/ironsource/mediationsdk/s$d;", "e", "()Lcom/ironsource/mediationsdk/s$d;", "Z", "h", "()Z", "g", "f", "<init>", "(Lcom/ironsource/mediationsdk/s$d;ZZZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
final /* data */ class AdUnitInitStateInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13787s.d sdkState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isRetryForMoreThan15Secs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean isDemandOnlyInitRequested;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isAdUnitInitRequested;

    public AdUnitInitStateInfo(@NotNull C13787s.d sdkState, boolean z2, boolean z3, boolean z4) {
        Intrinsics.m151744j(sdkState, "sdkState");
        this.sdkState = sdkState;
        this.isRetryForMoreThan15Secs = z2;
        this.isDemandOnlyInitRequested = z3;
        this.isAdUnitInitRequested = z4;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AdUnitInitStateInfo m96202a(AdUnitInitStateInfo adUnitInitStateInfo, C13787s.d dVar, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            dVar = adUnitInitStateInfo.sdkState;
        }
        if ((i3 & 2) != 0) {
            z2 = adUnitInitStateInfo.isRetryForMoreThan15Secs;
        }
        if ((i3 & 4) != 0) {
            z3 = adUnitInitStateInfo.isDemandOnlyInitRequested;
        }
        if ((i3 & 8) != 0) {
            z4 = adUnitInitStateInfo.isAdUnitInitRequested;
        }
        return adUnitInitStateInfo.m96203a(dVar, z2, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdUnitInitStateInfo m96203a(@NotNull C13787s.d sdkState, boolean isRetryForMoreThan15Secs, boolean isDemandOnlyInitRequested, boolean isAdUnitInitRequested) {
        Intrinsics.m151744j(sdkState, "sdkState");
        return new AdUnitInitStateInfo(sdkState, isRetryForMoreThan15Secs, isDemandOnlyInitRequested, isAdUnitInitRequested);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13787s.d getSdkState() {
        return this.sdkState;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsRetryForMoreThan15Secs() {
        return this.isRetryForMoreThan15Secs;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsDemandOnlyInitRequested() {
        return this.isDemandOnlyInitRequested;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsAdUnitInitRequested() {
        return this.isAdUnitInitRequested;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C13787s.d m96208e() {
        return this.sdkState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnitInitStateInfo)) {
            return false;
        }
        AdUnitInitStateInfo adUnitInitStateInfo = (AdUnitInitStateInfo) other;
        return this.sdkState == adUnitInitStateInfo.sdkState && this.isRetryForMoreThan15Secs == adUnitInitStateInfo.isRetryForMoreThan15Secs && this.isDemandOnlyInitRequested == adUnitInitStateInfo.isDemandOnlyInitRequested && this.isAdUnitInitRequested == adUnitInitStateInfo.isAdUnitInitRequested;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m96209f() {
        return this.isAdUnitInitRequested;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m96210g() {
        return this.isDemandOnlyInitRequested;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m96211h() {
        return this.isRetryForMoreThan15Secs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = this.sdkState.hashCode() * 31;
        boolean z2 = this.isRetryForMoreThan15Secs;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode + r2) * 31;
        boolean z3 = this.isDemandOnlyInitRequested;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i4 = (i3 + r3) * 31;
        boolean z4 = this.isAdUnitInitRequested;
        return i4 + (z4 ? 1 : z4);
    }

    @NotNull
    public String toString() {
        return "AdUnitInitStateInfo(sdkState=" + this.sdkState + ", isRetryForMoreThan15Secs=" + this.isRetryForMoreThan15Secs + ", isDemandOnlyInitRequested=" + this.isDemandOnlyInitRequested + ", isAdUnitInitRequested=" + this.isAdUnitInitRequested + ')';
    }
}
