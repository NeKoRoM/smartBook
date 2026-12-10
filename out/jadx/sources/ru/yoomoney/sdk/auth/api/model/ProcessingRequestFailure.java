package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes9.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ProcessingRequestFailure;", "Lru/yoomoney/sdk/auth/api/model/Failure;", "retryAfter", "", "(J)V", "getRetryAfter", "()J", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ProcessingRequestFailure extends Failure {

    @NotNull
    public static final Parcelable.Creator<ProcessingRequestFailure> CREATOR = new Creator();
    private final long retryAfter;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ProcessingRequestFailure> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ProcessingRequestFailure createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ProcessingRequestFailure(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ProcessingRequestFailure[] newArray(int i3) {
            return new ProcessingRequestFailure[i3];
        }
    }

    public ProcessingRequestFailure(long j3) {
        super(null);
        this.retryAfter = j3;
    }

    public static /* synthetic */ ProcessingRequestFailure copy$default(ProcessingRequestFailure processingRequestFailure, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = processingRequestFailure.retryAfter;
        }
        return processingRequestFailure.copy(j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRetryAfter() {
        return this.retryAfter;
    }

    @NotNull
    public final ProcessingRequestFailure copy(long retryAfter) {
        return new ProcessingRequestFailure(retryAfter);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProcessingRequestFailure) && this.retryAfter == ((ProcessingRequestFailure) other).retryAfter;
    }

    public final long getRetryAfter() {
        return this.retryAfter;
    }

    public int hashCode() {
        return AbstractC3742q.m42684a(this.retryAfter);
    }

    @NotNull
    public String toString() {
        return "ProcessingRequestFailure(retryAfter=" + this.retryAfter + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeLong(this.retryAfter);
    }
}
