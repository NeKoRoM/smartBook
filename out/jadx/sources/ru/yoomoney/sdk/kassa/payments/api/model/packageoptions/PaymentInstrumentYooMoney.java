package ru.yoomoney.sdk.kassa.payments.api.model.packageoptions;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0225w;
import p000a.C0229w3;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentOptionResponse;", "()V", "AbstractYooMoneyWallet", "PaymentInstrumentYooMoneyLinkedBankCard", "PaymentInstrumentYooMoneyWallet", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney$AbstractYooMoneyWallet;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney$PaymentInstrumentYooMoneyLinkedBankCard;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney$PaymentInstrumentYooMoneyWallet;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class PaymentInstrumentYooMoney extends PaymentOptionResponse {

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u0010\b\u0001\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u0010!\u001a\u00020\u000eHÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0003\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\r\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u00020\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney$AbstractYooMoneyWallet;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney;", "paymentMethodType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "charge", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "fee", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "savePaymentMethod", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "confirmationTypes", "", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/ConfirmationType;", "savePaymentInstrument", "", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;Ljava/util/List;Z)V", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "getConfirmationTypes", "()Ljava/util/List;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "getPaymentMethodType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "getSavePaymentInstrument", "()Z", "getSavePaymentMethod", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class AbstractYooMoneyWallet extends PaymentInstrumentYooMoney {

        @NotNull
        private final Amount charge;

        @Nullable
        private final List<ConfirmationType> confirmationTypes;

        @Nullable
        private final Fee fee;

        @NotNull
        private final PaymentMethodTypeNetwork paymentMethodType;
        private final boolean savePaymentInstrument;

        @NotNull
        private final SavePaymentMethod savePaymentMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AbstractYooMoneyWallet(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> list, @JsonProperty("save_payment_instrument") boolean z2) {
            super(null);
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            Intrinsics.m151744j(charge, "charge");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            this.paymentMethodType = paymentMethodType;
            this.charge = charge;
            this.fee = fee;
            this.savePaymentMethod = savePaymentMethod;
            this.confirmationTypes = list;
            this.savePaymentInstrument = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AbstractYooMoneyWallet copy$default(AbstractYooMoneyWallet abstractYooMoneyWallet, PaymentMethodTypeNetwork paymentMethodTypeNetwork, Amount amount, Fee fee, SavePaymentMethod savePaymentMethod, List list, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                paymentMethodTypeNetwork = abstractYooMoneyWallet.paymentMethodType;
            }
            if ((i3 & 2) != 0) {
                amount = abstractYooMoneyWallet.charge;
            }
            Amount amount2 = amount;
            if ((i3 & 4) != 0) {
                fee = abstractYooMoneyWallet.fee;
            }
            Fee fee2 = fee;
            if ((i3 & 8) != 0) {
                savePaymentMethod = abstractYooMoneyWallet.savePaymentMethod;
            }
            SavePaymentMethod savePaymentMethod2 = savePaymentMethod;
            if ((i3 & 16) != 0) {
                list = abstractYooMoneyWallet.confirmationTypes;
            }
            List list2 = list;
            if ((i3 & 32) != 0) {
                z2 = abstractYooMoneyWallet.savePaymentInstrument;
            }
            return abstractYooMoneyWallet.copy(paymentMethodTypeNetwork, amount2, fee2, savePaymentMethod2, list2, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentMethodTypeNetwork getPaymentMethodType() {
            return this.paymentMethodType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Amount getCharge() {
            return this.charge;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Fee getFee() {
            return this.fee;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SavePaymentMethod getSavePaymentMethod() {
            return this.savePaymentMethod;
        }

        @Nullable
        public final List<ConfirmationType> component5() {
            return this.confirmationTypes;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSavePaymentInstrument() {
            return this.savePaymentInstrument;
        }

        @NotNull
        public final AbstractYooMoneyWallet copy(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> confirmationTypes, @JsonProperty("save_payment_instrument") boolean savePaymentInstrument) {
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            Intrinsics.m151744j(charge, "charge");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            return new AbstractYooMoneyWallet(paymentMethodType, charge, fee, savePaymentMethod, confirmationTypes, savePaymentInstrument);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AbstractYooMoneyWallet)) {
                return false;
            }
            AbstractYooMoneyWallet abstractYooMoneyWallet = (AbstractYooMoneyWallet) other;
            return this.paymentMethodType == abstractYooMoneyWallet.paymentMethodType && Intrinsics.m151739e(this.charge, abstractYooMoneyWallet.charge) && Intrinsics.m151739e(this.fee, abstractYooMoneyWallet.fee) && this.savePaymentMethod == abstractYooMoneyWallet.savePaymentMethod && Intrinsics.m151739e(this.confirmationTypes, abstractYooMoneyWallet.confirmationTypes) && this.savePaymentInstrument == abstractYooMoneyWallet.savePaymentInstrument;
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

        @Nullable
        public final Fee getFee() {
            return this.fee;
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
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int iHashCode = (this.charge.hashCode() + (this.paymentMethodType.hashCode() * 31)) * 31;
            Fee fee = this.fee;
            int iHashCode2 = (this.savePaymentMethod.hashCode() + ((iHashCode + (fee == null ? 0 : fee.hashCode())) * 31)) * 31;
            List<ConfirmationType> list = this.confirmationTypes;
            int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
            boolean z2 = this.savePaymentInstrument;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode3 + r2;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("AbstractYooMoneyWallet(paymentMethodType=");
            sb.append(this.paymentMethodType);
            sb.append(", charge=");
            sb.append(this.charge);
            sb.append(", fee=");
            sb.append(this.fee);
            sb.append(", savePaymentMethod=");
            sb.append(this.savePaymentMethod);
            sb.append(", confirmationTypes=");
            sb.append(this.confirmationTypes);
            sb.append(", savePaymentInstrument=");
            return C0225w.m145a(sb, this.savePaymentInstrument, ')');
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u00102\u001a\u00020\u0014HÆ\u0003J\t\u00103\u001a\u00020\u0018HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010:\u001a\u00020\u0012HÆ\u0003J\t\u0010;\u001a\u00020\u0014HÆ\u0003J\u008f\u0001\u0010<\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00122\b\b\u0003\u0010\u0013\u001a\u00020\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0003\u0010\u0016\u001a\u00020\u00142\b\b\u0003\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010=\u001a\u00020\u000e2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0016\u001a\u00020\u00148\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0017\u001a\u00020\u00188\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0011\u001a\u00020\u00128\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\r\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u000b\u001a\u00020\f8\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006C"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney$PaymentInstrumentYooMoneyLinkedBankCard;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney;", "paymentMethodType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "confirmationTypes", "", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/ConfirmationType;", "charge", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "fee", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "savePaymentMethod", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "savePaymentInstrument", "", "identificationRequirement", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;", "instrumentType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/InstrumentType;", "id", "", "cardName", "cardMask", "cardType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Ljava/util/List;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;ZLru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/InstrumentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;)V", "getCardMask", "()Ljava/lang/String;", "getCardName", "getCardType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "getConfirmationTypes", "()Ljava/util/List;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "getId", "getIdentificationRequirement", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;", "getInstrumentType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/InstrumentType;", "getPaymentMethodType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "getSavePaymentInstrument", "()Z", "getSavePaymentMethod", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class PaymentInstrumentYooMoneyLinkedBankCard extends PaymentInstrumentYooMoney {

        @NotNull
        private final String cardMask;

        @Nullable
        private final String cardName;

        @NotNull
        private final BankCardType cardType;

        @NotNull
        private final Amount charge;

        @Nullable
        private final List<ConfirmationType> confirmationTypes;

        @Nullable
        private final Fee fee;

        @NotNull
        private final String id;

        @Nullable
        private final IdentificationRequirement identificationRequirement;

        @NotNull
        private final InstrumentType instrumentType;

        @NotNull
        private final PaymentMethodTypeNetwork paymentMethodType;
        private final boolean savePaymentInstrument;

        @NotNull
        private final SavePaymentMethod savePaymentMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PaymentInstrumentYooMoneyLinkedBankCard(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> list, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("save_payment_instrument") boolean z2, @JsonProperty("identification_requirement") @Nullable IdentificationRequirement identificationRequirement, @JsonProperty("instrument_type") @NotNull InstrumentType instrumentType, @JsonProperty("id") @NotNull String id, @JsonProperty("card_name") @Nullable String str, @JsonProperty("card_mask") @NotNull String cardMask, @JsonProperty("card_type") @NotNull BankCardType cardType) {
            super(null);
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            Intrinsics.m151744j(charge, "charge");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            Intrinsics.m151744j(instrumentType, "instrumentType");
            Intrinsics.m151744j(id, "id");
            Intrinsics.m151744j(cardMask, "cardMask");
            Intrinsics.m151744j(cardType, "cardType");
            this.paymentMethodType = paymentMethodType;
            this.confirmationTypes = list;
            this.charge = charge;
            this.fee = fee;
            this.savePaymentMethod = savePaymentMethod;
            this.savePaymentInstrument = z2;
            this.identificationRequirement = identificationRequirement;
            this.instrumentType = instrumentType;
            this.id = id;
            this.cardName = str;
            this.cardMask = cardMask;
            this.cardType = cardType;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentMethodTypeNetwork getPaymentMethodType() {
            return this.paymentMethodType;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCardName() {
            return this.cardName;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getCardMask() {
            return this.cardMask;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final BankCardType getCardType() {
            return this.cardType;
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
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final InstrumentType getInstrumentType() {
            return this.instrumentType;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final PaymentInstrumentYooMoneyLinkedBankCard copy(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> confirmationTypes, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("save_payment_instrument") boolean savePaymentInstrument, @JsonProperty("identification_requirement") @Nullable IdentificationRequirement identificationRequirement, @JsonProperty("instrument_type") @NotNull InstrumentType instrumentType, @JsonProperty("id") @NotNull String id, @JsonProperty("card_name") @Nullable String cardName, @JsonProperty("card_mask") @NotNull String cardMask, @JsonProperty("card_type") @NotNull BankCardType cardType) {
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            Intrinsics.m151744j(charge, "charge");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            Intrinsics.m151744j(instrumentType, "instrumentType");
            Intrinsics.m151744j(id, "id");
            Intrinsics.m151744j(cardMask, "cardMask");
            Intrinsics.m151744j(cardType, "cardType");
            return new PaymentInstrumentYooMoneyLinkedBankCard(paymentMethodType, confirmationTypes, charge, fee, savePaymentMethod, savePaymentInstrument, identificationRequirement, instrumentType, id, cardName, cardMask, cardType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentInstrumentYooMoneyLinkedBankCard)) {
                return false;
            }
            PaymentInstrumentYooMoneyLinkedBankCard paymentInstrumentYooMoneyLinkedBankCard = (PaymentInstrumentYooMoneyLinkedBankCard) other;
            return this.paymentMethodType == paymentInstrumentYooMoneyLinkedBankCard.paymentMethodType && Intrinsics.m151739e(this.confirmationTypes, paymentInstrumentYooMoneyLinkedBankCard.confirmationTypes) && Intrinsics.m151739e(this.charge, paymentInstrumentYooMoneyLinkedBankCard.charge) && Intrinsics.m151739e(this.fee, paymentInstrumentYooMoneyLinkedBankCard.fee) && this.savePaymentMethod == paymentInstrumentYooMoneyLinkedBankCard.savePaymentMethod && this.savePaymentInstrument == paymentInstrumentYooMoneyLinkedBankCard.savePaymentInstrument && this.identificationRequirement == paymentInstrumentYooMoneyLinkedBankCard.identificationRequirement && this.instrumentType == paymentInstrumentYooMoneyLinkedBankCard.instrumentType && Intrinsics.m151739e(this.id, paymentInstrumentYooMoneyLinkedBankCard.id) && Intrinsics.m151739e(this.cardName, paymentInstrumentYooMoneyLinkedBankCard.cardName) && Intrinsics.m151739e(this.cardMask, paymentInstrumentYooMoneyLinkedBankCard.cardMask) && this.cardType == paymentInstrumentYooMoneyLinkedBankCard.cardType;
        }

        @JsonProperty("card_mask")
        @NotNull
        public final String getCardMask() {
            return this.cardMask;
        }

        @JsonProperty("card_name")
        @Nullable
        public final String getCardName() {
            return this.cardName;
        }

        @JsonProperty("card_type")
        @NotNull
        public final BankCardType getCardType() {
            return this.cardType;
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

        @Nullable
        public final Fee getFee() {
            return this.fee;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @JsonProperty("identification_requirement")
        @Nullable
        public final IdentificationRequirement getIdentificationRequirement() {
            return this.identificationRequirement;
        }

        @JsonProperty("instrument_type")
        @NotNull
        public final InstrumentType getInstrumentType() {
            return this.instrumentType;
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
        /* JADX WARN: Type inference failed for: r2v10, types: [int] */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v23 */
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
            int iM149a = C0229w3.m149a(this.id, (this.instrumentType.hashCode() + ((i3 + (identificationRequirement == null ? 0 : identificationRequirement.hashCode())) * 31)) * 31, 31);
            String str = this.cardName;
            return this.cardType.hashCode() + C0229w3.m149a(this.cardMask, (iM149a + (str != null ? str.hashCode() : 0)) * 31, 31);
        }

        @NotNull
        public String toString() {
            return "PaymentInstrumentYooMoneyLinkedBankCard(paymentMethodType=" + this.paymentMethodType + ", confirmationTypes=" + this.confirmationTypes + ", charge=" + this.charge + ", fee=" + this.fee + ", savePaymentMethod=" + this.savePaymentMethod + ", savePaymentInstrument=" + this.savePaymentInstrument + ", identificationRequirement=" + this.identificationRequirement + ", instrumentType=" + this.instrumentType + ", id=" + this.id + ", cardName=" + this.cardName + ", cardMask=" + this.cardMask + ", cardType=" + this.cardType + ')';
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0014HÆ\u0003J}\u00104\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0011\u001a\u00020\u00128\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000b\u001a\u00020\f8\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006;"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney$PaymentInstrumentYooMoneyWallet;", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentYooMoney;", "paymentMethodType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "confirmationTypes", "", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/ConfirmationType;", "charge", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "fee", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "savePaymentMethod", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "savePaymentInstrument", "", "identificationRequirement", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;", "instrumentType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/InstrumentType;", "id", "", "balance", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Ljava/util/List;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;ZLru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/InstrumentType;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;)V", "getBalance", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "getCharge", "getConfirmationTypes", "()Ljava/util/List;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "getId", "()Ljava/lang/String;", "getIdentificationRequirement", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/IdentificationRequirement;", "getInstrumentType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/InstrumentType;", "getPaymentMethodType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "getSavePaymentInstrument", "()Z", "getSavePaymentMethod", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/SavePaymentMethod;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class PaymentInstrumentYooMoneyWallet extends PaymentInstrumentYooMoney {

        @Nullable
        private final Amount balance;

        @NotNull
        private final Amount charge;

        @Nullable
        private final List<ConfirmationType> confirmationTypes;

        @Nullable
        private final Fee fee;

        @Nullable
        private final String id;

        @Nullable
        private final IdentificationRequirement identificationRequirement;

        @NotNull
        private final InstrumentType instrumentType;

        @NotNull
        private final PaymentMethodTypeNetwork paymentMethodType;
        private final boolean savePaymentInstrument;

        @NotNull
        private final SavePaymentMethod savePaymentMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PaymentInstrumentYooMoneyWallet(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> list, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("save_payment_instrument") boolean z2, @JsonProperty("identification_requirement") @Nullable IdentificationRequirement identificationRequirement, @JsonProperty("instrument_type") @NotNull InstrumentType instrumentType, @JsonProperty("id") @Nullable String str, @JsonProperty("balance") @Nullable Amount amount) {
            super(null);
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            Intrinsics.m151744j(charge, "charge");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            Intrinsics.m151744j(instrumentType, "instrumentType");
            this.paymentMethodType = paymentMethodType;
            this.confirmationTypes = list;
            this.charge = charge;
            this.fee = fee;
            this.savePaymentMethod = savePaymentMethod;
            this.savePaymentInstrument = z2;
            this.identificationRequirement = identificationRequirement;
            this.instrumentType = instrumentType;
            this.id = str;
            this.balance = amount;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentMethodTypeNetwork getPaymentMethodType() {
            return this.paymentMethodType;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Amount getBalance() {
            return this.balance;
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
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final InstrumentType getInstrumentType() {
            return this.instrumentType;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final PaymentInstrumentYooMoneyWallet copy(@JsonProperty("payment_method_type") @NotNull PaymentMethodTypeNetwork paymentMethodType, @JsonProperty("confirmation_types") @Nullable List<? extends ConfirmationType> confirmationTypes, @JsonProperty("charge") @NotNull Amount charge, @JsonProperty("fee") @Nullable Fee fee, @JsonProperty("save_payment_method") @NotNull SavePaymentMethod savePaymentMethod, @JsonProperty("save_payment_instrument") boolean savePaymentInstrument, @JsonProperty("identification_requirement") @Nullable IdentificationRequirement identificationRequirement, @JsonProperty("instrument_type") @NotNull InstrumentType instrumentType, @JsonProperty("id") @Nullable String id, @JsonProperty("balance") @Nullable Amount balance) {
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            Intrinsics.m151744j(charge, "charge");
            Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
            Intrinsics.m151744j(instrumentType, "instrumentType");
            return new PaymentInstrumentYooMoneyWallet(paymentMethodType, confirmationTypes, charge, fee, savePaymentMethod, savePaymentInstrument, identificationRequirement, instrumentType, id, balance);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentInstrumentYooMoneyWallet)) {
                return false;
            }
            PaymentInstrumentYooMoneyWallet paymentInstrumentYooMoneyWallet = (PaymentInstrumentYooMoneyWallet) other;
            return this.paymentMethodType == paymentInstrumentYooMoneyWallet.paymentMethodType && Intrinsics.m151739e(this.confirmationTypes, paymentInstrumentYooMoneyWallet.confirmationTypes) && Intrinsics.m151739e(this.charge, paymentInstrumentYooMoneyWallet.charge) && Intrinsics.m151739e(this.fee, paymentInstrumentYooMoneyWallet.fee) && this.savePaymentMethod == paymentInstrumentYooMoneyWallet.savePaymentMethod && this.savePaymentInstrument == paymentInstrumentYooMoneyWallet.savePaymentInstrument && this.identificationRequirement == paymentInstrumentYooMoneyWallet.identificationRequirement && this.instrumentType == paymentInstrumentYooMoneyWallet.instrumentType && Intrinsics.m151739e(this.id, paymentInstrumentYooMoneyWallet.id) && Intrinsics.m151739e(this.balance, paymentInstrumentYooMoneyWallet.balance);
        }

        @Nullable
        public final Amount getBalance() {
            return this.balance;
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

        @Nullable
        public final Fee getFee() {
            return this.fee;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @JsonProperty("identification_requirement")
        @Nullable
        public final IdentificationRequirement getIdentificationRequirement() {
            return this.identificationRequirement;
        }

        @JsonProperty("instrument_type")
        @NotNull
        public final InstrumentType getInstrumentType() {
            return this.instrumentType;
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
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v24 */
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
            int iHashCode4 = (this.instrumentType.hashCode() + ((i3 + (identificationRequirement == null ? 0 : identificationRequirement.hashCode())) * 31)) * 31;
            String str = this.id;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            Amount amount = this.balance;
            return iHashCode5 + (amount != null ? amount.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PaymentInstrumentYooMoneyWallet(paymentMethodType=" + this.paymentMethodType + ", confirmationTypes=" + this.confirmationTypes + ", charge=" + this.charge + ", fee=" + this.fee + ", savePaymentMethod=" + this.savePaymentMethod + ", savePaymentInstrument=" + this.savePaymentInstrument + ", identificationRequirement=" + this.identificationRequirement + ", instrumentType=" + this.instrumentType + ", id=" + this.id + ", balance=" + this.balance + ')';
        }
    }

    private PaymentInstrumentYooMoney() {
        super(null);
    }

    public /* synthetic */ PaymentInstrumentYooMoney(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
