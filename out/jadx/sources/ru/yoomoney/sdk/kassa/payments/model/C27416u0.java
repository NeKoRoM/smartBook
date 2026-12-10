package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.u0 */
/* JADX INFO: loaded from: classes13.dex */
@Parcelize
public final class C27416u0 extends AbstractC27369b0 {

    @NotNull
    public static final Parcelable.Creator<C27416u0> CREATOR = new a();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.u0$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<C27416u0> {
        @Override // android.os.Parcelable.Creator
        public final C27416u0 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            parcel.readInt();
            return new C27416u0();
        }

        @Override // android.os.Parcelable.Creator
        public final C27416u0[] newArray(int i3) {
            return new C27416u0[i3];
        }
    }

    public C27416u0() {
        super(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C27416u0);
    }

    public final int hashCode() {
        return C27416u0.class.hashCode();
    }

    public final String toString() {
        return "WalletInfo()";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeInt(1);
    }
}
