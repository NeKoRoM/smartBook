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

/* JADX INFO: loaded from: classes10.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ErrorMaxWrongPasswordAttemptsReached;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "bannedUntil", "Lorg/threeten/bp/OffsetDateTime;", "(Lorg/threeten/bp/OffsetDateTime;)V", "getBannedUntil", "()Lorg/threeten/bp/OffsetDateTime;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ErrorMaxWrongPasswordAttemptsReached extends ProcessError {

    @NotNull
    public static final Parcelable.Creator<ErrorMaxWrongPasswordAttemptsReached> CREATOR = new Creator();

    @SerializedName("bannedUntil")
    @NotNull
    private final OffsetDateTime bannedUntil;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorMaxWrongPasswordAttemptsReached> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorMaxWrongPasswordAttemptsReached createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ErrorMaxWrongPasswordAttemptsReached((OffsetDateTime) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorMaxWrongPasswordAttemptsReached[] newArray(int i3) {
            return new ErrorMaxWrongPasswordAttemptsReached[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorMaxWrongPasswordAttemptsReached(@NotNull OffsetDateTime bannedUntil) {
        super(null);
        Intrinsics.m151744j(bannedUntil, "bannedUntil");
        this.bannedUntil = bannedUntil;
    }

    public static /* synthetic */ ErrorMaxWrongPasswordAttemptsReached copy$default(ErrorMaxWrongPasswordAttemptsReached errorMaxWrongPasswordAttemptsReached, OffsetDateTime offsetDateTime, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            offsetDateTime = errorMaxWrongPasswordAttemptsReached.bannedUntil;
        }
        return errorMaxWrongPasswordAttemptsReached.copy(offsetDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OffsetDateTime getBannedUntil() {
        return this.bannedUntil;
    }

    @NotNull
    public final ErrorMaxWrongPasswordAttemptsReached copy(@NotNull OffsetDateTime bannedUntil) {
        Intrinsics.m151744j(bannedUntil, "bannedUntil");
        return new ErrorMaxWrongPasswordAttemptsReached(bannedUntil);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorMaxWrongPasswordAttemptsReached) && Intrinsics.m151739e(this.bannedUntil, ((ErrorMaxWrongPasswordAttemptsReached) other).bannedUntil);
    }

    @NotNull
    public final OffsetDateTime getBannedUntil() {
        return this.bannedUntil;
    }

    public int hashCode() {
        return this.bannedUntil.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorMaxWrongPasswordAttemptsReached(bannedUntil=" + this.bannedUntil + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeSerializable(this.bannedUntil);
    }
}
