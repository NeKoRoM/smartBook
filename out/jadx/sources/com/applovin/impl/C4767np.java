package com.applovin.impl;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: renamed from: com.applovin.impl.np */
/* JADX INFO: loaded from: classes13.dex */
public final class C4767np extends AbstractC4121a2 {

    /* JADX INFO: renamed from: e */
    private final int f57009e;

    /* JADX INFO: renamed from: f */
    private final byte[] f57010f;

    /* JADX INFO: renamed from: g */
    private final DatagramPacket f57011g;

    /* JADX INFO: renamed from: h */
    private Uri f57012h;

    /* JADX INFO: renamed from: i */
    private DatagramSocket f57013i;

    /* JADX INFO: renamed from: j */
    private MulticastSocket f57014j;

    /* JADX INFO: renamed from: k */
    private InetAddress f57015k;

    /* JADX INFO: renamed from: l */
    private InetSocketAddress f57016l;

    /* JADX INFO: renamed from: m */
    private boolean f57017m;

    /* JADX INFO: renamed from: n */
    private int f57018n;

    /* JADX INFO: renamed from: com.applovin.impl.np$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a extends C4462i5 {
        public a(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public C4767np() {
        this(2000);
    }

    public C4767np(int i3) {
        this(i3, 8000);
    }

    public C4767np(int i3, int i4) {
        super(true);
        this.f57009e = i4;
        byte[] bArr = new byte[i3];
        this.f57010f = bArr;
        this.f57011g = new DatagramPacket(bArr, 0, i3);
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws a {
        if (i4 == 0) {
            return 0;
        }
        if (this.f57018n == 0) {
            try {
                this.f57013i.receive(this.f57011g);
                int length = this.f57011g.getLength();
                this.f57018n = length;
                m45736d(length);
            } catch (SocketTimeoutException e3) {
                throw new a(e3, 2002);
            } catch (IOException e4) {
                throw new a(e4, 2001);
            }
        }
        int length2 = this.f57011g.getLength();
        int i5 = this.f57018n;
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f57010f, length2 - i5, bArr, i3, iMin);
        this.f57018n -= iMin;
        return iMin;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws a {
        Uri uri = c4535k5.f55699a;
        this.f57012h = uri;
        String host = uri.getHost();
        int port = this.f57012h.getPort();
        m45734b(c4535k5);
        try {
            this.f57015k = InetAddress.getByName(host);
            this.f57016l = new InetSocketAddress(this.f57015k, port);
            if (this.f57015k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f57016l);
                this.f57014j = multicastSocket;
                multicastSocket.joinGroup(this.f57015k);
                this.f57013i = this.f57014j;
            } else {
                this.f57013i = new DatagramSocket(this.f57016l);
            }
            this.f57013i.setSoTimeout(this.f57009e);
            this.f57017m = true;
            m45735c(c4535k5);
            return -1L;
        } catch (IOException e3) {
            throw new a(e3, 2001);
        } catch (SecurityException e4) {
            throw new a(e4, 2006);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f57012h;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        this.f57012h = null;
        MulticastSocket multicastSocket = this.f57014j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.f57015k);
            } catch (IOException unused) {
            }
            this.f57014j = null;
        }
        DatagramSocket datagramSocket = this.f57013i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f57013i = null;
        }
        this.f57015k = null;
        this.f57016l = null;
        this.f57018n = 0;
        if (this.f57017m) {
            this.f57017m = false;
            m45738g();
        }
    }
}
