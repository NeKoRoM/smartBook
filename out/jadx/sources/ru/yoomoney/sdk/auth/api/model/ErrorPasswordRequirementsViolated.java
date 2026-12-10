package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ErrorPasswordRequirementsViolated;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "title", "", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ErrorPasswordRequirementsViolated extends ProcessError {

    @NotNull
    public static final Parcelable.Creator<ErrorPasswordRequirementsViolated> CREATOR = new Creator();

    @SerializedName("title")
    @NotNull
    private final String title;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorPasswordRequirementsViolated> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorPasswordRequirementsViolated createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ErrorPasswordRequirementsViolated(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorPasswordRequirementsViolated[] newArray(int i3) {
            return new ErrorPasswordRequirementsViolated[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorPasswordRequirementsViolated(@NotNull String title) {
        super(null);
        Intrinsics.m151744j(title, "title");
        this.title = title;
    }

    public static /* synthetic */ ErrorPasswordRequirementsViolated copy$default(ErrorPasswordRequirementsViolated errorPasswordRequirementsViolated, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = errorPasswordRequirementsViolated.title;
        }
        return errorPasswordRequirementsViolated.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ErrorPasswordRequirementsViolated copy(@NotNull String title) {
        Intrinsics.m151744j(title, "title");
        return new ErrorPasswordRequirementsViolated(title);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorPasswordRequirementsViolated) && Intrinsics.m151739e(this.title, ((ErrorPasswordRequirementsViolated) other).title);
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorPasswordRequirementsViolated(title=" + this.title + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.title);
    }
}
