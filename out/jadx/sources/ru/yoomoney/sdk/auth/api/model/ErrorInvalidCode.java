package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ErrorInvalidCode;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "attemptsLeft", "", "nextResendFrom", "Lorg/threeten/bp/OffsetDateTime;", "(ILorg/threeten/bp/OffsetDateTime;)V", "getAttemptsLeft", "()I", "getNextResendFrom", "()Lorg/threeten/bp/OffsetDateTime;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ErrorInvalidCode extends ProcessError {

    @NotNull
    public static final Parcelable.Creator<ErrorInvalidCode> CREATOR = new Creator();

    @SerializedName("attemptsLeft")
    private final int attemptsLeft;

    @SerializedName("nextResendFrom")
    @NotNull
    private final OffsetDateTime nextResendFrom;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorInvalidCode> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorInvalidCode createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ErrorInvalidCode(parcel.readInt(), (OffsetDateTime) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorInvalidCode[] newArray(int i3) {
            return new ErrorInvalidCode[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorInvalidCode(int i3, @NotNull OffsetDateTime nextResendFrom) {
        super(null);
        Intrinsics.m151744j(nextResendFrom, "nextResendFrom");
        this.attemptsLeft = i3;
        this.nextResendFrom = nextResendFrom;
    }

    public static /* synthetic */ ErrorInvalidCode copy$default(ErrorInvalidCode errorInvalidCode, int i3, OffsetDateTime offsetDateTime, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = errorInvalidCode.attemptsLeft;
        }
        if ((i4 & 2) != 0) {
            offsetDateTime = errorInvalidCode.nextResendFrom;
        }
        return errorInvalidCode.copy(i3, offsetDateTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAttemptsLeft() {
        return this.attemptsLeft;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OffsetDateTime getNextResendFrom() {
        return this.nextResendFrom;
    }

    @NotNull
    public final ErrorInvalidCode copy(int attemptsLeft, @NotNull OffsetDateTime nextResendFrom) {
        Intrinsics.m151744j(nextResendFrom, "nextResendFrom");
        return new ErrorInvalidCode(attemptsLeft, nextResendFrom);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorInvalidCode)) {
            return false;
        }
        ErrorInvalidCode errorInvalidCode = (ErrorInvalidCode) other;
        return this.attemptsLeft == errorInvalidCode.attemptsLeft && Intrinsics.m151739e(this.nextResendFrom, errorInvalidCode.nextResendFrom);
    }

    public final int getAttemptsLeft() {
        return this.attemptsLeft;
    }

    @NotNull
    public final OffsetDateTime getNextResendFrom() {
        return this.nextResendFrom;
    }

    public int hashCode() {
        return this.nextResendFrom.hashCode() + (this.attemptsLeft * 31);
    }

    @NotNull
    public String toString() {
        return "ErrorInvalidCode(attemptsLeft=" + this.attemptsLeft + ", nextResendFrom=" + this.nextResendFrom + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.attemptsLeft);
        parcel.writeSerializable(this.nextResendFrom);
    }
}
