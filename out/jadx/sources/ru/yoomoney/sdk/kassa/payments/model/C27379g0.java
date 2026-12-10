package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.g0 */
/* JADX INFO: loaded from: classes6.dex */
@Parcelize
public final class C27379g0 extends AbstractC27384j {

    @NotNull
    public static final Parcelable.Creator<C27379g0> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192754b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.g0$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a implements Parcelable.Creator<C27379g0> {
        @Override // android.os.Parcelable.Creator
        public final C27379g0 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27379g0(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27379g0[] newArray(int i3) {
            return new C27379g0[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27379g0(String returnUrl) {
        super(0);
        Intrinsics.m151744j(returnUrl, "returnUrl");
        this.f192754b = returnUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27379g0) && Intrinsics.m151739e(this.f192754b, ((C27379g0) obj).f192754b);
    }

    public final int hashCode() {
        return this.f192754b.hashCode();
    }

    public final String toString() {
        return C0245y.m153a(new StringBuilder("RedirectConfirmation(returnUrl="), this.f192754b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192754b);
    }
}
