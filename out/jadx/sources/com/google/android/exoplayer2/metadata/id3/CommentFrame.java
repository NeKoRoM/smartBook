package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new Parcelable.Creator<CommentFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.CommentFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommentFrame[] newArray(int i3) {
            return new CommentFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f76608c;

    /* JADX INFO: renamed from: d */
    public final String f76609d;

    /* JADX INFO: renamed from: f */
    public final String f76610f;

    CommentFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame.f124981ID);
        this.f76608c = (String) Util.m74036j(parcel.readString());
        this.f76609d = (String) Util.m74036j(parcel.readString());
        this.f76610f = (String) Util.m74036j(parcel.readString());
    }

    public CommentFrame(String str, String str2, String str3) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame.f124981ID);
        this.f76608c = str;
        this.f76609d = str2;
        this.f76610f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return Util.m74015c(this.f76609d, commentFrame.f76609d) && Util.m74015c(this.f76608c, commentFrame.f76608c) && Util.m74015c(this.f76610f, commentFrame.f76610f);
    }

    public int hashCode() {
        String str = this.f76608c;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76609d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76610f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f76620b + ": language=" + this.f76608c + ", description=" + this.f76609d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76620b);
        parcel.writeString(this.f76608c);
        parcel.writeString(this.f76610f);
    }
}
