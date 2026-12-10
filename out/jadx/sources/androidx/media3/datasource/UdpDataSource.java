package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class UdpDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final int f40184e;

    /* JADX INFO: renamed from: f */
    private final byte[] f40185f;

    /* JADX INFO: renamed from: g */
    private final DatagramPacket f40186g;

    /* JADX INFO: renamed from: h */
    private Uri f40187h;

    /* JADX INFO: renamed from: i */
    private DatagramSocket f40188i;

    /* JADX INFO: renamed from: j */
    private MulticastSocket f40189j;

    /* JADX INFO: renamed from: k */
    private InetAddress f40190k;

    /* JADX INFO: renamed from: l */
    private boolean f40191l;

    /* JADX INFO: renamed from: m */
    private int f40192m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    public UdpDataSource(int i3) {
        this(i3, 8000);
    }

    public UdpDataSource(int i3, int i4) {
        super(true);
        this.f40184e = i4;
        byte[] bArr = new byte[i3];
        this.f40185f = bArr;
        this.f40186g = new DatagramPacket(bArr, 0, i3);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.f40074a;
        this.f40187h = uri;
        String str = (String) Assertions.m32644e(uri.getHost());
        int port = this.f40187h.getPort();
        m33115f(dataSpec);
        try {
            this.f40190k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f40190k, port);
            if (this.f40190k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f40189j = multicastSocket;
                multicastSocket.joinGroup(this.f40190k);
                this.f40188i = this.f40189j;
            } else {
                this.f40188i = new DatagramSocket(inetSocketAddress);
            }
            this.f40188i.setSoTimeout(this.f40184e);
            this.f40191l = true;
            m33116g(dataSpec);
            return -1L;
        } catch (IOException e3) {
            throw new UdpDataSourceException(e3, 2001);
        } catch (SecurityException e4) {
            throw new UdpDataSourceException(e4, 2006);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40187h = null;
        MulticastSocket multicastSocket = this.f40189j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.m32644e(this.f40190k));
            } catch (IOException unused) {
            }
            this.f40189j = null;
        }
        DatagramSocket datagramSocket = this.f40188i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f40188i = null;
        }
        this.f40190k = null;
        this.f40192m = 0;
        if (this.f40191l) {
            this.f40191l = false;
            m33114e();
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40187h;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws UdpDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        if (this.f40192m == 0) {
            try {
                ((DatagramSocket) Assertions.m32644e(this.f40188i)).receive(this.f40186g);
                int length = this.f40186g.getLength();
                this.f40192m = length;
                m33113d(length);
            } catch (SocketTimeoutException e3) {
                throw new UdpDataSourceException(e3, 2002);
            } catch (IOException e4) {
                throw new UdpDataSourceException(e4, 2001);
            }
        }
        int length2 = this.f40186g.getLength();
        int i5 = this.f40192m;
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f40185f, length2 - i5, bArr, i3, iMin);
        this.f40192m -= iMin;
        return iMin;
    }
}
