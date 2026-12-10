package com.yandex.mobile.ads.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14244x8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.io.IOException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class de0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final int[] f151486a = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, C14244x8.f104567l, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, 252, BuildConfig.API_LEVEL, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final byte[] f151487b = {Ascii.f52480CR, Ascii.ETB, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.CAN, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52483FS, 6, 10, 10, Ascii.f52482FF, Ascii.f52480CR, 6, 8, Ascii.f52493VT, 10, 10, 8, Ascii.f52493VT, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, Ascii.f52489SI, 6, Ascii.f52482FF, 10, Ascii.f52480CR, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, Ascii.f52480CR, 19, Ascii.f52480CR, Ascii.f52490SO, 6, Ascii.f52489SI, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, Ascii.f52489SI, Ascii.f52493VT, Ascii.f52490SO, Ascii.f52480CR, Ascii.f52483FS, Ascii.DC4, Ascii.SYN, Ascii.DC4, Ascii.DC4, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.CAN, Ascii.ETB, Ascii.CAN, Ascii.CAN, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.CAN, Ascii.SYN, Ascii.NAK, Ascii.DC4, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.ETB, Ascii.SYN, Ascii.SYN, Ascii.CAN, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.NAK, Ascii.SYN, Ascii.NAK, Ascii.ETB, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.DC4, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.SUB, Ascii.SUB, Ascii.DC4, 19, Ascii.SYN, Ascii.ETB, Ascii.SYN, Ascii.f52481EM, Ascii.SUB, Ascii.SUB, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.SUB, Ascii.CAN, Ascii.f52481EM, 19, Ascii.NAK, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.SUB, Ascii.ESC, Ascii.CAN, Ascii.NAK, Ascii.NAK, Ascii.SUB, Ascii.SUB, Ascii.f52483FS, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.DC4, Ascii.CAN, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.NAK, Ascii.NAK, Ascii.ETB, Ascii.SYN, Ascii.SYN, Ascii.f52481EM, Ascii.f52481EM, Ascii.CAN, Ascii.CAN, Ascii.SUB, Ascii.ETB, Ascii.SUB, Ascii.ESC, Ascii.SUB, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.f52483FS, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.SUB};

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final C21475a f151488c = new C21475a();

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f151489d = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.de0$a */
    private static final class C21475a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final C21475a[] f151490a;

        /* JADX INFO: renamed from: b */
        private final int f151491b;

        /* JADX INFO: renamed from: c */
        private final int f151492c;

        public C21475a() {
            this.f151490a = new C21475a[256];
            this.f151491b = 0;
            this.f151492c = 0;
        }

        public C21475a(int i3, int i4) {
            this.f151490a = null;
            this.f151491b = i3;
            int i5 = i4 & 7;
            this.f151492c = i5 == 0 ? 8 : i5;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final C21475a[] m135440a() {
            return this.f151490a;
        }

        /* JADX INFO: renamed from: b */
        public final int m135441b() {
            return this.f151491b;
        }

        /* JADX INFO: renamed from: c */
        public final int m135442c() {
            return this.f151492c;
        }
    }

    static {
        for (int i3 = 0; i3 < 256; i3++) {
            m135437a(i3, f151486a[i3], f151487b[i3]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m135436a(@NotNull ByteString bytes) {
        Intrinsics.m151744j(bytes, "bytes");
        int size = bytes.size();
        long j3 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            byte b3 = bytes.getByte(i3);
            byte[] bArr = v12.f159682a;
            j3 += (long) f151487b[b3 & 255];
        }
        return (int) ((j3 + ((long) 7)) >> 3);
    }

    /* JADX INFO: renamed from: a */
    private static void m135437a(int i3, int i4, int i5) {
        C21475a c21475a = new C21475a(i3, i5);
        C21475a c21475a2 = f151488c;
        while (i5 > 8) {
            i5 -= 8;
            int i6 = (i4 >>> i5) & 255;
            C21475a[] c21475aArrM135440a = c21475a2.m135440a();
            Intrinsics.m151741g(c21475aArrM135440a);
            C21475a c21475a3 = c21475aArrM135440a[i6];
            if (c21475a3 == null) {
                c21475a3 = new C21475a();
                c21475aArrM135440a[i6] = c21475a3;
            }
            c21475a2 = c21475a3;
        }
        int i7 = 8 - i5;
        int i8 = (i4 << i7) & 255;
        C21475a[] c21475aArrM135440a2 = c21475a2.m135440a();
        Intrinsics.m151741g(c21475aArrM135440a2);
        ArraysKt.m150888y(c21475aArrM135440a2, c21475a, i8, (1 << i7) + i8);
    }

    /* JADX INFO: renamed from: a */
    public static void m135438a(@NotNull BufferedSource source, long j3, @NotNull Buffer sink) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(sink, "sink");
        C21475a c21475a = f151488c;
        int i3 = 0;
        int iM135442c = 0;
        for (long j4 = 0; j4 < j3; j4++) {
            byte b3 = source.readByte();
            byte[] bArr = v12.f159682a;
            i3 = (i3 << 8) | (b3 & 255);
            iM135442c += 8;
            while (iM135442c >= 8) {
                C21475a[] c21475aArrM135440a = c21475a.m135440a();
                Intrinsics.m151741g(c21475aArrM135440a);
                c21475a = c21475aArrM135440a[(i3 >>> (iM135442c - 8)) & 255];
                Intrinsics.m151741g(c21475a);
                if (c21475a.m135440a() == null) {
                    sink.writeByte(c21475a.m135441b());
                    iM135442c -= c21475a.m135442c();
                    c21475a = f151488c;
                } else {
                    iM135442c -= 8;
                }
            }
        }
        while (iM135442c > 0) {
            C21475a[] c21475aArrM135440a2 = c21475a.m135440a();
            Intrinsics.m151741g(c21475aArrM135440a2);
            C21475a c21475a2 = c21475aArrM135440a2[(i3 << (8 - iM135442c)) & 255];
            Intrinsics.m151741g(c21475a2);
            if (c21475a2.m135440a() != null || c21475a2.m135442c() > iM135442c) {
                return;
            }
            sink.writeByte(c21475a2.m135441b());
            iM135442c -= c21475a2.m135442c();
            c21475a = f151488c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m135439a(@NotNull ByteString source, @NotNull Buffer sink) throws IOException {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(sink, "sink");
        int size = source.size();
        long j3 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            byte b3 = source.getByte(i4);
            byte[] bArr = v12.f159682a;
            int i5 = b3 & 255;
            int i6 = f151486a[i5];
            byte b4 = f151487b[i5];
            j3 = (j3 << b4) | ((long) i6);
            i3 += b4;
            while (i3 >= 8) {
                i3 -= 8;
                sink.writeByte((int) (j3 >> i3));
            }
        }
        if (i3 > 0) {
            sink.writeByte((int) ((j3 << (8 - i3)) | (255 >>> i3)));
        }
    }
}
