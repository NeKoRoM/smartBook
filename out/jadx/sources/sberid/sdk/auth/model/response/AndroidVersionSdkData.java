package sberid.sdk.auth.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lsberid/sdk/auth/model/response/AndroidVersionSdkData;", "", "", "currentVersion", "warningVersion", "", "errorSet", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/util/Set;", "()Ljava/util/Set;", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class AndroidVersionSdkData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String currentVersion;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String warningVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Set errorSet;

    public AndroidVersionSdkData(String currentVersion, String warningVersion, Set errorSet) {
        Intrinsics.m151744j(currentVersion, "currentVersion");
        Intrinsics.m151744j(warningVersion, "warningVersion");
        Intrinsics.m151744j(errorSet, "errorSet");
        this.currentVersion = currentVersion;
        this.warningVersion = warningVersion;
        this.errorSet = errorSet;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCurrentVersion() {
        return this.currentVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Set getErrorSet() {
        return this.errorSet;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getWarningVersion() {
        return this.warningVersion;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidVersionSdkData)) {
            return false;
        }
        AndroidVersionSdkData androidVersionSdkData = (AndroidVersionSdkData) other;
        return Intrinsics.m151739e(this.currentVersion, androidVersionSdkData.currentVersion) && Intrinsics.m151739e(this.warningVersion, androidVersionSdkData.warningVersion) && Intrinsics.m151739e(this.errorSet, androidVersionSdkData.errorSet);
    }

    public int hashCode() {
        String str = this.currentVersion;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.warningVersion;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set set = this.errorSet;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "AndroidVersionSdkData(currentVersion=" + this.currentVersion + ", warningVersion=" + this.warningVersion + ", errorSet=" + this.errorSet + ")";
    }
}
