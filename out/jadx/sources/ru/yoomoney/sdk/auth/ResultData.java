package ru.yoomoney.sdk.auth;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011Jr\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00107J\t\u00108\u001a\u000209HÖ\u0001J\u0013\u0010:\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000209HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0019\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u000209HÖ\u0001R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018¨\u0006D"}, m150671d2 = {"Lru/yoomoney/sdk/auth/ResultData;", "Landroid/os/Parcelable;", YooMoneyAuth.KEY_TMX_SESSION_ID, "", "marketingNewsLetterByEmailAccepted", "", "marketingNewsLetterByPhoneAccepted", "phone", "userHasEmail", "userAccountWasUpdated", "sberIdResultData", "Landroid/net/Uri;", "oauthLinkStatus", "Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;", YooMoneyAuth.KEY_IDENTIFICATION_ACCESSIBLE, "(Ljava/lang/String;ZZLjava/lang/String;ZZLandroid/net/Uri;Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;Ljava/lang/Boolean;)V", "getIdentificationAccessible", "()Ljava/lang/Boolean;", "setIdentificationAccessible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMarketingNewsLetterByEmailAccepted", "()Z", "setMarketingNewsLetterByEmailAccepted", "(Z)V", "getMarketingNewsLetterByPhoneAccepted", "setMarketingNewsLetterByPhoneAccepted", "getOauthLinkStatus", "()Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;", "setOauthLinkStatus", "(Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;)V", "getPhone", "()Ljava/lang/String;", "setPhone", "(Ljava/lang/String;)V", "getSberIdResultData", "()Landroid/net/Uri;", "setSberIdResultData", "(Landroid/net/Uri;)V", "getTmxSessionId", "setTmxSessionId", "getUserAccountWasUpdated", "setUserAccountWasUpdated", "getUserHasEmail", "setUserHasEmail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ZZLjava/lang/String;ZZLandroid/net/Uri;Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;Ljava/lang/Boolean;)Lru/yoomoney/sdk/auth/ResultData;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ResultData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ResultData> CREATOR = new Creator();

    @Nullable
    private Boolean identificationAccessible;
    private boolean marketingNewsLetterByEmailAccepted;
    private boolean marketingNewsLetterByPhoneAccepted;

    @Nullable
    private OauthResult.OauthLinkStatus oauthLinkStatus;

    @Nullable
    private String phone;

    @Nullable
    private Uri sberIdResultData;

    @Nullable
    private String tmxSessionId;
    private boolean userAccountWasUpdated;
    private boolean userHasEmail;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ResultData> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ResultData createFromParcel(@NotNull Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0;
            String string2 = parcel.readString();
            boolean z4 = parcel.readInt() != 0;
            boolean z5 = parcel.readInt() != 0;
            Uri uri = (Uri) parcel.readParcelable(ResultData.class.getClassLoader());
            OauthResult.OauthLinkStatus oauthLinkStatusValueOf = parcel.readInt() == 0 ? null : OauthResult.OauthLinkStatus.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ResultData(string, z2, z3, string2, z4, z5, uri, oauthLinkStatusValueOf, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ResultData[] newArray(int i3) {
            return new ResultData[i3];
        }
    }

    public ResultData() {
        this(null, false, false, null, false, false, null, null, null, 511, null);
    }

    public ResultData(@Nullable String str, boolean z2, boolean z3, @Nullable String str2, boolean z4, boolean z5, @Nullable Uri uri, @Nullable OauthResult.OauthLinkStatus oauthLinkStatus, @Nullable Boolean bool) {
        this.tmxSessionId = str;
        this.marketingNewsLetterByEmailAccepted = z2;
        this.marketingNewsLetterByPhoneAccepted = z3;
        this.phone = str2;
        this.userHasEmail = z4;
        this.userAccountWasUpdated = z5;
        this.sberIdResultData = uri;
        this.oauthLinkStatus = oauthLinkStatus;
        this.identificationAccessible = bool;
    }

    public /* synthetic */ ResultData(String str, boolean z2, boolean z3, String str2, boolean z4, boolean z5, Uri uri, OauthResult.OauthLinkStatus oauthLinkStatus, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? false : z3, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? true : z4, (i3 & 32) == 0 ? z5 : false, (i3 & 64) != 0 ? null : uri, (i3 & 128) != 0 ? null : oauthLinkStatus, (i3 & 256) == 0 ? bool : null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMarketingNewsLetterByEmailAccepted() {
        return this.marketingNewsLetterByEmailAccepted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMarketingNewsLetterByPhoneAccepted() {
        return this.marketingNewsLetterByPhoneAccepted;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUserHasEmail() {
        return this.userHasEmail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getUserAccountWasUpdated() {
        return this.userAccountWasUpdated;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Uri getSberIdResultData() {
        return this.sberIdResultData;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OauthResult.OauthLinkStatus getOauthLinkStatus() {
        return this.oauthLinkStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIdentificationAccessible() {
        return this.identificationAccessible;
    }

    @NotNull
    public final ResultData copy(@Nullable String tmxSessionId, boolean marketingNewsLetterByEmailAccepted, boolean marketingNewsLetterByPhoneAccepted, @Nullable String phone, boolean userHasEmail, boolean userAccountWasUpdated, @Nullable Uri sberIdResultData, @Nullable OauthResult.OauthLinkStatus oauthLinkStatus, @Nullable Boolean identificationAccessible) {
        return new ResultData(tmxSessionId, marketingNewsLetterByEmailAccepted, marketingNewsLetterByPhoneAccepted, phone, userHasEmail, userAccountWasUpdated, sberIdResultData, oauthLinkStatus, identificationAccessible);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultData)) {
            return false;
        }
        ResultData resultData = (ResultData) other;
        return Intrinsics.m151739e(this.tmxSessionId, resultData.tmxSessionId) && this.marketingNewsLetterByEmailAccepted == resultData.marketingNewsLetterByEmailAccepted && this.marketingNewsLetterByPhoneAccepted == resultData.marketingNewsLetterByPhoneAccepted && Intrinsics.m151739e(this.phone, resultData.phone) && this.userHasEmail == resultData.userHasEmail && this.userAccountWasUpdated == resultData.userAccountWasUpdated && Intrinsics.m151739e(this.sberIdResultData, resultData.sberIdResultData) && this.oauthLinkStatus == resultData.oauthLinkStatus && Intrinsics.m151739e(this.identificationAccessible, resultData.identificationAccessible);
    }

    @Nullable
    public final Boolean getIdentificationAccessible() {
        return this.identificationAccessible;
    }

    public final boolean getMarketingNewsLetterByEmailAccepted() {
        return this.marketingNewsLetterByEmailAccepted;
    }

    public final boolean getMarketingNewsLetterByPhoneAccepted() {
        return this.marketingNewsLetterByPhoneAccepted;
    }

    @Nullable
    public final OauthResult.OauthLinkStatus getOauthLinkStatus() {
        return this.oauthLinkStatus;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final Uri getSberIdResultData() {
        return this.sberIdResultData;
    }

    @Nullable
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    public final boolean getUserAccountWasUpdated() {
        return this.userAccountWasUpdated;
    }

    public final boolean getUserHasEmail() {
        return this.userHasEmail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.tmxSessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z2 = this.marketingNewsLetterByEmailAccepted;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode + r2) * 31;
        boolean z3 = this.marketingNewsLetterByPhoneAccepted;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i4 = (i3 + r3) * 31;
        String str2 = this.phone;
        int iHashCode2 = (i4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z4 = this.userHasEmail;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i5 = (iHashCode2 + r4) * 31;
        boolean z5 = this.userAccountWasUpdated;
        int i6 = (i5 + (z5 ? 1 : z5)) * 31;
        Uri uri = this.sberIdResultData;
        int iHashCode3 = (i6 + (uri == null ? 0 : uri.hashCode())) * 31;
        OauthResult.OauthLinkStatus oauthLinkStatus = this.oauthLinkStatus;
        int iHashCode4 = (iHashCode3 + (oauthLinkStatus == null ? 0 : oauthLinkStatus.hashCode())) * 31;
        Boolean bool = this.identificationAccessible;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setIdentificationAccessible(@Nullable Boolean bool) {
        this.identificationAccessible = bool;
    }

    public final void setMarketingNewsLetterByEmailAccepted(boolean z2) {
        this.marketingNewsLetterByEmailAccepted = z2;
    }

    public final void setMarketingNewsLetterByPhoneAccepted(boolean z2) {
        this.marketingNewsLetterByPhoneAccepted = z2;
    }

    public final void setOauthLinkStatus(@Nullable OauthResult.OauthLinkStatus oauthLinkStatus) {
        this.oauthLinkStatus = oauthLinkStatus;
    }

    public final void setPhone(@Nullable String str) {
        this.phone = str;
    }

    public final void setSberIdResultData(@Nullable Uri uri) {
        this.sberIdResultData = uri;
    }

    public final void setTmxSessionId(@Nullable String str) {
        this.tmxSessionId = str;
    }

    public final void setUserAccountWasUpdated(boolean z2) {
        this.userAccountWasUpdated = z2;
    }

    public final void setUserHasEmail(boolean z2) {
        this.userHasEmail = z2;
    }

    @NotNull
    public String toString() {
        return "ResultData(tmxSessionId=" + this.tmxSessionId + ", marketingNewsLetterByEmailAccepted=" + this.marketingNewsLetterByEmailAccepted + ", marketingNewsLetterByPhoneAccepted=" + this.marketingNewsLetterByPhoneAccepted + ", phone=" + this.phone + ", userHasEmail=" + this.userHasEmail + ", userAccountWasUpdated=" + this.userAccountWasUpdated + ", sberIdResultData=" + this.sberIdResultData + ", oauthLinkStatus=" + this.oauthLinkStatus + ", identificationAccessible=" + this.identificationAccessible + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.tmxSessionId);
        parcel.writeInt(this.marketingNewsLetterByEmailAccepted ? 1 : 0);
        parcel.writeInt(this.marketingNewsLetterByPhoneAccepted ? 1 : 0);
        parcel.writeString(this.phone);
        parcel.writeInt(this.userHasEmail ? 1 : 0);
        parcel.writeInt(this.userAccountWasUpdated ? 1 : 0);
        parcel.writeParcelable(this.sberIdResultData, flags);
        OauthResult.OauthLinkStatus oauthLinkStatus = this.oauthLinkStatus;
        if (oauthLinkStatus == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(oauthLinkStatus.name());
        }
        Boolean bool = this.identificationAccessible;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
