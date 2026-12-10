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
import ru.yoomoney.sdk.auth.api.account.model.SocialAccount;

/* JADX INFO: loaded from: classes14.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountSuccessResult;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "status", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult$Status;", NotificationCompat.CATEGORY_SERVICE, "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "socialAccount", "Lru/yoomoney/sdk/auth/api/account/model/SocialAccount;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult$Status;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Lru/yoomoney/sdk/auth/api/account/model/SocialAccount;)V", "getService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "getSocialAccount", "()Lru/yoomoney/sdk/auth/api/account/model/SocialAccount;", "getStatus", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult$Status;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class BindSocialAccountSuccessResult extends BindSocialAccountResult {

    @NotNull
    public static final Parcelable.Creator<BindSocialAccountSuccessResult> CREATOR = new Creator();

    @SerializedName(NotificationCompat.CATEGORY_SERVICE)
    @NotNull
    private final OauthServiceProvider service;

    @SerializedName("socialAccount")
    @NotNull
    private final SocialAccount socialAccount;

    @SerializedName("status")
    @NotNull
    private final BindSocialAccountResult.Status status;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<BindSocialAccountSuccessResult> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BindSocialAccountSuccessResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new BindSocialAccountSuccessResult(BindSocialAccountResult.Status.valueOf(parcel.readString()), OauthServiceProvider.valueOf(parcel.readString()), SocialAccount.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BindSocialAccountSuccessResult[] newArray(int i3) {
            return new BindSocialAccountSuccessResult[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindSocialAccountSuccessResult(@NotNull BindSocialAccountResult.Status status, @NotNull OauthServiceProvider service, @NotNull SocialAccount socialAccount) {
        super(null);
        Intrinsics.m151744j(status, "status");
        Intrinsics.m151744j(service, "service");
        Intrinsics.m151744j(socialAccount, "socialAccount");
        this.status = status;
        this.service = service;
        this.socialAccount = socialAccount;
    }

    public static /* synthetic */ BindSocialAccountSuccessResult copy$default(BindSocialAccountSuccessResult bindSocialAccountSuccessResult, BindSocialAccountResult.Status status, OauthServiceProvider oauthServiceProvider, SocialAccount socialAccount, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            status = bindSocialAccountSuccessResult.getStatus();
        }
        if ((i3 & 2) != 0) {
            oauthServiceProvider = bindSocialAccountSuccessResult.getService();
        }
        if ((i3 & 4) != 0) {
            socialAccount = bindSocialAccountSuccessResult.socialAccount;
        }
        return bindSocialAccountSuccessResult.copy(status, oauthServiceProvider, socialAccount);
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
    public final SocialAccount getSocialAccount() {
        return this.socialAccount;
    }

    @NotNull
    public final BindSocialAccountSuccessResult copy(@NotNull BindSocialAccountResult.Status status, @NotNull OauthServiceProvider service, @NotNull SocialAccount socialAccount) {
        Intrinsics.m151744j(status, "status");
        Intrinsics.m151744j(service, "service");
        Intrinsics.m151744j(socialAccount, "socialAccount");
        return new BindSocialAccountSuccessResult(status, service, socialAccount);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindSocialAccountSuccessResult)) {
            return false;
        }
        BindSocialAccountSuccessResult bindSocialAccountSuccessResult = (BindSocialAccountSuccessResult) other;
        return getStatus() == bindSocialAccountSuccessResult.getStatus() && getService() == bindSocialAccountSuccessResult.getService() && Intrinsics.m151739e(this.socialAccount, bindSocialAccountSuccessResult.socialAccount);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult
    @NotNull
    public OauthServiceProvider getService() {
        return this.service;
    }

    @NotNull
    public final SocialAccount getSocialAccount() {
        return this.socialAccount;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult
    @NotNull
    public BindSocialAccountResult.Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.socialAccount.hashCode() + ((getService().hashCode() + (getStatus().hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "BindSocialAccountSuccessResult(status=" + getStatus() + ", service=" + getService() + ", socialAccount=" + this.socialAccount + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.status.name());
        parcel.writeString(this.service.name());
        this.socialAccount.writeToParcel(parcel, flags);
    }
}
