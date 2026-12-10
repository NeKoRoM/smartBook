package ru.yoomoney.sdk.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/auth/OauthResult;", "Landroid/os/Parcelable;", IronSourceConstants.EVENTS_PROVIDER, "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "linkStatus", "Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;)V", "getLinkStatus", "()Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;", "getProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "OauthLinkStatus", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class OauthResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OauthResult> CREATOR = new Creator();

    @NotNull
    private final OauthLinkStatus linkStatus;

    @NotNull
    private final OauthServiceProvider provider;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<OauthResult> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OauthResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new OauthResult(OauthServiceProvider.valueOf(parcel.readString()), OauthLinkStatus.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OauthResult[] newArray(int i3) {
            return new OauthResult[i3];
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/OauthResult$OauthLinkStatus;", "", "(Ljava/lang/String;I)V", "ACCOUNT_CREATED", "ACCOUNT_LINKED", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public enum OauthLinkStatus {
        ACCOUNT_CREATED,
        ACCOUNT_LINKED
    }

    public OauthResult(@NotNull OauthServiceProvider provider, @NotNull OauthLinkStatus linkStatus) {
        Intrinsics.m151744j(provider, "provider");
        Intrinsics.m151744j(linkStatus, "linkStatus");
        this.provider = provider;
        this.linkStatus = linkStatus;
    }

    public static /* synthetic */ OauthResult copy$default(OauthResult oauthResult, OauthServiceProvider oauthServiceProvider, OauthLinkStatus oauthLinkStatus, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            oauthServiceProvider = oauthResult.provider;
        }
        if ((i3 & 2) != 0) {
            oauthLinkStatus = oauthResult.linkStatus;
        }
        return oauthResult.copy(oauthServiceProvider, oauthLinkStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OauthServiceProvider getProvider() {
        return this.provider;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OauthLinkStatus getLinkStatus() {
        return this.linkStatus;
    }

    @NotNull
    public final OauthResult copy(@NotNull OauthServiceProvider provider, @NotNull OauthLinkStatus linkStatus) {
        Intrinsics.m151744j(provider, "provider");
        Intrinsics.m151744j(linkStatus, "linkStatus");
        return new OauthResult(provider, linkStatus);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OauthResult)) {
            return false;
        }
        OauthResult oauthResult = (OauthResult) other;
        return this.provider == oauthResult.provider && this.linkStatus == oauthResult.linkStatus;
    }

    @NotNull
    public final OauthLinkStatus getLinkStatus() {
        return this.linkStatus;
    }

    @NotNull
    public final OauthServiceProvider getProvider() {
        return this.provider;
    }

    public int hashCode() {
        return this.linkStatus.hashCode() + (this.provider.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "OauthResult(provider=" + this.provider + ", linkStatus=" + this.linkStatus + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.provider.name());
        parcel.writeString(this.linkStatus.name());
    }
}
