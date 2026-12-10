package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.t */
/* JADX INFO: loaded from: classes6.dex */
@Parcelize
public final class C27413t extends AbstractC27384j {

    @NotNull
    public static final Parcelable.Creator<C27413t> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192802b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.t$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a implements Parcelable.Creator<C27413t> {
        @Override // android.os.Parcelable.Creator
        public final C27413t createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27413t(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27413t[] newArray(int i3) {
            return new C27413t[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27413t(String returnUrl) {
        super(0);
        Intrinsics.m151744j(returnUrl, "returnUrl");
        this.f192802b = returnUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27413t) && Intrinsics.m151739e(this.f192802b, ((C27413t) obj).f192802b);
    }

    public final int hashCode() {
        return this.f192802b.hashCode();
    }

    public final String toString() {
        return C0245y.m153a(new StringBuilder("MobileApplication(returnUrl="), this.f192802b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192802b);
    }
}
