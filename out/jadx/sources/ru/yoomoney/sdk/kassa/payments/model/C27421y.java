package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0229w3;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.y */
/* JADX INFO: loaded from: classes3.dex */
@Parcelize
public final class C27421y implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<C27421y> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192815b;

    /* JADX INFO: renamed from: c */
    public final String f192816c;

    /* JADX INFO: renamed from: d */
    public final String f192817d;

    /* JADX INFO: renamed from: f */
    public final boolean f192818f;

    /* JADX INFO: renamed from: g */
    public final EnumC27378g f192819g;

    /* JADX INFO: renamed from: h */
    public final String f192820h;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.y$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a implements Parcelable.Creator<C27421y> {
        @Override // android.os.Parcelable.Creator
        public final C27421y createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27421y(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, EnumC27378g.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final C27421y[] newArray(int i3) {
            return new C27421y[i3];
        }
    }

    public C27421y(String paymentInstrumentId, String last4, String first6, boolean z2, EnumC27378g cardType) {
        Intrinsics.m151744j(paymentInstrumentId, "paymentInstrumentId");
        Intrinsics.m151744j(last4, "last4");
        Intrinsics.m151744j(first6, "first6");
        Intrinsics.m151744j(cardType, "cardType");
        this.f192815b = paymentInstrumentId;
        this.f192816c = last4;
        this.f192817d = first6;
        this.f192818f = z2;
        this.f192819g = cardType;
        this.f192820h = first6 + "••••••" + last4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27421y)) {
            return false;
        }
        C27421y c27421y = (C27421y) obj;
        return Intrinsics.m151739e(this.f192815b, c27421y.f192815b) && Intrinsics.m151739e(this.f192816c, c27421y.f192816c) && Intrinsics.m151739e(this.f192817d, c27421y.f192817d) && this.f192818f == c27421y.f192818f && this.f192819g == c27421y.f192819g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        int iM149a = C0229w3.m149a(this.f192817d, C0229w3.m149a(this.f192816c, this.f192815b.hashCode() * 31, 31), 31);
        boolean z2 = this.f192818f;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return this.f192819g.hashCode() + ((iM149a + r2) * 31);
    }

    public final String toString() {
        return "PaymentInstrumentBankCard(paymentInstrumentId=" + this.f192815b + ", last4=" + this.f192816c + ", first6=" + this.f192817d + ", cscRequired=" + this.f192818f + ", cardType=" + this.f192819g + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192815b);
        out.writeString(this.f192816c);
        out.writeString(this.f192817d);
        out.writeInt(this.f192818f ? 1 : 0);
        out.writeString(this.f192819g.name());
    }
}
