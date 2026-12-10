package com.yandex.metrica.impl.p356ob;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xi */
/* JADX INFO: loaded from: classes5.dex */
public final class C21135xi implements Parcelable {

    @NotNull
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Boolean f149211a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final EnumC20605e1 f149212b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f149213c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xi$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<C21135xi> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public C21135xi createFromParcel(Parcel parcel) {
            Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
            if (!(value instanceof Boolean)) {
                value = null;
            }
            EnumC20605e1 enumC20605e1M131991a = EnumC20605e1.m131991a(parcel.readString());
            Intrinsics.m151743i(enumC20605e1M131991a, "IdentifierStatus.from(parcel.readString())");
            return new C21135xi((Boolean) value, enumC20605e1M131991a, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public C21135xi[] newArray(int i3) {
            return new C21135xi[i3];
        }
    }

    public C21135xi() {
        this(null, EnumC20605e1.UNKNOWN, null);
    }

    public C21135xi(@Nullable Boolean bool, @NotNull EnumC20605e1 enumC20605e1, @Nullable String str) {
        this.f149211a = bool;
        this.f149212b = enumC20605e1;
        this.f149213c = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m133387a() {
        return this.f149213c;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Boolean m133388b() {
        return this.f149211a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final EnumC20605e1 m133389c() {
        return this.f149212b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21135xi)) {
            return false;
        }
        C21135xi c21135xi = (C21135xi) obj;
        return Intrinsics.m151739e(this.f149211a, c21135xi.f149211a) && Intrinsics.m151739e(this.f149212b, c21135xi.f149212b) && Intrinsics.m151739e(this.f149213c, c21135xi.f149213c);
    }

    public int hashCode() {
        Boolean bool = this.f149211a;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        EnumC20605e1 enumC20605e1 = this.f149212b;
        int iHashCode2 = (iHashCode + (enumC20605e1 != null ? enumC20605e1.hashCode() : 0)) * 31;
        String str = this.f149213c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FeaturesInternal(sslPinning=" + this.f149211a + ", status=" + this.f149212b + ", errorExplanation=" + this.f149213c + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i3) {
        parcel.writeValue(this.f149211a);
        parcel.writeString(this.f149212b.m131992a());
        parcel.writeString(this.f149213c);
    }
}
