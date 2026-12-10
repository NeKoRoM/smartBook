package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new Parcelable.Creator<MdtaMetadataEntry>() { // from class: androidx.media3.container.MdtaMetadataEntry.1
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
    public final String f39972b;

    /* JADX INFO: renamed from: c */
    public final byte[] f39973c;

    /* JADX INFO: renamed from: d */
    public final int f39974d;

    /* JADX INFO: renamed from: f */
    public final int f39975f;

    private MdtaMetadataEntry(Parcel parcel) {
        this.f39972b = (String) Util.m32999i(parcel.readString());
        this.f39973c = (byte[]) Util.m32999i(parcel.createByteArray());
        this.f39974d = parcel.readInt();
        this.f39975f = parcel.readInt();
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i3, int i4) {
        this.f39972b = str;
        this.f39973c = bArr;
        this.f39974d = i3;
        this.f39975f = i4;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public /* synthetic */ void mo32110K1(MediaMetadata.Builder builder) {
        AbstractC2541x.m33062c(this, builder);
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
        return this.f39972b.equals(mdtaMetadataEntry.f39972b) && Arrays.equals(this.f39973c, mdtaMetadataEntry.f39973c) && this.f39974d == mdtaMetadataEntry.f39974d && this.f39975f == mdtaMetadataEntry.f39975f;
    }

    public int hashCode() {
        return ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f39972b.hashCode()) * 31) + Arrays.hashCode(this.f39973c)) * 31) + this.f39974d) * 31) + this.f39975f;
    }

    public String toString() {
        String strM32929D;
        int i3 = this.f39975f;
        if (i3 == 1) {
            strM32929D = Util.m32929D(this.f39973c);
        } else if (i3 != 23) {
            strM32929D = i3 != 67 ? Util.m33001i1(this.f39973c) : String.valueOf(Util.m33004j1(this.f39973c));
        } else {
            strM32929D = String.valueOf(Util.m32998h1(this.f39973c));
        }
        return "mdta: key=" + this.f39972b + ", value=" + strM32929D;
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
        parcel.writeString(this.f39972b);
        parcel.writeByteArray(this.f39973c);
        parcel.writeInt(this.f39974d);
        parcel.writeInt(this.f39975f);
    }
}
