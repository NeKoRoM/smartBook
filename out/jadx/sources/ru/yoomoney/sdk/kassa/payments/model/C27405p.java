package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.p */
/* JADX INFO: loaded from: classes12.dex */
@Parcelize
public final class C27405p implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<C27405p> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final Amount f192792b;

    /* JADX INFO: renamed from: c */
    public final Amount f192793c;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.p$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a implements Parcelable.Creator<C27405p> {
        @Override // android.os.Parcelable.Creator
        public final C27405p createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27405p(parcel.readInt() == 0 ? null : Amount.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Amount.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final C27405p[] newArray(int i3) {
            return new C27405p[i3];
        }
    }

    public /* synthetic */ C27405p(Amount amount, int i3) {
        this((i3 & 1) != 0 ? null : amount, (Amount) null);
    }

    public C27405p(Amount amount, Amount amount2) {
        this.f192792b = amount;
        this.f192793c = amount2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27405p)) {
            return false;
        }
        C27405p c27405p = (C27405p) obj;
        return Intrinsics.m151739e(this.f192792b, c27405p.f192792b) && Intrinsics.m151739e(this.f192793c, c27405p.f192793c);
    }

    public final int hashCode() {
        Amount amount = this.f192792b;
        int iHashCode = (amount == null ? 0 : amount.hashCode()) * 31;
        Amount amount2 = this.f192793c;
        return iHashCode + (amount2 != null ? amount2.hashCode() : 0);
    }

    public final String toString() {
        return "Fee(service=" + this.f192792b + ", counterparty=" + this.f192793c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        Amount amount = this.f192792b;
        if (amount == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            amount.writeToParcel(out, i3);
        }
        Amount amount2 = this.f192793c;
        if (amount2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            amount2.writeToParcel(out, i3);
        }
    }
}
