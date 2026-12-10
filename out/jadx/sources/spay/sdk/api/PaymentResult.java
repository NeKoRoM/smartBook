package spay.sdk.api;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lspay/sdk/api/PaymentResult;", "Landroid/os/Parcelable;", "()V", "Error", "Processing", "Success", "Lspay/sdk/api/PaymentResult$Error;", "Lspay/sdk/api/PaymentResult$Processing;", "Lspay/sdk/api/PaymentResult$Success;", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class PaymentResult implements Parcelable {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, m150671d2 = {"Lspay/sdk/api/PaymentResult$Error;", "Lspay/sdk/api/PaymentResult;", "merchantError", "Lspay/sdk/api/MerchantError;", "(Lspay/sdk/api/MerchantError;)V", "getMerchantError", "()Lspay/sdk/api/MerchantError;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class Error extends PaymentResult {

        @NotNull
        public static final Parcelable.Creator<Error> CREATOR = new Creator();

        @Nullable
        private final MerchantError merchantError;

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<Error> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Error createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                return new Error((MerchantError) parcel.readParcelable(Error.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Error[] newArray(int i3) {
                return new Error[i3];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Error() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Error(@Nullable MerchantError merchantError) {
            super(null);
            this.merchantError = merchantError;
        }

        public /* synthetic */ Error(MerchantError merchantError, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : merchantError);
        }

        public static /* synthetic */ Error copy$default(Error error, MerchantError merchantError, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                merchantError = error.merchantError;
            }
            return error.copy(merchantError);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MerchantError getMerchantError() {
            return this.merchantError;
        }

        @NotNull
        public final Error copy(@Nullable MerchantError merchantError) {
            return new Error(merchantError);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m151739e(this.merchantError, ((Error) other).merchantError);
        }

        @Nullable
        public final MerchantError getMerchantError() {
            return this.merchantError;
        }

        public int hashCode() {
            MerchantError merchantError = this.merchantError;
            if (merchantError == null) {
                return 0;
            }
            return merchantError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(merchantError=" + this.merchantError + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeParcelable(this.merchantError, flags);
        }
    }

    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, m150671d2 = {"Lspay/sdk/api/PaymentResult$Processing;", "Lspay/sdk/api/PaymentResult;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Processing extends PaymentResult {

        @NotNull
        public static final Parcelable.Creator<Processing> CREATOR = new Creator();

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<Processing> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Processing createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                parcel.readInt();
                return new Processing();
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Processing[] newArray(int i3) {
                return new Processing[i3];
            }
        }

        public Processing() {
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

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, m150671d2 = {"Lspay/sdk/api/PaymentResult$Success;", "Lspay/sdk/api/PaymentResult;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Success extends PaymentResult {

        @NotNull
        public static final Parcelable.Creator<Success> CREATOR = new Creator();

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<Success> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Success createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                parcel.readInt();
                return new Success();
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Success[] newArray(int i3) {
                return new Success[i3];
            }
        }

        public Success() {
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

    private PaymentResult() {
    }

    public /* synthetic */ PaymentResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
