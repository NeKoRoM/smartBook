package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new Parcelable.Creator<ChapterFrame>() { // from class: androidx.media3.extractor.metadata.id3.ChapterFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i3) {
            return new ChapterFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f44317c;

    /* JADX INFO: renamed from: d */
    public final int f44318d;

    /* JADX INFO: renamed from: f */
    public final int f44319f;

    /* JADX INFO: renamed from: g */
    public final long f44320g;

    /* JADX INFO: renamed from: h */
    public final long f44321h;

    /* JADX INFO: renamed from: i */
    private final Id3Frame[] f44322i;

    ChapterFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.f124979ID);
        this.f44317c = (String) Util.m32999i(parcel.readString());
        this.f44318d = parcel.readInt();
        this.f44319f = parcel.readInt();
        this.f44320g = parcel.readLong();
        this.f44321h = parcel.readLong();
        int i3 = parcel.readInt();
        this.f44322i = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f44322i[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String str, int i3, int i4, long j3, long j4, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.f124979ID);
        this.f44317c = str;
        this.f44318d = i3;
        this.f44319f = i4;
        this.f44320g = j3;
        this.f44321h = j4;
        this.f44322i = id3FrameArr;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f44318d == chapterFrame.f44318d && this.f44319f == chapterFrame.f44319f && this.f44320g == chapterFrame.f44320g && this.f44321h == chapterFrame.f44321h && Util.m32981c(this.f44317c, chapterFrame.f44317c) && Arrays.equals(this.f44322i, chapterFrame.f44322i);
    }

    public int hashCode() {
        int i3 = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44318d) * 31) + this.f44319f) * 31) + ((int) this.f44320g)) * 31) + ((int) this.f44321h)) * 31;
        String str = this.f44317c;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44317c);
        parcel.writeInt(this.f44318d);
        parcel.writeInt(this.f44319f);
        parcel.writeLong(this.f44320g);
        parcel.writeLong(this.f44321h);
        parcel.writeInt(this.f44322i.length);
        for (Id3Frame id3Frame : this.f44322i) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
