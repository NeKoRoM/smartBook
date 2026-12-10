package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Charsets;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new Parcelable.Creator<PictureFrame>() { // from class: androidx.media3.extractor.metadata.flac.PictureFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i3) {
            return new PictureFrame[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f44290b;

    /* JADX INFO: renamed from: c */
    public final String f44291c;

    /* JADX INFO: renamed from: d */
    public final String f44292d;

    /* JADX INFO: renamed from: f */
    public final int f44293f;

    /* JADX INFO: renamed from: g */
    public final int f44294g;

    /* JADX INFO: renamed from: h */
    public final int f44295h;

    /* JADX INFO: renamed from: i */
    public final int f44296i;

    /* JADX INFO: renamed from: j */
    public final byte[] f44297j;

    public PictureFrame(int i3, String str, String str2, int i4, int i5, int i6, int i7, byte[] bArr) {
        this.f44290b = i3;
        this.f44291c = str;
        this.f44292d = str2;
        this.f44293f = i4;
        this.f44294g = i5;
        this.f44295h = i6;
        this.f44296i = i7;
        this.f44297j = bArr;
    }

    PictureFrame(Parcel parcel) {
        this.f44290b = parcel.readInt();
        this.f44291c = (String) Util.m32999i(parcel.readString());
        this.f44292d = (String) Util.m32999i(parcel.readString());
        this.f44293f = parcel.readInt();
        this.f44294g = parcel.readInt();
        this.f44295h = parcel.readInt();
        this.f44296i = parcel.readInt();
        this.f44297j = (byte[]) Util.m32999i(parcel.createByteArray());
    }

    /* JADX INFO: renamed from: a */
    public static PictureFrame m37476a(ParsableByteArray parsableByteArray) {
        int iM32867q = parsableByteArray.m32867q();
        String strM32837F = parsableByteArray.m32837F(parsableByteArray.m32867q(), Charsets.f85966a);
        String strM32836E = parsableByteArray.m32836E(parsableByteArray.m32867q());
        int iM32867q2 = parsableByteArray.m32867q();
        int iM32867q3 = parsableByteArray.m32867q();
        int iM32867q4 = parsableByteArray.m32867q();
        int iM32867q5 = parsableByteArray.m32867q();
        int iM32867q6 = parsableByteArray.m32867q();
        byte[] bArr = new byte[iM32867q6];
        parsableByteArray.m32863l(bArr, 0, iM32867q6);
        return new PictureFrame(iM32867q, strM32837F, strM32836E, iM32867q2, iM32867q3, iM32867q4, iM32867q5, bArr);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public void mo32110K1(MediaMetadata.Builder builder) {
        builder.m32067I(this.f44297j, this.f44290b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f44290b == pictureFrame.f44290b && this.f44291c.equals(pictureFrame.f44291c) && this.f44292d.equals(pictureFrame.f44292d) && this.f44293f == pictureFrame.f44293f && this.f44294g == pictureFrame.f44294g && this.f44295h == pictureFrame.f44295h && this.f44296i == pictureFrame.f44296i && Arrays.equals(this.f44297j, pictureFrame.f44297j);
    }

    public int hashCode() {
        return ((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44290b) * 31) + this.f44291c.hashCode()) * 31) + this.f44292d.hashCode()) * 31) + this.f44293f) * 31) + this.f44294g) * 31) + this.f44295h) * 31) + this.f44296i) * 31) + Arrays.hashCode(this.f44297j);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f44291c + ", description=" + this.f44292d;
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
        parcel.writeInt(this.f44290b);
        parcel.writeString(this.f44291c);
        parcel.writeString(this.f44292d);
        parcel.writeInt(this.f44293f);
        parcel.writeInt(this.f44294g);
        parcel.writeInt(this.f44295h);
        parcel.writeInt(this.f44296i);
        parcel.writeByteArray(this.f44297j);
    }
}
