package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.o */
/* JADX INFO: loaded from: classes11.dex */
@Parcelize
public final class C27403o extends AbstractC27384j {

    /* JADX INFO: renamed from: b */
    public static final C27403o f192791b = new C27403o();

    @NotNull
    public static final Parcelable.Creator<C27403o> CREATOR = new a();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.o$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a implements Parcelable.Creator<C27403o> {
        @Override // android.os.Parcelable.Creator
        public final C27403o createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            parcel.readInt();
            return C27403o.f192791b;
        }

        @Override // android.os.Parcelable.Creator
        public final C27403o[] newArray(int i3) {
            return new C27403o[i3];
        }
    }

    public C27403o() {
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
