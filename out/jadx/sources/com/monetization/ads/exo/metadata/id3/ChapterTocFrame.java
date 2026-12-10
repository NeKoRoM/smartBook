package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new C17618a();

    /* JADX INFO: renamed from: c */
    public final String f127533c;

    /* JADX INFO: renamed from: d */
    public final boolean f127534d;

    /* JADX INFO: renamed from: e */
    public final boolean f127535e;

    /* JADX INFO: renamed from: f */
    public final String[] f127536f;

    /* JADX INFO: renamed from: g */
    private final Id3Frame[] f127537g;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.ChapterTocFrame$a */
    /* JADX INFO: loaded from: classes12.dex */
    final class C17618a implements Parcelable.Creator<ChapterTocFrame> {
        C17618a() {
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterTocFrame[] newArray(int i3) {
            return new ChapterTocFrame[i3];
        }
    }

    ChapterTocFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.f124980ID);
        this.f127533c = (String) u12.m141291a(parcel.readString());
        this.f127534d = parcel.readByte() != 0;
        this.f127535e = parcel.readByte() != 0;
        this.f127536f = (String[]) u12.m141291a(parcel.createStringArray());
        int i3 = parcel.readInt();
        this.f127537g = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f127537g[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterTocFrame(String str, boolean z2, boolean z3, String[] strArr, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.f124980ID);
        this.f127533c = str;
        this.f127534d = z2;
        this.f127535e = z3;
        this.f127536f = strArr;
        this.f127537g = id3FrameArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f127534d == chapterTocFrame.f127534d && this.f127535e == chapterTocFrame.f127535e && u12.m141302a(this.f127533c, chapterTocFrame.f127533c) && Arrays.equals(this.f127536f, chapterTocFrame.f127536f) && Arrays.equals(this.f127537g, chapterTocFrame.f127537g);
    }

    public final int hashCode() {
        int i3 = ((((this.f127534d ? 1 : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + (this.f127535e ? 1 : 0)) * 31;
        String str = this.f127533c;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127533c);
        parcel.writeByte(this.f127534d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f127535e ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f127536f);
        parcel.writeInt(this.f127537g.length);
        for (Id3Frame id3Frame : this.f127537g) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
