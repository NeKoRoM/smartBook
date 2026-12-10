package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class UdpDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final int f80217e;

    /* JADX INFO: renamed from: f */
    private final byte[] f80218f;

    /* JADX INFO: renamed from: g */
    private final DatagramPacket f80219g;

    /* JADX INFO: renamed from: h */
    private Uri f80220h;

    /* JADX INFO: renamed from: i */
    private DatagramSocket f80221i;

    /* JADX INFO: renamed from: j */
    private MulticastSocket f80222j;

    /* JADX INFO: renamed from: k */
    private InetAddress f80223k;

    /* JADX INFO: renamed from: l */
    private boolean f80224l;

    /* JADX INFO: renamed from: m */
    private int f80225m;

    /* JADX INFO: loaded from: classes3.dex */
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
        this.f80217e = i4;
        byte[] bArr = new byte[i3];
        this.f80218f = bArr;
        this.f80219g = new DatagramPacket(bArr, 0, i3);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.f80035a;
        this.f80220h = uri;
        String str = (String) Assertions.m73586e(uri.getHost());
        int port = this.f80220h.getPort();
        m73215k(dataSpec);
        try {
            this.f80223k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f80223k, port);
            if (this.f80223k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f80222j = multicastSocket;
                multicastSocket.joinGroup(this.f80223k);
                this.f80221i = this.f80222j;
            } else {
                this.f80221i = new DatagramSocket(inetSocketAddress);
            }
            this.f80221i.setSoTimeout(this.f80217e);
            this.f80224l = true;
            m73216l(dataSpec);
            return -1L;
        } catch (IOException e3) {
            throw new UdpDataSourceException(e3, 2001);
        } catch (SecurityException e4) {
            throw new UdpDataSourceException(e4, 2006);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m73406c() {
        DatagramSocket datagramSocket = this.f80221i;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f80220h = null;
        MulticastSocket multicastSocket = this.f80222j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.m73586e(this.f80223k));
            } catch (IOException unused) {
            }
            this.f80222j = null;
        }
        DatagramSocket datagramSocket = this.f80221i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f80221i = null;
        }
        this.f80223k = null;
        this.f80225m = 0;
        if (this.f80224l) {
            this.f80224l = false;
            m73214j();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80220h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws UdpDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        if (this.f80225m == 0) {
            try {
                ((DatagramSocket) Assertions.m73586e(this.f80221i)).receive(this.f80219g);
                int length = this.f80219g.getLength();
                this.f80225m = length;
                m73213i(length);
            } catch (SocketTimeoutException e3) {
                throw new UdpDataSourceException(e3, 2002);
            } catch (IOException e4) {
                throw new UdpDataSourceException(e4, 2001);
            }
        }
        int length2 = this.f80219g.getLength();
        int i5 = this.f80225m;
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f80218f, length2 - i5, bArr, i3, iMin);
        this.f80225m -= iMin;
        return iMin;
    }
}
