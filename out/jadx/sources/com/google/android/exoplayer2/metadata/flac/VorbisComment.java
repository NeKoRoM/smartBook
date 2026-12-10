package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new Parcelable.Creator<VorbisComment>() { // from class: com.google.android.exoplayer2.metadata.flac.VorbisComment.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i3) {
            return new VorbisComment[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final String f76578b;

    /* JADX INFO: renamed from: c */
    public final String f76579c;

    protected VorbisComment(Parcel parcel) {
        this.f76578b = (String) Util.m74036j(parcel.readString());
        this.f76579c = (String) Util.m74036j(parcel.readString());
    }

    public VorbisComment(String str, String str2) {
        this.f76578b = str;
        this.f76579c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.f76578b.equals(vorbisComment.f76578b) && this.f76579c.equals(vorbisComment.f76579c);
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76578b.hashCode()) * 31) + this.f76579c.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public void mo69028p(MediaMetadata.Builder builder) {
        String str = this.f76578b;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                builder.m67790N(this.f76579c);
                break;
            case "TITLE":
                builder.m67815m0(this.f76579c);
                break;
            case "DESCRIPTION":
                builder.m67797U(this.f76579c);
                break;
            case "ALBUMARTIST":
                builder.m67789M(this.f76579c);
                break;
            case "ARTIST":
                builder.m67791O(this.f76579c);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.f76578b + C14170v8.i.f104242b + this.f76579c;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo69029u() {
        return AbstractC9953a.m70285a(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo69030v() {
        return AbstractC9953a.m70286b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76578b);
        parcel.writeString(this.f76579c);
    }
}
