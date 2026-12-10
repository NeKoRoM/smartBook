package com.google.android.exoplayer2.offline;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class StreamKey implements Comparable<StreamKey>, Parcelable, Bundleable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new Parcelable.Creator<StreamKey>() { // from class: com.google.android.exoplayer2.offline.StreamKey.1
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
    private static final String f76840f = Util.m74051q0(0);

    /* JADX INFO: renamed from: g */
    private static final String f76841g = Util.m74051q0(1);

    /* JADX INFO: renamed from: h */
    private static final String f76842h = Util.m74051q0(2);

    /* JADX INFO: renamed from: b */
    public final int f76843b;

    /* JADX INFO: renamed from: c */
    public final int f76844c;

    /* JADX INFO: renamed from: d */
    public final int f76845d;

    public StreamKey(int i3, int i4, int i5) {
        this.f76843b = i3;
        this.f76844c = i4;
        this.f76845d = i5;
    }

    StreamKey(Parcel parcel) {
        this.f76843b = parcel.readInt();
        this.f76844c = parcel.readInt();
        this.f76845d = parcel.readInt();
    }

    /* JADX INFO: renamed from: b */
    public static StreamKey m70594b(Bundle bundle) {
        return new StreamKey(bundle.getInt(f76840f, 0), bundle.getInt(f76841g, 0), bundle.getInt(f76842h, 0));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i3 = this.f76843b - streamKey.f76843b;
        if (i3 != 0) {
            return i3;
        }
        int i4 = this.f76844c - streamKey.f76844c;
        return i4 == 0 ? this.f76845d - streamKey.f76845d : i4;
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
        return this.f76843b == streamKey.f76843b && this.f76844c == streamKey.f76844c && this.f76845d == streamKey.f76845d;
    }

    public int hashCode() {
        return (((this.f76843b * 31) + this.f76844c) * 31) + this.f76845d;
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i3 = this.f76843b;
        if (i3 != 0) {
            bundle.putInt(f76840f, i3);
        }
        int i4 = this.f76844c;
        if (i4 != 0) {
            bundle.putInt(f76841g, i4);
        }
        int i5 = this.f76845d;
        if (i5 != 0) {
            bundle.putInt(f76842h, i5);
        }
        return bundle;
    }

    public String toString() {
        return this.f76843b + "." + this.f76844c + "." + this.f76845d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f76843b);
        parcel.writeInt(this.f76844c);
        parcel.writeInt(this.f76845d);
    }
}
