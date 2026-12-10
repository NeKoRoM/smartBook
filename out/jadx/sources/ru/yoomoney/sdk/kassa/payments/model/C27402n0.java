package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.n0 */
/* JADX INFO: loaded from: classes7.dex */
@Parcelize
public final class C27402n0 extends AbstractC27369b0 {

    @NotNull
    public static final Parcelable.Creator<C27402n0> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192790b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.n0$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<C27402n0> {
        @Override // android.os.Parcelable.Creator
        public final C27402n0 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27402n0(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27402n0[] newArray(int i3) {
            return new C27402n0[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27402n0(String phone) {
        super(0);
        Intrinsics.m151744j(phone, "phone");
        this.f192790b = phone;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27402n0) && Intrinsics.m151739e(this.f192790b, ((C27402n0) obj).f192790b);
    }

    public final int hashCode() {
        return this.f192790b.hashCode();
    }

    public final String toString() {
        return C0245y.m153a(new StringBuilder("SbolSmsInvoicingInfo(phone="), this.f192790b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192790b);
    }
}
