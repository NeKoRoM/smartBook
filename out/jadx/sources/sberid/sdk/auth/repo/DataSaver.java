package sberid.sdk.auth.repo;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u0004\"\u0004\b\u0012\u0010\u0010R\"\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lsberid/sdk/auth/repo/DataSaver;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setClientID", "(Ljava/lang/String;)V", "clientID", "setChannel", "channel", "c", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "isPersonalization", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class DataSaver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private String clientID;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private String channel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private boolean isPersonalization;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClientID() {
        return this.clientID;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsPersonalization() {
        return this.isPersonalization;
    }

    /* JADX INFO: renamed from: d */
    public final void m167395d(boolean z2) {
        this.isPersonalization = z2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSaver)) {
            return false;
        }
        DataSaver dataSaver = (DataSaver) other;
        return Intrinsics.m151739e(this.clientID, dataSaver.clientID) && Intrinsics.m151739e(this.channel, dataSaver.channel) && this.isPersonalization == dataSaver.isPersonalization;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.clientID;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.channel;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z2 = this.isPersonalization;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode2 + r2;
    }

    public String toString() {
        return "DataSaver(clientID=" + this.clientID + ", channel=" + this.channel + ", isPersonalization=" + this.isPersonalization + ")";
    }
}
