package ru.yoomoney.sdk.kassa.payments.payment.tokenize;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.d */
/* JADX INFO: loaded from: classes14.dex */
@Parcelize
public final class C27522d extends AbstractC27521c {

    @NotNull
    public static final Parcelable.Creator<C27522d> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final int f193166b;

    /* JADX INFO: renamed from: c */
    public final boolean f193167c;

    /* JADX INFO: renamed from: d */
    public final C27421y f193168d;

    /* JADX INFO: renamed from: f */
    public final boolean f193169f;

    /* JADX INFO: renamed from: g */
    public final AbstractC27384j f193170g;

    /* JADX INFO: renamed from: h */
    public final String f193171h;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.d$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a implements Parcelable.Creator<C27522d> {
        @Override // android.os.Parcelable.Creator
        public final C27522d createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27522d(parcel.readInt(), parcel.readInt() != 0, C27421y.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, (AbstractC27384j) parcel.readParcelable(C27522d.class.getClassLoader()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27522d[] newArray(int i3) {
            return new C27522d[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27522d(int i3, boolean z2, C27421y instrumentBankCard, boolean z3, AbstractC27384j confirmation, String str) {
        super(0);
        Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
        Intrinsics.m151744j(confirmation, "confirmation");
        this.f193166b = i3;
        this.f193167c = z2;
        this.f193168d = instrumentBankCard;
        this.f193169f = z3;
        this.f193170g = confirmation;
        this.f193171h = str;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c
    /* JADX INFO: renamed from: c */
    public final boolean mo167078c() {
        return this.f193169f;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c
    /* JADX INFO: renamed from: d */
    public final C27421y mo167079d() {
        return this.f193168d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c
    /* JADX INFO: renamed from: e */
    public final int mo167080e() {
        return this.f193166b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27522d)) {
            return false;
        }
        C27522d c27522d = (C27522d) obj;
        return this.f193166b == c27522d.f193166b && this.f193167c == c27522d.f193167c && Intrinsics.m151739e(this.f193168d, c27522d.f193168d) && this.f193169f == c27522d.f193169f && Intrinsics.m151739e(this.f193170g, c27522d.f193170g) && Intrinsics.m151739e(this.f193171h, c27522d.f193171h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int i3 = this.f193166b * 31;
        boolean z2 = this.f193167c;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iHashCode = (this.f193168d.hashCode() + ((i3 + r2) * 31)) * 31;
        boolean z3 = this.f193169f;
        int iHashCode2 = (this.f193170g.hashCode() + ((iHashCode + (z3 ? 1 : z3)) * 31)) * 31;
        String str = this.f193171h;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenizeInstrumentInputModel(paymentOptionId=");
        sb.append(this.f193166b);
        sb.append(", savePaymentMethod=");
        sb.append(this.f193167c);
        sb.append(", instrumentBankCard=");
        sb.append(this.f193168d);
        sb.append(", allowWalletLinking=");
        sb.append(this.f193169f);
        sb.append(", confirmation=");
        sb.append(this.f193170g);
        sb.append(", csc=");
        return C0245y.m153a(sb, this.f193171h, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeInt(this.f193166b);
        out.writeInt(this.f193167c ? 1 : 0);
        this.f193168d.writeToParcel(out, i3);
        out.writeInt(this.f193169f ? 1 : 0);
        out.writeParcelable(this.f193170g, i3);
        out.writeString(this.f193171h);
    }
}
