package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.AlY;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.bytedance.sdk.component.p114Sg.YFl.pDU;
import com.bytedance.sdk.component.p114Sg.YFl.qsH;
import com.bytedance.sdk.component.p128tN.YFl.YFl;
import com.bytedance.sdk.component.qsH.p127tN.AbstractRunnableC6115Sg;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C5947Sg implements InterfaceC5942Sg {

    /* JADX INFO: renamed from: Sg */
    AlY f63990Sg;
    AbstractC5941GA YFl;

    /* JADX INFO: renamed from: tN */
    private AtomicBoolean f63991tN = new AtomicBoolean(false);

    C5947Sg(AbstractC5941GA abstractC5941GA, AlY alY) {
        this.YFl = abstractC5941GA;
        this.f63990Sg = alY;
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m56852Sg(pDU pdu) {
        AbstractC5941GA abstractC5941GA;
        return (pdu == null || (abstractC5941GA = this.YFl) == null || !C13293am.f99295b.equalsIgnoreCase(abstractC5941GA.mo56826tN()) || pdu.f64018vc != pDU.YFl.STRING_TYPE || TextUtils.isEmpty(pdu.AlY)) ? false : true;
    }

    private static void YFl(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    private boolean YFl(pDU pdu) {
        AbstractC5941GA abstractC5941GA;
        byte[] bArr;
        return pdu != null && (abstractC5941GA = this.YFl) != null && C13293am.f99295b.equalsIgnoreCase(abstractC5941GA.mo56826tN()) && pdu.f64018vc == pDU.YFl.BYTE_ARRAY_TYPE && (bArr = pdu.f64019wN) != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: wN */
    private boolean m56853wN() {
        if (this.YFl.AlY() == null) {
            return false;
        }
        return this.YFl.AlY().containsKey("Content-Type");
    }

    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public InterfaceC5942Sg clone() {
        return new C5947Sg(this.YFl, this.f63990Sg);
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg
    /* JADX INFO: renamed from: Sg */
    public AbstractC5940EH mo56832Sg() throws IOException {
        List<qsH> list;
        YFl yFl;
        AbstractC5941GA abstractC5941GA = this.YFl;
        if (abstractC5941GA != null && (yFl = abstractC5941GA.f63969Sg) != null) {
            if (yFl.pDU() == 0) {
                this.YFl.f63969Sg.m57460EH();
            }
            this.YFl.f63969Sg.YFl();
        }
        this.f63990Sg.mo56804tN().remove(this);
        this.f63990Sg.AlY().add(this);
        AlY alY = this.f63990Sg;
        if ((alY instanceof C5950wN) && (alY.mo56804tN().size() + this.f63990Sg.AlY().size() > this.f63990Sg.YFl() || this.f63991tN.get())) {
            this.f63990Sg.AlY().remove(this);
            return new DSW(DSW.YFl, "Maximum number of requests exceeded", this.YFl);
        }
        try {
            AbstractC5951eT abstractC5951eT = this.YFl.YFl;
            if (abstractC5951eT == null || (list = abstractC5951eT.YFl) == null || list.size() <= 0) {
                return YFl(this.YFl);
            }
            ArrayList arrayList = new ArrayList(this.YFl.YFl.YFl);
            arrayList.add(new qsH() { // from class: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.Sg.1
                @Override // com.bytedance.sdk.component.p114Sg.YFl.qsH
                public AbstractC5940EH YFl(qsH.YFl yFl2) throws IOException {
                    return C5947Sg.this.YFl(yFl2.YFl());
                }
            });
            return ((qsH) arrayList.get(0)).YFl(new C5948tN(arrayList, this.YFl));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    public AbstractC5940EH YFl(AbstractC5941GA abstractC5941GA) throws IOException {
        HttpURLConnection httpURLConnection;
        Exception e3;
        String message;
        int responseCode = DSW.YFl;
        try {
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(abstractC5941GA.mo56825Sg().YFl().toString()).openConnection()));
                try {
                    if (abstractC5941GA.AlY() != null && abstractC5941GA.AlY().size() > 0) {
                        for (Map.Entry<String, List<String>> entry : abstractC5941GA.AlY().entrySet()) {
                            String key = entry.getKey();
                            for (String str : entry.getValue()) {
                                if ("_disable_retry".equals(key) && "1".equals(str)) {
                                    YFl(httpURLConnection);
                                } else {
                                    httpURLConnection.addRequestProperty(key, str);
                                }
                            }
                        }
                    }
                    AbstractC5951eT abstractC5951eT = abstractC5941GA.YFl;
                    if (abstractC5951eT != null) {
                        TimeUnit timeUnit = abstractC5951eT.f64006tN;
                        if (timeUnit != null) {
                            httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(abstractC5951eT.f64005Sg));
                        }
                        AbstractC5951eT abstractC5951eT2 = abstractC5941GA.YFl;
                        if (abstractC5951eT2.f64006tN != null) {
                            httpURLConnection.setReadTimeout((int) abstractC5951eT2.f64008wN.toMillis(abstractC5951eT2.AlY));
                        }
                    }
                    if (abstractC5941GA.qsH() == null) {
                        httpURLConnection.setRequestMethod(C13293am.f99294a);
                    } else {
                        if (!m56853wN() && abstractC5941GA.qsH().f64017tN != null) {
                            httpURLConnection.addRequestProperty("Content-Type", abstractC5941GA.qsH().f64017tN.YFl());
                        }
                        httpURLConnection.setRequestMethod(abstractC5941GA.mo56826tN());
                        if (C13293am.f99295b.equalsIgnoreCase(abstractC5941GA.mo56826tN())) {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            if (YFl(abstractC5941GA.qsH())) {
                                outputStream.write(abstractC5941GA.qsH().f64019wN);
                            } else if (m56852Sg(abstractC5941GA.qsH())) {
                                outputStream.write(abstractC5941GA.qsH().AlY.getBytes());
                            }
                            outputStream.flush();
                            outputStream.close();
                        }
                    }
                    YFl yFl = abstractC5941GA.f63969Sg;
                    if (yFl != null) {
                        yFl.m57462Sg();
                    }
                    httpURLConnection.connect();
                    YFl yFl2 = abstractC5941GA.f63969Sg;
                    if (yFl2 != null) {
                        yFl2.m57465tN();
                    }
                    responseCode = httpURLConnection.getResponseCode();
                    YFl yFl3 = abstractC5941GA.f63969Sg;
                    if (yFl3 != null) {
                        yFl3.m57467wN();
                    }
                    if (!this.f63991tN.get()) {
                        DSW dsw = new DSW(httpURLConnection, abstractC5941GA);
                        this.f63990Sg.AlY().remove(this);
                        return dsw;
                    }
                    httpURLConnection.disconnect();
                    this.f63990Sg.AlY().remove(this);
                    message = "internal error";
                    return new DSW(responseCode, message, abstractC5941GA);
                } catch (Exception e4) {
                    e3 = e4;
                    try {
                        message = httpURLConnection.getErrorStream().toString();
                    } catch (Throwable unused) {
                        message = e3.getMessage();
                    }
                    this.f63990Sg.AlY().remove(this);
                }
            } catch (Exception e5) {
                httpURLConnection = null;
                e3 = e5;
            }
        } catch (Throwable th) {
            this.f63990Sg.AlY().remove(this);
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg
    public AbstractC5941GA YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg
    public void YFl(final InterfaceC5954tN interfaceC5954tN) {
        YFl yFl;
        AbstractC5941GA abstractC5941GA = this.YFl;
        if (abstractC5941GA != null && (yFl = abstractC5941GA.f63969Sg) != null) {
            yFl.m57460EH();
        }
        this.f63990Sg.mo56803Sg().submit(new AbstractRunnableC6115Sg(this.YFl.DSW(), this.YFl.mo56827vc()) { // from class: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.Sg.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC5940EH abstractC5940EHMo56832Sg = C5947Sg.this.mo56832Sg();
                    if (abstractC5940EHMo56832Sg == null) {
                        interfaceC5954tN.YFl(C5947Sg.this, new IOException("response is null"));
                    } else {
                        interfaceC5954tN.YFl(C5947Sg.this, abstractC5940EHMo56832Sg);
                    }
                } catch (IOException e3) {
                    interfaceC5954tN.YFl(C5947Sg.this, e3);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg
    /* JADX INFO: renamed from: tN */
    public void mo56833tN() {
        this.f63991tN.set(true);
    }
}
