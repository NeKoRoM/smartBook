package ru.yoomoney.sdk.kassa.payments.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.s */
/* JADX INFO: loaded from: classes9.dex */
@Parcelize
public final class C27411s extends AbstractC27369b0 {

    @NotNull
    public static final Parcelable.Creator<C27411s> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f192801b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.s$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a implements Parcelable.Creator<C27411s> {
        @Override // android.os.Parcelable.Creator
        public final C27411s createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C27411s(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C27411s[] newArray(int i3) {
            return new C27411s[i3];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27411s(String csc) {
        super(0);
        Intrinsics.m151744j(csc, "csc");
        this.f192801b = csc;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27411s) && Intrinsics.m151739e(this.f192801b, ((C27411s) obj).f192801b);
    }

    public final int hashCode() {
        return this.f192801b.hashCode();
    }

    public final String toString() {
        return "LinkedCardInfo(csc='***')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f192801b);
    }
}
