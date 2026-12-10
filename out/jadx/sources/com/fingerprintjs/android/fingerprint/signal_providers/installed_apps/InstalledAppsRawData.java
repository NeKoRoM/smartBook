package com.fingerprintjs.android.fingerprint.signal_providers.installed_apps;

import com.fingerprintjs.android.fingerprint.signal_providers.RawData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsRawData;", "Lcom/fingerprintjs/android/fingerprint/signal_providers/RawData;", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/PackageInfo;", "applicationsNamesList", "systemApplicationsList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class InstalledAppsRawData extends RawData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List applicationsNamesList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List systemApplicationsList;

    public InstalledAppsRawData(List applicationsNamesList, List systemApplicationsList) {
        Intrinsics.m151744j(applicationsNamesList, "applicationsNamesList");
        Intrinsics.m151744j(systemApplicationsList, "systemApplicationsList");
        this.applicationsNamesList = applicationsNamesList;
        this.systemApplicationsList = systemApplicationsList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getApplicationsNamesList() {
        return this.applicationsNamesList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getSystemApplicationsList() {
        return this.systemApplicationsList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstalledAppsRawData)) {
            return false;
        }
        InstalledAppsRawData installedAppsRawData = (InstalledAppsRawData) other;
        return Intrinsics.m151739e(this.applicationsNamesList, installedAppsRawData.applicationsNamesList) && Intrinsics.m151739e(this.systemApplicationsList, installedAppsRawData.systemApplicationsList);
    }

    public int hashCode() {
        return (this.applicationsNamesList.hashCode() * 31) + this.systemApplicationsList.hashCode();
    }

    public String toString() {
        return "InstalledAppsRawData(applicationsNamesList=" + this.applicationsNamesList + ", systemApplicationsList=" + this.systemApplicationsList + ')';
    }
}
