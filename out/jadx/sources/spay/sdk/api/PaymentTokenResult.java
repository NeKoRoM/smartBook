package spay.sdk.api;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lspay/sdk/api/PaymentTokenResult;", "", "()V", "Error", "Success", "Lspay/sdk/api/PaymentTokenResult$Error;", "Lspay/sdk/api/PaymentTokenResult$Success;", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class PaymentTokenResult {

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lspay/sdk/api/PaymentTokenResult$Error;", "Lspay/sdk/api/PaymentTokenResult;", "merchantError", "Lspay/sdk/api/MerchantError;", "(Lspay/sdk/api/MerchantError;)V", "getMerchantError", "()Lspay/sdk/api/MerchantError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class Error extends PaymentTokenResult {

        @NotNull
        private final MerchantError merchantError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull MerchantError merchantError) {
            super(null);
            Intrinsics.m151744j(merchantError, "merchantError");
            this.merchantError = merchantError;
        }

        public static /* synthetic */ Error copy$default(Error error, MerchantError merchantError, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                merchantError = error.merchantError;
            }
            return error.copy(merchantError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MerchantError getMerchantError() {
            return this.merchantError;
        }

        @NotNull
        public final Error copy(@NotNull MerchantError merchantError) {
            Intrinsics.m151744j(merchantError, "merchantError");
            return new Error(merchantError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m151739e(this.merchantError, ((Error) other).merchantError);
        }

        @NotNull
        public final MerchantError getMerchantError() {
            return this.merchantError;
        }

        public int hashCode() {
            return this.merchantError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(merchantError=" + this.merchantError + ')';
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lspay/sdk/api/PaymentTokenResult$Success;", "Lspay/sdk/api/PaymentTokenResult;", "paymentToken", "", "(Ljava/lang/String;)V", "getPaymentToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class Success extends PaymentTokenResult {

        @NotNull
        private final String paymentToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String paymentToken) {
            super(null);
            Intrinsics.m151744j(paymentToken, "paymentToken");
            this.paymentToken = paymentToken;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = success.paymentToken;
            }
            return success.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPaymentToken() {
            return this.paymentToken;
        }

        @NotNull
        public final Success copy(@NotNull String paymentToken) {
            Intrinsics.m151744j(paymentToken, "paymentToken");
            return new Success(paymentToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m151739e(this.paymentToken, ((Success) other).paymentToken);
        }

        @NotNull
        public final String getPaymentToken() {
            return this.paymentToken;
        }

        public int hashCode() {
            return this.paymentToken.hashCode();
        }

        @NotNull
        public String toString() {
            return C0245y.m153a(new StringBuilder("Success(paymentToken="), this.paymentToken, ')');
        }
    }

    private PaymentTokenResult() {
    }

    public /* synthetic */ PaymentTokenResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
