package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.si */
/* JADX INFO: loaded from: classes7.dex */
public class C14069si {

    /* JADX INFO: renamed from: com.ironsource.si$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a extends GZIPOutputStream {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f103573a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(OutputStream outputStream, int i3) throws IOException {
            super(outputStream);
            this.f103573a = i3;
            if (i3 < 0 || i3 > 9) {
                return;
            }
            ((GZIPOutputStream) this).def.setLevel(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m98236a(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, C16907C.UTF8_NAME));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception while decompressing " + e3);
            return null;
        } catch (OutOfMemoryError e4) {
            C13582i9.m95343d().m95345a(e4);
            String str = "Error while decompressing:" + e4.getMessage();
            IronLog.INTERNAL.error(str);
            m98239b(str);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m98237a(String str) throws Exception {
        return m98238a(str, -1);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m98238a(String str, int i3) throws Exception {
        byte[] byteArray = new byte[0];
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
            a aVar = new a(byteArrayOutputStream, i3);
            aVar.write(str.getBytes());
            aVar.close();
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (OutOfMemoryError e3) {
            C13582i9.m95343d().m95345a(e3);
            String str2 = "Error while compressing:" + e3.getMessage();
            IronLog.INTERNAL.error(str2);
            m98239b(str2);
            return byteArray;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m98239b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            jSONObject.put(IronSourceConstants.EVENTS_EXT1, str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        C13994rp.m97779i().mo94818a(new C13657kb(81321, jSONObject));
    }
}
