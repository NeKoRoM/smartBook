package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ri, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0002HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/ri;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "advId", "advIdType", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class IronSourceAdvId {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String advId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String advIdType;

    public IronSourceAdvId(@NotNull String advId, @NotNull String advIdType) {
        Intrinsics.m151744j(advId, "advId");
        Intrinsics.m151744j(advIdType, "advIdType");
        this.advId = advId;
        this.advIdType = advIdType;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ IronSourceAdvId m97745a(IronSourceAdvId ironSourceAdvId, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = ironSourceAdvId.advId;
        }
        if ((i3 & 2) != 0) {
            str2 = ironSourceAdvId.advIdType;
        }
        return ironSourceAdvId.m97746a(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceAdvId m97746a(@NotNull String advId, @NotNull String advIdType) {
        Intrinsics.m151744j(advId, "advId");
        Intrinsics.m151744j(advIdType, "advIdType");
        return new IronSourceAdvId(advId, advIdType);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdvId() {
        return this.advId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdvIdType() {
        return this.advIdType;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m97749c() {
        return this.advId;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m97750d() {
        return this.advIdType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IronSourceAdvId)) {
            return false;
        }
        IronSourceAdvId ironSourceAdvId = (IronSourceAdvId) other;
        return Intrinsics.m151739e(this.advId, ironSourceAdvId.advId) && Intrinsics.m151739e(this.advIdType, ironSourceAdvId.advIdType);
    }

    public int hashCode() {
        return (this.advId.hashCode() * 31) + this.advIdType.hashCode();
    }

    @NotNull
    public String toString() {
        return "IronSourceAdvId(advId=" + this.advId + ", advIdType=" + this.advIdType + ')';
    }
}
