package com.json;

import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mn, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/mn;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isImmersive", "flags", "", "toString", "hashCode", "other", "equals", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "I", "c", "()I", "<init>", "(ZI)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class OpenUrlConfigurations {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isImmersive;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int flags;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenUrlConfigurations() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    public OpenUrlConfigurations(boolean z2, int i3) {
        this.isImmersive = z2;
        this.flags = i3;
    }

    public /* synthetic */ OpenUrlConfigurations(boolean z2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z2, (i4 & 2) != 0 ? DriveFile.MODE_READ_WRITE : i3);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ OpenUrlConfigurations m97016a(OpenUrlConfigurations openUrlConfigurations, boolean z2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = openUrlConfigurations.isImmersive;
        }
        if ((i4 & 2) != 0) {
            i3 = openUrlConfigurations.flags;
        }
        return openUrlConfigurations.m97017a(z2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final OpenUrlConfigurations m97017a(boolean isImmersive, int flags) {
        return new OpenUrlConfigurations(isImmersive, flags);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsImmersive() {
        return this.isImmersive;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    /* JADX INFO: renamed from: c */
    public final int m97020c() {
        return this.flags;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m97021d() {
        return this.isImmersive;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenUrlConfigurations)) {
            return false;
        }
        OpenUrlConfigurations openUrlConfigurations = (OpenUrlConfigurations) other;
        return this.isImmersive == openUrlConfigurations.isImmersive && this.flags == openUrlConfigurations.flags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z2 = this.isImmersive;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return (r2 * 31) + this.flags;
    }

    @NotNull
    public String toString() {
        return "OpenUrlConfigurations(isImmersive=" + this.isImmersive + ", flags=" + this.flags + ')';
    }
}
