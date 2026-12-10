package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ErrorInvalidPasswordOrAccount;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "attemptsLeft", "", "(I)V", "getAttemptsLeft", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ErrorInvalidPasswordOrAccount extends ProcessError {

    @NotNull
    public static final Parcelable.Creator<ErrorInvalidPasswordOrAccount> CREATOR = new Creator();

    @SerializedName("attemptsLeft")
    private final int attemptsLeft;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorInvalidPasswordOrAccount> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorInvalidPasswordOrAccount createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ErrorInvalidPasswordOrAccount(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorInvalidPasswordOrAccount[] newArray(int i3) {
            return new ErrorInvalidPasswordOrAccount[i3];
        }
    }

    public ErrorInvalidPasswordOrAccount(int i3) {
        super(null);
        this.attemptsLeft = i3;
    }

    public static /* synthetic */ ErrorInvalidPasswordOrAccount copy$default(ErrorInvalidPasswordOrAccount errorInvalidPasswordOrAccount, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = errorInvalidPasswordOrAccount.attemptsLeft;
        }
        return errorInvalidPasswordOrAccount.copy(i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAttemptsLeft() {
        return this.attemptsLeft;
    }

    @NotNull
    public final ErrorInvalidPasswordOrAccount copy(int attemptsLeft) {
        return new ErrorInvalidPasswordOrAccount(attemptsLeft);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorInvalidPasswordOrAccount) && this.attemptsLeft == ((ErrorInvalidPasswordOrAccount) other).attemptsLeft;
    }

    public final int getAttemptsLeft() {
        return this.attemptsLeft;
    }

    public int hashCode() {
        return this.attemptsLeft;
    }

    @NotNull
    public String toString() {
        return "ErrorInvalidPasswordOrAccount(attemptsLeft=" + this.attemptsLeft + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.attemptsLeft);
    }
}
