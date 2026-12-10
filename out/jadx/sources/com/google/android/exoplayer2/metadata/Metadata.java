package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Longs;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new Parcelable.Creator<Metadata>() { // from class: com.google.android.exoplayer2.metadata.Metadata.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int i3) {
            return new Metadata[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final Entry[] f76544b;

    /* JADX INFO: renamed from: c */
    public final long f76545c;

    /* JADX INFO: loaded from: classes5.dex */
    public interface Entry extends Parcelable {
        /* JADX INFO: renamed from: p */
        void mo69028p(MediaMetadata.Builder builder);

        /* JADX INFO: renamed from: u */
        byte[] mo69029u();

        /* JADX INFO: renamed from: v */
        Format mo69030v();
    }

    public Metadata(long j3, List list) {
        this(j3, (Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j3, Entry... entryArr) {
        this.f76545c = j3;
        this.f76544b = entryArr;
    }

    Metadata(Parcel parcel) {
        this.f76544b = new Entry[parcel.readInt()];
        int i3 = 0;
        while (true) {
            Entry[] entryArr = this.f76544b;
            if (i3 >= entryArr.length) {
                this.f76545c = parcel.readLong();
                return;
            } else {
                entryArr[i3] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i3++;
            }
        }
    }

    public Metadata(List list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Entry... entryArr) {
        this(C16907C.TIME_UNSET, entryArr);
    }

    /* JADX INFO: renamed from: a */
    public Metadata m70268a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.f76545c, (Entry[]) Util.m73968F0(this.f76544b, entryArr));
    }

    /* JADX INFO: renamed from: b */
    public Metadata m70269b(Metadata metadata) {
        return metadata == null ? this : m70268a(metadata.f76544b);
    }

    /* JADX INFO: renamed from: c */
    public Metadata m70270c(long j3) {
        return this.f76545c == j3 ? this : new Metadata(j3, this.f76544b);
    }

    /* JADX INFO: renamed from: d */
    public Entry m70271d(int i3) {
        return this.f76544b[i3];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m70272e() {
        return this.f76544b.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.f76544b, metadata.f76544b) && this.f76545c == metadata.f76545c;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f76544b) * 31) + Longs.m81732e(this.f76545c);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f76544b));
        if (this.f76545c == C16907C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f76545c;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f76544b.length);
        for (Entry entry : this.f76544b) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.f76545c);
    }
}
