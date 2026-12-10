package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.math.IntMath;
import com.json.mediationsdk.logger.IronSourceError;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class RtpPacket {

    /* JADX INFO: renamed from: l */
    private static final byte[] f78287l = new byte[0];

    /* JADX INFO: renamed from: a */
    public final byte f78288a;

    /* JADX INFO: renamed from: b */
    public final boolean f78289b;

    /* JADX INFO: renamed from: c */
    public final boolean f78290c;

    /* JADX INFO: renamed from: d */
    public final byte f78291d;

    /* JADX INFO: renamed from: e */
    public final boolean f78292e;

    /* JADX INFO: renamed from: f */
    public final byte f78293f;

    /* JADX INFO: renamed from: g */
    public final int f78294g;

    /* JADX INFO: renamed from: h */
    public final long f78295h;

    /* JADX INFO: renamed from: i */
    public final int f78296i;

    /* JADX INFO: renamed from: j */
    public final byte[] f78297j;

    /* JADX INFO: renamed from: k */
    public final byte[] f78298k;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f78299a;

        /* JADX INFO: renamed from: b */
        private boolean f78300b;

        /* JADX INFO: renamed from: c */
        private byte f78301c;

        /* JADX INFO: renamed from: d */
        private int f78302d;

        /* JADX INFO: renamed from: e */
        private long f78303e;

        /* JADX INFO: renamed from: f */
        private int f78304f;

        /* JADX INFO: renamed from: g */
        private byte[] f78305g = RtpPacket.f78287l;

        /* JADX INFO: renamed from: h */
        private byte[] f78306h = RtpPacket.f78287l;

        /* JADX INFO: renamed from: i */
        public RtpPacket m71851i() {
            return new RtpPacket(this);
        }

        /* JADX INFO: renamed from: j */
        public Builder m71852j(byte[] bArr) {
            Assertions.m73586e(bArr);
            this.f78305g = bArr;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m71853k(boolean z2) {
            this.f78300b = z2;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m71854l(boolean z2) {
            this.f78299a = z2;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m71855m(byte[] bArr) {
            Assertions.m73586e(bArr);
            this.f78306h = bArr;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m71856n(byte b3) {
            this.f78301c = b3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m71857o(int i3) {
            Assertions.m73582a(i3 >= 0 && i3 <= 65535);
            this.f78302d = i3 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m71858p(int i3) {
            this.f78304f = i3;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m71859q(long j3) {
            this.f78303e = j3;
            return this;
        }
    }

    private RtpPacket(Builder builder) {
        this.f78288a = (byte) 2;
        this.f78289b = builder.f78299a;
        this.f78290c = false;
        this.f78292e = builder.f78300b;
        this.f78293f = builder.f78301c;
        this.f78294g = builder.f78302d;
        this.f78295h = builder.f78303e;
        this.f78296i = builder.f78304f;
        byte[] bArr = builder.f78305g;
        this.f78297j = bArr;
        this.f78291d = (byte) (bArr.length / 4);
        this.f78298k = builder.f78306h;
    }

    /* JADX INFO: renamed from: b */
    public static int m71840b(int i3) {
        return IntMath.m81582i(i3 + 1, 65536);
    }

    /* JADX INFO: renamed from: c */
    public static int m71841c(int i3) {
        return IntMath.m81582i(i3 - 1, 65536);
    }

    /* JADX INFO: renamed from: d */
    public static RtpPacket m71842d(ParsableByteArray parsableByteArray) {
        byte[] bArr;
        if (parsableByteArray.m73855a() < 12) {
            return null;
        }
        int iM73840H = parsableByteArray.m73840H();
        byte b3 = (byte) (iM73840H >> 6);
        boolean z2 = ((iM73840H >> 5) & 1) == 1;
        byte b4 = (byte) (iM73840H & 15);
        if (b3 != 2) {
            return null;
        }
        int iM73840H2 = parsableByteArray.m73840H();
        boolean z3 = ((iM73840H2 >> 7) & 1) == 1;
        byte b5 = (byte) (iM73840H2 & 127);
        int iM73846N = parsableByteArray.m73846N();
        long jM73842J = parsableByteArray.m73842J();
        int iM73868q = parsableByteArray.m73868q();
        if (b4 > 0) {
            bArr = new byte[b4 * 4];
            for (int i3 = 0; i3 < b4; i3++) {
                parsableByteArray.m73864l(bArr, i3 * 4, 4);
            }
        } else {
            bArr = f78287l;
        }
        byte[] bArr2 = new byte[parsableByteArray.m73855a()];
        parsableByteArray.m73864l(bArr2, 0, parsableByteArray.m73855a());
        return new Builder().m71854l(z2).m71853k(z3).m71856n(b5).m71857o(iM73846N).m71859q(jM73842J).m71858p(iM73868q).m71852j(bArr).m71855m(bArr2).m71851i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtpPacket.class != obj.getClass()) {
            return false;
        }
        RtpPacket rtpPacket = (RtpPacket) obj;
        return this.f78293f == rtpPacket.f78293f && this.f78294g == rtpPacket.f78294g && this.f78292e == rtpPacket.f78292e && this.f78295h == rtpPacket.f78295h && this.f78296i == rtpPacket.f78296i;
    }

    public int hashCode() {
        int i3 = (((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f78293f) * 31) + this.f78294g) * 31) + (this.f78292e ? 1 : 0)) * 31;
        long j3 = this.f78295h;
        return ((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f78296i;
    }

    public String toString() {
        return Util.m73963D("RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", Byte.valueOf(this.f78293f), Integer.valueOf(this.f78294g), Long.valueOf(this.f78295h), Integer.valueOf(this.f78296i), Boolean.valueOf(this.f78292e));
    }
}
