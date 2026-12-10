package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new Parcelable.Creator<UrlLinkFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.UrlLinkFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame[] newArray(int i3) {
            return new UrlLinkFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f76634c;

    /* JADX INFO: renamed from: d */
    public final String f76635d;

    UrlLinkFrame(Parcel parcel) {
        super((String) Util.m74036j(parcel.readString()));
        this.f76634c = parcel.readString();
        this.f76635d = (String) Util.m74036j(parcel.readString());
    }

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f76634c = str2;
        this.f76635d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f76620b.equals(urlLinkFrame.f76620b) && Util.m74015c(this.f76634c, urlLinkFrame.f76634c) && Util.m74015c(this.f76635d, urlLinkFrame.f76635d);
    }

    public int hashCode() {
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76620b.hashCode()) * 31;
        String str = this.f76634c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76635d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f76620b + ": url=" + this.f76635d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76620b);
        parcel.writeString(this.f76634c);
        parcel.writeString(this.f76635d);
    }
}
