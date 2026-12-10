package ru.yoomoney.sdk.kassa.payments.model;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: loaded from: classes10.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u001c\u001a\u00020\b\u0012\u0006\u0010\u001d\u001a\u00020\f\u0012\u0006\u0010\u001e\u001a\u00020\b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010 \u001a\u00020\u0010\u0012\u0006\u0010!\u001a\u00020\u0010\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\bJ\u0010KJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\bHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0010HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0010HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0010HÆ\u0003J\u0099\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010 \u001a\u00020\u00102\b\b\u0002\u0010!\u001a\u00020\u00102\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010#\u001a\u00020\u0010HÆ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001J\t\u0010&\u001a\u00020\u0002HÖ\u0001J\u0013\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010*\u001a\u00020\u0002HÖ\u0001J\u0019\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0002HÖ\u0001R\u001a\u0010\u0017\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0018\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u00109\u001a\u0004\b<\u0010;R\u0017\u0010\u001c\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u00109\u001a\u0004\b=\u0010;R\u0017\u0010\u001d\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u001e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u00109\u001a\u0004\bA\u0010;R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u00109\u001a\u0004\bB\u0010;R\u0017\u0010 \u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b \u0010C\u001a\u0004\b \u0010DR\u001a\u0010!\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010C\u001a\u0004\bE\u0010DR \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010#\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010C\u001a\u0004\bI\u0010D¨\u0006L"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/model/LinkedCard;", "Lru/yoomoney/sdk/kassa/payments/model/v0;", "", "component1", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "component2", "Lru/yoomoney/sdk/kassa/payments/model/p;", "component3", "", "component4", "component5", "component6", "Lru/yoomoney/sdk/kassa/payments/model/g;", "component7", "component8", "component9", "", "component10", "component11", "", "Lru/yoomoney/sdk/kassa/payments/model/ConfirmationType;", "component12", "component13", "id", "charge", "fee", "icon", "title", "cardId", "brand", "pan", "name", "isLinkedToWallet", "savePaymentMethodAllowed", "confirmationTypes", "savePaymentInstrument", "copy", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "I", "getId", "()I", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "getCharge", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "Lru/yoomoney/sdk/kassa/payments/model/p;", "getFee", "()Lru/yoomoney/sdk/kassa/payments/model/p;", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getTitle", "getCardId", "Lru/yoomoney/sdk/kassa/payments/model/g;", "getBrand", "()Lru/yoomoney/sdk/kassa/payments/model/g;", "getPan", "getName", "Z", "()Z", "getSavePaymentMethodAllowed", "Ljava/util/List;", "getConfirmationTypes", "()Ljava/util/List;", "getSavePaymentInstrument", "<init>", "(ILru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Lru/yoomoney/sdk/kassa/payments/model/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/model/g;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Z)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SuppressLint({"ParcelCreator"})
public final /* data */ class LinkedCard extends AbstractC27418v0 {

    @NotNull
    public static final Parcelable.Creator<LinkedCard> CREATOR = new C27361a();

    @NotNull
    private final EnumC27378g brand;

    @NotNull
    private final String cardId;

    @NotNull
    private final Amount charge;

    @NotNull
    private final List<ConfirmationType> confirmationTypes;

    @Nullable
    private final C27405p fee;

    @Nullable
    private final String icon;
    private final int id;
    private final boolean isLinkedToWallet;

    @Nullable
    private final String name;

    @NotNull
    private final String pan;
    private final boolean savePaymentInstrument;
    private final boolean savePaymentMethodAllowed;

    @Nullable
    private final String title;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.LinkedCard$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C27361a implements Parcelable.Creator<LinkedCard> {
        @Override // android.os.Parcelable.Creator
        public final LinkedCard createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            Amount amountCreateFromParcel = Amount.CREATOR.createFromParcel(parcel);
            C27405p c27405pCreateFromParcel = parcel.readInt() == 0 ? null : C27405p.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            EnumC27378g enumC27378gValueOf = EnumC27378g.valueOf(parcel.readString());
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0;
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList.add(ConfirmationType.valueOf(parcel.readString()));
            }
            return new LinkedCard(i3, amountCreateFromParcel, c27405pCreateFromParcel, string, string2, string3, enumC27378gValueOf, string4, string5, z2, z3, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final LinkedCard[] newArray(int i3) {
            return new LinkedCard[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LinkedCard(int i3, @NotNull Amount charge, @Nullable C27405p c27405p, @Nullable String str, @Nullable String str2, @NotNull String cardId, @NotNull EnumC27378g brand, @NotNull String pan, @Nullable String str3, boolean z2, boolean z3, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean z4) {
        super(null);
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(brand, "brand");
        Intrinsics.m151744j(pan, "pan");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        this.id = i3;
        this.charge = charge;
        this.fee = c27405p;
        this.icon = str;
        this.title = str2;
        this.cardId = cardId;
        this.brand = brand;
        this.pan = pan;
        this.name = str3;
        this.isLinkedToWallet = z2;
        this.savePaymentMethodAllowed = z3;
        this.confirmationTypes = confirmationTypes;
        this.savePaymentInstrument = z4;
    }

    public /* synthetic */ LinkedCard(int i3, Amount amount, C27405p c27405p, String str, String str2, String str3, EnumC27378g enumC27378g, String str4, String str5, boolean z2, boolean z3, List list, boolean z4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, amount, c27405p, str, str2, str3, enumC27378g, str4, (i4 & 256) != 0 ? null : str5, (i4 & 512) != 0 ? false : z2, z3, list, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsLinkedToWallet() {
        return this.isLinkedToWallet;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSavePaymentMethodAllowed() {
        return this.savePaymentMethodAllowed;
    }

    @NotNull
    public final List<ConfirmationType> component12() {
        return this.confirmationTypes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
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
    public final String getCardId() {
        return this.cardId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final EnumC27378g getBrand() {
        return this.brand;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPan() {
        return this.pan;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final LinkedCard copy(int id, @NotNull Amount charge, @Nullable C27405p fee, @Nullable String icon, @Nullable String title, @NotNull String cardId, @NotNull EnumC27378g brand, @NotNull String pan, @Nullable String name, boolean isLinkedToWallet, boolean savePaymentMethodAllowed, @NotNull List<? extends ConfirmationType> confirmationTypes, boolean savePaymentInstrument) {
        Intrinsics.m151744j(charge, "charge");
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(brand, "brand");
        Intrinsics.m151744j(pan, "pan");
        Intrinsics.m151744j(confirmationTypes, "confirmationTypes");
        return new LinkedCard(id, charge, fee, icon, title, cardId, brand, pan, name, isLinkedToWallet, savePaymentMethodAllowed, confirmationTypes, savePaymentInstrument);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkedCard)) {
            return false;
        }
        LinkedCard linkedCard = (LinkedCard) other;
        return this.id == linkedCard.id && Intrinsics.m151739e(this.charge, linkedCard.charge) && Intrinsics.m151739e(this.fee, linkedCard.fee) && Intrinsics.m151739e(this.icon, linkedCard.icon) && Intrinsics.m151739e(this.title, linkedCard.title) && Intrinsics.m151739e(this.cardId, linkedCard.cardId) && this.brand == linkedCard.brand && Intrinsics.m151739e(this.pan, linkedCard.pan) && Intrinsics.m151739e(this.name, linkedCard.name) && this.isLinkedToWallet == linkedCard.isLinkedToWallet && this.savePaymentMethodAllowed == linkedCard.savePaymentMethodAllowed && Intrinsics.m151739e(this.confirmationTypes, linkedCard.confirmationTypes) && this.savePaymentInstrument == linkedCard.savePaymentInstrument;
    }

    @NotNull
    public final EnumC27378g getBrand() {
        return this.brand;
    }

    @NotNull
    public final String getCardId() {
        return this.cardId;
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

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPan() {
        return this.pan;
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
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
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
        int iM149a = C0229w3.m149a(this.pan, (this.brand.hashCode() + C0229w3.m149a(this.cardId, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31)) * 31, 31);
        String str3 = this.name;
        int iHashCode4 = (iM149a + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z2 = this.isLinkedToWallet;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode4 + r2) * 31;
        boolean z3 = this.savePaymentMethodAllowed;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int iHashCode5 = (this.confirmationTypes.hashCode() + ((i3 + r3) * 31)) * 31;
        boolean z4 = this.savePaymentInstrument;
        return iHashCode5 + (z4 ? 1 : z4);
    }

    public final boolean isLinkedToWallet() {
        return this.isLinkedToWallet;
    }

    @NotNull
    public String toString() {
        return "LinkedCard(id=" + this.id + ", charge=" + this.charge + ", fee=" + this.fee + ", icon=" + this.icon + ", title=" + this.title + ", cardId=" + this.cardId + ", brand=" + this.brand + ", pan=" + this.pan + ", name=" + this.name + ", isLinkedToWallet=" + this.isLinkedToWallet + ", savePaymentMethodAllowed=" + this.savePaymentMethodAllowed + ", confirmationTypes=" + this.confirmationTypes + ", savePaymentInstrument=" + this.savePaymentInstrument + ')';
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
        parcel.writeString(this.cardId);
        parcel.writeString(this.brand.name());
        parcel.writeString(this.pan);
        parcel.writeString(this.name);
        parcel.writeInt(this.isLinkedToWallet ? 1 : 0);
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
