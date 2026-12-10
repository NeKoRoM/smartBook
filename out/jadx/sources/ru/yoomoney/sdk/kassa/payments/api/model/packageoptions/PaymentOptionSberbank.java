package ru.yoomoney.sdk.kassa.payments.api.model.packageoptions;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0010HÆ\u0003J[\u0010'\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u00020\f8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentOptionSberbank;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentOptionResponse;", "paymentMethodType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "confirmationTypes", "", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/ConfirmationType;", "charge", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "fee", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "savePaymentMethod", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "savePaymentInstrument", "", "identificationRequirement", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Ljava/util/List;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;ZLru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;)V", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "getConfirmationTypes", "()Ljava/util/List;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "getIdentificationRequirement", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;", "getPaymentMethodType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "getSavePaymentInstrument", "()Z", "getSavePaymentMethod", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentOptionSberbank extends PaymentOptionResponse {

    @NotNull
    private final Amount charge;

    @Nullable
    private final List<ConfirmationType> confirmationTypes;

    @Nullable
    private final Fee fee;

    @Nullable
    private final IdentificationRequirement identificationRequirement;

    @NotNull
    private final PaymentMethodTypeNetwork paymentMethodType;
    private final boolean savePaymentInstrument;

    @NotNull
    private final SavePaymentMethod savePaymentMethod;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PaymentOptionSberbank(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> list, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("save_payment_instrument") boolean z2, @JsonProperty("identification_requirement") @Nullable IdentificationRequirement identificationRequirement) {
        super(null);
        Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        this.paymentMethodType = paymentMethodType;
        this.confirmationTypes = list;
        this.charge = charge;
        this.fee = fee;
        this.savePaymentMethod = savePaymentMethod;
        this.savePaymentInstrument = z2;
        this.identificationRequirement = identificationRequirement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentOptionSberbank copy$default(PaymentOptionSberbank paymentOptionSberbank, PaymentMethodTypeNetwork paymentMethodTypeNetwork, List list, Amount amount, Fee fee, SavePaymentMethod savePaymentMethod, boolean z2, IdentificationRequirement identificationRequirement, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            paymentMethodTypeNetwork = paymentOptionSberbank.paymentMethodType;
        }
        if ((i3 & 2) != 0) {
            list = paymentOptionSberbank.confirmationTypes;
        }
        List list2 = list;
        if ((i3 & 4) != 0) {
            amount = paymentOptionSberbank.charge;
        }
        Amount amount2 = amount;
        if ((i3 & 8) != 0) {
            fee = paymentOptionSberbank.fee;
        }
        Fee fee2 = fee;
        if ((i3 & 16) != 0) {
            savePaymentMethod = paymentOptionSberbank.savePaymentMethod;
        }
        SavePaymentMethod savePaymentMethod2 = savePaymentMethod;
        if ((i3 & 32) != 0) {
            z2 = paymentOptionSberbank.savePaymentInstrument;
        }
        boolean z3 = z2;
        if ((i3 & 64) != 0) {
            identificationRequirement = paymentOptionSberbank.identificationRequirement;
        }
        return paymentOptionSberbank.copy(paymentMethodTypeNetwork, list2, amount2, fee2, savePaymentMethod2, z3, identificationRequirement);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentMethodTypeNetwork getPaymentMethodType() {
        return this.paymentMethodType;
    }

    @Nullable
    public final List<ConfirmationType> component2() {
        return this.confirmationTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Amount getCharge() {
        return this.charge;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Fee getFee() {
        return this.fee;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SavePaymentMethod getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final IdentificationRequirement getIdentificationRequirement() {
        return this.identificationRequirement;
    }

    @NotNull
    public final PaymentOptionSberbank copy(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> confirmationTypes, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("save_payment_instrument") boolean savePaymentInstrument, @JsonProperty("identification_requirement") @Nullable IdentificationRequirement identificationRequirement) {
        Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        return new PaymentOptionSberbank(paymentMethodType, confirmationTypes, charge, fee, savePaymentMethod, savePaymentInstrument, identificationRequirement);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOptionSberbank)) {
            return false;
        }
        PaymentOptionSberbank paymentOptionSberbank = (PaymentOptionSberbank) other;
        return this.paymentMethodType == paymentOptionSberbank.paymentMethodType && Intrinsics.m151739e(this.confirmationTypes, paymentOptionSberbank.confirmationTypes) && Intrinsics.m151739e(this.charge, paymentOptionSberbank.charge) && Intrinsics.m151739e(this.fee, paymentOptionSberbank.fee) && this.savePaymentMethod == paymentOptionSberbank.savePaymentMethod && this.savePaymentInstrument == paymentOptionSberbank.savePaymentInstrument && this.identificationRequirement == paymentOptionSberbank.identificationRequirement;
    }

    @NotNull
    public final Amount getCharge() {
        return this.charge;
    }

    @JsonProperty("confirmation_types")
    @Nullable
    public final List<ConfirmationType> getConfirmationTypes() {
        return this.confirmationTypes;
    }

    @JsonProperty("fee")
    @Nullable
    public final Fee getFee() {
        return this.fee;
    }

    @JsonProperty("identification_requirement")
    @Nullable
    public final IdentificationRequirement getIdentificationRequirement() {
        return this.identificationRequirement;
    }

    @JsonProperty("payment_method_type")
    @NotNull
    public final PaymentMethodTypeNetwork getPaymentMethodType() {
        return this.paymentMethodType;
    }

    @JsonProperty("save_payment_instrument")
    public final boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @JsonProperty("save_payment_method")
    @NotNull
    public final SavePaymentMethod getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    public int hashCode() {
        int iHashCode = this.paymentMethodType.hashCode() * 31;
        List<ConfirmationType> list = this.confirmationTypes;
        int iHashCode2 = (this.charge.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        Fee fee = this.fee;
        int iHashCode3 = (this.savePaymentMethod.hashCode() + ((iHashCode2 + (fee == null ? 0 : fee.hashCode())) * 31)) * 31;
        boolean z2 = this.savePaymentInstrument;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode3 + r2) * 31;
        IdentificationRequirement identificationRequirement = this.identificationRequirement;
        return i3 + (identificationRequirement != null ? identificationRequirement.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentOptionSberbank(paymentMethodType=" + this.paymentMethodType + ", confirmationTypes=" + this.confirmationTypes + ", charge=" + this.charge + ", fee=" + this.fee + ", savePaymentMethod=" + this.savePaymentMethod + ", savePaymentInstrument=" + this.savePaymentInstrument + ", identificationRequirement=" + this.identificationRequirement + ')';
    }
}
