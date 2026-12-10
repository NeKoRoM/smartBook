package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new Parcelable.Creator<ChapterTocFrame>() { // from class: androidx.media3.extractor.metadata.id3.ChapterTocFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i3) {
            return new ChapterTocFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f44323c;

    /* JADX INFO: renamed from: d */
    public final boolean f44324d;

    /* JADX INFO: renamed from: f */
    public final boolean f44325f;

    /* JADX INFO: renamed from: g */
    public final String[] f44326g;

    /* JADX INFO: renamed from: h */
    private final Id3Frame[] f44327h;

    ChapterTocFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.f124980ID);
        this.f44323c = (String) Util.m32999i(parcel.readString());
        this.f44324d = parcel.readByte() != 0;
        this.f44325f = parcel.readByte() != 0;
        this.f44326g = (String[]) Util.m32999i(parcel.createStringArray());
        int i3 = parcel.readInt();
        this.f44327h = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f44327h[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterTocFrame(String str, boolean z2, boolean z3, String[] strArr, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.f124980ID);
        this.f44323c = str;
        this.f44324d = z2;
        this.f44325f = z3;
        this.f44326g = strArr;
        this.f44327h = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f44324d == chapterTocFrame.f44324d && this.f44325f == chapterTocFrame.f44325f && Util.m32981c(this.f44323c, chapterTocFrame.f44323c) && Arrays.equals(this.f44326g, chapterTocFrame.f44326g) && Arrays.equals(this.f44327h, chapterTocFrame.f44327h);
    }

    public int hashCode() {
        int i3 = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.f44324d ? 1 : 0)) * 31) + (this.f44325f ? 1 : 0)) * 31;
        String str = this.f44323c;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44323c);
        parcel.writeByte(this.f44324d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f44325f ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f44326g);
        parcel.writeInt(this.f44327h.length);
        for (Id3Frame id3Frame : this.f44327h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
