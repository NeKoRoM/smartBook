package com.bytedance.sdk.component.p138wN.p139Sg;

import android.util.Log;
import com.bytedance.sdk.component.p138wN.AlY;
import com.bytedance.sdk.component.p138wN.InterfaceC6220wN;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.C6215Sg;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class YFl implements AlY<AlY> {
    private Map<String, String> YFl(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    @Override // com.bytedance.sdk.component.p138wN.AlY
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public AlY<byte[]> YFl(InterfaceC6220wN interfaceC6220wN) throws Throwable {
        InputStream inputStream;
        byte[] byteArray;
        ?? byteArrayOutputStream;
        String message;
        ?? r6;
        InputStream inputStream2 = null;
        Map<String, String> mapYFl = null;
        int i3 = 0;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(interfaceC6220wN.YFl()).openConnection()));
                httpURLConnection.setRequestMethod(C13293am.f99294a);
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        while (true) {
                            try {
                                int i4 = inputStream.read(bArr);
                                if (i4 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i4);
                            } catch (MalformedURLException e3) {
                                e = e3;
                                byteArray = null;
                            } catch (IOException e4) {
                                e = e4;
                                byteArray = null;
                            }
                            Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());
                            message = e.getMessage();
                            r6 = byteArrayOutputStream;
                            C6215Sg.YFl(inputStream);
                            C6215Sg.YFl(r6);
                            return new AlY<>(i3, byteArray, message, mapYFl);
                        }
                        mapYFl = interfaceC6220wN.mo57725Sg() ? YFl(httpURLConnection) : null;
                        C6215Sg.YFl(inputStream);
                        C6215Sg.YFl(byteArrayOutputStream);
                        message = "success";
                    } catch (MalformedURLException e5) {
                        e = e5;
                        Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());
                        message = e.getMessage();
                        r6 = byteArrayOutputStream;
                        C6215Sg.YFl(inputStream);
                        C6215Sg.YFl(r6);
                    } catch (IOException e6) {
                        e = e6;
                        Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                        message = e.getMessage();
                        r6 = byteArrayOutputStream;
                        C6215Sg.YFl(inputStream);
                        C6215Sg.YFl(r6);
                    }
                    i3 = 200;
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (MalformedURLException e7) {
                    e = e7;
                    byteArray = null;
                    byteArrayOutputStream = byteArray;
                } catch (IOException e8) {
                    e = e8;
                    byteArray = null;
                    byteArrayOutputStream = byteArray;
                    Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                    message = e.getMessage();
                    r6 = byteArrayOutputStream;
                    C6215Sg.YFl(inputStream);
                    C6215Sg.YFl(r6);
                    return new AlY<>(i3, byteArray, message, mapYFl);
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    C6215Sg.YFl(inputStream2);
                    C6215Sg.YFl(0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MalformedURLException e9) {
            e = e9;
            inputStream = null;
            byteArray = null;
        } catch (IOException e10) {
            e = e10;
            inputStream = null;
            byteArray = null;
        } catch (Throwable th3) {
            th = th3;
            C6215Sg.YFl(inputStream2);
            C6215Sg.YFl(0);
            throw th;
        }
        return new AlY<>(i3, byteArray, message, mapYFl);
    }
}
