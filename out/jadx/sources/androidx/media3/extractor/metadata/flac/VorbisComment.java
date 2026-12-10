package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Ascii;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new Parcelable.Creator<VorbisComment>() { // from class: androidx.media3.extractor.metadata.flac.VorbisComment.1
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
    public final String f44298b;

    /* JADX INFO: renamed from: c */
    public final String f44299c;

    protected VorbisComment(Parcel parcel) {
        this.f44298b = (String) Util.m32999i(parcel.readString());
        this.f44299c = (String) Util.m32999i(parcel.readString());
    }

    public VorbisComment(String str, String str2) {
        this.f44298b = Ascii.m79171g(str);
        this.f44299c = str2;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public void mo32110K1(MediaMetadata.Builder builder) {
        String str = this.f44298b;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                builder.m32072N(this.f44299c);
                break;
            case "TITLE":
                builder.m32097m0(this.f44299c);
                break;
            case "DESCRIPTION":
                builder.m32079U(this.f44299c);
                break;
            case "ALBUMARTIST":
                builder.m32071M(this.f44299c);
                break;
            case "ARTIST":
                builder.m32073O(this.f44299c);
                break;
        }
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
        return this.f44298b.equals(vorbisComment.f44298b) && this.f44299c.equals(vorbisComment.f44299c);
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44298b.hashCode()) * 31) + this.f44299c.hashCode();
    }

    public String toString() {
        return "VC: " + this.f44298b + C14170v8.i.f104242b + this.f44299c;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo32111u() {
        return AbstractC2541x.m33060a(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo32112v() {
        return AbstractC2541x.m33061b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44298b);
        parcel.writeString(this.f44299c);
    }
}
