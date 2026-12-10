package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.r */
/* JADX INFO: loaded from: classes4.dex */
@Parcelize
public final class C27409r extends AbstractC27369b0 {

    @NotNull
    public static final Parcelable.Creator<C27409r> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192798b;

    /* JADX INFO: renamed from: c */
    public final String f192799c;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.r$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a implements Parcelable.Creator<C27409r> {
        @Override // android.os.Parcelable.Creator
        public final C27409r createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27409r(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27409r[] newArray(int i3) {
            return new C27409r[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27409r(String paymentMethodToken, String googleTransactionId) {
        super(0);
        Intrinsics.m151744j(paymentMethodToken, "paymentMethodToken");
        Intrinsics.m151744j(googleTransactionId, "googleTransactionId");
        this.f192798b = paymentMethodToken;
        this.f192799c = googleTransactionId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27409r)) {
            return false;
        }
        C27409r c27409r = (C27409r) obj;
        return Intrinsics.m151739e(this.f192798b, c27409r.f192798b) && Intrinsics.m151739e(this.f192799c, c27409r.f192799c);
    }

    public final int hashCode() {
        return this.f192799c.hashCode() + (this.f192798b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GooglePayInfo(paymentMethodToken=");
        sb.append(this.f192798b);
        sb.append(", googleTransactionId=");
        return C0245y.m153a(sb, this.f192799c, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192798b);
        out.writeString(this.f192799c);
    }
}
