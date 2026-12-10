package com.mbridge.msdk.foundation.same.report;

import android.util.Log;
import com.mbridge.msdk.tracker.C17126a;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.toolbox.AbstractC17165a;
import com.mbridge.msdk.tracker.network.toolbox.C17171g;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.l */
/* JADX INFO: loaded from: classes9.dex */
public final class C16469l extends AbstractC17165a {

    /* JADX INFO: renamed from: a */
    private static final AtomicInteger f123445a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    private final byte f123446b;

    public C16469l(byte b3) {
        this.f123446b = b3;
    }

    /* JADX INFO: renamed from: a */
    private static void m112842a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m112843a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m112844a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            try {
                byteBuffer.clear();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.toolbox.AbstractC17165a
    /* JADX INFO: renamed from: a */
    public final C17171g mo112845a(AbstractC17179u<?> abstractC17179u, Map<String, String> map) throws IOException {
        ByteBuffer byteBuffer;
        OutputStream outputStream;
        ByteBuffer byteBufferWrap;
        C17171g c17171g;
        byte[] byteArray;
        if (C17126a.f125474a) {
            Log.d("TrackManager_Volley", "SocketStack executeRequest " + abstractC17179u.m114777k() + StringUtils.PROCESS_POSTFIX_DELIMITER + abstractC17179u.m114774h());
        }
        Socket socket = null;
        try {
            Socket socket2 = new Socket(abstractC17179u.m114777k(), abstractC17179u.m114774h());
            try {
                socket2.setSoTimeout(abstractC17179u.m114787u());
                outputStream = socket2.getOutputStream();
                try {
                    if (outputStream == null) {
                        throw new IOException("create outputStream exception");
                    }
                    byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                    try {
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byteBufferWrap.order(byteOrder);
                        byteBufferWrap.put(this.f123446b);
                        byte[] bArrM114782p = abstractC17179u.m114782p();
                        if (bArrM114782p == null || bArrM114782p.length == 0) {
                            byteBufferWrap.put((byte) 1);
                        } else {
                            byteBufferWrap.put((byte) 3);
                        }
                        byteBufferWrap.putShort((short) f123445a.getAndIncrement());
                        if (bArrM114782p == null || bArrM114782p.length == 0) {
                            byteBufferWrap.putInt(0);
                            outputStream.write(byteBufferWrap.array());
                        } else {
                            if (bArrM114782p.length == 0) {
                                byteArray = null;
                            } else {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(bArrM114782p);
                                gZIPOutputStream.close();
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            byteBufferWrap.putInt(byteArray == null ? 0 : byteArray.length);
                            outputStream.write(byteBufferWrap.array());
                            outputStream.write(byteArray);
                        }
                        outputStream.flush();
                        byte[] bArr = new byte[8];
                        socket2.getInputStream().read(bArr, 0, 8);
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                        try {
                            byteBufferWrap2.order(byteOrder);
                            int i3 = byteBufferWrap2.getInt(4);
                            boolean z2 = bArr[1] == 2;
                            byte[] bArr2 = new byte[i3];
                            new DataInputStream(socket2.getInputStream()).readFully(bArr2);
                            if (z2 && i3 == 0) {
                                c17171g = new C17171g(204, new ArrayList(), i3, null);
                            } else {
                                if (i3 < 1 || bArr2[0] != 1) {
                                    C17171g c17171g2 = new C17171g(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, new ArrayList(), 0, null);
                                    m112842a(outputStream);
                                    m112843a(socket2);
                                    m112844a(byteBufferWrap);
                                    m112844a(byteBufferWrap2);
                                    return c17171g2;
                                }
                                c17171g = new C17171g(200, new ArrayList(), i3, null);
                            }
                            m112842a(outputStream);
                            m112843a(socket2);
                            m112844a(byteBufferWrap);
                            m112844a(byteBufferWrap2);
                            return c17171g;
                        } catch (Throwable th) {
                            byteBuffer = byteBufferWrap2;
                            th = th;
                            socket = socket2;
                            try {
                                throw new IOException(th);
                            } catch (Throwable th2) {
                                m112842a(outputStream);
                                m112843a(socket);
                                m112844a(byteBufferWrap);
                                m112844a(byteBuffer);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        byteBuffer = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    byteBufferWrap = null;
                    socket = socket2;
                    byteBuffer = byteBufferWrap;
                    throw new IOException(th);
                }
            } catch (Throwable th5) {
                th = th5;
                outputStream = null;
                byteBufferWrap = null;
            }
        } catch (Throwable th6) {
            th = th6;
            byteBuffer = null;
            outputStream = null;
            byteBufferWrap = null;
        }
    }
}
