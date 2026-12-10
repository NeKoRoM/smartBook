package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e */
/* JADX INFO: loaded from: classes7.dex */
public final class C16427e {

    /* JADX INFO: renamed from: a */
    private static volatile AtomicInteger f123212a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    private ThreadPoolExecutor f123213b;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e$a */
    /* JADX INFO: loaded from: classes4.dex */
    public class a {

        /* JADX INFO: renamed from: b */
        private ByteBuffer f123218b;

        /* JADX INFO: renamed from: c */
        private String f123219c;

        /* JADX INFO: renamed from: d */
        private boolean f123220d;

        /* JADX INFO: renamed from: e */
        private InterfaceC16421b f123221e;

        /* JADX INFO: renamed from: f */
        private OutputStream f123222f;

        /* JADX INFO: renamed from: g */
        private int f123223g;

        /* JADX INFO: renamed from: h */
        private Socket f123224h;

        /* JADX INFO: renamed from: i */
        private String f123225i;

        a(String str, int i3, String str2, boolean z2, InterfaceC16421b interfaceC16421b) {
            this.f123219c = str;
            this.f123223g = i3;
            this.f123225i = str2;
            this.f123220d = z2;
            this.f123221e = interfaceC16421b;
        }

        /* JADX INFO: renamed from: a */
        private void m112574a(String str) {
            if (this.f123221e != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.f123221e.onError(new C16420a(13, new C16426a(404, str.getBytes(), null)));
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m112575a() {
            byte[] bytes;
            int length;
            try {
                try {
                    Socket socket = new Socket(this.f123219c, this.f123223g);
                    this.f123224h = socket;
                    socket.setSoTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                    boolean z2 = this.f123219c.contains(C16431d.m112589f().f123276i) || this.f123219c.contains(C16431d.m112589f().f123278k);
                    C16489af.m112967b("SocketManager", "Socket connect : " + this.f123219c + " : " + this.f123223g + " isAnalytics : " + z2);
                    this.f123222f = this.f123224h.getOutputStream();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                    this.f123218b = byteBufferWrap;
                    ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                    byteBufferWrap.order(byteOrder);
                    this.f123218b.put((byte) 2);
                    if (TextUtils.isEmpty(this.f123225i)) {
                        this.f123218b.put((byte) 1);
                    } else {
                        this.f123218b.put(this.f123220d ? (byte) 3 : (byte) 2);
                    }
                    this.f123218b.putShort((short) C16427e.f123212a.getAndIncrement());
                    if (TextUtils.isEmpty(this.f123225i)) {
                        this.f123218b.putInt(0);
                        this.f123222f.write(this.f123218b.array());
                        length = 0;
                    } else {
                        if (this.f123220d) {
                            String str = this.f123225i;
                            if (TextUtils.isEmpty(str)) {
                                bytes = null;
                            } else {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(str.getBytes());
                                gZIPOutputStream.close();
                                bytes = byteArrayOutputStream.toByteArray();
                            }
                        } else {
                            bytes = this.f123225i.getBytes();
                        }
                        length = bytes.length;
                        this.f123218b.putInt(length);
                        this.f123222f.write(this.f123218b.array());
                        this.f123222f.write(bytes);
                    }
                    this.f123222f.flush();
                    C16489af.m112964a("SocketManager", "Socket Request : header : " + Arrays.toString(this.f123218b.array()) + " length : " + length);
                    InputStream inputStream = this.f123224h.getInputStream();
                    byte[] bArr = new byte[8];
                    inputStream.read(bArr, 0, 8);
                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                    this.f123218b = byteBufferWrap2;
                    byteBufferWrap2.order(byteOrder);
                    int i3 = this.f123218b.getInt(4);
                    byte b3 = bArr[1];
                    boolean z3 = b3 == 3;
                    boolean z4 = b3 == 2;
                    C16489af.m112967b("SocketManager", "Socket Response : header : " + Arrays.toString(bArr) + " length : " + i3 + " isGzip : " + z3);
                    byte[] bArr2 = new byte[i3];
                    new DataInputStream(this.f123224h.getInputStream()).readFully(bArr2);
                    if (!z3 && i3 > 2 && ((bArr2[0] << 8) | (bArr2[1] & 255)) == 8075) {
                        z3 = true;
                    }
                    InterfaceC16421b interfaceC16421b = this.f123221e;
                    if (interfaceC16421b == null) {
                        Socket socket2 = this.f123224h;
                        if (socket2 != null) {
                            try {
                                socket2.close();
                                this.f123218b = null;
                                this.f123222f.close();
                                return;
                            } catch (IOException e3) {
                                C16489af.m112967b("SocketManager", e3.getMessage());
                                return;
                            }
                        }
                        return;
                    }
                    if (z4 && i3 == 0) {
                        interfaceC16421b.onSuccess(C16425d.m112568a(null, new C16426a(204, null, null)));
                        Socket socket3 = this.f123224h;
                        if (socket3 != null) {
                            try {
                                socket3.close();
                                this.f123218b = null;
                                this.f123222f.close();
                                return;
                            } catch (IOException e4) {
                                C16489af.m112967b("SocketManager", e4.getMessage());
                                return;
                            }
                        }
                        return;
                    }
                    if (i3 < 1) {
                        m112574a("The response data less than 1");
                        Socket socket4 = this.f123224h;
                        if (socket4 != null) {
                            try {
                                socket4.close();
                                this.f123218b = null;
                                this.f123222f.close();
                                return;
                            } catch (IOException e5) {
                                C16489af.m112967b("SocketManager", e5.getMessage());
                                return;
                            }
                        }
                        return;
                    }
                    if (z2) {
                        if (bArr2[0] == 1) {
                            interfaceC16421b.onSuccess(C16425d.m112568a(null, new C16426a(200, null, null)));
                        } else {
                            m112574a("The server returns fail");
                        }
                        Socket socket5 = this.f123224h;
                        if (socket5 != null) {
                            try {
                                socket5.close();
                                this.f123218b = null;
                                this.f123222f.close();
                                return;
                            } catch (IOException e6) {
                                C16489af.m112967b("SocketManager", e6.getMessage());
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        String strM112572a = z3 ? C16427e.this.m112572a(bArr2) : new String(bArr2);
                        JSONObject jSONObject = !TextUtils.isEmpty(strM112572a) ? new JSONObject(strM112572a) : null;
                        C16489af.m112967b("SocketManager", "Socket Response length : " + i3 + " " + strM112572a.length());
                        this.f123221e.onSuccess(C16425d.m112568a(jSONObject, new C16426a(200, null, null)));
                    } catch (Throwable th) {
                        String message = th.getMessage();
                        C16489af.m112967b("SocketManager", th.getMessage());
                        if (TextUtils.isEmpty(message)) {
                            message = "The JSON data is illegal";
                        }
                        m112574a(message);
                    }
                    inputStream.close();
                    Socket socket6 = this.f123224h;
                    if (socket6 != null) {
                        socket6.close();
                        this.f123218b = null;
                        this.f123222f.close();
                    }
                } catch (IOException e7) {
                    C16489af.m112967b("SocketManager", e7.getMessage());
                }
            } catch (Throwable th2) {
                try {
                    String message2 = th2.getMessage();
                    C16489af.m112964a("SocketManager", "Socket exception: " + message2);
                    m112574a(message2);
                    Socket socket7 = this.f123224h;
                    if (socket7 != null) {
                        socket7.close();
                        this.f123218b = null;
                        this.f123222f.close();
                    }
                } catch (Throwable th3) {
                    Socket socket8 = this.f123224h;
                    if (socket8 != null) {
                        try {
                            socket8.close();
                            this.f123218b = null;
                            this.f123222f.close();
                        } catch (IOException e8) {
                            C16489af.m112967b("SocketManager", e8.getMessage());
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private static C16427e f123226a = new C16427e();
    }

    private C16427e() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.net.e.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName("SocketThreadPool");
                return threadNewThread;
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
        this.f123213b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: a */
    public static C16427e m112570a() {
        return b.f123226a;
    }

    /* JADX INFO: renamed from: a */
    public final String m112572a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i3 = gZIPInputStream.read(bArr2, 0, 1024);
            if (i3 <= 0) {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
            byteArrayOutputStream.write(bArr2, 0, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112573a(String str, int i3, String str2, boolean z2, InterfaceC16421b interfaceC16421b) {
        final a aVar = new a(str, i3, str2, z2, interfaceC16421b);
        this.f123213b.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.e.2
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m112575a();
            }
        });
    }
}
