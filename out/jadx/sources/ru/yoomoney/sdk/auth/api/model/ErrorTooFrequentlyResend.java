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
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ErrorTooFrequentlyResend;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "nextResendFrom", "Lorg/threeten/bp/OffsetDateTime;", "(Lorg/threeten/bp/OffsetDateTime;)V", "getNextResendFrom", "()Lorg/threeten/bp/OffsetDateTime;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ErrorTooFrequentlyResend extends ProcessError {

    @NotNull
    public static final Parcelable.Creator<ErrorTooFrequentlyResend> CREATOR = new Creator();

    @SerializedName("nextResendFrom")
    @NotNull
    private final OffsetDateTime nextResendFrom;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorTooFrequentlyResend> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorTooFrequentlyResend createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ErrorTooFrequentlyResend((OffsetDateTime) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorTooFrequentlyResend[] newArray(int i3) {
            return new ErrorTooFrequentlyResend[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorTooFrequentlyResend(@NotNull OffsetDateTime nextResendFrom) {
        super(null);
        Intrinsics.m151744j(nextResendFrom, "nextResendFrom");
        this.nextResendFrom = nextResendFrom;
    }

    public static /* synthetic */ ErrorTooFrequentlyResend copy$default(ErrorTooFrequentlyResend errorTooFrequentlyResend, OffsetDateTime offsetDateTime, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            offsetDateTime = errorTooFrequentlyResend.nextResendFrom;
        }
        return errorTooFrequentlyResend.copy(offsetDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OffsetDateTime getNextResendFrom() {
        return this.nextResendFrom;
    }

    @NotNull
    public final ErrorTooFrequentlyResend copy(@NotNull OffsetDateTime nextResendFrom) {
        Intrinsics.m151744j(nextResendFrom, "nextResendFrom");
        return new ErrorTooFrequentlyResend(nextResendFrom);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorTooFrequentlyResend) && Intrinsics.m151739e(this.nextResendFrom, ((ErrorTooFrequentlyResend) other).nextResendFrom);
    }

    @NotNull
    public final OffsetDateTime getNextResendFrom() {
        return this.nextResendFrom;
    }

    public int hashCode() {
        return this.nextResendFrom.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorTooFrequentlyResend(nextResendFrom=" + this.nextResendFrom + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeSerializable(this.nextResendFrom);
    }
}
