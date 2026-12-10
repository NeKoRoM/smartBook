package ru.yoomoney.sdk.kassa.payments.api.model.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u008f\u0001\u0010/\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\t2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u00032\u0016\b\u0003\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00066"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/config/MobileSdkConfig;", "", "yooMoneyAuthApiEndpoint", "", "yooMoneyPaymentAuthorizationApiEndpoint", "yooMoneyApiEndpoint", "googlePayGateway", "userAgreementUrl", "savePaymentMethodOptionTexts", "Lru/yoomoney/sdk/kassa/payments/api/model/config/SavePaymentMethodOptionTextsResponse;", "paymentMethods", "", "Lru/yoomoney/sdk/kassa/payments/api/model/config/PaymentMethods;", "yooMoneyLogoUrlLight", "yooMoneyLogoUrlDark", "agentSchemeProviderAgreement", "", "sberPayParticipants", "Lru/yoomoney/sdk/kassa/payments/api/model/config/SberPayParticipantsResponse;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/config/SavePaymentMethodOptionTextsResponse;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lru/yoomoney/sdk/kassa/payments/api/model/config/SberPayParticipantsResponse;)V", "getAgentSchemeProviderAgreement", "()Ljava/util/Map;", "getGooglePayGateway", "()Ljava/lang/String;", "getPaymentMethods", "()Ljava/util/List;", "getSavePaymentMethodOptionTexts", "()Lru/yoomoney/sdk/kassa/payments/api/model/config/SavePaymentMethodOptionTextsResponse;", "getSberPayParticipants", "()Lru/yoomoney/sdk/kassa/payments/api/model/config/SberPayParticipantsResponse;", "getUserAgreementUrl", "getYooMoneyApiEndpoint", "getYooMoneyAuthApiEndpoint", "getYooMoneyLogoUrlDark", "getYooMoneyLogoUrlLight", "getYooMoneyPaymentAuthorizationApiEndpoint", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class MobileSdkConfig {

    @Nullable
    private final Map<String, String> agentSchemeProviderAgreement;

    @NotNull
    private final String googlePayGateway;

    @NotNull
    private final List<PaymentMethods> paymentMethods;

    @NotNull
    private final SavePaymentMethodOptionTextsResponse savePaymentMethodOptionTexts;

    @Nullable
    private final SberPayParticipantsResponse sberPayParticipants;

    @NotNull
    private final String userAgreementUrl;

    @NotNull
    private final String yooMoneyApiEndpoint;

    @Nullable
    private final String yooMoneyAuthApiEndpoint;

    @NotNull
    private final String yooMoneyLogoUrlDark;

    @NotNull
    private final String yooMoneyLogoUrlLight;

    @NotNull
    private final String yooMoneyPaymentAuthorizationApiEndpoint;

    public MobileSdkConfig(@JsonProperty("yooMoneyAuthApiEndpoint") @Nullable String str, @JsonProperty("yooMoneyPaymentAuthorizationApiEndpoint") @NotNull String yooMoneyPaymentAuthorizationApiEndpoint, @JsonProperty("yooMoneyApiEndpoint") @NotNull String yooMoneyApiEndpoint, @JsonProperty("googlePayGateway") @NotNull String googlePayGateway, @JsonProperty("userAgreementUrl") @NotNull String userAgreementUrl, @JsonProperty("savePaymentMethodOptionTexts") @NotNull SavePaymentMethodOptionTextsResponse savePaymentMethodOptionTexts, @JsonProperty("paymentMethods") @NotNull List<PaymentMethods> paymentMethods, @JsonProperty("yooMoneyLogoUrlLight") @NotNull String yooMoneyLogoUrlLight, @JsonProperty("yooMoneyLogoUrlDark") @NotNull String yooMoneyLogoUrlDark, @JsonProperty("agentSchemeProviderAgreement") @Nullable Map<String, String> map, @JsonProperty("sberPayParticipants") @Nullable SberPayParticipantsResponse sberPayParticipantsResponse) {
        Intrinsics.m151744j(yooMoneyPaymentAuthorizationApiEndpoint, "yooMoneyPaymentAuthorizationApiEndpoint");
        Intrinsics.m151744j(yooMoneyApiEndpoint, "yooMoneyApiEndpoint");
        Intrinsics.m151744j(googlePayGateway, "googlePayGateway");
        Intrinsics.m151744j(userAgreementUrl, "userAgreementUrl");
        Intrinsics.m151744j(savePaymentMethodOptionTexts, "savePaymentMethodOptionTexts");
        Intrinsics.m151744j(paymentMethods, "paymentMethods");
        Intrinsics.m151744j(yooMoneyLogoUrlLight, "yooMoneyLogoUrlLight");
        Intrinsics.m151744j(yooMoneyLogoUrlDark, "yooMoneyLogoUrlDark");
        this.yooMoneyAuthApiEndpoint = str;
        this.yooMoneyPaymentAuthorizationApiEndpoint = yooMoneyPaymentAuthorizationApiEndpoint;
        this.yooMoneyApiEndpoint = yooMoneyApiEndpoint;
        this.googlePayGateway = googlePayGateway;
        this.userAgreementUrl = userAgreementUrl;
        this.savePaymentMethodOptionTexts = savePaymentMethodOptionTexts;
        this.paymentMethods = paymentMethods;
        this.yooMoneyLogoUrlLight = yooMoneyLogoUrlLight;
        this.yooMoneyLogoUrlDark = yooMoneyLogoUrlDark;
        this.agentSchemeProviderAgreement = map;
        this.sberPayParticipants = sberPayParticipantsResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getYooMoneyAuthApiEndpoint() {
        return this.yooMoneyAuthApiEndpoint;
    }

    @Nullable
    public final Map<String, String> component10() {
        return this.agentSchemeProviderAgreement;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SberPayParticipantsResponse getSberPayParticipants() {
        return this.sberPayParticipants;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getYooMoneyPaymentAuthorizationApiEndpoint() {
        return this.yooMoneyPaymentAuthorizationApiEndpoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getYooMoneyApiEndpoint() {
        return this.yooMoneyApiEndpoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGooglePayGateway() {
        return this.googlePayGateway;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUserAgreementUrl() {
        return this.userAgreementUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SavePaymentMethodOptionTextsResponse getSavePaymentMethodOptionTexts() {
        return this.savePaymentMethodOptionTexts;
    }

    @NotNull
    public final List<PaymentMethods> component7() {
        return this.paymentMethods;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getYooMoneyLogoUrlLight() {
        return this.yooMoneyLogoUrlLight;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getYooMoneyLogoUrlDark() {
        return this.yooMoneyLogoUrlDark;
    }

    @NotNull
    public final MobileSdkConfig copy(@JsonProperty("yooMoneyAuthApiEndpoint") @Nullable String yooMoneyAuthApiEndpoint, @JsonProperty("yooMoneyPaymentAuthorizationApiEndpoint") @NotNull String yooMoneyPaymentAuthorizationApiEndpoint, @JsonProperty("yooMoneyApiEndpoint") @NotNull String yooMoneyApiEndpoint, @JsonProperty("googlePayGateway") @NotNull String googlePayGateway, @JsonProperty("userAgreementUrl") @NotNull String userAgreementUrl, @JsonProperty("savePaymentMethodOptionTexts") @NotNull SavePaymentMethodOptionTextsResponse savePaymentMethodOptionTexts, @JsonProperty("paymentMethods") @NotNull List<PaymentMethods> paymentMethods, @JsonProperty("yooMoneyLogoUrlLight") @NotNull String yooMoneyLogoUrlLight, @JsonProperty("yooMoneyLogoUrlDark") @NotNull String yooMoneyLogoUrlDark, @JsonProperty("agentSchemeProviderAgreement") @Nullable Map<String, String> agentSchemeProviderAgreement, @JsonProperty("sberPayParticipants") @Nullable SberPayParticipantsResponse sberPayParticipants) {
        Intrinsics.m151744j(yooMoneyPaymentAuthorizationApiEndpoint, "yooMoneyPaymentAuthorizationApiEndpoint");
        Intrinsics.m151744j(yooMoneyApiEndpoint, "yooMoneyApiEndpoint");
        Intrinsics.m151744j(googlePayGateway, "googlePayGateway");
        Intrinsics.m151744j(userAgreementUrl, "userAgreementUrl");
        Intrinsics.m151744j(savePaymentMethodOptionTexts, "savePaymentMethodOptionTexts");
        Intrinsics.m151744j(paymentMethods, "paymentMethods");
        Intrinsics.m151744j(yooMoneyLogoUrlLight, "yooMoneyLogoUrlLight");
        Intrinsics.m151744j(yooMoneyLogoUrlDark, "yooMoneyLogoUrlDark");
        return new MobileSdkConfig(yooMoneyAuthApiEndpoint, yooMoneyPaymentAuthorizationApiEndpoint, yooMoneyApiEndpoint, googlePayGateway, userAgreementUrl, savePaymentMethodOptionTexts, paymentMethods, yooMoneyLogoUrlLight, yooMoneyLogoUrlDark, agentSchemeProviderAgreement, sberPayParticipants);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileSdkConfig)) {
            return false;
        }
        MobileSdkConfig mobileSdkConfig = (MobileSdkConfig) other;
        return Intrinsics.m151739e(this.yooMoneyAuthApiEndpoint, mobileSdkConfig.yooMoneyAuthApiEndpoint) && Intrinsics.m151739e(this.yooMoneyPaymentAuthorizationApiEndpoint, mobileSdkConfig.yooMoneyPaymentAuthorizationApiEndpoint) && Intrinsics.m151739e(this.yooMoneyApiEndpoint, mobileSdkConfig.yooMoneyApiEndpoint) && Intrinsics.m151739e(this.googlePayGateway, mobileSdkConfig.googlePayGateway) && Intrinsics.m151739e(this.userAgreementUrl, mobileSdkConfig.userAgreementUrl) && Intrinsics.m151739e(this.savePaymentMethodOptionTexts, mobileSdkConfig.savePaymentMethodOptionTexts) && Intrinsics.m151739e(this.paymentMethods, mobileSdkConfig.paymentMethods) && Intrinsics.m151739e(this.yooMoneyLogoUrlLight, mobileSdkConfig.yooMoneyLogoUrlLight) && Intrinsics.m151739e(this.yooMoneyLogoUrlDark, mobileSdkConfig.yooMoneyLogoUrlDark) && Intrinsics.m151739e(this.agentSchemeProviderAgreement, mobileSdkConfig.agentSchemeProviderAgreement) && Intrinsics.m151739e(this.sberPayParticipants, mobileSdkConfig.sberPayParticipants);
    }

    @Nullable
    public final Map<String, String> getAgentSchemeProviderAgreement() {
        return this.agentSchemeProviderAgreement;
    }

    @NotNull
    public final String getGooglePayGateway() {
        return this.googlePayGateway;
    }

    @NotNull
    public final List<PaymentMethods> getPaymentMethods() {
        return this.paymentMethods;
    }

    @NotNull
    public final SavePaymentMethodOptionTextsResponse getSavePaymentMethodOptionTexts() {
        return this.savePaymentMethodOptionTexts;
    }

    @Nullable
    public final SberPayParticipantsResponse getSberPayParticipants() {
        return this.sberPayParticipants;
    }

    @NotNull
    public final String getUserAgreementUrl() {
        return this.userAgreementUrl;
    }

    @NotNull
    public final String getYooMoneyApiEndpoint() {
        return this.yooMoneyApiEndpoint;
    }

    @Nullable
    public final String getYooMoneyAuthApiEndpoint() {
        return this.yooMoneyAuthApiEndpoint;
    }

    @NotNull
    public final String getYooMoneyLogoUrlDark() {
        return this.yooMoneyLogoUrlDark;
    }

    @NotNull
    public final String getYooMoneyLogoUrlLight() {
        return this.yooMoneyLogoUrlLight;
    }

    @NotNull
    public final String getYooMoneyPaymentAuthorizationApiEndpoint() {
        return this.yooMoneyPaymentAuthorizationApiEndpoint;
    }

    public int hashCode() {
        String str = this.yooMoneyAuthApiEndpoint;
        int iM149a = C0229w3.m149a(this.yooMoneyLogoUrlDark, C0229w3.m149a(this.yooMoneyLogoUrlLight, (this.paymentMethods.hashCode() + ((this.savePaymentMethodOptionTexts.hashCode() + C0229w3.m149a(this.userAgreementUrl, C0229w3.m149a(this.googlePayGateway, C0229w3.m149a(this.yooMoneyApiEndpoint, C0229w3.m149a(this.yooMoneyPaymentAuthorizationApiEndpoint, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31)) * 31)) * 31, 31), 31);
        Map<String, String> map = this.agentSchemeProviderAgreement;
        int iHashCode = (iM149a + (map == null ? 0 : map.hashCode())) * 31;
        SberPayParticipantsResponse sberPayParticipantsResponse = this.sberPayParticipants;
        return iHashCode + (sberPayParticipantsResponse != null ? sberPayParticipantsResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MobileSdkConfig(yooMoneyAuthApiEndpoint=" + this.yooMoneyAuthApiEndpoint + ", yooMoneyPaymentAuthorizationApiEndpoint=" + this.yooMoneyPaymentAuthorizationApiEndpoint + ", yooMoneyApiEndpoint=" + this.yooMoneyApiEndpoint + ", googlePayGateway=" + this.googlePayGateway + ", userAgreementUrl=" + this.userAgreementUrl + ", savePaymentMethodOptionTexts=" + this.savePaymentMethodOptionTexts + ", paymentMethods=" + this.paymentMethods + ", yooMoneyLogoUrlLight=" + this.yooMoneyLogoUrlLight + ", yooMoneyLogoUrlDark=" + this.yooMoneyLogoUrlDark + ", agentSchemeProviderAgreement=" + this.agentSchemeProviderAgreement + ", sberPayParticipants=" + this.sberPayParticipants + ')';
    }
}
