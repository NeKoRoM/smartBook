package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new C17617a();

    /* JADX INFO: renamed from: c */
    public final String f127527c;

    /* JADX INFO: renamed from: d */
    public final int f127528d;

    /* JADX INFO: renamed from: e */
    public final int f127529e;

    /* JADX INFO: renamed from: f */
    public final long f127530f;

    /* JADX INFO: renamed from: g */
    public final long f127531g;

    /* JADX INFO: renamed from: h */
    private final Id3Frame[] f127532h;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.ChapterFrame$a */
    /* JADX INFO: loaded from: classes10.dex */
    final class C17617a implements Parcelable.Creator<ChapterFrame> {
        C17617a() {
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterFrame[] newArray(int i3) {
            return new ChapterFrame[i3];
        }
    }

    ChapterFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.f124979ID);
        this.f127527c = (String) u12.m141291a(parcel.readString());
        this.f127528d = parcel.readInt();
        this.f127529e = parcel.readInt();
        this.f127530f = parcel.readLong();
        this.f127531g = parcel.readLong();
        int i3 = parcel.readInt();
        this.f127532h = new Id3Frame[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f127532h[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String str, int i3, int i4, long j3, long j4, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.f124979ID);
        this.f127527c = str;
        this.f127528d = i3;
        this.f127529e = i4;
        this.f127530f = j3;
        this.f127531g = j4;
        this.f127532h = id3FrameArr;
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f127528d == chapterFrame.f127528d && this.f127529e == chapterFrame.f127529e && this.f127530f == chapterFrame.f127530f && this.f127531g == chapterFrame.f127531g && u12.m141302a(this.f127527c, chapterFrame.f127527c) && Arrays.equals(this.f127532h, chapterFrame.f127532h);
    }

    public final int hashCode() {
        int i3 = (((((((this.f127528d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f127529e) * 31) + ((int) this.f127530f)) * 31) + ((int) this.f127531g)) * 31;
        String str = this.f127527c;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127527c);
        parcel.writeInt(this.f127528d);
        parcel.writeInt(this.f127529e);
        parcel.writeLong(this.f127530f);
        parcel.writeLong(this.f127531g);
        parcel.writeInt(this.f127532h.length);
        for (Id3Frame id3Frame : this.f127532h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
