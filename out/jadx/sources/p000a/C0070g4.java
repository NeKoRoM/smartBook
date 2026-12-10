package p000a;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: a.g4 */
/* JADX INFO: loaded from: classes12.dex */
@Parcelize
public final class C0070g4 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<C0070g4> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f437b;

    /* JADX INFO: renamed from: c */
    public final String f438c;

    /* JADX INFO: renamed from: d */
    public final String f439d;

    /* JADX INFO: renamed from: f */
    public final String f440f;

    /* JADX INFO: renamed from: g */
    public final String f441g;

    /* JADX INFO: renamed from: a.g4$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<C0070g4> {
        @Override // android.os.Parcelable.Creator
        public final C0070g4 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C0070g4(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C0070g4[] newArray(int i3) {
            return new C0070g4[i3];
        }
    }

    public C0070g4(String authorization, String str, String orderId, String appPackage, String str2) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(orderId, "orderId");
        Intrinsics.m151744j(appPackage, "appPackage");
        this.f437b = authorization;
        this.f438c = str;
        this.f439d = orderId;
        this.f440f = appPackage;
        this.f441g = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0070g4)) {
            return false;
        }
        C0070g4 c0070g4 = (C0070g4) obj;
        return Intrinsics.m151739e(this.f437b, c0070g4.f437b) && Intrinsics.m151739e(this.f438c, c0070g4.f438c) && Intrinsics.m151739e(this.f439d, c0070g4.f439d) && Intrinsics.m151739e(this.f440f, c0070g4.f440f) && Intrinsics.m151739e(this.f441g, c0070g4.f441g);
    }

    public final int hashCode() {
        int iHashCode = this.f437b.hashCode() * 31;
        String str = this.f438c;
        int iM152a = C0239x3.m152a(this.f440f, C0239x3.m152a(this.f439d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31));
        String str2 = this.f441g;
        return iM152a + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MerchantDataWithOrderId(authorization=");
        sb.append(this.f437b);
        sb.append(", merchantLogin=");
        sb.append(this.f438c);
        sb.append(", orderId=");
        sb.append(this.f439d);
        sb.append(", appPackage=");
        sb.append(this.f440f);
        sb.append(", language=");
        return C0245y.m153a(sb, this.f441g, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f437b);
        out.writeString(this.f438c);
        out.writeString(this.f439d);
        out.writeString(this.f440f);
        out.writeString(this.f441g);
    }
}
