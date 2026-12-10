package p000a;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: a.q4 */
/* JADX INFO: loaded from: classes8.dex */
@Parcelize
public final class C0170q4 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<C0170q4> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f926b;

    /* JADX INFO: renamed from: c */
    public final String f927c;

    /* JADX INFO: renamed from: d */
    public final b f928d;

    /* JADX INFO: renamed from: f */
    public final String f929f;

    /* JADX INFO: renamed from: g */
    public final String f930g;

    /* JADX INFO: renamed from: a.q4$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a implements Parcelable.Creator<C0170q4> {
        @Override // android.os.Parcelable.Creator
        public final C0170q4 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C0170q4(parcel.readString(), parcel.readString(), b.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C0170q4[] newArray(int i3) {
            return new C0170q4[i3];
        }
    }

    /* JADX INFO: renamed from: a.q4$b */
    /* JADX INFO: loaded from: classes14.dex */
    @Parcelize
    public static final class b implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: b */
        public final int f931b;

        /* JADX INFO: renamed from: c */
        public final String f932c;

        /* JADX INFO: renamed from: d */
        public final String f933d;

        /* JADX INFO: renamed from: f */
        public final String f934f;

        /* JADX INFO: renamed from: g */
        public final String f935g;

        /* JADX INFO: renamed from: h */
        public final C28210b f936h;

        /* JADX INFO: renamed from: a.q4$b$a */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                return new b(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : C28210b.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i3) {
                return new b[i3];
            }
        }

        /* JADX INFO: renamed from: a.q4$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes6.dex */
        @Parcelize
        public static final class C28210b implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<C28210b> CREATOR = new a();

            /* JADX INFO: renamed from: b */
            public final boolean f937b;

            /* JADX INFO: renamed from: c */
            public final String f938c;

            /* JADX INFO: renamed from: d */
            public final Integer f939d;

            /* JADX INFO: renamed from: a.q4$b$b$a */
            /* JADX INFO: loaded from: classes9.dex */
            public static final class a implements Parcelable.Creator<C28210b> {
                @Override // android.os.Parcelable.Creator
                public final C28210b createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new C28210b(parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                public final C28210b[] newArray(int i3) {
                    return new C28210b[i3];
                }
            }

            public C28210b(boolean z2, String str, Integer num) {
                this.f937b = z2;
                this.f938c = str;
                this.f939d = num;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C28210b)) {
                    return false;
                }
                C28210b c28210b = (C28210b) obj;
                return this.f937b == c28210b.f937b && Intrinsics.m151739e(this.f938c, c28210b.f938c) && Intrinsics.m151739e(this.f939d, c28210b.f939d);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v7 */
            public final int hashCode() {
                boolean z2 = this.f937b;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int i3 = r2 * 31;
                String str = this.f938c;
                int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
                Integer num = this.f939d;
                return iHashCode + (num != null ? num.hashCode() : 0);
            }

            public final String toString() {
                return "Recurrent(enabled=" + this.f937b + ", expiry=" + this.f938c + ", frequency=" + this.f939d + ')';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel out, int i3) {
                int iIntValue;
                Intrinsics.m151744j(out, "out");
                out.writeInt(this.f937b ? 1 : 0);
                out.writeString(this.f938c);
                Integer num = this.f939d;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    out.writeInt(1);
                    iIntValue = num.intValue();
                }
                out.writeInt(iIntValue);
            }
        }

        public b(int i3, String currency, String str, String orderNumber, String str2, C28210b c28210b) {
            Intrinsics.m151744j(currency, "currency");
            Intrinsics.m151744j(orderNumber, "orderNumber");
            this.f931b = i3;
            this.f932c = currency;
            this.f933d = str;
            this.f934f = orderNumber;
            this.f935g = str2;
            this.f936h = c28210b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f931b == bVar.f931b && Intrinsics.m151739e(this.f932c, bVar.f932c) && Intrinsics.m151739e(this.f933d, bVar.f933d) && Intrinsics.m151739e(this.f934f, bVar.f934f) && Intrinsics.m151739e(this.f935g, bVar.f935g) && Intrinsics.m151739e(this.f936h, bVar.f936h);
        }

        public final int hashCode() {
            int iM152a = C0239x3.m152a(this.f932c, this.f931b * 31);
            String str = this.f933d;
            int iM152a2 = C0239x3.m152a(this.f934f, (iM152a + (str == null ? 0 : str.hashCode())) * 31);
            String str2 = this.f935g;
            int iHashCode = (iM152a2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            C28210b c28210b = this.f936h;
            return iHashCode + (c28210b != null ? c28210b.hashCode() : 0);
        }

        public final String toString() {
            return "Purchase(amount=" + this.f931b + ", currency=" + this.f932c + ", mobilePhone=" + this.f933d + ", orderNumber=" + this.f934f + ", orderDescription=" + this.f935g + ", recurrent=" + this.f936h + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel out, int i3) {
            Intrinsics.m151744j(out, "out");
            out.writeInt(this.f931b);
            out.writeString(this.f932c);
            out.writeString(this.f933d);
            out.writeString(this.f934f);
            out.writeString(this.f935g);
            C28210b c28210b = this.f936h;
            if (c28210b == null) {
                out.writeInt(0);
            } else {
                out.writeInt(1);
                c28210b.writeToParcel(out, i3);
            }
        }
    }

    public C0170q4(String authorization, String str, b purchase, String str2, String appPackage) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(purchase, "purchase");
        Intrinsics.m151744j(appPackage, "appPackage");
        this.f926b = authorization;
        this.f927c = str;
        this.f928d = purchase;
        this.f929f = str2;
        this.f930g = appPackage;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0170q4)) {
            return false;
        }
        C0170q4 c0170q4 = (C0170q4) obj;
        return Intrinsics.m151739e(this.f926b, c0170q4.f926b) && Intrinsics.m151739e(this.f927c, c0170q4.f927c) && Intrinsics.m151739e(this.f928d, c0170q4.f928d) && Intrinsics.m151739e(this.f929f, c0170q4.f929f) && Intrinsics.m151739e(this.f930g, c0170q4.f930g);
    }

    public final int hashCode() {
        int iHashCode = this.f926b.hashCode() * 31;
        String str = this.f927c;
        int iHashCode2 = (this.f928d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f929f;
        return this.f930g.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MerchantDataWithPurchase(authorization=");
        sb.append(this.f926b);
        sb.append(", merchantLogin=");
        sb.append(this.f927c);
        sb.append(", purchase=");
        sb.append(this.f928d);
        sb.append(", language=");
        sb.append(this.f929f);
        sb.append(", appPackage=");
        return C0245y.m153a(sb, this.f930g, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f926b);
        out.writeString(this.f927c);
        this.f928d.writeToParcel(out, i3);
        out.writeString(this.f929f);
        out.writeString(this.f930g);
    }
}
