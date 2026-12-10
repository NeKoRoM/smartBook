package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new Parcelable.Creator<PictureFrame>() { // from class: com.google.android.exoplayer2.metadata.flac.PictureFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i3) {
            return new PictureFrame[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f76570b;

    /* JADX INFO: renamed from: c */
    public final String f76571c;

    /* JADX INFO: renamed from: d */
    public final String f76572d;

    /* JADX INFO: renamed from: f */
    public final int f76573f;

    /* JADX INFO: renamed from: g */
    public final int f76574g;

    /* JADX INFO: renamed from: h */
    public final int f76575h;

    /* JADX INFO: renamed from: i */
    public final int f76576i;

    /* JADX INFO: renamed from: j */
    public final byte[] f76577j;

    public PictureFrame(int i3, String str, String str2, int i4, int i5, int i6, int i7, byte[] bArr) {
        this.f76570b = i3;
        this.f76571c = str;
        this.f76572d = str2;
        this.f76573f = i4;
        this.f76574g = i5;
        this.f76575h = i6;
        this.f76576i = i7;
        this.f76577j = bArr;
    }

    PictureFrame(Parcel parcel) {
        this.f76570b = parcel.readInt();
        this.f76571c = (String) Util.m74036j(parcel.readString());
        this.f76572d = (String) Util.m74036j(parcel.readString());
        this.f76573f = parcel.readInt();
        this.f76574g = parcel.readInt();
        this.f76575h = parcel.readInt();
        this.f76576i = parcel.readInt();
        this.f76577j = (byte[]) Util.m74036j(parcel.createByteArray());
    }

    /* JADX INFO: renamed from: a */
    public static PictureFrame m70296a(ParsableByteArray parsableByteArray) {
        int iM73868q = parsableByteArray.m73868q();
        String strM73838F = parsableByteArray.m73838F(parsableByteArray.m73868q(), Charsets.f85966a);
        String strM73837E = parsableByteArray.m73837E(parsableByteArray.m73868q());
        int iM73868q2 = parsableByteArray.m73868q();
        int iM73868q3 = parsableByteArray.m73868q();
        int iM73868q4 = parsableByteArray.m73868q();
        int iM73868q5 = parsableByteArray.m73868q();
        int iM73868q6 = parsableByteArray.m73868q();
        byte[] bArr = new byte[iM73868q6];
        parsableByteArray.m73864l(bArr, 0, iM73868q6);
        return new PictureFrame(iM73868q, strM73838F, strM73837E, iM73868q2, iM73868q3, iM73868q4, iM73868q5, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f76570b == pictureFrame.f76570b && this.f76571c.equals(pictureFrame.f76571c) && this.f76572d.equals(pictureFrame.f76572d) && this.f76573f == pictureFrame.f76573f && this.f76574g == pictureFrame.f76574g && this.f76575h == pictureFrame.f76575h && this.f76576i == pictureFrame.f76576i && Arrays.equals(this.f76577j, pictureFrame.f76577j);
    }

    public int hashCode() {
        return ((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76570b) * 31) + this.f76571c.hashCode()) * 31) + this.f76572d.hashCode()) * 31) + this.f76573f) * 31) + this.f76574g) * 31) + this.f76575h) * 31) + this.f76576i) * 31) + Arrays.hashCode(this.f76577j);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public void mo69028p(MediaMetadata.Builder builder) {
        builder.m67785I(this.f76577j, this.f76570b);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f76571c + ", description=" + this.f76572d;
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
        parcel.writeInt(this.f76570b);
        parcel.writeString(this.f76571c);
        parcel.writeString(this.f76572d);
        parcel.writeInt(this.f76573f);
        parcel.writeInt(this.f76574g);
        parcel.writeInt(this.f76575h);
        parcel.writeInt(this.f76576i);
        parcel.writeByteArray(this.f76577j);
    }
}
