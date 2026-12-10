package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0229w3;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.u */
/* JADX INFO: loaded from: classes7.dex */
@Parcelize
public final class C27415u extends AbstractC27369b0 {

    @NotNull
    public static final Parcelable.Creator<C27415u> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192807b;

    /* JADX INFO: renamed from: c */
    public final String f192808c;

    /* JADX INFO: renamed from: d */
    public final String f192809d;

    /* JADX INFO: renamed from: f */
    public final String f192810f;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.u$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a implements Parcelable.Creator<C27415u> {
        @Override // android.os.Parcelable.Creator
        public final C27415u createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27415u(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27415u[] newArray(int i3) {
            return new C27415u[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27415u(String number, String expirationMonth, String expirationYear, String csc) {
        super(0);
        Intrinsics.m151744j(number, "number");
        Intrinsics.m151744j(expirationMonth, "expirationMonth");
        Intrinsics.m151744j(expirationYear, "expirationYear");
        Intrinsics.m151744j(csc, "csc");
        this.f192807b = number;
        this.f192808c = expirationMonth;
        this.f192809d = expirationYear;
        this.f192810f = csc;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27415u)) {
            return false;
        }
        C27415u c27415u = (C27415u) obj;
        return Intrinsics.m151739e(this.f192807b, c27415u.f192807b) && Intrinsics.m151739e(this.f192808c, c27415u.f192808c) && Intrinsics.m151739e(this.f192809d, c27415u.f192809d) && Intrinsics.m151739e(this.f192810f, c27415u.f192810f);
    }

    public final int hashCode() {
        return this.f192810f.hashCode() + C0229w3.m149a(this.f192809d, C0229w3.m149a(this.f192808c, this.f192807b.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "NewCardInfo(number='**** **** **** " + StringsKt.m158070F1(this.f192807b, 4) + "', expirationMonth='**', expirationYear='**', csc='***')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192807b);
        out.writeString(this.f192808c);
        out.writeString(this.f192809d);
        out.writeString(this.f192810f);
    }
}
