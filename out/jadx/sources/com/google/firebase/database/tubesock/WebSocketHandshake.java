package com.google.firebase.database.tubesock;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class WebSocketHandshake {

    /* JADX INFO: renamed from: a */
    private URI f90893a;

    /* JADX INFO: renamed from: b */
    private String f90894b;

    /* JADX INFO: renamed from: c */
    private String f90895c;

    /* JADX INFO: renamed from: d */
    private Map f90896d;

    public WebSocketHandshake(URI uri, String str, Map map) {
        this.f90895c = null;
        this.f90893a = uri;
        this.f90894b = str;
        this.f90896d = map;
        this.f90895c = m84911a();
    }

    /* JADX INFO: renamed from: a */
    private String m84911a() {
        byte[] bArr = new byte[16];
        for (int i3 = 0; i3 < 16; i3++) {
            bArr[i3] = (byte) m84913d(0, 255);
        }
        return Base64.encodeToString(bArr, 2);
    }

    /* JADX INFO: renamed from: b */
    private String m84912b(LinkedHashMap linkedHashMap) {
        String str = new String();
        for (String str2 : linkedHashMap.keySet()) {
            str = str + str2 + ": " + ((String) linkedHashMap.get(str2)) + "\r\n";
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    private int m84913d(int i3, int i4) {
        return (int) ((Math.random() * ((double) i4)) + ((double) i3));
    }

    /* JADX INFO: renamed from: c */
    public byte[] m84914c() {
        String path = this.f90893a.getPath();
        String query = this.f90893a.getQuery();
        StringBuilder sb = new StringBuilder();
        sb.append(path);
        sb.append(query == null ? "" : "?" + query);
        String string = sb.toString();
        String host = this.f90893a.getHost();
        if (this.f90893a.getPort() != -1) {
            host = host + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f90893a.getPort();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", host);
        linkedHashMap.put("Upgrade", "websocket");
        linkedHashMap.put("Connection", "Upgrade");
        linkedHashMap.put("Sec-WebSocket-Version", "13");
        linkedHashMap.put("Sec-WebSocket-Key", this.f90895c);
        String str = this.f90894b;
        if (str != null) {
            linkedHashMap.put("Sec-WebSocket-Protocol", str);
        }
        Map map = this.f90896d;
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (!linkedHashMap.containsKey(str2)) {
                    linkedHashMap.put(str2, (String) this.f90896d.get(str2));
                }
            }
        }
        byte[] bytes = ((("GET " + string + " HTTP/1.1\r\n") + m84912b(linkedHashMap)) + "\r\n").getBytes(Charset.defaultCharset());
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public void m84915e(HashMap map) {
        if (!"websocket".equals(map.get("upgrade"))) {
            throw new WebSocketException("connection failed: missing header field in server handshake: Upgrade");
        }
        if (!"upgrade".equals(map.get("connection"))) {
            throw new WebSocketException("connection failed: missing header field in server handshake: Connection");
        }
    }

    /* JADX INFO: renamed from: f */
    public void m84916f(String str) {
        int i3 = Integer.parseInt(str.substring(9, 12));
        if (i3 == 407) {
            throw new WebSocketException("connection failed: proxy authentication not supported");
        }
        if (i3 == 404) {
            throw new WebSocketException("connection failed: 404 not found");
        }
        if (i3 == 101) {
            return;
        }
        throw new WebSocketException("connection failed: unknown status code " + i3);
    }
}
