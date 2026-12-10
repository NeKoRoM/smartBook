package com.monetization.ads.exo.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: b */
    public final String f127497b;

    /* JADX INFO: renamed from: c */
    public final String f127498c;

    /* JADX INFO: renamed from: d */
    public final long f127499d;

    /* JADX INFO: renamed from: e */
    public final long f127500e;

    /* JADX INFO: renamed from: f */
    public final byte[] f127501f;

    /* JADX INFO: renamed from: g */
    private int f127502g;

    /* JADX INFO: renamed from: h */
    private static final k80 f127495h = new k80.C21912a().m138037e(MimeTypes.APPLICATION_ID3).m138026a();

    /* JADX INFO: renamed from: i */
    private static final k80 f127496i = new k80.C21912a().m138037e(MimeTypes.APPLICATION_SCTE35).m138026a();
    public static final Parcelable.Creator<EventMessage> CREATOR = new C17610a();

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.emsg.EventMessage$a */
    /* JADX INFO: loaded from: classes6.dex */
    final class C17610a implements Parcelable.Creator<EventMessage> {
        C17610a() {
        }

        @Override // android.os.Parcelable.Creator
        public final EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final EventMessage[] newArray(int i3) {
            return new EventMessage[i3];
        }
    }

    EventMessage(Parcel parcel) {
        this.f127497b = (String) u12.m141291a(parcel.readString());
        this.f127498c = (String) u12.m141291a(parcel.readString());
        this.f127499d = parcel.readLong();
        this.f127500e = parcel.readLong();
        this.f127501f = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    public EventMessage(String str, String str2, long j3, long j4, byte[] bArr) {
        this.f127497b = str;
        this.f127498c = str2;
        this.f127499d = j3;
        this.f127500e = j4;
        this.f127501f = bArr;
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    @Nullable
    /* JADX INFO: renamed from: a */
    public final k80 mo116247a() {
        String str = this.f127497b;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f127496i;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f127495h;
            default:
                return null;
        }
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo116248a(ur0.C22579a c22579a) {
        AbstractC17608b.m116259b(this, c22579a);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    @Nullable
    /* JADX INFO: renamed from: b */
    public final byte[] mo116249b() {
        if (mo116247a() != null) {
            return this.f127501f;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f127499d == eventMessage.f127499d && this.f127500e == eventMessage.f127500e && u12.m141302a(this.f127497b, eventMessage.f127497b) && u12.m141302a(this.f127498c, eventMessage.f127498c) && Arrays.equals(this.f127501f, eventMessage.f127501f);
    }

    public final int hashCode() {
        if (this.f127502g == 0) {
            String str = this.f127497b;
            int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f127498c;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j3 = this.f127499d;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f127500e;
            this.f127502g = Arrays.hashCode(this.f127501f) + ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31);
        }
        return this.f127502g;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f127497b + ", id=" + this.f127500e + ", durationMs=" + this.f127499d + ", value=" + this.f127498c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127497b);
        parcel.writeString(this.f127498c);
        parcel.writeLong(this.f127499d);
        parcel.writeLong(this.f127500e);
        parcel.writeByteArray(this.f127501f);
    }
}
