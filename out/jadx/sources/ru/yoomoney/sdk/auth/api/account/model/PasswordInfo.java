package ru.yoomoney.sdk.auth.api.account.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\nHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/model/PasswordInfo;", "Landroid/os/Parcelable;", "modifiable", "", "(Z)V", "getModifiable", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PasswordInfo> CREATOR = new Creator();

    @SerializedName("modifiable")
    private final boolean modifiable;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<PasswordInfo> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PasswordInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new PasswordInfo(parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PasswordInfo[] newArray(int i3) {
            return new PasswordInfo[i3];
        }
    }

    public PasswordInfo(boolean z2) {
        this.modifiable = z2;
    }

    public static /* synthetic */ PasswordInfo copy$default(PasswordInfo passwordInfo, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = passwordInfo.modifiable;
        }
        return passwordInfo.copy(z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getModifiable() {
        return this.modifiable;
    }

    @NotNull
    public final PasswordInfo copy(boolean modifiable) {
        return new PasswordInfo(modifiable);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PasswordInfo) && this.modifiable == ((PasswordInfo) other).modifiable;
    }

    public final boolean getModifiable() {
        return this.modifiable;
    }

    public int hashCode() {
        boolean z2 = this.modifiable;
        if (z2) {
            return 1;
        }
        return z2 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "PasswordInfo(modifiable=" + this.modifiable + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.modifiable ? 1 : 0);
    }
}
