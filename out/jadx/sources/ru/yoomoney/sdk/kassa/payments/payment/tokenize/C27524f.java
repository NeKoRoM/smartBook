package ru.yoomoney.sdk.kassa.payments.payment.tokenize;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.f */
/* JADX INFO: loaded from: classes8.dex */
@Parcelize
public final class C27524f extends AbstractC27521c {

    @NotNull
    public static final Parcelable.Creator<C27524f> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final int f193175b;

    /* JADX INFO: renamed from: c */
    public final boolean f193176c;

    /* JADX INFO: renamed from: d */
    public final boolean f193177d;

    /* JADX INFO: renamed from: f */
    public final AbstractC27384j f193178f;

    /* JADX INFO: renamed from: g */
    public final AbstractC27369b0 f193179g;

    /* JADX INFO: renamed from: h */
    public final boolean f193180h;

    /* JADX INFO: renamed from: i */
    public final C27421y f193181i;

    /* JADX INFO: renamed from: j */
    public final String f193182j;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.f$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a implements Parcelable.Creator<C27524f> {
        @Override // android.os.Parcelable.Creator
        public final C27524f createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27524f(parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, (AbstractC27384j) parcel.readParcelable(C27524f.class.getClassLoader()), (AbstractC27369b0) parcel.readParcelable(C27524f.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() == 0 ? null : C27421y.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27524f[] newArray(int i3) {
            return new C27524f[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27524f(int i3, boolean z2, boolean z3, AbstractC27384j confirmation, AbstractC27369b0 abstractC27369b0, boolean z4, C27421y c27421y, String str) {
        super(0);
        Intrinsics.m151744j(confirmation, "confirmation");
        this.f193175b = i3;
        this.f193176c = z2;
        this.f193177d = z3;
        this.f193178f = confirmation;
        this.f193179g = abstractC27369b0;
        this.f193180h = z4;
        this.f193181i = c27421y;
        this.f193182j = str;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c
    /* JADX INFO: renamed from: c */
    public final boolean mo167078c() {
        return this.f193180h;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c
    /* JADX INFO: renamed from: d */
    public final C27421y mo167079d() {
        return this.f193181i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c
    /* JADX INFO: renamed from: e */
    public final int mo167080e() {
        return this.f193175b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27524f)) {
            return false;
        }
        C27524f c27524f = (C27524f) obj;
        return this.f193175b == c27524f.f193175b && this.f193176c == c27524f.f193176c && this.f193177d == c27524f.f193177d && Intrinsics.m151739e(this.f193178f, c27524f.f193178f) && Intrinsics.m151739e(this.f193179g, c27524f.f193179g) && this.f193180h == c27524f.f193180h && Intrinsics.m151739e(this.f193181i, c27524f.f193181i) && Intrinsics.m151739e(this.f193182j, c27524f.f193182j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int i3 = this.f193175b * 31;
        boolean z2 = this.f193176c;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i4 = (i3 + r2) * 31;
        boolean z3 = this.f193177d;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int iHashCode = (this.f193178f.hashCode() + ((i4 + r3) * 31)) * 31;
        AbstractC27369b0 abstractC27369b0 = this.f193179g;
        int iHashCode2 = (iHashCode + (abstractC27369b0 == null ? 0 : abstractC27369b0.hashCode())) * 31;
        boolean z4 = this.f193180h;
        int i5 = (iHashCode2 + (z4 ? 1 : z4)) * 31;
        C27421y c27421y = this.f193181i;
        int iHashCode3 = (i5 + (c27421y == null ? 0 : c27421y.hashCode())) * 31;
        String str = this.f193182j;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenizePaymentOptionInputModel(paymentOptionId=");
        sb.append(this.f193175b);
        sb.append(", savePaymentMethod=");
        sb.append(this.f193176c);
        sb.append(", savePaymentInstrument=");
        sb.append(this.f193177d);
        sb.append(", confirmation=");
        sb.append(this.f193178f);
        sb.append(", paymentOptionInfo=");
        sb.append(this.f193179g);
        sb.append(", allowWalletLinking=");
        sb.append(this.f193180h);
        sb.append(", instrumentBankCard=");
        sb.append(this.f193181i);
        sb.append(", csc=");
        return C0245y.m153a(sb, this.f193182j, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeInt(this.f193175b);
        out.writeInt(this.f193176c ? 1 : 0);
        out.writeInt(this.f193177d ? 1 : 0);
        out.writeParcelable(this.f193178f, i3);
        out.writeParcelable(this.f193179g, i3);
        out.writeInt(this.f193180h ? 1 : 0);
        C27421y c27421y = this.f193181i;
        if (c27421y == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            c27421y.writeToParcel(out, i3);
        }
        out.writeString(this.f193182j);
    }
}
