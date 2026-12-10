package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/FeatureFailure;", "Lru/yoomoney/sdk/auth/api/model/Failure;", "error", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "(Lru/yoomoney/sdk/auth/api/model/ProcessError;)V", "getError", "()Lru/yoomoney/sdk/auth/api/model/ProcessError;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class FeatureFailure extends Failure {

    @NotNull
    public static final Parcelable.Creator<FeatureFailure> CREATOR = new Creator();

    @NotNull
    private final ProcessError error;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<FeatureFailure> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final FeatureFailure createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new FeatureFailure((ProcessError) parcel.readParcelable(FeatureFailure.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final FeatureFailure[] newArray(int i3) {
            return new FeatureFailure[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureFailure(@NotNull ProcessError error) {
        super(null);
        Intrinsics.m151744j(error, "error");
        this.error = error;
    }

    public static /* synthetic */ FeatureFailure copy$default(FeatureFailure featureFailure, ProcessError processError, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            processError = featureFailure.error;
        }
        return featureFailure.copy(processError);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProcessError getError() {
        return this.error;
    }

    @NotNull
    public final FeatureFailure copy(@NotNull ProcessError error) {
        Intrinsics.m151744j(error, "error");
        return new FeatureFailure(error);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FeatureFailure) && Intrinsics.m151739e(this.error, ((FeatureFailure) other).error);
    }

    @NotNull
    public final ProcessError getError() {
        return this.error;
    }

    public int hashCode() {
        return this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "FeatureFailure(error=" + this.error + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeParcelable(this.error, flags);
    }
}
