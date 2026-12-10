package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.u12;

/* JADX INFO: loaded from: classes12.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new C17619a();

    /* JADX INFO: renamed from: c */
    public final String f127538c;

    /* JADX INFO: renamed from: d */
    public final String f127539d;

    /* JADX INFO: renamed from: e */
    public final String f127540e;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.CommentFrame$a */
    /* JADX INFO: loaded from: classes10.dex */
    final class C17619a implements Parcelable.Creator<CommentFrame> {
        C17619a() {
        }

        @Override // android.os.Parcelable.Creator
        public final CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final CommentFrame[] newArray(int i3) {
            return new CommentFrame[i3];
        }
    }

    CommentFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame.f124981ID);
        this.f127538c = (String) u12.m141291a(parcel.readString());
        this.f127539d = (String) u12.m141291a(parcel.readString());
        this.f127540e = (String) u12.m141291a(parcel.readString());
    }

    public CommentFrame(String str, String str2, String str3) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame.f124981ID);
        this.f127538c = str;
        this.f127539d = str2;
        this.f127540e = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return u12.m141302a(this.f127539d, commentFrame.f127539d) && u12.m141302a(this.f127538c, commentFrame.f127538c) && u12.m141302a(this.f127540e, commentFrame.f127540e);
    }

    public final int hashCode() {
        String str = this.f127538c;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f127539d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f127540e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": language=" + this.f127538c + ", description=" + this.f127539d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127545b);
        parcel.writeString(this.f127538c);
        parcel.writeString(this.f127540e);
    }
}
