package com.google.android.exoplayer2.util;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class SntpClient {

    /* JADX INFO: renamed from: a */
    private static final Object f80590a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f80591b = new Object();

    /* JADX INFO: renamed from: c */
    private static boolean f80592c = false;

    /* JADX INFO: renamed from: d */
    private static long f80593d = 0;

    /* JADX INFO: renamed from: e */
    private static String f80594e = "time.android.com";

    /* JADX INFO: loaded from: classes5.dex */
    public interface InitializationCallback {
        /* JADX INFO: renamed from: a */
        void mo71304a(IOException iOException);

        /* JADX INFO: renamed from: b */
        void mo71305b();
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class NtpTimeCallback implements Loader.Callback<Loader.Loadable> {

        /* JADX INFO: renamed from: b */
        private final InitializationCallback f80595b;

        public NtpTimeCallback(InitializationCallback initializationCallback) {
            this.f80595b = initializationCallback;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: F */
        public void mo70894F(Loader.Loadable loadable, long j3, long j4, boolean z2) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: I */
        public void mo70895I(Loader.Loadable loadable, long j3, long j4) {
            if (this.f80595b != null) {
                if (SntpClient.m73911k()) {
                    this.f80595b.mo71305b();
                } else {
                    this.f80595b.mo71304a(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: P */
        public Loader.LoadErrorAction mo70901P(Loader.Loadable loadable, long j3, long j4, IOException iOException, int i3) {
            InitializationCallback initializationCallback = this.f80595b;
            if (initializationCallback != null) {
                initializationCallback.mo71304a(iOException);
            }
            return Loader.f80150f;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class NtpTimeLoadable implements Loader.Loadable {
        private NtpTimeLoadable() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() {
            synchronized (SntpClient.f80590a) {
                synchronized (SntpClient.f80591b) {
                    if (SntpClient.f80592c) {
                        return;
                    }
                    long jM73912l = SntpClient.m73912l();
                    synchronized (SntpClient.f80591b) {
                        long unused = SntpClient.f80593d = jM73912l;
                        boolean unused2 = SntpClient.f80592c = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m73907g(byte b3, byte b4, int i3, long j3) throws IOException {
        if (b3 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b4 != 4 && b4 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b4));
        }
        if (i3 != 0 && i3 <= 15) {
            if (j3 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i3);
        }
    }

    /* JADX INFO: renamed from: h */
    public static long m73908h() {
        long j3;
        synchronized (f80591b) {
            try {
                j3 = f80592c ? f80593d : C16907C.TIME_UNSET;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j3;
    }

    /* JADX INFO: renamed from: i */
    public static String m73909i() {
        String str;
        synchronized (f80591b) {
            str = f80594e;
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static void m73910j(Loader loader, InitializationCallback initializationCallback) {
        if (m73911k()) {
            if (initializationCallback != null) {
                initializationCallback.mo71305b();
            }
        } else {
            if (loader == null) {
                loader = new Loader("SntpClient");
            }
            loader.m73370m(new NtpTimeLoadable(), new NtpTimeCallback(initializationCallback), 1);
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m73911k() {
        boolean z2;
        synchronized (f80591b) {
            z2 = f80592c;
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static long m73912l() throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(m73909i());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = Ascii.ESC;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            m73915o(bArr, 40, jCurrentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
            long j3 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
            byte b3 = bArr[0];
            int i3 = bArr[1] & 255;
            long jM73914n = m73914n(bArr, 24);
            long jM73914n2 = m73914n(bArr, 32);
            long jM73914n3 = m73914n(bArr, 40);
            m73907g((byte) ((b3 >> 6) & 3), (byte) (b3 & 7), i3, jM73914n3);
            long j4 = (j3 + (((jM73914n2 - jM73914n) + (jM73914n3 - j3)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j4;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private static long m73913m(byte[] bArr, int i3) {
        int i4 = bArr[i3];
        int i5 = bArr[i3 + 1];
        int i6 = bArr[i3 + 2];
        int i7 = bArr[i3 + 3];
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        if ((i7 & 128) == 128) {
            i7 = (i7 & 127) + 128;
        }
        return (((long) i4) << 24) + (((long) i5) << 16) + (((long) i6) << 8) + ((long) i7);
    }

    /* JADX INFO: renamed from: n */
    private static long m73914n(byte[] bArr, int i3) {
        long jM73913m = m73913m(bArr, i3);
        long jM73913m2 = m73913m(bArr, i3 + 4);
        if (jM73913m == 0 && jM73913m2 == 0) {
            return 0L;
        }
        return ((jM73913m - 2208988800L) * 1000) + ((jM73913m2 * 1000) / 4294967296L);
    }

    /* JADX INFO: renamed from: o */
    private static void m73915o(byte[] bArr, int i3, long j3) {
        if (j3 == 0) {
            Arrays.fill(bArr, i3, i3 + 8, (byte) 0);
            return;
        }
        long j4 = j3 / 1000;
        long j5 = j3 - (j4 * 1000);
        long j6 = j4 + 2208988800L;
        bArr[i3] = (byte) (j6 >> 24);
        bArr[i3 + 1] = (byte) (j6 >> 16);
        bArr[i3 + 2] = (byte) (j6 >> 8);
        bArr[i3 + 3] = (byte) j6;
        long j7 = (j5 * 4294967296L) / 1000;
        bArr[i3 + 4] = (byte) (j7 >> 24);
        bArr[i3 + 5] = (byte) (j7 >> 16);
        bArr[i3 + 6] = (byte) (j7 >> 8);
        bArr[i3 + 7] = (byte) (Math.random() * 255.0d);
    }
}
