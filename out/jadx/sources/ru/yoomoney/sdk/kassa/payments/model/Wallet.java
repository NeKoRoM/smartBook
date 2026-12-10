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
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: loaded from: classes12.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0081\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u000e\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b?\u0010@J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÆ\u0003J}\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u000eHÆ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010#\u001a\u00020\u0004HÖ\u0001J\u0019\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010,\u001a\u0004\b5\u0010.R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b6\u00104R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\b7\u00104R\u001a\u0010\u001b\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u00108\u001a\u0004\b9\u0010:R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u001d\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u00108\u001a\u0004\b>\u0010:¨\u0006A"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/model/Wallet;", "Lru/yoomoney/sdk/kassa/payments/model/v0;", "", "toString", "", "component1", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "component2", "Lru/yoomoney/sdk/kassa/payments/model/p;", "component3", "component4", "component5", "component6", "component7", "", "component8", "", "Lru/yoomoney/sdk/kassa/payments/model/ConfirmationType;", "component9", "component10", "id", "charge", "fee", "walletId", "balance", "icon", "title", "savePaymentMethodAllowed", "confirmationTypes", "savePaymentInstrument", "copy", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "I", "getId", "()I", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "Lru/yoomoney/sdk/kassa/payments/model/p;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/model/p;", "Ljava/lang/String;", "getWalletId", "()Ljava/lang/String;", "getBalance", "getIcon", "getTitle", "Z", "getSavePaymentMethodAllowed", "()Z", "Ljava/util/List;", "getConfirmationTypes", "()Ljava/util/List;", "getSavePaymentInstrument", "<init>", "(ILru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Lru/yoomoney/sdk/kassa/payments/model/p;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SuppressLint({"ParcelCreator"})
public final /* data */ class Wallet extends AbstractC27418v0 {

    @NotNull
    public static final Parcelable.Creator<Wallet> CREATOR = new C27365a();

    @Nullable
    private final Amount balance;

    @NotNull
    private final Amount charge;

    @NotNull
    private final List<ConfirmationType> confirmationTypes;

    @Nullable
    private final C27405p fee;

    @Nullable
    private final String icon;
    private final int id;
    private final boolean savePaymentInstrument;
    private final boolean savePaymentMethodAllowed;

    @Nullable
    private final String title;

    @Nullable
    private final String walletId;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.Wallet$a */
    public static final class C27365a implements Parcelable.Creator<Wallet> {
        @Override // android.os.Parcelable.Creator
        public final Wallet createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            Parcelable.Creator<Amount> creator = Amount.CREATOR;
            Amount amountCreateFromParcel = creator.createFromParcel(parcel);
            C27405p c27405pCreateFromParcel = parcel.readInt() == 0 ? null : C27405p.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            Amount amountCreateFromParcel2 = parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null;
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList.add(ConfirmationType.valueOf(parcel.readString()));
            }
            return new Wallet(i3, amountCreateFromParcel, c27405pCreateFromParcel, string, amountCreateFromParcel2, string2, string3, z2, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Wallet[] newArray(int i3) {
            return new Wallet[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Wallet(int i3, @NotNull Amount charge, @Nullable C27405p c27405p, @Nullable String str, @Nullable Amount amount, @Nullable String str2, @Nullable String str3, boolean z2, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean z3) {
        super(null);
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        this.id = i3;
        this.charge = charge;
        this.fee = c27405p;
        this.walletId = str;
        this.balance = amount;
        this.icon = str2;
        this.title = str3;
        this.savePaymentMethodAllowed = z2;
        this.confirmationTypes = confirmationTypes;
        this.savePaymentInstrument = z3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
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
    public final String getWalletId() {
        return this.walletId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Amount getBalance() {
        return this.balance;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSavePaymentMethodAllowed() {
        return this.savePaymentMethodAllowed;
    }

    @NotNull
    public final List<ConfirmationType> component9() {
        return this.confirmationTypes;
    }

    @NotNull
    public final Wallet copy(int id, @NotNull Amount charge, @Nullable C27405p fee, @Nullable String walletId, @Nullable Amount balance, @Nullable String icon, @Nullable String title, boolean savePaymentMethodAllowed, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean savePaymentInstrument) {
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        return new Wallet(id, charge, fee, walletId, balance, icon, title, savePaymentMethodAllowed, confirmationTypes, savePaymentInstrument);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Wallet)) {
            return false;
        }
        Wallet wallet = (Wallet) other;
        return this.id == wallet.id && Intrinsics.m151739e(this.charge, wallet.charge) && Intrinsics.m151739e(this.fee, wallet.fee) && Intrinsics.m151739e(this.walletId, wallet.walletId) && Intrinsics.m151739e(this.balance, wallet.balance) && Intrinsics.m151739e(this.icon, wallet.icon) && Intrinsics.m151739e(this.title, wallet.title) && this.savePaymentMethodAllowed == wallet.savePaymentMethodAllowed && Intrinsics.m151739e(this.confirmationTypes, wallet.confirmationTypes) && this.savePaymentInstrument == wallet.savePaymentInstrument;
    }

    @Nullable
    public final Amount getBalance() {
        return this.balance;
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

    @Override // ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0
    @Nullable
    public C27405p getFee() {
        return this.fee;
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

    @Nullable
    public final String getWalletId() {
        return this.walletId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = (this.charge.hashCode() + (this.id * 31)) * 31;
        C27405p c27405p = this.fee;
        int iHashCode2 = (iHashCode + (c27405p == null ? 0 : c27405p.hashCode())) * 31;
        String str = this.walletId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Amount amount = this.balance;
        int iHashCode4 = (iHashCode3 + (amount == null ? 0 : amount.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z2 = this.savePaymentMethodAllowed;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iHashCode7 = (this.confirmationTypes.hashCode() + ((iHashCode6 + r2) * 31)) * 31;
        boolean z3 = this.savePaymentInstrument;
        return iHashCode7 + (z3 ? 1 : z3);
    }

    @NotNull
    public String toString() {
        return "Wallet(id=" + getId() + ", charge=" + getCharge() + ", fee=" + getFee() + ", walletId=****, balance=" + this.balance + ", icon=" + getIcon() + ", title=" + getTitle() + ", savePaymentMethodAllowed=" + getSavePaymentMethodAllowed() + ", confirmationTypes=" + getConfirmationTypes() + ", savePaymentInstrument=" + getSavePaymentInstrument() + "})";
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
        parcel.writeString(this.walletId);
        Amount amount = this.balance;
        if (amount == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            amount.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.icon);
        parcel.writeString(this.title);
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
