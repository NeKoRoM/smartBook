package ru.yoomoney.sdk.kassa.payments.model;

import android.annotation.SuppressLint;
import android.content.Context;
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
import p000a.C0225w;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b>\u0010?J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003Je\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001a\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u0004HÆ\u0001J\t\u0010\u001e\u001a\u00020\rHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\u0019\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0015\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0016\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b5\u00104R\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\b7\u00108R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u001c\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u00106\u001a\u0004\b<\u00108R\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b=\u00108¨\u0006@"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/model/SberBank;", "Lru/yoomoney/sdk/kassa/payments/model/a0;", "Landroid/content/Context;", "context", "", "isSberAppAvailable", "canPayWithSberPay", "", "component1", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "component2", "Lru/yoomoney/sdk/kassa/payments/model/p;", "component3", "", "component4", "component5", "component6", "", "Lru/yoomoney/sdk/kassa/payments/model/ConfirmationType;", "component7", "component8", "id", "charge", "fee", "icon", "title", "savePaymentMethodAllowed", "confirmationTypes", "savePaymentInstrument", "copy", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "I", "getId", "()I", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "Lru/yoomoney/sdk/kassa/payments/model/p;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/model/p;", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getTitle", "Z", "getSavePaymentMethodAllowed", "()Z", "Ljava/util/List;", "getConfirmationTypes", "()Ljava/util/List;", "getSavePaymentInstrument", "isSberPayAllowed", "<init>", "(ILru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Lru/yoomoney/sdk/kassa/payments/model/p;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SuppressLint({"ParcelCreator"})
public final /* data */ class SberBank extends AbstractC27367a0 {

    @NotNull
    public static final Parcelable.Creator<SberBank> CREATOR = new C27364a();

    @NotNull
    private final Amount charge;

    @NotNull
    private final List<ConfirmationType> confirmationTypes;

    @Nullable
    private final C27405p fee;

    @Nullable
    private final String icon;
    private final int id;
    private final boolean isSberPayAllowed;
    private final boolean savePaymentInstrument;
    private final boolean savePaymentMethodAllowed;

    @Nullable
    private final String title;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.SberBank$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C27364a implements Parcelable.Creator<SberBank> {
        @Override // android.os.Parcelable.Creator
        public final SberBank createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            Amount amountCreateFromParcel = Amount.CREATOR.createFromParcel(parcel);
            C27405p c27405pCreateFromParcel = parcel.readInt() == 0 ? null : C27405p.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList.add(ConfirmationType.valueOf(parcel.readString()));
            }
            return new SberBank(i3, amountCreateFromParcel, c27405pCreateFromParcel, string, string2, z2, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final SberBank[] newArray(int i3) {
            return new SberBank[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SberBank(int i3, @NotNull Amount charge, @Nullable C27405p c27405p, @Nullable String str, @Nullable String str2, boolean z2, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean z3) {
        super(null);
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        this.id = i3;
        this.charge = charge;
        this.fee = c27405p;
        this.icon = str;
        this.title = str2;
        this.savePaymentMethodAllowed = z2;
        this.confirmationTypes = confirmationTypes;
        this.savePaymentInstrument = z3;
        this.isSberPayAllowed = getConfirmationTypes().contains(ConfirmationType.MOBILE_APPLICATION);
    }

    public final boolean canPayWithSberPay(@NotNull Context context, boolean isSberAppAvailable) {
        Intrinsics.m151744j(context, "context");
        if (this.isSberPayAllowed && isSberAppAvailable) {
            String string = context.getResources().getString(R.string.f191466C);
            Intrinsics.m151743i(string, "context.resources.getStr…g(R.string.ym_app_scheme)");
            if (string.length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSavePaymentMethodAllowed() {
        return this.savePaymentMethodAllowed;
    }

    @NotNull
    public final List<ConfirmationType> component7() {
        return this.confirmationTypes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @NotNull
    public final SberBank copy(int id, @NotNull Amount charge, @Nullable C27405p fee, @Nullable String icon, @Nullable String title, boolean savePaymentMethodAllowed, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean savePaymentInstrument) {
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        return new SberBank(id, charge, fee, icon, title, savePaymentMethodAllowed, confirmationTypes, savePaymentInstrument);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SberBank)) {
            return false;
        }
        SberBank sberBank = (SberBank) other;
        return this.id == sberBank.id && Intrinsics.m151739e(this.charge, sberBank.charge) && Intrinsics.m151739e(this.fee, sberBank.fee) && Intrinsics.m151739e(this.icon, sberBank.icon) && Intrinsics.m151739e(this.title, sberBank.title) && this.savePaymentMethodAllowed == sberBank.savePaymentMethodAllowed && Intrinsics.m151739e(this.confirmationTypes, sberBank.confirmationTypes) && this.savePaymentInstrument == sberBank.savePaymentInstrument;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = (this.charge.hashCode() + (this.id * 31)) * 31;
        C27405p c27405p = this.fee;
        int iHashCode2 = (iHashCode + (c27405p == null ? 0 : c27405p.hashCode())) * 31;
        String str = this.icon;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z2 = this.savePaymentMethodAllowed;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iHashCode5 = (this.confirmationTypes.hashCode() + ((iHashCode4 + r2) * 31)) * 31;
        boolean z3 = this.savePaymentInstrument;
        return iHashCode5 + (z3 ? 1 : z3);
    }

    /* JADX INFO: renamed from: isSberPayAllowed, reason: from getter */
    public final boolean getIsSberPayAllowed() {
        return this.isSberPayAllowed;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SberBank(id=");
        sb.append(this.id);
        sb.append(", charge=");
        sb.append(this.charge);
        sb.append(", fee=");
        sb.append(this.fee);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", savePaymentMethodAllowed=");
        sb.append(this.savePaymentMethodAllowed);
        sb.append(", confirmationTypes=");
        sb.append(this.confirmationTypes);
        sb.append(", savePaymentInstrument=");
        return C0225w.m145a(sb, this.savePaymentInstrument, ')');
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
