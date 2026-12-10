package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new Parcelable.Creator<IcyInfo>() { // from class: androidx.media3.extractor.metadata.icy.IcyInfo.1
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
    public final byte[] f44309b;

    /* JADX INFO: renamed from: c */
    public final String f44310c;

    /* JADX INFO: renamed from: d */
    public final String f44311d;

    IcyInfo(Parcel parcel) {
        this.f44309b = (byte[]) Assertions.m32644e(parcel.createByteArray());
        this.f44310c = parcel.readString();
        this.f44311d = parcel.readString();
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f44309b = bArr;
        this.f44310c = str;
        this.f44311d = str2;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public void mo32110K1(MediaMetadata.Builder builder) {
        String str = this.f44310c;
        if (str != null) {
            builder.m32097m0(str);
        }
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
        return Arrays.equals(this.f44309b, ((IcyInfo) obj).f44309b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f44309b);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f44310c, this.f44311d, Integer.valueOf(this.f44309b.length));
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo32111u() {
        return AbstractC2541x.m33060a(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo32112v() {
        return AbstractC2541x.m33061b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByteArray(this.f44309b);
        parcel.writeString(this.f44310c);
        parcel.writeString(this.f44311d);
    }
}
