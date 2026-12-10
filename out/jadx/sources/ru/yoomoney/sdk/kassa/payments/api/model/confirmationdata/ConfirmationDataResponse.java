package ru.yoomoney.sdk.kassa.payments.api.model.confirmationdata;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes14.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "sbp", value = SbpConfirmationDataResponse.class), @JsonSubTypes.Type(name = "sberbank", value = SberPayConfirmationDataResponse.class)})
@JsonTypeInfo(defaultImpl = UnknownConfirmationDataResponse.class, include = JsonTypeInfo.EnumC9477As.PROPERTY, property = "type", use = JsonTypeInfo.EnumC9478Id.NAME)
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bq\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse;", "", "SberPayConfirmationDataResponse", "SbpConfirmationDataResponse", "UnknownConfirmationDataResponse", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse$SberPayConfirmationDataResponse;", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse$SbpConfirmationDataResponse;", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse$UnknownConfirmationDataResponse;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface ConfirmationDataResponse {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse$SberPayConfirmationDataResponse;", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse;", "merchantLogin", "", "orderId", "(Ljava/lang/String;Ljava/lang/String;)V", "getMerchantLogin", "()Ljava/lang/String;", "getOrderId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class SberPayConfirmationDataResponse implements ConfirmationDataResponse {

        @NotNull
        private final String merchantLogin;

        @NotNull
        private final String orderId;

        public SberPayConfirmationDataResponse(@JsonProperty("merchant_login") @NotNull String merchantLogin, @JsonProperty("order_id") @NotNull String orderId) {
            Intrinsics.m151744j(merchantLogin, "merchantLogin");
            Intrinsics.m151744j(orderId, "orderId");
            this.merchantLogin = merchantLogin;
            this.orderId = orderId;
        }

        public static /* synthetic */ SberPayConfirmationDataResponse copy$default(SberPayConfirmationDataResponse sberPayConfirmationDataResponse, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = sberPayConfirmationDataResponse.merchantLogin;
            }
            if ((i3 & 2) != 0) {
                str2 = sberPayConfirmationDataResponse.orderId;
            }
            return sberPayConfirmationDataResponse.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMerchantLogin() {
            return this.merchantLogin;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final SberPayConfirmationDataResponse copy(@JsonProperty("merchant_login") @NotNull String merchantLogin, @JsonProperty("order_id") @NotNull String orderId) {
            Intrinsics.m151744j(merchantLogin, "merchantLogin");
            Intrinsics.m151744j(orderId, "orderId");
            return new SberPayConfirmationDataResponse(merchantLogin, orderId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SberPayConfirmationDataResponse)) {
                return false;
            }
            SberPayConfirmationDataResponse sberPayConfirmationDataResponse = (SberPayConfirmationDataResponse) other;
            return Intrinsics.m151739e(this.merchantLogin, sberPayConfirmationDataResponse.merchantLogin) && Intrinsics.m151739e(this.orderId, sberPayConfirmationDataResponse.orderId);
        }

        @NotNull
        public final String getMerchantLogin() {
            return this.merchantLogin;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            return this.orderId.hashCode() + (this.merchantLogin.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("SberPayConfirmationDataResponse(merchantLogin=");
            sb.append(this.merchantLogin);
            sb.append(", orderId=");
            return C0245y.m153a(sb, this.orderId, ')');
        }
    }

    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse$SbpConfirmationDataResponse;", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse;", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class SbpConfirmationDataResponse implements ConfirmationDataResponse {

        @NotNull
        private final String url;

        public SbpConfirmationDataResponse(@JsonProperty("url") @NotNull String url) {
            Intrinsics.m151744j(url, "url");
            this.url = url;
        }

        public static /* synthetic */ SbpConfirmationDataResponse copy$default(SbpConfirmationDataResponse sbpConfirmationDataResponse, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = sbpConfirmationDataResponse.url;
            }
            return sbpConfirmationDataResponse.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final SbpConfirmationDataResponse copy(@JsonProperty("url") @NotNull String url) {
            Intrinsics.m151744j(url, "url");
            return new SbpConfirmationDataResponse(url);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SbpConfirmationDataResponse) && Intrinsics.m151739e(this.url, ((SbpConfirmationDataResponse) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return C0245y.m153a(new StringBuilder("SbpConfirmationDataResponse(url="), this.url, ')');
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse$UnknownConfirmationDataResponse;", "Lru/yoomoney/sdk/kassa/payments/api/model/confirmationdata/ConfirmationDataResponse;", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class UnknownConfirmationDataResponse implements ConfirmationDataResponse {

        @NotNull
        public static final UnknownConfirmationDataResponse INSTANCE = new UnknownConfirmationDataResponse();

        private UnknownConfirmationDataResponse() {
        }
    }
}
