package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new Parcelable.Creator<MdtaMetadataEntry>() { // from class: com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i3) {
            return new MdtaMetadataEntry[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final String f76636b;

    /* JADX INFO: renamed from: c */
    public final byte[] f76637c;

    /* JADX INFO: renamed from: d */
    public final int f76638d;

    /* JADX INFO: renamed from: f */
    public final int f76639f;

    private MdtaMetadataEntry(Parcel parcel) {
        this.f76636b = (String) Util.m74036j(parcel.readString());
        this.f76637c = (byte[]) Util.m74036j(parcel.createByteArray());
        this.f76638d = parcel.readInt();
        this.f76639f = parcel.readInt();
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i3, int i4) {
        this.f76636b = str;
        this.f76637c = bArr;
        this.f76638d = i3;
        this.f76639f = i4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f76636b.equals(mdtaMetadataEntry.f76636b) && Arrays.equals(this.f76637c, mdtaMetadataEntry.f76637c) && this.f76638d == mdtaMetadataEntry.f76638d && this.f76639f == mdtaMetadataEntry.f76639f;
    }

    public int hashCode() {
        return ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76636b.hashCode()) * 31) + Arrays.hashCode(this.f76637c)) * 31) + this.f76638d) * 31) + this.f76639f;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        String strM73965E;
        int i3 = this.f76639f;
        if (i3 == 1) {
            strM73965E = Util.m73965E(this.f76637c);
        } else if (i3 != 23) {
            strM73965E = i3 != 67 ? Util.m74017c1(this.f76637c) : String.valueOf(Util.m74020d1(this.f76637c));
        } else {
            strM73965E = String.valueOf(Util.m74014b1(this.f76637c));
        }
        return "mdta: key=" + this.f76636b + ", value=" + strM73965E;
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
        parcel.writeString(this.f76636b);
        parcel.writeByteArray(this.f76637c);
        parcel.writeInt(this.f76638d);
        parcel.writeInt(this.f76639f);
    }
}
