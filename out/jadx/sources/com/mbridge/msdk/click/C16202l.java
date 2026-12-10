package com.mbridge.msdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.click.entity.C16194a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.click.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C16202l {

    /* JADX INFO: renamed from: a */
    private static volatile AtomicInteger f122033a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    private C16180g f122034b;

    /* JADX INFO: renamed from: c */
    private String f122035c;

    /* JADX INFO: renamed from: d */
    private int f122036d = 9377;

    public C16202l() {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        this.f122034b = c16180gM111490b;
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            this.f122034b = C16182i.m111503a();
        }
    }

    /* JADX INFO: renamed from: a */
    private C16194a m111651a(String str, String str2) {
        OutputStream outputStream;
        int length;
        C16194a c16194a = new C16194a();
        Socket socket = null;
        byte[] byteArray = null;
        try {
            try {
                Socket socket2 = new Socket(this.f122035c, this.f122036d);
                try {
                    socket2.setSoTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                    outputStream = socket2.getOutputStream();
                    try {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byteBufferWrap.order(byteOrder);
                        byteBufferWrap.put((byte) 2);
                        byteBufferWrap.put((byte) 3);
                        byteBufferWrap.putShort((short) f122033a.getAndIncrement());
                        if (TextUtils.isEmpty(str2)) {
                            byteBufferWrap.putInt(0);
                            outputStream.write(byteBufferWrap.array());
                            length = 0;
                        } else {
                            if (!TextUtils.isEmpty(str2)) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(str2.getBytes());
                                gZIPOutputStream.close();
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            length = byteArray.length;
                            byteBufferWrap.putInt(length);
                            outputStream.write(byteBufferWrap.array());
                            outputStream.write(byteArray);
                        }
                        outputStream.flush();
                        C16489af.m112964a("SocketSpider", "Socket Request : header : " + Arrays.toString(byteBufferWrap.array()) + " length : " + length);
                        InputStream inputStream = socket2.getInputStream();
                        byte[] bArr = new byte[8];
                        inputStream.read(bArr, 0, 8);
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                        byteBufferWrap2.order(byteOrder);
                        int i3 = byteBufferWrap2.getInt(4);
                        byte b3 = bArr[1];
                        boolean z2 = b3 == 3;
                        boolean z3 = b3 == 2;
                        C16489af.m112967b("SocketSpider", "Socket Response : header : " + Arrays.toString(bArr) + " length : " + i3 + " isGzip : " + z2);
                        byte[] bArr2 = new byte[i3];
                        new DataInputStream(socket2.getInputStream()).readFully(bArr2);
                        if (!z2 && i3 > 2 && ((bArr2[0] << 8) | (bArr2[1] & 255)) == 8075) {
                            z2 = true;
                        }
                        if (z3 && i3 == 0) {
                            c16194a.f121995f = 200;
                            c16194a.f121996g = str;
                            c16194a.f121994e = 0;
                            try {
                                socket2.close();
                                outputStream.close();
                            } catch (Exception e3) {
                                C16489af.m112967b("SocketSpider", e3.getMessage());
                            }
                            return c16194a;
                        }
                        if (i3 < 1) {
                            c16194a.f121995f = 200;
                            c16194a.f121996g = str;
                            c16194a.f121994e = 0;
                            try {
                                socket2.close();
                                outputStream.close();
                            } catch (Exception e4) {
                                C16489af.m112967b("SocketSpider", e4.getMessage());
                            }
                            return c16194a;
                        }
                        try {
                            String strM111652a = z2 ? m111652a(bArr2) : new String(bArr2);
                            if (!TextUtils.isEmpty(strM111652a)) {
                                c16194a.f121995f = 200;
                                c16194a.f121996g = str;
                                c16194a.f121994e = 0;
                                try {
                                    JSONObject jSONObjectOptJSONObject = new JSONObject(strM111652a).optJSONObject("data");
                                    if (jSONObjectOptJSONObject != null) {
                                        String strOptString = jSONObjectOptJSONObject.optString("location");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            c16194a.f121995f = 302;
                                            c16194a.f121990a = strOptString;
                                        }
                                    }
                                } catch (Throwable th) {
                                    C16489af.m112967b("SocketSpider", th.getMessage());
                                }
                                try {
                                    socket2.close();
                                    outputStream.close();
                                } catch (Exception e5) {
                                    C16489af.m112967b("SocketSpider", e5.getMessage());
                                }
                                return c16194a;
                            }
                        } catch (Throwable th2) {
                            C16489af.m112967b("SocketSpider", th2.getMessage());
                            c16194a.f121997h = th2.getMessage();
                        }
                        inputStream.close();
                        socket2.close();
                        outputStream.close();
                        return c16194a;
                    } catch (Throwable th3) {
                        th = th3;
                        socket = socket2;
                        try {
                            C16489af.m112964a("SocketSpider", "Socket exception: " + th.getMessage());
                            c16194a.f121997h = th.getMessage();
                            if (socket != null) {
                                socket.close();
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                            }
                            return c16194a;
                        } catch (Throwable th4) {
                            if (socket == null) {
                                throw th4;
                            }
                            try {
                                socket.close();
                                if (outputStream == null) {
                                    throw th4;
                                }
                                outputStream.close();
                                throw th4;
                            } catch (Exception e6) {
                                C16489af.m112967b("SocketSpider", e6.getMessage());
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = null;
                }
            } catch (Throwable th6) {
                th = th6;
                outputStream = null;
            }
        } catch (Exception e7) {
            C16489af.m112967b("SocketSpider", e7.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private String m111652a(byte[] bArr) throws IOException {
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

    /* JADX INFO: renamed from: b */
    private JSONObject m111653b(String str, CampaignEx campaignEx, boolean z2, boolean z3) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                String encodedQuery = uri.getEncodedQuery();
                this.f122035c = host;
                jSONObject.put("uri", "https://" + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            C16489af.m112967b("SocketSpider", th.getMessage());
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z2 && !z3) {
                jSONObject2.put("User-Agent", C16485ab.m112902g());
            }
            if (campaignEx != null) {
                if (z2 && campaignEx.getcUA() == 1) {
                    jSONObject2.put("User-Agent", C16485ab.m112902g());
                }
                if (z3 && campaignEx.getImpUA() == 1) {
                    jSONObject2.put("User-Agent", C16485ab.m112902g());
                }
            } else {
                jSONObject2.put("User-Agent", C16485ab.m112902g());
            }
            jSONObject2.put("Accept-Encoding", "gzip");
            if (this.f122034b.m111301aJ() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put("header", jSONObject2);
        } catch (Throwable th2) {
            C16489af.m112967b("SocketSpider", th2.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final C16194a m111654a(String str, CampaignEx campaignEx, boolean z2, boolean z3) {
        C16194a c16194a = new C16194a();
        c16194a.f121996g = str;
        if (TextUtils.isEmpty(str)) {
            c16194a.f121997h = "request url can not null.";
            return c16194a;
        }
        String strReplace = str.replace(" ", "%20");
        JSONObject jSONObjectM111653b = m111653b(strReplace, campaignEx, z2, z3);
        if (jSONObjectM111653b.length() == 0) {
            c16194a.f121997h = "request content generation failed.";
            return c16194a;
        }
        if (TextUtils.isEmpty(jSONObjectM111653b.optString("uri"))) {
            c16194a.f121997h = "request url parse error.";
            return c16194a;
        }
        if (campaignEx != null) {
            int trackingTcpPort = campaignEx.getTrackingTcpPort();
            if (trackingTcpPort == 0) {
                trackingTcpPort = 9377;
            }
            this.f122036d = trackingTcpPort;
        }
        if (!TextUtils.isEmpty(this.f122035c)) {
            return m111651a(strReplace, jSONObjectM111653b.toString());
        }
        c16194a.f121997h = "request url parse error.";
        return c16194a;
    }
}
