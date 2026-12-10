package ru.yoomoney.sdk.auth.api.model;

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
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.api.account.model.Service;

/* JADX INFO: loaded from: classes12.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0019\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dHÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006("}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/Account;", "Landroid/os/Parcelable;", "uid", "", "title", "logoUrl", "migrationRequired", "", "services", "", "Lru/yoomoney/sdk/auth/api/account/model/Service;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getLogoUrl", "()Ljava/lang/String;", "getMigrationRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getServices", "()Ljava/util/List;", "getTitle", "getUid", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lru/yoomoney/sdk/auth/api/model/Account;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class Account implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Account> CREATOR = new Creator();

    @SerializedName("logoUrl")
    @Nullable
    private final String logoUrl;

    @SerializedName("migrationRequired")
    @Nullable
    private final Boolean migrationRequired;

    @SerializedName("services")
    @NotNull
    private final List<Service> services;

    @SerializedName("title")
    @NotNull
    private final String title;

    @SerializedName("uid")
    @NotNull
    private final String uid;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<Account> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Account createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(Service.CREATOR.createFromParcel(parcel));
            }
            return new Account(string, string2, string3, boolValueOf, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Account[] newArray(int i3) {
            return new Account[i3];
        }
    }

    public Account(@NotNull String uid, @NotNull String title, @Nullable String str, @Nullable Boolean bool, @NotNull List<Service> services) {
        Intrinsics.m151744j(uid, "uid");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(services, "services");
        this.uid = uid;
        this.title = title;
        this.logoUrl = str;
        this.migrationRequired = bool;
        this.services = services;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Account copy$default(Account account, String str, String str2, String str3, Boolean bool, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = account.uid;
        }
        if ((i3 & 2) != 0) {
            str2 = account.title;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            str3 = account.logoUrl;
        }
        String str5 = str3;
        if ((i3 & 8) != 0) {
            bool = account.migrationRequired;
        }
        Boolean bool2 = bool;
        if ((i3 & 16) != 0) {
            list = account.services;
        }
        return account.copy(str, str4, str5, bool2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMigrationRequired() {
        return this.migrationRequired;
    }

    @NotNull
    public final List<Service> component5() {
        return this.services;
    }

    @NotNull
    public final Account copy(@NotNull String uid, @NotNull String title, @Nullable String logoUrl, @Nullable Boolean migrationRequired, @NotNull List<Service> services) {
        Intrinsics.m151744j(uid, "uid");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(services, "services");
        return new Account(uid, title, logoUrl, migrationRequired, services);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return Intrinsics.m151739e(this.uid, account.uid) && Intrinsics.m151739e(this.title, account.title) && Intrinsics.m151739e(this.logoUrl, account.logoUrl) && Intrinsics.m151739e(this.migrationRequired, account.migrationRequired) && Intrinsics.m151739e(this.services, account.services);
    }

    @Nullable
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    @Nullable
    public final Boolean getMigrationRequired() {
        return this.migrationRequired;
    }

    @NotNull
    public final List<Service> getServices() {
        return this.services;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iM166000a = C26109a.m166000a(this.title, this.uid.hashCode() * 31, 31);
        String str = this.logoUrl;
        int iHashCode = (iM166000a + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.migrationRequired;
        return this.services.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "Account(uid=" + this.uid + ", title=" + this.title + ", logoUrl=" + this.logoUrl + ", migrationRequired=" + this.migrationRequired + ", services=" + this.services + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.os.Parcel, java.lang.Object] */
    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        ?? BooleanValue;
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.uid);
        parcel.writeString(this.title);
        parcel.writeString(this.logoUrl);
        Boolean bool = this.migrationRequired;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            parcel.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        parcel.writeInt(BooleanValue);
        List<Service> list = this.services;
        parcel.writeInt(list.size());
        Iterator<Service> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, flags);
        }
    }
}
