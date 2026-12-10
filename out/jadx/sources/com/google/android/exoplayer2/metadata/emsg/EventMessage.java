package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: b */
    public final String f76562b;

    /* JADX INFO: renamed from: c */
    public final String f76563c;

    /* JADX INFO: renamed from: d */
    public final long f76564d;

    /* JADX INFO: renamed from: f */
    public final long f76565f;

    /* JADX INFO: renamed from: g */
    public final byte[] f76566g;

    /* JADX INFO: renamed from: h */
    private int f76567h;

    /* JADX INFO: renamed from: i */
    private static final Format f76560i = new Format.Builder().m67634g0(MimeTypes.APPLICATION_ID3).m67608G();

    /* JADX INFO: renamed from: j */
    private static final Format f76561j = new Format.Builder().m67634g0(MimeTypes.APPLICATION_SCTE35).m67608G();
    public static final Parcelable.Creator<EventMessage> CREATOR = new Parcelable.Creator<EventMessage>() { // from class: com.google.android.exoplayer2.metadata.emsg.EventMessage.1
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
        this.f76562b = (String) Util.m74036j(parcel.readString());
        this.f76563c = (String) Util.m74036j(parcel.readString());
        this.f76564d = parcel.readLong();
        this.f76565f = parcel.readLong();
        this.f76566g = (byte[]) Util.m74036j(parcel.createByteArray());
    }

    public EventMessage(String str, String str2, long j3, long j4, byte[] bArr) {
        this.f76562b = str;
        this.f76563c = str2;
        this.f76564d = j3;
        this.f76565f = j4;
        this.f76566g = bArr;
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
        return this.f76564d == eventMessage.f76564d && this.f76565f == eventMessage.f76565f && Util.m74015c(this.f76562b, eventMessage.f76562b) && Util.m74015c(this.f76563c, eventMessage.f76563c) && Arrays.equals(this.f76566g, eventMessage.f76566g);
    }

    public int hashCode() {
        if (this.f76567h == 0) {
            String str = this.f76562b;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f76563c;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j3 = this.f76564d;
            int i3 = (((iHashCode + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f76565f;
            this.f76567h = ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + Arrays.hashCode(this.f76566g);
        }
        return this.f76567h;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f76562b + ", id=" + this.f76565f + ", durationMs=" + this.f76564d + ", value=" + this.f76563c;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public byte[] mo69029u() {
        if (mo69030v() != null) {
            return this.f76566g;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public Format mo69030v() {
        String str = this.f76562b;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f76561j;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f76560i;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76562b);
        parcel.writeString(this.f76563c);
        parcel.writeLong(this.f76564d);
        parcel.writeLong(this.f76565f);
        parcel.writeByteArray(this.f76566g);
    }
}
