package com.google.firebase.database.tubesock;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes9.dex */
class WebSocketReceiver {

    /* JADX INFO: renamed from: b */
    private WebSocket f90901b;

    /* JADX INFO: renamed from: e */
    private MessageBuilderFactory.Builder f90904e;

    /* JADX INFO: renamed from: a */
    private DataInputStream f90900a = null;

    /* JADX INFO: renamed from: c */
    private WebSocketEventHandler f90902c = null;

    /* JADX INFO: renamed from: d */
    private byte[] f90903d = new byte[InterfaceC13347c3.d.b.f99519j];

    /* JADX INFO: renamed from: f */
    private volatile boolean f90905f = false;

    WebSocketReceiver(WebSocket webSocket) {
        this.f90901b = null;
        this.f90901b = webSocket;
    }

    /* JADX INFO: renamed from: a */
    private void m84918a(boolean z2, byte b3, byte[] bArr) {
        if (b3 == 9) {
            if (!z2) {
                throw new WebSocketException("PING must not fragment across frames");
            }
            m84920c(bArr);
            return;
        }
        MessageBuilderFactory.Builder builder = this.f90904e;
        if (builder != null && b3 != 0) {
            throw new WebSocketException("Failed to continue outstanding frame");
        }
        if (builder == null && b3 == 0) {
            throw new WebSocketException("Received continuing frame, but there's nothing to continue");
        }
        if (builder == null) {
            this.f90904e = MessageBuilderFactory.m84885a(b3);
        }
        if (!this.f90904e.mo84886a(bArr)) {
            throw new WebSocketException("Failed to decode frame");
        }
        if (z2) {
            WebSocketMessage webSocketMessageMo84887b = this.f90904e.mo84887b();
            this.f90904e = null;
            if (webSocketMessageMo84887b == null) {
                throw new WebSocketException("Failed to decode whole message");
            }
            this.f90902c.mo84088b(webSocketMessageMo84887b);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m84919b(WebSocketException webSocketException) {
        m84925h();
        this.f90901b.m84905k(webSocketException);
    }

    /* JADX INFO: renamed from: c */
    private void m84920c(byte[] bArr) {
        if (bArr.length > 125) {
            throw new WebSocketException("PING frame too long");
        }
        this.f90901b.m84907m(bArr);
    }

    /* JADX INFO: renamed from: d */
    private long m84921d(byte[] bArr, int i3) {
        return (((long) bArr[i3]) << 56) + (((long) (bArr[i3 + 1] & 255)) << 48) + (((long) (bArr[i3 + 2] & 255)) << 40) + (((long) (bArr[i3 + 3] & 255)) << 32) + (((long) (bArr[i3 + 4] & 255)) << 24) + ((long) ((bArr[i3 + 5] & 255) << 16)) + ((long) ((bArr[i3 + 6] & 255) << 8)) + ((long) (bArr[i3 + 7] & 255));
    }

    /* JADX INFO: renamed from: e */
    private int m84922e(byte[] bArr, int i3, int i4) throws IOException {
        this.f90900a.readFully(bArr, i3, i4);
        return i4;
    }

    /* JADX INFO: renamed from: f */
    void m84923f() {
        long jM84921d;
        this.f90902c = this.f90901b.m84903g();
        while (!this.f90905f) {
            try {
                int iM84922e = m84922e(this.f90903d, 0, 1);
                byte[] bArr = this.f90903d;
                byte b3 = bArr[0];
                boolean z2 = (b3 & 128) != 0;
                if ((b3 & 112) != 0) {
                    throw new WebSocketException("Invalid frame received");
                }
                byte b4 = (byte) (b3 & Ascii.f52489SI);
                int iM84922e2 = iM84922e + m84922e(bArr, iM84922e, 1);
                byte[] bArr2 = this.f90903d;
                byte b5 = bArr2[1];
                if (b5 < 126) {
                    jM84921d = b5;
                } else if (b5 == 126) {
                    m84922e(bArr2, iM84922e2, 2);
                    byte[] bArr3 = this.f90903d;
                    jM84921d = (((long) (bArr3[2] & 255)) << 8) | ((long) (bArr3[3] & 255));
                } else if (b5 == 127) {
                    jM84921d = m84921d(this.f90903d, (iM84922e2 + m84922e(bArr2, iM84922e2, 8)) - 8);
                } else {
                    jM84921d = 0;
                }
                int i3 = (int) jM84921d;
                byte[] bArr4 = new byte[i3];
                m84922e(bArr4, 0, i3);
                if (b4 == 8) {
                    this.f90901b.m84906l();
                } else if (b4 != 10) {
                    if (b4 != 1 && b4 != 2 && b4 != 9 && b4 != 0) {
                        throw new WebSocketException("Unsupported opcode: " + ((int) b4));
                    }
                    m84918a(z2, b4, bArr4);
                }
            } catch (WebSocketException e3) {
                m84919b(e3);
            } catch (SocketTimeoutException unused) {
            } catch (IOException e4) {
                m84919b(new WebSocketException("IO Error", e4));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m84924g(DataInputStream dataInputStream) {
        this.f90900a = dataInputStream;
    }

    /* JADX INFO: renamed from: h */
    void m84925h() {
        this.f90905f = true;
    }
}
