package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.C5953nc;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import com.bytedance.sdk.component.p114Sg.YFl.YoT;
import com.bytedance.sdk.component.p114Sg.YFl.rkt;
import com.bytedance.sdk.component.p128tN.YFl.YFl;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DSW extends AbstractC5940EH {
    public static int YFl = -1;
    int AlY;

    /* JADX INFO: renamed from: Sg */
    HttpURLConnection f63987Sg;

    /* JADX INFO: renamed from: tN */
    AbstractC5941GA f63988tN;

    /* JADX INFO: renamed from: wN */
    String f63989wN;

    public DSW(int i3, String str, AbstractC5941GA abstractC5941GA) {
        this.f63989wN = str;
        this.f63988tN = abstractC5941GA;
        this.AlY = i3;
    }

    public DSW(HttpURLConnection httpURLConnection, AbstractC5941GA abstractC5941GA) {
        this.AlY = YFl;
        this.f63987Sg = httpURLConnection;
        this.f63988tN = abstractC5941GA;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    public boolean AlY() {
        return mo56822tN() >= 200 && mo56822tN() < 300;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    public C5955vc DSW() {
        if (this.f63987Sg == null) {
            return new C5955vc(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.f63987Sg.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || mo56822tN() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new C5955vc((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    public C5953nc NjR() {
        if (m56850nc() == null || m56850nc().f63969Sg == null) {
            return null;
        }
        return new C5953nc(m56850nc().f63969Sg);
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    /* JADX INFO: renamed from: Sg */
    public long mo56821Sg() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    public long YFl() {
        return 0L;
    }

    public String YFl(String str) {
        HttpURLConnection httpURLConnection = this.f63987Sg;
        return httpURLConnection == null ? "" : httpURLConnection.getHeaderField(str);
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    public String YFl(String str, String str2) {
        return !TextUtils.isEmpty(YFl(str)) ? YFl(str) : str2;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            mo56823vc().close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: nc */
    public AbstractC5941GA m56850nc() {
        return this.f63988tN;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    public YoT qsH() {
        return YoT.HTTP_1_1;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    /* JADX INFO: renamed from: tN */
    public int mo56822tN() {
        try {
            return this.f63987Sg.getResponseCode();
        } catch (Exception unused) {
            return this.AlY;
        }
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    /* JADX INFO: renamed from: vc */
    public rkt mo56823vc() {
        qsH qsh;
        YFl yFl;
        YFl yFl2;
        AbstractC5941GA abstractC5941GA = this.f63988tN;
        if (abstractC5941GA != null && (yFl2 = abstractC5941GA.f63969Sg) != null) {
            yFl2.m57463eT();
        }
        try {
            try {
                qsh = new qsH(this.f63987Sg);
            } catch (Exception unused) {
                HttpURLConnection httpURLConnection = this.f63987Sg;
                qsh = new qsH(httpURLConnection, httpURLConnection.getErrorStream());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
            qsh = null;
        }
        AbstractC5941GA abstractC5941GA2 = this.f63988tN;
        if (abstractC5941GA2 != null && (yFl = abstractC5941GA2.f63969Sg) != null) {
            yFl.m57461GA();
        }
        return qsh;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH
    /* JADX INFO: renamed from: wN */
    public String mo56824wN() throws IOException {
        return !TextUtils.isEmpty(this.f63989wN) ? this.f63989wN : this.f63987Sg.getResponseMessage();
    }
}
