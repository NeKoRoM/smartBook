package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>() { // from class: androidx.media3.extractor.metadata.id3.GeobFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i3) {
            return new GeobFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f44331c;

    /* JADX INFO: renamed from: d */
    public final String f44332d;

    /* JADX INFO: renamed from: f */
    public final String f44333f;

    /* JADX INFO: renamed from: g */
    public final byte[] f44334g;

    GeobFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame.f124982ID);
        this.f44331c = (String) Util.m32999i(parcel.readString());
        this.f44332d = (String) Util.m32999i(parcel.readString());
        this.f44333f = (String) Util.m32999i(parcel.readString());
        this.f44334g = (byte[]) Util.m32999i(parcel.createByteArray());
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.GeobFrame.f124982ID);
        this.f44331c = str;
        this.f44332d = str2;
        this.f44333f = str3;
        this.f44334g = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return Util.m32981c(this.f44331c, geobFrame.f44331c) && Util.m32981c(this.f44332d, geobFrame.f44332d) && Util.m32981c(this.f44333f, geobFrame.f44333f) && Arrays.equals(this.f44334g, geobFrame.f44334g);
    }

    public int hashCode() {
        String str = this.f44331c;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44332d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44333f;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f44334g);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f44340b + ": mimeType=" + this.f44331c + ", filename=" + this.f44332d + ", description=" + this.f44333f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44331c);
        parcel.writeString(this.f44332d);
        parcel.writeString(this.f44333f);
        parcel.writeByteArray(this.f44334g);
    }
}
