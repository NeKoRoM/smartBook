package io.appmetrica.analytics.impl;

import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.S9 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23774S9 implements Parcelable {

    @NotNull
    public static final C23750R9 CREATOR = new C23750R9();

    /* JADX INFO: renamed from: a */
    public final Boolean f163828a;

    /* JADX INFO: renamed from: b */
    public final IdentifierStatus f163829b;

    /* JADX INFO: renamed from: c */
    public final String f163830c;

    public C23774S9() {
        this(null, IdentifierStatus.UNKNOWN, null);
    }

    public C23774S9(Boolean bool, IdentifierStatus identifierStatus, String str) {
        this.f163828a = bool;
        this.f163829b = identifierStatus;
        this.f163830c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23774S9)) {
            return false;
        }
        C23774S9 c23774s9 = (C23774S9) obj;
        return Intrinsics.m151739e(this.f163828a, c23774s9.f163828a) && this.f163829b == c23774s9.f163829b && Intrinsics.m151739e(this.f163830c, c23774s9.f163830c);
    }

    public final int hashCode() {
        Boolean bool = this.f163828a;
        int iHashCode = (this.f163829b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31)) * 31;
        String str = this.f163830c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "FeaturesInternal(sslPinning=" + this.f163828a + ", status=" + this.f163829b + ", errorExplanation=" + this.f163830c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeValue(this.f163828a);
        parcel.writeString(this.f163829b.getValue());
        parcel.writeString(this.f163830c);
    }
}
