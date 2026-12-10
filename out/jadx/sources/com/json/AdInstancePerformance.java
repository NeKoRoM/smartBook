package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.e0, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/e0;", "", "Lcom/ironsource/m1$a;", "a", "performance", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/m1$a;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/m1$a;", "(Lcom/ironsource/m1$a;)V", "<init>", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AdInstancePerformance {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private C13728m1.a performance;

    public AdInstancePerformance(@NotNull C13728m1.a performance) {
        Intrinsics.m151744j(performance, "performance");
        this.performance = performance;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AdInstancePerformance m94347a(AdInstancePerformance adInstancePerformance, C13728m1.a aVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            aVar = adInstancePerformance.performance;
        }
        return adInstancePerformance.m94348a(aVar);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdInstancePerformance m94348a(@NotNull C13728m1.a performance) {
        Intrinsics.m151744j(performance, "performance");
        return new AdInstancePerformance(performance);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13728m1.a getPerformance() {
        return this.performance;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C13728m1.a m94350b() {
        return this.performance;
    }

    /* JADX INFO: renamed from: b */
    public final void m94351b(@NotNull C13728m1.a aVar) {
        Intrinsics.m151744j(aVar, "<set-?>");
        this.performance = aVar;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AdInstancePerformance) && this.performance == ((AdInstancePerformance) other).performance;
    }

    public int hashCode() {
        return this.performance.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdInstancePerformance(performance=" + this.performance + ')';
    }
}
