package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new Parcelable.Creator<ApicFrame>() { // from class: androidx.media3.extractor.metadata.id3.ApicFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i3) {
            return new ApicFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f44312c;

    /* JADX INFO: renamed from: d */
    public final String f44313d;

    /* JADX INFO: renamed from: f */
    public final int f44314f;

    /* JADX INFO: renamed from: g */
    public final byte[] f44315g;

    ApicFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.f124978ID);
        this.f44312c = (String) Util.m32999i(parcel.readString());
        this.f44313d = parcel.readString();
        this.f44314f = parcel.readInt();
        this.f44315g = (byte[]) Util.m32999i(parcel.createByteArray());
    }

    public ApicFrame(String str, String str2, int i3, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.f124978ID);
        this.f44312c = str;
        this.f44313d = str2;
        this.f44314f = i3;
        this.f44315g = bArr;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public void mo32110K1(MediaMetadata.Builder builder) {
        builder.m32067I(this.f44315g, this.f44314f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f44314f == apicFrame.f44314f && Util.m32981c(this.f44312c, apicFrame.f44312c) && Util.m32981c(this.f44313d, apicFrame.f44313d) && Arrays.equals(this.f44315g, apicFrame.f44315g);
    }

    public int hashCode() {
        int i3 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44314f) * 31;
        String str = this.f44312c;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44313d;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f44315g);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f44340b + ": mimeType=" + this.f44312c + ", description=" + this.f44313d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44312c);
        parcel.writeString(this.f44313d);
        parcel.writeInt(this.f44314f);
        parcel.writeByteArray(this.f44315g);
    }
}
