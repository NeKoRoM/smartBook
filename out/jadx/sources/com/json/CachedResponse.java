package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.x7, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0003\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0005\u0010\u0012R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0004\u0010\u0012¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/x7;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "cachedAppKey", "cachedUserId", "cachedSettings", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "(Ljava/lang/String;)V", "f", "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class CachedResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private String cachedAppKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private String cachedUserId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private String cachedSettings;

    public CachedResponse(@NotNull String cachedAppKey, @NotNull String cachedUserId, @NotNull String cachedSettings) {
        Intrinsics.m151744j(cachedAppKey, "cachedAppKey");
        Intrinsics.m151744j(cachedUserId, "cachedUserId");
        Intrinsics.m151744j(cachedSettings, "cachedSettings");
        this.cachedAppKey = cachedAppKey;
        this.cachedUserId = cachedUserId;
        this.cachedSettings = cachedSettings;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ CachedResponse m98914a(CachedResponse cachedResponse, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cachedResponse.cachedAppKey;
        }
        if ((i3 & 2) != 0) {
            str2 = cachedResponse.cachedUserId;
        }
        if ((i3 & 4) != 0) {
            str3 = cachedResponse.cachedSettings;
        }
        return cachedResponse.m98915a(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CachedResponse m98915a(@NotNull String cachedAppKey, @NotNull String cachedUserId, @NotNull String cachedSettings) {
        Intrinsics.m151744j(cachedAppKey, "cachedAppKey");
        Intrinsics.m151744j(cachedUserId, "cachedUserId");
        Intrinsics.m151744j(cachedSettings, "cachedSettings");
        return new CachedResponse(cachedAppKey, cachedUserId, cachedSettings);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCachedAppKey() {
        return this.cachedAppKey;
    }

    /* JADX INFO: renamed from: a */
    public final void m98917a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.cachedAppKey = str;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCachedUserId() {
        return this.cachedUserId;
    }

    /* JADX INFO: renamed from: b */
    public final void m98919b(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.cachedSettings = str;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCachedSettings() {
        return this.cachedSettings;
    }

    /* JADX INFO: renamed from: c */
    public final void m98921c(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.cachedUserId = str;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m98922d() {
        return this.cachedAppKey;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m98923e() {
        return this.cachedSettings;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedResponse)) {
            return false;
        }
        CachedResponse cachedResponse = (CachedResponse) other;
        return Intrinsics.m151739e(this.cachedAppKey, cachedResponse.cachedAppKey) && Intrinsics.m151739e(this.cachedUserId, cachedResponse.cachedUserId) && Intrinsics.m151739e(this.cachedSettings, cachedResponse.cachedSettings);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m98924f() {
        return this.cachedUserId;
    }

    public int hashCode() {
        return (((this.cachedAppKey.hashCode() * 31) + this.cachedUserId.hashCode()) * 31) + this.cachedSettings.hashCode();
    }

    @NotNull
    public String toString() {
        return "CachedResponse(cachedAppKey=" + this.cachedAppKey + ", cachedUserId=" + this.cachedUserId + ", cachedSettings=" + this.cachedSettings + ')';
    }
}
