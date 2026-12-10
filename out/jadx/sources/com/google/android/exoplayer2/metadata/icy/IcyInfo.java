package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new Parcelable.Creator<IcyInfo>() { // from class: com.google.android.exoplayer2.metadata.icy.IcyInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i3) {
            return new IcyInfo[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final byte[] f76589b;

    /* JADX INFO: renamed from: c */
    public final String f76590c;

    /* JADX INFO: renamed from: d */
    public final String f76591d;

    IcyInfo(Parcel parcel) {
        this.f76589b = (byte[]) Assertions.m73586e(parcel.createByteArray());
        this.f76590c = parcel.readString();
        this.f76591d = parcel.readString();
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f76589b = bArr;
        this.f76590c = str;
        this.f76591d = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f76589b, ((IcyInfo) obj).f76589b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f76589b);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public void mo69028p(MediaMetadata.Builder builder) {
        String str = this.f76590c;
        if (str != null) {
            builder.m67815m0(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f76590c, this.f76591d, Integer.valueOf(this.f76589b.length));
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo69029u() {
        return AbstractC9953a.m70285a(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo69030v() {
        return AbstractC9953a.m70286b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByteArray(this.f76589b);
        parcel.writeString(this.f76590c);
        parcel.writeString(this.f76591d);
    }
}
