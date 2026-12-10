package ru.yoomoney.sdk.kassa.payments.model;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes9.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b \b\u0081\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0011\u0012\u0006\u0010$\u001a\u00020\u0013\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\bN\u0010OJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0013HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÆ\u0003J£\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u00132\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010&\u001a\u00020\u0013HÆ\u0001J\t\u0010(\u001a\u00020\u0004HÖ\u0001J\u0013\u0010+\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010,\u001a\u00020\u0004HÖ\u0001J\u0019\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u001a\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b6\u00107R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010;\u001a\u0004\b>\u0010=R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010;\u001a\u0004\b?\u0010=R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010;\u001a\u0004\b@\u0010=R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010;\u001a\u0004\bA\u0010=R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010;\u001a\u0004\bB\u0010=R\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010;\u001a\u0004\bC\u0010=R\u0017\u0010#\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b#\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010$\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010G\u001a\u0004\bH\u0010IR \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010&\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010G\u001a\u0004\bM\u0010I¨\u0006P"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/model/PaymentIdCscConfirmation;", "Lru/yoomoney/sdk/kassa/payments/model/a0;", "", "toString", "", "component1", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "component2", "Lru/yoomoney/sdk/kassa/payments/model/p;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "Lru/yoomoney/sdk/kassa/payments/model/g;", "component11", "", "component12", "", "Lru/yoomoney/sdk/kassa/payments/model/ConfirmationType;", "component13", "component14", "id", "charge", "fee", "icon", "title", "paymentMethodId", "first", "last", BankCardViewKt.EXTRA_EXPIRY_YEAR, BankCardViewKt.EXTRA_EXPIRY_MONTH, "brand", "savePaymentMethodAllowed", "confirmationTypes", "savePaymentInstrument", "copy", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "I", "getId", "()I", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "Lru/yoomoney/sdk/kassa/payments/model/p;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/model/p;", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getTitle", "getPaymentMethodId", "getFirst", "getLast", "getExpiryYear", "getExpiryMonth", "Lru/yoomoney/sdk/kassa/payments/model/g;", "getBrand", "()Lru/yoomoney/sdk/kassa/payments/model/g;", "Z", "getSavePaymentMethodAllowed", "()Z", "Ljava/util/List;", "getConfirmationTypes", "()Ljava/util/List;", "getSavePaymentInstrument", "<init>", "(ILru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Lru/yoomoney/sdk/kassa/payments/model/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/model/g;ZLjava/util/List;Z)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SuppressLint({"ParcelCreator"})
public final /* data */ class PaymentIdCscConfirmation extends AbstractC27367a0 {

    @NotNull
    public static final Parcelable.Creator<PaymentIdCscConfirmation> CREATOR = new C27362a();

    @NotNull
    private final EnumC27378g brand;

    @NotNull
    private final Amount charge;

    @NotNull
    private final List<ConfirmationType> confirmationTypes;

    @NotNull
    private final String expiryMonth;

    @NotNull
    private final String expiryYear;

    @Nullable
    private final C27405p fee;

    @Nullable
    private final String first;

    @Nullable
    private final String icon;
    private final int id;

    @NotNull
    private final String last;

    @NotNull
    private final String paymentMethodId;
    private final boolean savePaymentInstrument;
    private final boolean savePaymentMethodAllowed;

    @Nullable
    private final String title;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C27362a implements Parcelable.Creator<PaymentIdCscConfirmation> {
        @Override // android.os.Parcelable.Creator
        public final PaymentIdCscConfirmation createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            Amount amountCreateFromParcel = Amount.CREATOR.createFromParcel(parcel);
            C27405p c27405pCreateFromParcel = parcel.readInt() == 0 ? null : C27405p.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            EnumC27378g enumC27378gValueOf = EnumC27378g.valueOf(parcel.readString());
            boolean z2 = parcel.readInt() != 0;
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList.add(ConfirmationType.valueOf(parcel.readString()));
            }
            return new PaymentIdCscConfirmation(i3, amountCreateFromParcel, c27405pCreateFromParcel, string, string2, string3, string4, string5, string6, string7, enumC27378gValueOf, z2, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final PaymentIdCscConfirmation[] newArray(int i3) {
            return new PaymentIdCscConfirmation[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PaymentIdCscConfirmation(int i3, @NotNull Amount charge, @Nullable C27405p c27405p, @Nullable String str, @Nullable String str2, @NotNull String paymentMethodId, @Nullable String str3, @NotNull String last, @NotNull String expiryYear, @NotNull String expiryMonth, @NotNull EnumC27378g brand, boolean z2, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean z3) {
        super(null);
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(paymentMethodId, "paymentMethodId");
        Intrinsics.m151744j(last, "last");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(brand, "brand");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        this.id = i3;
        this.charge = charge;
        this.fee = c27405p;
        this.icon = str;
        this.title = str2;
        this.paymentMethodId = paymentMethodId;
        this.first = str3;
        this.last = last;
        this.expiryYear = expiryYear;
        this.expiryMonth = expiryMonth;
        this.brand = brand;
        this.savePaymentMethodAllowed = z2;
        this.confirmationTypes = confirmationTypes;
        this.savePaymentInstrument = z3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final EnumC27378g getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getSavePaymentMethodAllowed() {
        return this.savePaymentMethodAllowed;
    }

    @NotNull
    public final List<ConfirmationType> component13() {
        return this.confirmationTypes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Amount getCharge() {
        return this.charge;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final C27405p getFee() {
        return this.fee;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFirst() {
        return this.first;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLast() {
        return this.last;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExpiryYear() {
        return this.expiryYear;
    }

    @NotNull
    public final PaymentIdCscConfirmation copy(int id, @NotNull Amount charge, @Nullable C27405p fee, @Nullable String icon, @Nullable String title, @NotNull String paymentMethodId, @Nullable String first, @NotNull String last, @NotNull String expiryYear, @NotNull String expiryMonth, @NotNull EnumC27378g brand, boolean savePaymentMethodAllowed, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean savePaymentInstrument) {
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(paymentMethodId, "paymentMethodId");
        Intrinsics.m151744j(last, "last");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(brand, "brand");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        return new PaymentIdCscConfirmation(id, charge, fee, icon, title, paymentMethodId, first, last, expiryYear, expiryMonth, brand, savePaymentMethodAllowed, confirmationTypes, savePaymentInstrument);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentIdCscConfirmation)) {
            return false;
        }
        PaymentIdCscConfirmation paymentIdCscConfirmation = (PaymentIdCscConfirmation) other;
        return this.id == paymentIdCscConfirmation.id && Intrinsics.m151739e(this.charge, paymentIdCscConfirmation.charge) && Intrinsics.m151739e(this.fee, paymentIdCscConfirmation.fee) && Intrinsics.m151739e(this.icon, paymentIdCscConfirmation.icon) && Intrinsics.m151739e(this.title, paymentIdCscConfirmation.title) && Intrinsics.m151739e(this.paymentMethodId, paymentIdCscConfirmation.paymentMethodId) && Intrinsics.m151739e(this.first, paymentIdCscConfirmation.first) && Intrinsics.m151739e(this.last, paymentIdCscConfirmation.last) && Intrinsics.m151739e(this.expiryYear, paymentIdCscConfirmation.expiryYear) && Intrinsics.m151739e(this.expiryMonth, paymentIdCscConfirmation.expiryMonth) && this.brand == paymentIdCscConfirmation.brand && this.savePaymentMethodAllowed == paymentIdCscConfirmation.savePaymentMethodAllowed && Intrinsics.m151739e(this.confirmationTypes, paymentIdCscConfirmation.confirmationTypes) && this.savePaymentInstrument == paymentIdCscConfirmation.savePaymentInstrument;
    }

    @NotNull
    public final EnumC27378g getBrand() {
        return this.brand;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    @NotNull
    public Amount getCharge() {
        return this.charge;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    @NotNull
    public List<ConfirmationType> getConfirmationTypes() {
        return this.confirmationTypes;
    }

    @NotNull
    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    @NotNull
    public final String getExpiryYear() {
        return this.expiryYear;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    @Nullable
    public C27405p getFee() {
        return this.fee;
    }

    @Nullable
    public final String getFirst() {
        return this.first;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    @Nullable
    public String getIcon() {
        return this.icon;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    public int getId() {
        return this.id;
    }

    @NotNull
    public final String getLast() {
        return this.last;
    }

    @NotNull
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    public boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    public boolean getSavePaymentMethodAllowed() {
        return this.savePaymentMethodAllowed;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    @Nullable
    public String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iHashCode = (this.charge.hashCode() + (this.id * 31)) * 31;
        C27405p c27405p = this.fee;
        int iHashCode2 = (iHashCode + (c27405p == null ? 0 : c27405p.hashCode())) * 31;
        String str = this.icon;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iM149a = C0229w3.m149a(this.paymentMethodId, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.first;
        int iHashCode4 = (this.brand.hashCode() + C0229w3.m149a(this.expiryMonth, C0229w3.m149a(this.expiryYear, C0229w3.m149a(this.last, (iM149a + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31)) * 31;
        boolean z2 = this.savePaymentMethodAllowed;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iHashCode5 = (this.confirmationTypes.hashCode() + ((iHashCode4 + r2) * 31)) * 31;
        boolean z3 = this.savePaymentInstrument;
        return iHashCode5 + (z3 ? 1 : z3);
    }

    @NotNull
    public String toString() {
        return "PaymentIdCscConfirmation(id=" + getId() + ", charge=" + getCharge() + ", fee=" + getFee() + ", icon=" + getIcon() + ",title=" + getTitle() + ",paymentMethodId=" + this.paymentMethodId + ",first=******, last=" + this.last + ", brand=" + this.brand + ",savePaymentMethodAllowed=" + getSavePaymentMethodAllowed() + ", confirmationTypes=" + getConfirmationTypes() + ", savePaymentInstrument=" + getSavePaymentInstrument() + "})";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.id);
        this.charge.writeToParcel(parcel, flags);
        C27405p c27405p = this.fee;
        if (c27405p == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            c27405p.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.icon);
        parcel.writeString(this.title);
        parcel.writeString(this.paymentMethodId);
        parcel.writeString(this.first);
        parcel.writeString(this.last);
        parcel.writeString(this.expiryYear);
        parcel.writeString(this.expiryMonth);
        parcel.writeString(this.brand.name());
        parcel.writeInt(this.savePaymentMethodAllowed ? 1 : 0);
        List<ConfirmationType> list = this.confirmationTypes;
        parcel.writeInt(list.size());
        Iterator<ConfirmationType> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next().name());
        }
        parcel.writeInt(this.savePaymentInstrument ? 1 : 0);
    }
}
