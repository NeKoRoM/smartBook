package sberid.sdk.auth.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lsberid/sdk/auth/model/response/Toggles;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "sberIDWebViewEnabled", "sberIDOIDC2AppEnabled", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class Toggles {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean sberIDWebViewEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean sberIDOIDC2AppEnabled;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getSberIDOIDC2AppEnabled() {
        return this.sberIDOIDC2AppEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getSberIDWebViewEnabled() {
        return this.sberIDWebViewEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Toggles)) {
            return false;
        }
        Toggles toggles = (Toggles) other;
        return this.sberIDWebViewEnabled == toggles.sberIDWebViewEnabled && this.sberIDOIDC2AppEnabled == toggles.sberIDOIDC2AppEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z2 = this.sberIDWebViewEnabled;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = r2 * 31;
        boolean z3 = this.sberIDOIDC2AppEnabled;
        return i3 + (z3 ? 1 : z3);
    }

    public String toString() {
        return "Toggles(sberIDWebViewEnabled=" + this.sberIDWebViewEnabled + ", sberIDOIDC2AppEnabled=" + this.sberIDOIDC2AppEnabled + ")";
    }
}
