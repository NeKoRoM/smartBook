package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new Parcelable.Creator<InternalFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.InternalFrame.1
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
    public final String f76621c;

    /* JADX INFO: renamed from: d */
    public final String f76622d;

    /* JADX INFO: renamed from: f */
    public final String f76623f;

    InternalFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame.f124984ID);
        this.f76621c = (String) Util.m74036j(parcel.readString());
        this.f76622d = (String) Util.m74036j(parcel.readString());
        this.f76623f = (String) Util.m74036j(parcel.readString());
    }

    public InternalFrame(String str, String str2, String str3) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame.f124984ID);
        this.f76621c = str;
        this.f76622d = str2;
        this.f76623f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return Util.m74015c(this.f76622d, internalFrame.f76622d) && Util.m74015c(this.f76621c, internalFrame.f76621c) && Util.m74015c(this.f76623f, internalFrame.f76623f);
    }

    public int hashCode() {
        String str = this.f76621c;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76622d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76623f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f76620b + ": domain=" + this.f76621c + ", description=" + this.f76622d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76620b);
        parcel.writeString(this.f76621c);
        parcel.writeString(this.f76623f);
    }
}
