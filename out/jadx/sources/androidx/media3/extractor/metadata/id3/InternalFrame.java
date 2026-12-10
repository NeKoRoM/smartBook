package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new Parcelable.Creator<InternalFrame>() { // from class: androidx.media3.extractor.metadata.id3.InternalFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int i3) {
            return new InternalFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f44341c;

    /* JADX INFO: renamed from: d */
    public final String f44342d;

    /* JADX INFO: renamed from: f */
    public final String f44343f;

    InternalFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame.f124984ID);
        this.f44341c = (String) Util.m32999i(parcel.readString());
        this.f44342d = (String) Util.m32999i(parcel.readString());
        this.f44343f = (String) Util.m32999i(parcel.readString());
    }

    public InternalFrame(String str, String str2, String str3) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame.f124984ID);
        this.f44341c = str;
        this.f44342d = str2;
        this.f44343f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return Util.m32981c(this.f44342d, internalFrame.f44342d) && Util.m32981c(this.f44341c, internalFrame.f44341c) && Util.m32981c(this.f44343f, internalFrame.f44343f);
    }

    public int hashCode() {
        String str = this.f44341c;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44342d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44343f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f44340b + ": domain=" + this.f44341c + ", description=" + this.f44342d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44340b);
        parcel.writeString(this.f44341c);
        parcel.writeString(this.f44343f);
    }
}
