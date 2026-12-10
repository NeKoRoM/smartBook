package com.facebook.ads.internal.exoplayer2.thirdparty.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C7888DY;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Metadata implements Parcelable {
    public static String[] A01 = {"zUrQL7GUAFocRwXemPY3yhr7l5S0xY70", "XA9ucE3fWwyEdcoFcQASvZGj6bcFZVPf", "ELtxf4Y1Jk8LgiiMyUKCki1FwOPJJgog", "B2kGyn7fabtxlQFxUauI1B2uFfXVCAPw", "ixu7mQ4Wy9aHS7V0bxaOfUuqyif4M3aJ", "47fcOB6GOJ9GbfMYvfTnL8sz1WC6cZa5", "IJISlEQyfUS3lhl3waK4regZPajL", "9B8Fyg4n1zOjDAkl95LqaeehXECnF5Gm"};
    public static final Parcelable.Creator<Metadata> CREATOR = new C7888DY();
    public final Entry[] A00;

    public interface Entry extends Parcelable {
    }

    public Metadata(Parcel parcel) {
        this.A00 = new Entry[parcel.readInt()];
        for (int i3 = 0; i3 < i; i3++) {
            this.A00[i3] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
        }
    }

    public Metadata(List<? extends Entry> entries) {
        if (entries != null) {
            this.A00 = new Entry[entries.size()];
            entries.toArray(this.A00);
        } else {
            this.A00 = new Entry[0];
        }
    }

    public Metadata(Entry... entryArr) {
        this.A00 = entryArr == null ? new Entry[0] : entryArr;
    }

    public final int A00() {
        return this.A00.length;
    }

    public final Entry A01(int i3) {
        return this.A00[i3];
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        boolean zEquals = Arrays.equals(this.A00, ((Metadata) obj).A00);
        if (A01[6].length() == 24) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[4] = "4knFxayiXxWd81AO688yXEIAIwBcfeff";
        strArr[1] = "lUV3PTeQde6UvfJepvohNqjkevUlt3kA";
        return zEquals;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.A00.length);
        for (Entry entry : this.A00) {
            parcel.writeParcelable(entry, 0);
        }
    }
}
