package com.apm.insight.p033k;

import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3973h;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import okio.Segment;

/* JADX INFO: renamed from: com.apm.insight.k.j */
/* JADX INFO: loaded from: classes.dex */
public class C3962j {

    /* JADX INFO: renamed from: a */
    private final String f52220a;

    /* JADX INFO: renamed from: b */
    private HttpURLConnection f52221b;

    /* JADX INFO: renamed from: c */
    private String f52222c;

    /* JADX INFO: renamed from: d */
    private boolean f52223d;

    /* JADX INFO: renamed from: e */
    private C3958f f52224e;

    /* JADX INFO: renamed from: f */
    private C3965m f52225f;

    public C3962j(String str, String str2, boolean z2) throws ProtocolException {
        this.f52222c = str2;
        this.f52223d = z2;
        String str3 = "AAA" + System.currentTimeMillis() + "AAA";
        this.f52220a = str3;
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        this.f52221b = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.f52221b.setDoOutput(true);
        this.f52221b.setDoInput(true);
        this.f52221b.setRequestMethod(C13293am.f99295b);
        this.f52221b.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str3);
        if (!z2) {
            this.f52224e = new C3958f(this.f52221b.getOutputStream());
        } else {
            this.f52221b.setRequestProperty("Content-Encoding", "gzip");
            this.f52225f = new C3965m(this.f52221b.getOutputStream());
        }
    }

    /* JADX INFO: renamed from: a */
    public String m44873a() throws IOException {
        ArrayList arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f52220a + "--\r\n").getBytes();
        if (this.f52223d) {
            this.f52225f.write(bytes);
            this.f52225f.m44891b();
            this.f52225f.m44890a();
        } else {
            this.f52224e.write(bytes);
            this.f52224e.flush();
            this.f52224e.m44855a();
        }
        int responseCode = this.f52221b.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("Server returned non-OK status: " + responseCode);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f52221b.getInputStream()));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            arrayList.add(line);
        }
        bufferedReader.close();
        this.f52221b.disconnect();
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m44874a(String str, File file, Map<String, String> map) {
        String name = file.getName();
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f52220a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\"");
        }
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.f52223d) {
            this.f52225f.write(sb.toString().getBytes());
        } else {
            this.f52224e.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i3 = fileInputStream.read(bArr);
            if (i3 == -1) {
                break;
            } else {
                (this.f52223d ? this.f52225f : this.f52224e).write(bArr, 0, i3);
            }
        }
        fileInputStream.close();
        if (this.f52223d) {
            this.f52225f.write("\r\n".getBytes());
        } else {
            this.f52224e.write("\r\n".getBytes());
            this.f52224e.flush();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44875a(String str, String str2) {
        m44876a(str, str2, false);
    }

    /* JADX INFO: renamed from: a */
    public void m44876a(String str, String str2, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f52220a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Type: text/plain; charset=");
        sb.append(this.f52222c);
        sb.append("\r\n");
        sb.append("\r\n");
        try {
            if (this.f52223d) {
                this.f52225f.write(sb.toString().getBytes());
            } else {
                this.f52224e.write(sb.toString().getBytes());
            }
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        if (z2) {
            bytes = C3944i.m44758i().getEncryptImpl().mo44543a(bytes);
        }
        try {
            if (this.f52223d) {
                this.f52225f.write(bytes);
                this.f52225f.write("\r\n".getBytes());
            } else {
                this.f52224e.write(bytes);
                this.f52224e.write("\r\n".getBytes());
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44877a(String str, File... fileArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f52220a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.f52223d) {
            this.f52225f.write(sb.toString().getBytes());
        } else {
            this.f52224e.write(sb.toString().getBytes());
        }
        C3973h.m44945a(this.f52223d ? this.f52225f : this.f52224e, fileArr);
        if (this.f52223d) {
            this.f52225f.write("\r\n".getBytes());
        } else {
            this.f52224e.write("\r\n".getBytes());
            this.f52224e.flush();
        }
    }
}
