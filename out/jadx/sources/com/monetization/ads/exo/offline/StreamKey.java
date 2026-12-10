package com.monetization.ads.exo.offline;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new C17651a();

    /* JADX INFO: renamed from: b */
    public final int f127627b;

    /* JADX INFO: renamed from: c */
    public final int f127628c;

    /* JADX INFO: renamed from: d */
    public final int f127629d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.StreamKey$a */
    /* JADX INFO: loaded from: classes8.dex */
    final class C17651a implements Parcelable.Creator<StreamKey> {
        C17651a() {
        }

        @Override // android.os.Parcelable.Creator
        public final StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final StreamKey[] newArray(int i3) {
            return new StreamKey[i3];
        }
    }

    public StreamKey(int i3, int i4, int i5) {
        this.f127627b = i3;
        this.f127628c = i4;
        this.f127629d = i5;
    }

    StreamKey(Parcel parcel) {
        this.f127627b = parcel.readInt();
        this.f127628c = parcel.readInt();
        this.f127629d = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(StreamKey streamKey) {
        StreamKey streamKey2 = streamKey;
        int i3 = this.f127627b - streamKey2.f127627b;
        if (i3 != 0) {
            return i3;
        }
        int i4 = this.f127628c - streamKey2.f127628c;
        return i4 == 0 ? this.f127629d - streamKey2.f127629d : i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f127627b == streamKey.f127627b && this.f127628c == streamKey.f127628c && this.f127629d == streamKey.f127629d;
    }

    public final int hashCode() {
        return (((this.f127627b * 31) + this.f127628c) * 31) + this.f127629d;
    }

    public final String toString() {
        return this.f127627b + "." + this.f127628c + "." + this.f127629d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f127627b);
        parcel.writeInt(this.f127628c);
        parcel.writeInt(this.f127629d);
    }
}
