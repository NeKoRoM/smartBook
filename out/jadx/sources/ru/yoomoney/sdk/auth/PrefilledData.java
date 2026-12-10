package ru.yoomoney.sdk.auth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/PrefilledData;", "Landroid/os/Parcelable;", "phone", "Lru/yoomoney/sdk/auth/PhoneIdentifier;", "email", "", "(Lru/yoomoney/sdk/auth/PhoneIdentifier;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhone", "()Lru/yoomoney/sdk/auth/PhoneIdentifier;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PrefilledData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PrefilledData> CREATOR = new Creator();

    @Nullable
    private final String email;

    @Nullable
    private final PhoneIdentifier phone;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<PrefilledData> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PrefilledData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new PrefilledData(parcel.readInt() == 0 ? null : PhoneIdentifier.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PrefilledData[] newArray(int i3) {
            return new PrefilledData[i3];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrefilledData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public PrefilledData(@Nullable PhoneIdentifier phoneIdentifier, @Nullable String str) {
        this.phone = phoneIdentifier;
        this.email = str;
    }

    public /* synthetic */ PrefilledData(PhoneIdentifier phoneIdentifier, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : phoneIdentifier, (i3 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ PrefilledData copy$default(PrefilledData prefilledData, PhoneIdentifier phoneIdentifier, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            phoneIdentifier = prefilledData.phone;
        }
        if ((i3 & 2) != 0) {
            str = prefilledData.email;
        }
        return prefilledData.copy(phoneIdentifier, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhoneIdentifier getPhone() {
        return this.phone;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final PrefilledData copy(@Nullable PhoneIdentifier phone, @Nullable String email) {
        return new PrefilledData(phone, email);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrefilledData)) {
            return false;
        }
        PrefilledData prefilledData = (PrefilledData) other;
        return Intrinsics.m151739e(this.phone, prefilledData.phone) && Intrinsics.m151739e(this.email, prefilledData.email);
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final PhoneIdentifier getPhone() {
        return this.phone;
    }

    public int hashCode() {
        PhoneIdentifier phoneIdentifier = this.phone;
        int iHashCode = (phoneIdentifier == null ? 0 : phoneIdentifier.hashCode()) * 31;
        String str = this.email;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PrefilledData(phone=" + this.phone + ", email=" + this.email + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        PhoneIdentifier phoneIdentifier = this.phone;
        if (phoneIdentifier == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            phoneIdentifier.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.email);
    }
}
