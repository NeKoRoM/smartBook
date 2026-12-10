package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new Parcelable.Creator<ChapterTocFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ChapterTocFrame.1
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
    public final String f76603c;

    /* JADX INFO: renamed from: d */
    public final boolean f76604d;

    /* JADX INFO: renamed from: f */
    public final boolean f76605f;

    /* JADX INFO: renamed from: g */
    public final String[] f76606g;

    /* JADX INFO: renamed from: h */
    private final Id3Frame[] f76607h;

    ChapterTocFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.f124980ID);
        this.f76603c = (String) Util.m74036j(parcel.readString());
        this.f76604d = parcel.readByte() != 0;
        this.f76605f = parcel.readByte() != 0;
        this.f76606g = (String[]) Util.m74036j(parcel.createStringArray());
        int i3 = parcel.readInt();
        this.f76607h = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f76607h[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterTocFrame(String str, boolean z2, boolean z3, String[] strArr, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.f124980ID);
        this.f76603c = str;
        this.f76604d = z2;
        this.f76605f = z3;
        this.f76606g = strArr;
        this.f76607h = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f76604d == chapterTocFrame.f76604d && this.f76605f == chapterTocFrame.f76605f && Util.m74015c(this.f76603c, chapterTocFrame.f76603c) && Arrays.equals(this.f76606g, chapterTocFrame.f76606g) && Arrays.equals(this.f76607h, chapterTocFrame.f76607h);
    }

    public int hashCode() {
        int i3 = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.f76604d ? 1 : 0)) * 31) + (this.f76605f ? 1 : 0)) * 31;
        String str = this.f76603c;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76603c);
        parcel.writeByte(this.f76604d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76605f ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f76606g);
        parcel.writeInt(this.f76607h.length);
        for (Id3Frame id3Frame : this.f76607h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
