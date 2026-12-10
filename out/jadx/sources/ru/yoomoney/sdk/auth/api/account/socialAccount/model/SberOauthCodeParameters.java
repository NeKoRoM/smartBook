package ru.yoomoney.sdk.auth.api.account.socialAccount.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0019\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006%"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/model/SberOauthCodeParameters;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;", "responseType", "", "clientType", "clientId", "state", "nonce", "scope", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getClientType", "getNonce", "getResponseType", "getScope", "getState", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SberOauthCodeParameters extends OauthCodeParameters {

    @NotNull
    public static final Parcelable.Creator<SberOauthCodeParameters> CREATOR = new Creator();

    @SerializedName("clientId")
    @NotNull
    private final String clientId;

    @SerializedName("clientType")
    @Nullable
    private final String clientType;

    @SerializedName("nonce")
    @NotNull
    private final String nonce;

    @SerializedName("responseType")
    @NotNull
    private final String responseType;

    @SerializedName("scope")
    @NotNull
    private final String scope;

    @SerializedName("state")
    @NotNull
    private final String state;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<SberOauthCodeParameters> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SberOauthCodeParameters createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new SberOauthCodeParameters(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SberOauthCodeParameters[] newArray(int i3) {
            return new SberOauthCodeParameters[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SberOauthCodeParameters(@NotNull String responseType, @Nullable String str, @NotNull String clientId, @NotNull String state, @NotNull String nonce, @NotNull String scope) {
        super(OauthServiceProvider.SBER, null);
        Intrinsics.m151744j(responseType, "responseType");
        Intrinsics.m151744j(clientId, "clientId");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(nonce, "nonce");
        Intrinsics.m151744j(scope, "scope");
        this.responseType = responseType;
        this.clientType = str;
        this.clientId = clientId;
        this.state = state;
        this.nonce = nonce;
        this.scope = scope;
    }

    public static /* synthetic */ SberOauthCodeParameters copy$default(SberOauthCodeParameters sberOauthCodeParameters, String str, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sberOauthCodeParameters.responseType;
        }
        if ((i3 & 2) != 0) {
            str2 = sberOauthCodeParameters.clientType;
        }
        String str7 = str2;
        if ((i3 & 4) != 0) {
            str3 = sberOauthCodeParameters.clientId;
        }
        String str8 = str3;
        if ((i3 & 8) != 0) {
            str4 = sberOauthCodeParameters.state;
        }
        String str9 = str4;
        if ((i3 & 16) != 0) {
            str5 = sberOauthCodeParameters.nonce;
        }
        String str10 = str5;
        if ((i3 & 32) != 0) {
            str6 = sberOauthCodeParameters.scope;
        }
        return sberOauthCodeParameters.copy(str, str7, str8, str9, str10, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponseType() {
        return this.responseType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientType() {
        return this.clientType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    public final SberOauthCodeParameters copy(@NotNull String responseType, @Nullable String clientType, @NotNull String clientId, @NotNull String state, @NotNull String nonce, @NotNull String scope) {
        Intrinsics.m151744j(responseType, "responseType");
        Intrinsics.m151744j(clientId, "clientId");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(nonce, "nonce");
        Intrinsics.m151744j(scope, "scope");
        return new SberOauthCodeParameters(responseType, clientType, clientId, state, nonce, scope);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SberOauthCodeParameters)) {
            return false;
        }
        SberOauthCodeParameters sberOauthCodeParameters = (SberOauthCodeParameters) other;
        return Intrinsics.m151739e(this.responseType, sberOauthCodeParameters.responseType) && Intrinsics.m151739e(this.clientType, sberOauthCodeParameters.clientType) && Intrinsics.m151739e(this.clientId, sberOauthCodeParameters.clientId) && Intrinsics.m151739e(this.state, sberOauthCodeParameters.state) && Intrinsics.m151739e(this.nonce, sberOauthCodeParameters.nonce) && Intrinsics.m151739e(this.scope, sberOauthCodeParameters.scope);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final String getClientType() {
        return this.clientType;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final String getResponseType() {
        return this.responseType;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = this.responseType.hashCode() * 31;
        String str = this.clientType;
        return this.scope.hashCode() + C26109a.m166000a(this.nonce, C26109a.m166000a(this.state, C26109a.m166000a(this.clientId, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        return "SberOauthCodeParameters(responseType=" + this.responseType + ", clientType=" + this.clientType + ", clientId=" + this.clientId + ", state=" + this.state + ", nonce=" + this.nonce + ", scope=" + this.scope + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.responseType);
        parcel.writeString(this.clientType);
        parcel.writeString(this.clientId);
        parcel.writeString(this.state);
        parcel.writeString(this.nonce);
        parcel.writeString(this.scope);
    }
}
