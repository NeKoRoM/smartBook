package sberid.sdk.auth.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m150671d2 = {"Lsberid/sdk/auth/model/StandName;", "", "", "url", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public enum StandName {
    CLOUD_IFT("https://id-ift.sber.ru/CSAFront/oidc/sberbank_id/authorize.do"),
    CLOUD_PSI("https://id-psi.sber.ru/CSAFront/oidc/sberbank_id/authorize.do"),
    ESA_IFT("https://ift-csa.testonline.sberbank.ru:4456/CSAFront/oidc/authorize.do"),
    ESA_PSI("https://psi-csa.testonline.sberbank.ru/CSAFront/oidc/authorize.do"),
    PROM("https://online.sberbank.ru/CSAFront/oidc/authorize.do");


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String url;

    StandName(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getUrl() {
        return this.url;
    }
}
