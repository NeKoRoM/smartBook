package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.upstream.Loader;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class SntpClient {

    /* JADX INFO: renamed from: a */
    private static final Object f43597a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f43598b = new Object();

    /* JADX INFO: renamed from: c */
    private static boolean f43599c = false;

    /* JADX INFO: renamed from: d */
    private static long f43600d = 0;

    /* JADX INFO: renamed from: e */
    private static String f43601e = "time.android.com";

    /* JADX INFO: loaded from: classes4.dex */
    public interface InitializationCallback {
        /* JADX INFO: renamed from: a */
        void m36879a(IOException iOException);

        /* JADX INFO: renamed from: b */
        void m36880b();
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class NtpTimeCallback implements Loader.Callback<Loader.Loadable> {

        /* JADX INFO: renamed from: b */
        private final InitializationCallback f43602b;

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        /* JADX INFO: renamed from: j */
        public Loader.LoadErrorAction mo35212j(Loader.Loadable loadable, long j3, long j4, IOException iOException, int i3) {
            InitializationCallback initializationCallback = this.f43602b;
            if (initializationCallback != null) {
                initializationCallback.m36879a(iOException);
            }
            return Loader.f43485f;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        /* JADX INFO: renamed from: m */
        public void mo35214m(Loader.Loadable loadable, long j3, long j4, boolean z2) {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        /* JADX INFO: renamed from: o */
        public void mo35215o(Loader.Loadable loadable, long j3, long j4) {
            if (this.f43602b != null) {
                if (SntpClient.m36874i()) {
                    this.f43602b.m36880b();
                } else {
                    this.f43602b.m36879a(new IOException(new ConcurrentModificationException()));
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class NtpTimeLoadable implements Loader.Loadable {
        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void cancelLoad() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void load() {
            synchronized (SntpClient.f43597a) {
                synchronized (SntpClient.f43598b) {
                    if (SntpClient.f43599c) {
                        return;
                    }
                    long jM36875j = SntpClient.m36875j();
                    synchronized (SntpClient.f43598b) {
                        long unused = SntpClient.f43600d = jM36875j;
                        boolean unused2 = SntpClient.f43599c = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m36872g(byte b3, byte b4, int i3, long j3) throws IOException {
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
    public static String m36873h() {
        String str;
        synchronized (f43598b) {
            str = f43601e;
        }
        return str;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m36874i() {
        boolean z2;
        synchronized (f43598b) {
            z2 = f43599c;
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static long m36875j() throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(m36873h());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = Ascii.ESC;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m36878m(bArr, 40, jCurrentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j3 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
            byte b3 = bArr[0];
            int i3 = bArr[1] & 255;
            long jM36877l = m36877l(bArr, 24);
            long jM36877l2 = m36877l(bArr, 32);
            long jM36877l3 = m36877l(bArr, 40);
            m36872g((byte) ((b3 >> 6) & 3), (byte) (b3 & 7), i3, jM36877l3);
            long j4 = (j3 + (((jM36877l2 - jM36877l) + (jM36877l3 - j3)) / 2)) - jElapsedRealtime2;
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

    /* JADX INFO: renamed from: k */
    private static long m36876k(byte[] bArr, int i3) {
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

    /* JADX INFO: renamed from: l */
    private static long m36877l(byte[] bArr, int i3) {
        long jM36876k = m36876k(bArr, i3);
        long jM36876k2 = m36876k(bArr, i3 + 4);
        if (jM36876k == 0 && jM36876k2 == 0) {
            return 0L;
        }
        return ((jM36876k - 2208988800L) * 1000) + ((jM36876k2 * 1000) / 4294967296L);
    }

    /* JADX INFO: renamed from: m */
    private static void m36878m(byte[] bArr, int i3, long j3) {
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
