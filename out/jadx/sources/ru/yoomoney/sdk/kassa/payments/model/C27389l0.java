package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.l0 */
/* JADX INFO: loaded from: classes7.dex */
@Parcelize
public final class C27389l0 extends AbstractC27369b0 {

    /* JADX INFO: renamed from: b */
    public static final C27389l0 f192765b = new C27389l0();

    @NotNull
    public static final Parcelable.Creator<C27389l0> CREATOR = new a();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.l0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a implements Parcelable.Creator<C27389l0> {
        @Override // android.os.Parcelable.Creator
        public final C27389l0 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            parcel.readInt();
            return C27389l0.f192765b;
        }

        @Override // android.os.Parcelable.Creator
        public final C27389l0[] newArray(int i3) {
            return new C27389l0[i3];
        }
    }

    public C27389l0() {
        super(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeInt(1);
    }
}
