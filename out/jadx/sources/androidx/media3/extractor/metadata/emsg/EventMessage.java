package androidx.media3.extractor.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: b */
    public final String f44282b;

    /* JADX INFO: renamed from: c */
    public final String f44283c;

    /* JADX INFO: renamed from: d */
    public final long f44284d;

    /* JADX INFO: renamed from: f */
    public final long f44285f;

    /* JADX INFO: renamed from: g */
    public final byte[] f44286g;

    /* JADX INFO: renamed from: h */
    private int f44287h;

    /* JADX INFO: renamed from: i */
    private static final Format f44280i = new Format.Builder().m31909i0(MimeTypes.APPLICATION_ID3).m31882H();

    /* JADX INFO: renamed from: j */
    private static final Format f44281j = new Format.Builder().m31909i0(MimeTypes.APPLICATION_SCTE35).m31882H();
    public static final Parcelable.Creator<EventMessage> CREATOR = new Parcelable.Creator<EventMessage>() { // from class: androidx.media3.extractor.metadata.emsg.EventMessage.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i3) {
            return new EventMessage[i3];
        }
    };

    EventMessage(Parcel parcel) {
        this.f44282b = (String) Util.m32999i(parcel.readString());
        this.f44283c = (String) Util.m32999i(parcel.readString());
        this.f44284d = parcel.readLong();
        this.f44285f = parcel.readLong();
        this.f44286g = (byte[]) Util.m32999i(parcel.createByteArray());
    }

    public EventMessage(String str, String str2, long j3, long j4, byte[] bArr) {
        this.f44282b = str;
        this.f44283c = str2;
        this.f44284d = j3;
        this.f44285f = j4;
        this.f44286g = bArr;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public /* synthetic */ void mo32110K1(MediaMetadata.Builder builder) {
        AbstractC2541x.m33062c(this, builder);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f44284d == eventMessage.f44284d && this.f44285f == eventMessage.f44285f && Util.m32981c(this.f44282b, eventMessage.f44282b) && Util.m32981c(this.f44283c, eventMessage.f44283c) && Arrays.equals(this.f44286g, eventMessage.f44286g);
    }

    public int hashCode() {
        if (this.f44287h == 0) {
            String str = this.f44282b;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f44283c;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j3 = this.f44284d;
            int i3 = (((iHashCode + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f44285f;
            this.f44287h = ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + Arrays.hashCode(this.f44286g);
        }
        return this.f44287h;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f44282b + ", id=" + this.f44285f + ", durationMs=" + this.f44284d + ", value=" + this.f44283c;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public byte[] mo32111u() {
        if (mo32112v() != null) {
            return this.f44286g;
        }
        return null;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public Format mo32112v() {
        String str = this.f44282b;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f44281j;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f44280i;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44282b);
        parcel.writeString(this.f44283c);
        parcel.writeLong(this.f44284d);
        parcel.writeLong(this.f44285f);
        parcel.writeByteArray(this.f44286g);
    }
}
