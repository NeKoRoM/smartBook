package ru.yoomoney.sdk.auth.api.account.socialAccount.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00020\u0001:\u0001!B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountFailResult;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "status", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult$Status;", NotificationCompat.CATEGORY_SERVICE, "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "reason", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountFailResult$Reason;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult$Status;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountFailResult$Reason;)V", "getReason", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountFailResult$Reason;", "getService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "getStatus", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult$Status;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Reason", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class BindSocialAccountFailResult extends BindSocialAccountResult {

    @NotNull
    public static final Parcelable.Creator<BindSocialAccountFailResult> CREATOR = new Creator();

    @SerializedName("reason")
    @NotNull
    private final Reason reason;

    @SerializedName(NotificationCompat.CATEGORY_SERVICE)
    @NotNull
    private final OauthServiceProvider service;

    @SerializedName("status")
    @NotNull
    private final BindSocialAccountResult.Status status;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<BindSocialAccountFailResult> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BindSocialAccountFailResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new BindSocialAccountFailResult(BindSocialAccountResult.Status.valueOf(parcel.readString()), OauthServiceProvider.valueOf(parcel.readString()), Reason.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BindSocialAccountFailResult[] newArray(int i3) {
            return new BindSocialAccountFailResult[i3];
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountFailResult$Reason;", "", "(Ljava/lang/String;I)V", "SOCIAL_ACCOUNT_ALREADY_BOUND", "TECHNICAL_ERROR", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public enum Reason {
        SOCIAL_ACCOUNT_ALREADY_BOUND,
        TECHNICAL_ERROR
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindSocialAccountFailResult(@NotNull BindSocialAccountResult.Status status, @NotNull OauthServiceProvider service, @NotNull Reason reason) {
        super(null);
        Intrinsics.m151744j(status, "status");
        Intrinsics.m151744j(service, "service");
        Intrinsics.m151744j(reason, "reason");
        this.status = status;
        this.service = service;
        this.reason = reason;
    }

    public static /* synthetic */ BindSocialAccountFailResult copy$default(BindSocialAccountFailResult bindSocialAccountFailResult, BindSocialAccountResult.Status status, OauthServiceProvider oauthServiceProvider, Reason reason, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            status = bindSocialAccountFailResult.getStatus();
        }
        if ((i3 & 2) != 0) {
            oauthServiceProvider = bindSocialAccountFailResult.getService();
        }
        if ((i3 & 4) != 0) {
            reason = bindSocialAccountFailResult.reason;
        }
        return bindSocialAccountFailResult.copy(status, oauthServiceProvider, reason);
    }

    @NotNull
    public final BindSocialAccountResult.Status component1() {
        return getStatus();
    }

    @NotNull
    public final OauthServiceProvider component2() {
        return getService();
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    @NotNull
    public final BindSocialAccountFailResult copy(@NotNull BindSocialAccountResult.Status status, @NotNull OauthServiceProvider service, @NotNull Reason reason) {
        Intrinsics.m151744j(status, "status");
        Intrinsics.m151744j(service, "service");
        Intrinsics.m151744j(reason, "reason");
        return new BindSocialAccountFailResult(status, service, reason);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindSocialAccountFailResult)) {
            return false;
        }
        BindSocialAccountFailResult bindSocialAccountFailResult = (BindSocialAccountFailResult) other;
        return getStatus() == bindSocialAccountFailResult.getStatus() && getService() == bindSocialAccountFailResult.getService() && this.reason == bindSocialAccountFailResult.reason;
    }

    @NotNull
    public final Reason getReason() {
        return this.reason;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult
    @NotNull
    public OauthServiceProvider getService() {
        return this.service;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult
    @NotNull
    public BindSocialAccountResult.Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.reason.hashCode() + ((getService().hashCode() + (getStatus().hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "BindSocialAccountFailResult(status=" + getStatus() + ", service=" + getService() + ", reason=" + this.reason + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.status.name());
        parcel.writeString(this.service.name());
        parcel.writeString(this.reason.name());
    }
}
