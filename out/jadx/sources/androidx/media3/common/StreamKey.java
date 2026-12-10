package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class StreamKey implements Comparable<StreamKey>, Parcelable, Bundleable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new Parcelable.Creator<StreamKey>() { // from class: androidx.media3.common.StreamKey.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i3) {
            return new StreamKey[i3];
        }
    };

    /* JADX INFO: renamed from: f */
    private static final String f39449f = Util.m33029t0(0);

    /* JADX INFO: renamed from: g */
    private static final String f39450g = Util.m33029t0(1);

    /* JADX INFO: renamed from: h */
    private static final String f39451h = Util.m33029t0(2);

    /* JADX INFO: renamed from: b */
    public final int f39452b;

    /* JADX INFO: renamed from: c */
    public final int f39453c;

    /* JADX INFO: renamed from: d */
    public final int f39454d;

    public StreamKey(int i3, int i4, int i5) {
        this.f39452b = i3;
        this.f39453c = i4;
        this.f39454d = i5;
    }

    StreamKey(Parcel parcel) {
        this.f39452b = parcel.readInt();
        this.f39453c = parcel.readInt();
        this.f39454d = parcel.readInt();
    }

    /* JADX INFO: renamed from: b */
    public static StreamKey m32347b(Bundle bundle) {
        return new StreamKey(bundle.getInt(f39449f, 0), bundle.getInt(f39450g, 0), bundle.getInt(f39451h, 0));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i3 = this.f39452b - streamKey.f39452b;
        if (i3 != 0) {
            return i3;
        }
        int i4 = this.f39453c - streamKey.f39453c;
        return i4 == 0 ? this.f39454d - streamKey.f39454d : i4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f39452b == streamKey.f39452b && this.f39453c == streamKey.f39453c && this.f39454d == streamKey.f39454d;
    }

    public int hashCode() {
        return (((this.f39452b * 31) + this.f39453c) * 31) + this.f39454d;
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i3 = this.f39452b;
        if (i3 != 0) {
            bundle.putInt(f39449f, i3);
        }
        int i4 = this.f39453c;
        if (i4 != 0) {
            bundle.putInt(f39450g, i4);
        }
        int i5 = this.f39454d;
        if (i5 != 0) {
            bundle.putInt(f39451h, i5);
        }
        return bundle;
    }

    public String toString() {
        return this.f39452b + "." + this.f39453c + "." + this.f39454d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f39452b);
        parcel.writeInt(this.f39453c);
        parcel.writeInt(this.f39454d);
    }
}
