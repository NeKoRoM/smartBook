package sberid.sdk.auth.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\f\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0010\u0010\u001eR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\u0013R\u0019\u0010%\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0013R\u0017\u0010*\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Lsberid/sdk/auth/model/SberIDButtonModel;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getClientId", "clientId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Integer;", "width", "c", "height", "Lsberid/sdk/auth/model/ButtonType;", "Lsberid/sdk/auth/model/ButtonType;", "()Lsberid/sdk/auth/model/ButtonType;", "type", "Lsberid/sdk/auth/model/ButtonText;", "e", "Lsberid/sdk/auth/model/ButtonText;", "()Lsberid/sdk/auth/model/ButtonText;", "text", "f", "getCornerRadius", "cornerRadius", "g", "getStrokeColor", "strokeColor", "h", "Z", "getButtonLoader", "()Z", "buttonLoader", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class SberIDButtonModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String clientId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Integer width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Integer height;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final ButtonType type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final ButtonText text;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Integer cornerRadius;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final Integer strokeColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final boolean buttonLoader;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ButtonText getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ButtonType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SberIDButtonModel)) {
            return false;
        }
        SberIDButtonModel sberIDButtonModel = (SberIDButtonModel) other;
        return Intrinsics.m151739e(this.clientId, sberIDButtonModel.clientId) && Intrinsics.m151739e(this.width, sberIDButtonModel.width) && Intrinsics.m151739e(this.height, sberIDButtonModel.height) && Intrinsics.m151739e(this.type, sberIDButtonModel.type) && Intrinsics.m151739e(this.text, sberIDButtonModel.text) && Intrinsics.m151739e(this.cornerRadius, sberIDButtonModel.cornerRadius) && Intrinsics.m151739e(this.strokeColor, sberIDButtonModel.strokeColor) && this.buttonLoader == sberIDButtonModel.buttonLoader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.clientId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.height;
        int iHashCode3 = (iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31;
        ButtonType buttonType = this.type;
        int iHashCode4 = (iHashCode3 + (buttonType != null ? buttonType.hashCode() : 0)) * 31;
        ButtonText buttonText = this.text;
        int iHashCode5 = (iHashCode4 + (buttonText != null ? buttonText.hashCode() : 0)) * 31;
        Integer num3 = this.cornerRadius;
        int iHashCode6 = (iHashCode5 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.strokeColor;
        int iHashCode7 = (iHashCode6 + (num4 != null ? num4.hashCode() : 0)) * 31;
        boolean z2 = this.buttonLoader;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode7 + r2;
    }

    public String toString() {
        return "SberIDButtonModel(clientId=" + this.clientId + ", width=" + this.width + ", height=" + this.height + ", type=" + this.type + ", text=" + this.text + ", cornerRadius=" + this.cornerRadius + ", strokeColor=" + this.strokeColor + ", buttonLoader=" + this.buttonLoader + ")";
    }
}
