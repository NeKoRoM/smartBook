package com.monetization.ads.exo.metadata.vorbis;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes12.dex */
public final class VorbisComment extends com.monetization.ads.exo.metadata.flac.VorbisComment {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new C17648a();

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.vorbis.VorbisComment$a */
    /* JADX INFO: loaded from: classes7.dex */
    final class C17648a implements Parcelable.Creator<VorbisComment> {
        C17648a() {
        }

        @Override // android.os.Parcelable.Creator
        public final VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final VorbisComment[] newArray(int i3) {
            return new VorbisComment[i3];
        }
    }

    VorbisComment(Parcel parcel) {
        super(parcel);
    }

    public VorbisComment(String str, String str2) {
        super(str, str2);
    }
}
