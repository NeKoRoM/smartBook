package com.monetization.ads.exo.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new C17612a();

    /* JADX INFO: renamed from: b */
    public final String f127511b;

    /* JADX INFO: renamed from: c */
    public final String f127512c;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.flac.VorbisComment$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class C17612a implements Parcelable.Creator<VorbisComment> {
        C17612a() {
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

    protected VorbisComment(Parcel parcel) {
        this.f127511b = (String) u12.m141291a(parcel.readString());
        this.f127512c = (String) u12.m141291a(parcel.readString());
    }

    public VorbisComment(String str, String str2) {
        this.f127511b = str;
        this.f127512c = str2;
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public final void mo116248a(ur0.C22579a c22579a) {
        String str = this.f127511b;
        str.getClass();
        switch (str) {
            case "ALBUM":
                c22579a.m141739b(this.f127512c);
                break;
            case "TITLE":
                c22579a.m141752i(this.f127512c);
                break;
            case "DESCRIPTION":
                c22579a.m141747f(this.f127512c);
                break;
            case "ALBUMARTIST":
                c22579a.m141737a(this.f127512c);
                break;
            case "ARTIST":
                c22579a.m141741c(this.f127512c);
                break;
        }
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: b */
    public /* synthetic */ byte[] mo116249b() {
        return AbstractC17608b.m116260c(this);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.f127511b.equals(vorbisComment.f127511b) && this.f127512c.equals(vorbisComment.f127512c);
    }

    public final int hashCode() {
        return this.f127512c.hashCode() + C22159o3.m139341a(this.f127511b, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31);
    }

    public final String toString() {
        return "VC: " + this.f127511b + C14170v8.i.f104242b + this.f127512c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127511b);
        parcel.writeString(this.f127512c);
    }
}
