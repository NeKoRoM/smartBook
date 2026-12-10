package com.google.firebase.database.tubesock;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes12.dex */
class WebSocketWriter {

    /* JADX INFO: renamed from: a */
    private BlockingQueue f90906a;

    /* JADX INFO: renamed from: e */
    private WebSocket f90910e;

    /* JADX INFO: renamed from: f */
    private WritableByteChannel f90911f;

    /* JADX INFO: renamed from: b */
    private final Random f90907b = new Random();

    /* JADX INFO: renamed from: c */
    private volatile boolean f90908c = false;

    /* JADX INFO: renamed from: d */
    private boolean f90909d = false;

    /* JADX INFO: renamed from: g */
    private final Thread f90912g = WebSocket.m84896j().newThread(new Runnable() { // from class: com.google.firebase.database.tubesock.WebSocketWriter.1
        @Override // java.lang.Runnable
        public void run() {
            WebSocketWriter.this.m84930f();
        }
    });

    WebSocketWriter(WebSocket webSocket, String str, int i3) {
        WebSocket.m84895i().mo84891a(m84932d(), str + "Writer-" + i3);
        this.f90910e = webSocket;
        this.f90906a = new LinkedBlockingQueue();
    }

    /* JADX INFO: renamed from: b */
    private ByteBuffer m84927b(byte b3, boolean z2, byte[] bArr) {
        int i3 = z2 ? 6 : 2;
        int length = bArr.length;
        int i4 = WebSocketProtocol.PAYLOAD_SHORT;
        if (length >= 126) {
            i3 = length <= 65535 ? i3 + 2 : i3 + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + i3);
        byteBufferAllocate.put((byte) (b3 | (-128)));
        if (length < 126) {
            if (z2) {
                length |= 128;
            }
            byteBufferAllocate.put((byte) length);
        } else if (length <= 65535) {
            if (z2) {
                i4 = 254;
            }
            byteBufferAllocate.put((byte) i4);
            byteBufferAllocate.putShort((short) length);
        } else {
            byteBufferAllocate.put((byte) (z2 ? 255 : 127));
            byteBufferAllocate.putInt(0);
            byteBufferAllocate.putInt(length);
        }
        if (z2) {
            byte[] bArrM84928c = m84928c();
            byteBufferAllocate.put(bArrM84928c);
            for (int i5 = 0; i5 < bArr.length; i5++) {
                byteBufferAllocate.put((byte) (bArr[i5] ^ bArrM84928c[i5 % 4]));
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: c */
    private byte[] m84928c() {
        byte[] bArr = new byte[4];
        this.f90907b.nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    private void m84929e(WebSocketException webSocketException) {
        this.f90910e.m84905k(webSocketException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m84930f() {
        while (!this.f90908c && !Thread.interrupted()) {
            try {
                m84931j();
            } catch (IOException e3) {
                m84929e(new WebSocketException("IO Exception", e3));
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        for (int i3 = 0; i3 < this.f90906a.size(); i3++) {
            m84931j();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m84931j() throws IOException {
        this.f90911f.write((ByteBuffer) this.f90906a.take());
    }

    /* JADX INFO: renamed from: d */
    Thread m84932d() {
        return this.f90912g;
    }

    /* JADX INFO: renamed from: g */
    synchronized void m84933g(byte b3, boolean z2, byte[] bArr) {
        try {
            ByteBuffer byteBufferM84927b = m84927b(b3, z2, bArr);
            if (this.f90908c && (this.f90909d || b3 != 8)) {
                throw new WebSocketException("Shouldn't be sending");
            }
            if (b3 == 8) {
                this.f90909d = true;
            }
            this.f90906a.add(byteBufferM84927b);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    void m84934h(OutputStream outputStream) {
        this.f90911f = Channels.newChannel(outputStream);
    }

    /* JADX INFO: renamed from: i */
    void m84935i() {
        this.f90908c = true;
    }
}
