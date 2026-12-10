package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new Parcelable.Creator<ChapterFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ChapterFrame.1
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
    public final String f76597c;

    /* JADX INFO: renamed from: d */
    public final int f76598d;

    /* JADX INFO: renamed from: f */
    public final int f76599f;

    /* JADX INFO: renamed from: g */
    public final long f76600g;

    /* JADX INFO: renamed from: h */
    public final long f76601h;

    /* JADX INFO: renamed from: i */
    private final Id3Frame[] f76602i;

    ChapterFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.f124979ID);
        this.f76597c = (String) Util.m74036j(parcel.readString());
        this.f76598d = parcel.readInt();
        this.f76599f = parcel.readInt();
        this.f76600g = parcel.readLong();
        this.f76601h = parcel.readLong();
        int i3 = parcel.readInt();
        this.f76602i = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f76602i[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String str, int i3, int i4, long j3, long j4, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.f124979ID);
        this.f76597c = str;
        this.f76598d = i3;
        this.f76599f = i4;
        this.f76600g = j3;
        this.f76601h = j4;
        this.f76602i = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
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
        return this.f76598d == chapterFrame.f76598d && this.f76599f == chapterFrame.f76599f && this.f76600g == chapterFrame.f76600g && this.f76601h == chapterFrame.f76601h && Util.m74015c(this.f76597c, chapterFrame.f76597c) && Arrays.equals(this.f76602i, chapterFrame.f76602i);
    }

    public int hashCode() {
        int i3 = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76598d) * 31) + this.f76599f) * 31) + ((int) this.f76600g)) * 31) + ((int) this.f76601h)) * 31;
        String str = this.f76597c;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76597c);
        parcel.writeInt(this.f76598d);
        parcel.writeInt(this.f76599f);
        parcel.writeLong(this.f76600g);
        parcel.writeLong(this.f76601h);
        parcel.writeInt(this.f76602i.length);
        for (Id3Frame id3Frame : this.f76602i) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
