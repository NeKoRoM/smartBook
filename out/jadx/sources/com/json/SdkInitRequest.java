package com.json;

import com.json.mediationsdk.IronSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.iq, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\t\u0010\u0006\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J/\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\t\u0010\u000e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/iq;", "", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adFormats", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "appKey", "userId", "legacyAdFormats", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "f", "Ljava/util/List;", "e", "()Ljava/util/List;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class SdkInitRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<IronSource.AD_UNIT> legacyAdFormats;

    public SdkInitRequest(@NotNull String appKey, @Nullable String str, @NotNull List<IronSource.AD_UNIT> legacyAdFormats) {
        Intrinsics.m151744j(appKey, "appKey");
        Intrinsics.m151744j(legacyAdFormats, "legacyAdFormats");
        this.appKey = appKey;
        this.userId = str;
        this.legacyAdFormats = legacyAdFormats;
    }

    public /* synthetic */ SdkInitRequest(String str, String str2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ SdkInitRequest m95395a(SdkInitRequest sdkInitRequest, String str, String str2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sdkInitRequest.appKey;
        }
        if ((i3 & 2) != 0) {
            str2 = sdkInitRequest.userId;
        }
        if ((i3 & 4) != 0) {
            list = sdkInitRequest.legacyAdFormats;
        }
        return sdkInitRequest.m95396a(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final SdkInitRequest m95396a(@NotNull String appKey, @Nullable String userId, @NotNull List<IronSource.AD_UNIT> legacyAdFormats) {
        Intrinsics.m151744j(appKey, "appKey");
        Intrinsics.m151744j(legacyAdFormats, "legacyAdFormats");
        return new SdkInitRequest(appKey, userId, legacyAdFormats);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* JADX INFO: renamed from: a */
    public final void m95398a(@NotNull List<? extends IronSource.AD_UNIT> adFormats) {
        Intrinsics.m151744j(adFormats, "adFormats");
        this.legacyAdFormats.clear();
        this.legacyAdFormats.addAll(adFormats);
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<IronSource.AD_UNIT> m95400c() {
        return this.legacyAdFormats;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m95401d() {
        return this.appKey;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<IronSource.AD_UNIT> m95402e() {
        return this.legacyAdFormats;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkInitRequest)) {
            return false;
        }
        SdkInitRequest sdkInitRequest = (SdkInitRequest) other;
        return Intrinsics.m151739e(this.appKey, sdkInitRequest.appKey) && Intrinsics.m151739e(this.userId, sdkInitRequest.userId) && Intrinsics.m151739e(this.legacyAdFormats, sdkInitRequest.legacyAdFormats);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m95403f() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = this.appKey.hashCode() * 31;
        String str = this.userId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.legacyAdFormats.hashCode();
    }

    @NotNull
    public String toString() {
        return "SdkInitRequest(appKey=" + this.appKey + ", userId=" + this.userId + ", legacyAdFormats=" + this.legacyAdFormats + ')';
    }
}
