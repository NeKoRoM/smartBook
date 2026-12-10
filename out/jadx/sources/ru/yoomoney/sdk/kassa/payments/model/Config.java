package ru.yoomoney.sdk.kassa.payments.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008f\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00066"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/model/Config;", "", "yooMoneyLogoUrlLight", "", "yooMoneyLogoUrlDark", "paymentMethods", "", "Lru/yoomoney/sdk/kassa/payments/model/ConfigPaymentOption;", "savePaymentMethodOptionTexts", "Lru/yoomoney/sdk/kassa/payments/model/SavePaymentMethodOptionTexts;", "userAgreementUrl", "googlePayGateway", "yooMoneyApiEndpoint", "yooMoneyPaymentAuthorizationApiEndpoint", "yooMoneyAuthApiEndpoint", "agentSchemeProviderAgreement", "", "sberPayParticipants", "Lru/yoomoney/sdk/kassa/payments/model/SberPayParticipants;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lru/yoomoney/sdk/kassa/payments/model/SavePaymentMethodOptionTexts;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lru/yoomoney/sdk/kassa/payments/model/SberPayParticipants;)V", "getAgentSchemeProviderAgreement", "()Ljava/util/Map;", "getGooglePayGateway", "()Ljava/lang/String;", "getPaymentMethods", "()Ljava/util/List;", "getSavePaymentMethodOptionTexts", "()Lru/yoomoney/sdk/kassa/payments/model/SavePaymentMethodOptionTexts;", "getSberPayParticipants", "()Lru/yoomoney/sdk/kassa/payments/model/SberPayParticipants;", "getUserAgreementUrl", "getYooMoneyApiEndpoint", "getYooMoneyAuthApiEndpoint", "getYooMoneyLogoUrlDark", "getYooMoneyLogoUrlLight", "getYooMoneyPaymentAuthorizationApiEndpoint", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class Config {

    @Nullable
    private final Map<String, String> agentSchemeProviderAgreement;

    @NotNull
    private final String googlePayGateway;

    @NotNull
    private final List<ConfigPaymentOption> paymentMethods;

    @NotNull
    private final SavePaymentMethodOptionTexts savePaymentMethodOptionTexts;

    @Nullable
    private final SberPayParticipants sberPayParticipants;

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

    public Config(@NotNull String yooMoneyLogoUrlLight, @NotNull String yooMoneyLogoUrlDark, @NotNull List<ConfigPaymentOption> paymentMethods, @NotNull SavePaymentMethodOptionTexts savePaymentMethodOptionTexts, @NotNull String userAgreementUrl, @NotNull String googlePayGateway, @NotNull String yooMoneyApiEndpoint, @NotNull String yooMoneyPaymentAuthorizationApiEndpoint, @Nullable String str, @Nullable Map<String, String> map, @Nullable SberPayParticipants sberPayParticipants) {
        Intrinsics.m151744j(yooMoneyLogoUrlLight, "yooMoneyLogoUrlLight");
        Intrinsics.m151744j(yooMoneyLogoUrlDark, "yooMoneyLogoUrlDark");
        Intrinsics.m151744j(paymentMethods, "paymentMethods");
        Intrinsics.m151744j(savePaymentMethodOptionTexts, "savePaymentMethodOptionTexts");
        Intrinsics.m151744j(userAgreementUrl, "userAgreementUrl");
        Intrinsics.m151744j(googlePayGateway, "googlePayGateway");
        Intrinsics.m151744j(yooMoneyApiEndpoint, "yooMoneyApiEndpoint");
        Intrinsics.m151744j(yooMoneyPaymentAuthorizationApiEndpoint, "yooMoneyPaymentAuthorizationApiEndpoint");
        this.yooMoneyLogoUrlLight = yooMoneyLogoUrlLight;
        this.yooMoneyLogoUrlDark = yooMoneyLogoUrlDark;
        this.paymentMethods = paymentMethods;
        this.savePaymentMethodOptionTexts = savePaymentMethodOptionTexts;
        this.userAgreementUrl = userAgreementUrl;
        this.googlePayGateway = googlePayGateway;
        this.yooMoneyApiEndpoint = yooMoneyApiEndpoint;
        this.yooMoneyPaymentAuthorizationApiEndpoint = yooMoneyPaymentAuthorizationApiEndpoint;
        this.yooMoneyAuthApiEndpoint = str;
        this.agentSchemeProviderAgreement = map;
        this.sberPayParticipants = sberPayParticipants;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getYooMoneyLogoUrlLight() {
        return this.yooMoneyLogoUrlLight;
    }

    @Nullable
    public final Map<String, String> component10() {
        return this.agentSchemeProviderAgreement;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SberPayParticipants getSberPayParticipants() {
        return this.sberPayParticipants;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getYooMoneyLogoUrlDark() {
        return this.yooMoneyLogoUrlDark;
    }

    @NotNull
    public final List<ConfigPaymentOption> component3() {
        return this.paymentMethods;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SavePaymentMethodOptionTexts getSavePaymentMethodOptionTexts() {
        return this.savePaymentMethodOptionTexts;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUserAgreementUrl() {
        return this.userAgreementUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGooglePayGateway() {
        return this.googlePayGateway;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getYooMoneyApiEndpoint() {
        return this.yooMoneyApiEndpoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getYooMoneyPaymentAuthorizationApiEndpoint() {
        return this.yooMoneyPaymentAuthorizationApiEndpoint;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getYooMoneyAuthApiEndpoint() {
        return this.yooMoneyAuthApiEndpoint;
    }

    @NotNull
    public final Config copy(@NotNull String yooMoneyLogoUrlLight, @NotNull String yooMoneyLogoUrlDark, @NotNull List<ConfigPaymentOption> paymentMethods, @NotNull SavePaymentMethodOptionTexts savePaymentMethodOptionTexts, @NotNull String userAgreementUrl, @NotNull String googlePayGateway, @NotNull String yooMoneyApiEndpoint, @NotNull String yooMoneyPaymentAuthorizationApiEndpoint, @Nullable String yooMoneyAuthApiEndpoint, @Nullable Map<String, String> agentSchemeProviderAgreement, @Nullable SberPayParticipants sberPayParticipants) {
        Intrinsics.m151744j(yooMoneyLogoUrlLight, "yooMoneyLogoUrlLight");
        Intrinsics.m151744j(yooMoneyLogoUrlDark, "yooMoneyLogoUrlDark");
        Intrinsics.m151744j(paymentMethods, "paymentMethods");
        Intrinsics.m151744j(savePaymentMethodOptionTexts, "savePaymentMethodOptionTexts");
        Intrinsics.m151744j(userAgreementUrl, "userAgreementUrl");
        Intrinsics.m151744j(googlePayGateway, "googlePayGateway");
        Intrinsics.m151744j(yooMoneyApiEndpoint, "yooMoneyApiEndpoint");
        Intrinsics.m151744j(yooMoneyPaymentAuthorizationApiEndpoint, "yooMoneyPaymentAuthorizationApiEndpoint");
        return new Config(yooMoneyLogoUrlLight, yooMoneyLogoUrlDark, paymentMethods, savePaymentMethodOptionTexts, userAgreementUrl, googlePayGateway, yooMoneyApiEndpoint, yooMoneyPaymentAuthorizationApiEndpoint, yooMoneyAuthApiEndpoint, agentSchemeProviderAgreement, sberPayParticipants);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Config)) {
            return false;
        }
        Config config = (Config) other;
        return Intrinsics.m151739e(this.yooMoneyLogoUrlLight, config.yooMoneyLogoUrlLight) && Intrinsics.m151739e(this.yooMoneyLogoUrlDark, config.yooMoneyLogoUrlDark) && Intrinsics.m151739e(this.paymentMethods, config.paymentMethods) && Intrinsics.m151739e(this.savePaymentMethodOptionTexts, config.savePaymentMethodOptionTexts) && Intrinsics.m151739e(this.userAgreementUrl, config.userAgreementUrl) && Intrinsics.m151739e(this.googlePayGateway, config.googlePayGateway) && Intrinsics.m151739e(this.yooMoneyApiEndpoint, config.yooMoneyApiEndpoint) && Intrinsics.m151739e(this.yooMoneyPaymentAuthorizationApiEndpoint, config.yooMoneyPaymentAuthorizationApiEndpoint) && Intrinsics.m151739e(this.yooMoneyAuthApiEndpoint, config.yooMoneyAuthApiEndpoint) && Intrinsics.m151739e(this.agentSchemeProviderAgreement, config.agentSchemeProviderAgreement) && Intrinsics.m151739e(this.sberPayParticipants, config.sberPayParticipants);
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
    public final List<ConfigPaymentOption> getPaymentMethods() {
        return this.paymentMethods;
    }

    @NotNull
    public final SavePaymentMethodOptionTexts getSavePaymentMethodOptionTexts() {
        return this.savePaymentMethodOptionTexts;
    }

    @Nullable
    public final SberPayParticipants getSberPayParticipants() {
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
        int iM149a = C0229w3.m149a(this.yooMoneyPaymentAuthorizationApiEndpoint, C0229w3.m149a(this.yooMoneyApiEndpoint, C0229w3.m149a(this.googlePayGateway, C0229w3.m149a(this.userAgreementUrl, (this.savePaymentMethodOptionTexts.hashCode() + ((this.paymentMethods.hashCode() + C0229w3.m149a(this.yooMoneyLogoUrlDark, this.yooMoneyLogoUrlLight.hashCode() * 31, 31)) * 31)) * 31, 31), 31), 31), 31);
        String str = this.yooMoneyAuthApiEndpoint;
        int iHashCode = (iM149a + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.agentSchemeProviderAgreement;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        SberPayParticipants sberPayParticipants = this.sberPayParticipants;
        return iHashCode2 + (sberPayParticipants != null ? sberPayParticipants.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Config(yooMoneyLogoUrlLight=" + this.yooMoneyLogoUrlLight + ", yooMoneyLogoUrlDark=" + this.yooMoneyLogoUrlDark + ", paymentMethods=" + this.paymentMethods + ", savePaymentMethodOptionTexts=" + this.savePaymentMethodOptionTexts + ", userAgreementUrl=" + this.userAgreementUrl + ", googlePayGateway=" + this.googlePayGateway + ", yooMoneyApiEndpoint=" + this.yooMoneyApiEndpoint + ", yooMoneyPaymentAuthorizationApiEndpoint=" + this.yooMoneyPaymentAuthorizationApiEndpoint + ", yooMoneyAuthApiEndpoint=" + this.yooMoneyAuthApiEndpoint + ", agentSchemeProviderAgreement=" + this.agentSchemeProviderAgreement + ", sberPayParticipants=" + this.sberPayParticipants + ')';
    }
}
