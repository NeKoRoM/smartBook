package ru.yoomoney.sdk.auth.api.account.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011¢\u0006\u0002\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011HÆ\u0003Jq\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011HÆ\u0001J\t\u00101\u001a\u000202HÖ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000202HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0019\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000202HÖ\u0001R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006>"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "Landroid/os/Parcelable;", "uid", "", "email", "Lru/yoomoney/sdk/auth/api/account/model/EmailInfo;", "phone", "Lru/yoomoney/sdk/auth/api/account/model/PhoneInfo;", "displayName", "Lru/yoomoney/sdk/auth/api/account/model/DisplayNameInfo;", "password", "Lru/yoomoney/sdk/auth/api/account/model/PasswordInfo;", "avatar", "Lru/yoomoney/sdk/auth/api/account/model/AvatarInfo;", "language", "Lru/yoomoney/sdk/auth/api/account/model/LanguageInfo;", "services", "", "Lru/yoomoney/sdk/auth/api/account/model/Service;", "socialAccounts", "Lru/yoomoney/sdk/auth/api/account/model/SocialAccount;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/model/EmailInfo;Lru/yoomoney/sdk/auth/api/account/model/PhoneInfo;Lru/yoomoney/sdk/auth/api/account/model/DisplayNameInfo;Lru/yoomoney/sdk/auth/api/account/model/PasswordInfo;Lru/yoomoney/sdk/auth/api/account/model/AvatarInfo;Lru/yoomoney/sdk/auth/api/account/model/LanguageInfo;Ljava/util/List;Ljava/util/List;)V", "getAvatar", "()Lru/yoomoney/sdk/auth/api/account/model/AvatarInfo;", "getDisplayName", "()Lru/yoomoney/sdk/auth/api/account/model/DisplayNameInfo;", "getEmail", "()Lru/yoomoney/sdk/auth/api/account/model/EmailInfo;", "getLanguage", "()Lru/yoomoney/sdk/auth/api/account/model/LanguageInfo;", "getPassword", "()Lru/yoomoney/sdk/auth/api/account/model/PasswordInfo;", "getPhone", "()Lru/yoomoney/sdk/auth/api/account/model/PhoneInfo;", "getServices", "()Ljava/util/List;", "getSocialAccounts", "getUid", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class UserAccount implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<UserAccount> CREATOR = new Creator();

    @SerializedName("avatar")
    @NotNull
    private final AvatarInfo avatar;

    @SerializedName("displayName")
    @NotNull
    private final DisplayNameInfo displayName;

    @SerializedName("email")
    @NotNull
    private final EmailInfo email;

    @SerializedName("language")
    @NotNull
    private final LanguageInfo language;

    @SerializedName("password")
    @NotNull
    private final PasswordInfo password;

    @SerializedName("phone")
    @NotNull
    private final PhoneInfo phone;

    @SerializedName("services")
    @NotNull
    private final List<Service> services;

    @SerializedName("socialAccounts")
    @Nullable
    private final List<SocialAccount> socialAccounts;

    @SerializedName("uid")
    @NotNull
    private final String uid;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<UserAccount> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final UserAccount createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            EmailInfo emailInfoCreateFromParcel = EmailInfo.CREATOR.createFromParcel(parcel);
            PhoneInfo phoneInfoCreateFromParcel = PhoneInfo.CREATOR.createFromParcel(parcel);
            DisplayNameInfo displayNameInfoCreateFromParcel = DisplayNameInfo.CREATOR.createFromParcel(parcel);
            PasswordInfo passwordInfoCreateFromParcel = PasswordInfo.CREATOR.createFromParcel(parcel);
            AvatarInfo avatarInfoCreateFromParcel = AvatarInfo.CREATOR.createFromParcel(parcel);
            LanguageInfo languageInfoCreateFromParcel = LanguageInfo.CREATOR.createFromParcel(parcel);
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(Service.CREATOR.createFromParcel(parcel));
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList.add(SocialAccount.CREATOR.createFromParcel(parcel));
                }
            }
            return new UserAccount(string, emailInfoCreateFromParcel, phoneInfoCreateFromParcel, displayNameInfoCreateFromParcel, passwordInfoCreateFromParcel, avatarInfoCreateFromParcel, languageInfoCreateFromParcel, arrayList2, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final UserAccount[] newArray(int i3) {
            return new UserAccount[i3];
        }
    }

    public UserAccount(@NotNull String uid, @NotNull EmailInfo email, @NotNull PhoneInfo phone, @NotNull DisplayNameInfo displayName, @NotNull PasswordInfo password, @NotNull AvatarInfo avatar, @NotNull LanguageInfo language, @NotNull List<Service> services, @Nullable List<SocialAccount> list) {
        Intrinsics.m151744j(uid, "uid");
        Intrinsics.m151744j(email, "email");
        Intrinsics.m151744j(phone, "phone");
        Intrinsics.m151744j(displayName, "displayName");
        Intrinsics.m151744j(password, "password");
        Intrinsics.m151744j(avatar, "avatar");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(services, "services");
        this.uid = uid;
        this.email = email;
        this.phone = phone;
        this.displayName = displayName;
        this.password = password;
        this.avatar = avatar;
        this.language = language;
        this.services = services;
        this.socialAccounts = list;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EmailInfo getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhoneInfo getPhone() {
        return this.phone;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DisplayNameInfo getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PasswordInfo getPassword() {
        return this.password;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AvatarInfo getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LanguageInfo getLanguage() {
        return this.language;
    }

    @NotNull
    public final List<Service> component8() {
        return this.services;
    }

    @Nullable
    public final List<SocialAccount> component9() {
        return this.socialAccounts;
    }

    @NotNull
    public final UserAccount copy(@NotNull String uid, @NotNull EmailInfo email, @NotNull PhoneInfo phone, @NotNull DisplayNameInfo displayName, @NotNull PasswordInfo password, @NotNull AvatarInfo avatar, @NotNull LanguageInfo language, @NotNull List<Service> services, @Nullable List<SocialAccount> socialAccounts) {
        Intrinsics.m151744j(uid, "uid");
        Intrinsics.m151744j(email, "email");
        Intrinsics.m151744j(phone, "phone");
        Intrinsics.m151744j(displayName, "displayName");
        Intrinsics.m151744j(password, "password");
        Intrinsics.m151744j(avatar, "avatar");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(services, "services");
        return new UserAccount(uid, email, phone, displayName, password, avatar, language, services, socialAccounts);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAccount)) {
            return false;
        }
        UserAccount userAccount = (UserAccount) other;
        return Intrinsics.m151739e(this.uid, userAccount.uid) && Intrinsics.m151739e(this.email, userAccount.email) && Intrinsics.m151739e(this.phone, userAccount.phone) && Intrinsics.m151739e(this.displayName, userAccount.displayName) && Intrinsics.m151739e(this.password, userAccount.password) && Intrinsics.m151739e(this.avatar, userAccount.avatar) && Intrinsics.m151739e(this.language, userAccount.language) && Intrinsics.m151739e(this.services, userAccount.services) && Intrinsics.m151739e(this.socialAccounts, userAccount.socialAccounts);
    }

    @NotNull
    public final AvatarInfo getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final DisplayNameInfo getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final EmailInfo getEmail() {
        return this.email;
    }

    @NotNull
    public final LanguageInfo getLanguage() {
        return this.language;
    }

    @NotNull
    public final PasswordInfo getPassword() {
        return this.password;
    }

    @NotNull
    public final PhoneInfo getPhone() {
        return this.phone;
    }

    @NotNull
    public final List<Service> getServices() {
        return this.services;
    }

    @Nullable
    public final List<SocialAccount> getSocialAccounts() {
        return this.socialAccounts;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = (this.services.hashCode() + ((this.language.hashCode() + ((this.avatar.hashCode() + ((this.password.hashCode() + ((this.displayName.hashCode() + ((this.phone.hashCode() + ((this.email.hashCode() + (this.uid.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        List<SocialAccount> list = this.socialAccounts;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "UserAccount(uid=" + this.uid + ", email=" + this.email + ", phone=" + this.phone + ", displayName=" + this.displayName + ", password=" + this.password + ", avatar=" + this.avatar + ", language=" + this.language + ", services=" + this.services + ", socialAccounts=" + this.socialAccounts + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.uid);
        this.email.writeToParcel(parcel, flags);
        this.phone.writeToParcel(parcel, flags);
        this.displayName.writeToParcel(parcel, flags);
        this.password.writeToParcel(parcel, flags);
        this.avatar.writeToParcel(parcel, flags);
        this.language.writeToParcel(parcel, flags);
        List<Service> list = this.services;
        parcel.writeInt(list.size());
        Iterator<Service> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, flags);
        }
        List<SocialAccount> list2 = this.socialAccounts;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        Iterator<SocialAccount> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(parcel, flags);
        }
    }
}
