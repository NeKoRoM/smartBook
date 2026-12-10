package ru.yoomoney.sdk.auth.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail;", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail extends ProcessError {

    @NotNull
    public static final ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail INSTANCE = new ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail();

    @NotNull
    public static final Parcelable.Creator<ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail> CREATOR = new Creator();

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            parcel.readInt();
            return ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail.INSTANCE;
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail[] newArray(int i3) {
            return new ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail[i3];
        }
    }

    private ErrorPhoneIsAlreadyAssignedToAccountWithoutEmail() {
        super(null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(1);
    }
}
