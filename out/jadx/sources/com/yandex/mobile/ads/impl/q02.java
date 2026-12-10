package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class q02 extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    private final int f157037e;

    /* JADX INFO: renamed from: f */
    private final byte[] f157038f;

    /* JADX INFO: renamed from: g */
    private final DatagramPacket f157039g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private Uri f157040h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private DatagramSocket f157041i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private MulticastSocket f157042j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private InetAddress f157043k;

    /* JADX INFO: renamed from: l */
    private boolean f157044l;

    /* JADX INFO: renamed from: m */
    private int f157045m;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q02$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22284a extends C21626ft {
        public C22284a(Exception exc, int i3) {
            super(exc, i3);
        }
    }

    public q02(int i3) {
        super(true);
        this.f157037e = 8000;
        byte[] bArr = new byte[2000];
        this.f157038f = bArr;
        this.f157039g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws C22284a {
        Uri uri = c21884jt.f154280a;
        this.f157040h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f157040h.getPort();
        m137023b(c21884jt);
        try {
            this.f157043k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f157043k, port);
            if (this.f157043k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f157042j = multicastSocket;
                multicastSocket.joinGroup(this.f157043k);
                this.f157041i = this.f157042j;
            } else {
                this.f157041i = new DatagramSocket(inetSocketAddress);
            }
            this.f157041i.setSoTimeout(this.f157037e);
            this.f157044l = true;
            m137025c(c21884jt);
            return -1L;
        } catch (IOException e3) {
            throw new C22284a(e3, 2001);
        } catch (SecurityException e4) {
            throw new C22284a(e4, 2006);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() {
        this.f157040h = null;
        MulticastSocket multicastSocket = this.f157042j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f157043k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f157042j = null;
        }
        DatagramSocket datagramSocket = this.f157041i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f157041i = null;
        }
        this.f157043k = null;
        this.f157045m = 0;
        if (this.f157044l) {
            this.f157044l = false;
            m137026e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f157040h;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws C22284a {
        if (i4 == 0) {
            return 0;
        }
        if (this.f157045m == 0) {
            try {
                DatagramSocket datagramSocket = this.f157041i;
                datagramSocket.getClass();
                datagramSocket.receive(this.f157039g);
                int length = this.f157039g.getLength();
                this.f157045m = length;
                m137024c(length);
            } catch (SocketTimeoutException e3) {
                throw new C22284a(e3, 2002);
            } catch (IOException e4) {
                throw new C22284a(e4, 2001);
            }
        }
        int length2 = this.f157039g.getLength();
        int i5 = this.f157045m;
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f157038f, length2 - i5, bArr, i3, iMin);
        this.f157045m -= iMin;
        return iMin;
    }
}
