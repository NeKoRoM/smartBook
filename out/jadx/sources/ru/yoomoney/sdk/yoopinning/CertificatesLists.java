package ru.yoomoney.sdk.yoopinning;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CertificatesLists;", "", "", "", "whiteList", "blackList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lru/yoomoney/sdk/yoopinning/CertificatesLists;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getWhiteList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getBlackList", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class CertificatesLists {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List whiteList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List blackList;

    public CertificatesLists(@NotNull List<String> whiteList, @NotNull List<String> blackList) {
        Intrinsics.m151744j(whiteList, "whiteList");
        Intrinsics.m151744j(blackList, "blackList");
        this.whiteList = whiteList;
        this.blackList = blackList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CertificatesLists copy$default(CertificatesLists certificatesLists, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = certificatesLists.whiteList;
        }
        if ((i3 & 2) != 0) {
            list2 = certificatesLists.blackList;
        }
        return certificatesLists.copy(list, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.whiteList;
    }

    @NotNull
    public final List<String> component2() {
        return this.blackList;
    }

    @NotNull
    public final CertificatesLists copy(@NotNull List<String> whiteList, @NotNull List<String> blackList) {
        Intrinsics.m151744j(whiteList, "whiteList");
        Intrinsics.m151744j(blackList, "blackList");
        return new CertificatesLists(whiteList, blackList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificatesLists)) {
            return false;
        }
        CertificatesLists certificatesLists = (CertificatesLists) other;
        return Intrinsics.m151739e(this.whiteList, certificatesLists.whiteList) && Intrinsics.m151739e(this.blackList, certificatesLists.blackList);
    }

    @NotNull
    public final List<String> getBlackList() {
        return this.blackList;
    }

    @NotNull
    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public int hashCode() {
        return (this.whiteList.hashCode() * 31) + this.blackList.hashCode();
    }

    @NotNull
    public String toString() {
        return "CertificatesLists(whiteList=" + this.whiteList + ", blackList=" + this.blackList + ")";
    }
}
