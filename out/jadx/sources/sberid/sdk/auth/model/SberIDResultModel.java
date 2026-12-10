package sberid.sdk.auth.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\"\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001f\u0010\r\"\u0004\b#\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001a\u0010\r\"\u0004\b$\u0010\u001e¨\u0006%"}, m150671d2 = {"Lsberid/sdk/auth/model/SberIDResultModel;", "", "", "isSuccess", "", "state", "nonce", "authCode", "errorDescription", "errorCode", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "l", "(Ljava/lang/Boolean;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "j", "g", "i", "h", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class SberIDResultModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private Boolean isSuccess;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private String state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private String nonce;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private String authCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private String errorDescription;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private String errorCode;

    public SberIDResultModel(Boolean bool, String str, String str2, String str3, String str4, String str5) {
        this.isSuccess = bool;
        this.state = str;
        this.nonce = str2;
        this.authCode = str3;
        this.errorDescription = str4;
        this.errorCode = str5;
    }

    public /* synthetic */ SberIDResultModel(Boolean bool, String str, String str2, String str3, String str4, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : bool, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SberIDResultModel)) {
            return false;
        }
        SberIDResultModel sberIDResultModel = (SberIDResultModel) other;
        return Intrinsics.m151739e(this.isSuccess, sberIDResultModel.isSuccess) && Intrinsics.m151739e(this.state, sberIDResultModel.state) && Intrinsics.m151739e(this.nonce, sberIDResultModel.nonce) && Intrinsics.m151739e(this.authCode, sberIDResultModel.authCode) && Intrinsics.m151739e(this.errorDescription, sberIDResultModel.errorDescription) && Intrinsics.m151739e(this.errorCode, sberIDResultModel.errorCode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: g */
    public final void m167361g(String str) {
        this.authCode = str;
    }

    /* JADX INFO: renamed from: h */
    public final void m167362h(String str) {
        this.errorCode = str;
    }

    public int hashCode() {
        Boolean bool = this.isSuccess;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        String str = this.state;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.nonce;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.authCode;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.errorDescription;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.errorCode;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final void m167363i(String str) {
        this.errorDescription = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m167364j(String str) {
        this.nonce = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m167365k(String str) {
        this.state = str;
    }

    /* JADX INFO: renamed from: l */
    public final void m167366l(Boolean bool) {
        this.isSuccess = bool;
    }

    public String toString() {
        return "SberIDResultModel(isSuccess=" + this.isSuccess + ", state=" + this.state + ", nonce=" + this.nonce + ", authCode=" + this.authCode + ", errorDescription=" + this.errorDescription + ", errorCode=" + this.errorCode + ")";
    }
}
