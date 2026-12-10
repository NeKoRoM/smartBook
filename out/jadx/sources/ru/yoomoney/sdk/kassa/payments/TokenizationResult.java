package ru.yoomoney.sdk.kassa.payments;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes11.dex */
@Keep
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/TokenizationResult;", "", "paymentToken", "", "paymentMethodType", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "(Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;)V", "getPaymentMethodType", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "getPaymentToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class TokenizationResult {

    @Keep
    @NotNull
    private final PaymentMethodType paymentMethodType;

    @Keep
    @NotNull
    private final String paymentToken;

    public TokenizationResult(@NotNull String paymentToken, @NotNull PaymentMethodType paymentMethodType) {
        Intrinsics.m151744j(paymentToken, "paymentToken");
        Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
        this.paymentToken = paymentToken;
        this.paymentMethodType = paymentMethodType;
    }

    public static /* synthetic */ TokenizationResult copy$default(TokenizationResult tokenizationResult, String str, PaymentMethodType paymentMethodType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tokenizationResult.paymentToken;
        }
        if ((i3 & 2) != 0) {
            paymentMethodType = tokenizationResult.paymentMethodType;
        }
        return tokenizationResult.copy(str, paymentMethodType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaymentMethodType getPaymentMethodType() {
        return this.paymentMethodType;
    }

    @NotNull
    public final TokenizationResult copy(@NotNull String paymentToken, @NotNull PaymentMethodType paymentMethodType) {
        Intrinsics.m151744j(paymentToken, "paymentToken");
        Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
        return new TokenizationResult(paymentToken, paymentMethodType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenizationResult)) {
            return false;
        }
        TokenizationResult tokenizationResult = (TokenizationResult) other;
        return Intrinsics.m151739e(this.paymentToken, tokenizationResult.paymentToken) && this.paymentMethodType == tokenizationResult.paymentMethodType;
    }

    @NotNull
    public final PaymentMethodType getPaymentMethodType() {
        return this.paymentMethodType;
    }

    @NotNull
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    public int hashCode() {
        return this.paymentMethodType.hashCode() + (this.paymentToken.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "TokenizationResult(paymentToken=" + this.paymentToken + ", paymentMethodType=" + this.paymentMethodType + ')';
    }
}
