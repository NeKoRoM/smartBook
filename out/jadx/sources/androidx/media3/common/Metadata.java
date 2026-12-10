package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.primitives.Longs;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new Parcelable.Creator<Metadata>() { // from class: androidx.media3.common.Metadata.1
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
    private final Entry[] f39273b;

    /* JADX INFO: renamed from: c */
    public final long f39274c;

    /* JADX INFO: loaded from: classes10.dex */
    public interface Entry extends Parcelable {
        /* JADX INFO: renamed from: K1 */
        void mo32110K1(MediaMetadata.Builder builder);

        /* JADX INFO: renamed from: u */
        byte[] mo32111u();

        /* JADX INFO: renamed from: v */
        Format mo32112v();
    }

    public Metadata(long j3, List list) {
        this(j3, (Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j3, Entry... entryArr) {
        this.f39274c = j3;
        this.f39273b = entryArr;
    }

    Metadata(Parcel parcel) {
        this.f39273b = new Entry[parcel.readInt()];
        int i3 = 0;
        while (true) {
            Entry[] entryArr = this.f39273b;
            if (i3 >= entryArr.length) {
                this.f39274c = parcel.readLong();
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
    public Metadata m32103a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.f39274c, (Entry[]) Util.m32944K0(this.f39273b, entryArr));
    }

    /* JADX INFO: renamed from: b */
    public Metadata m32104b(Metadata metadata) {
        return metadata == null ? this : m32103a(metadata.f39273b);
    }

    /* JADX INFO: renamed from: c */
    public Metadata m32105c(long j3) {
        return this.f39274c == j3 ? this : new Metadata(j3, this.f39273b);
    }

    /* JADX INFO: renamed from: d */
    public Entry m32106d(int i3) {
        return this.f39273b[i3];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m32107e() {
        return this.f39273b.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.f39273b, metadata.f39273b) && this.f39274c == metadata.f39274c;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f39273b) * 31) + Longs.m81732e(this.f39274c);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f39273b));
        if (this.f39274c == C16907C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f39274c;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f39273b.length);
        for (Entry entry : this.f39273b) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.f39274c);
    }
}
