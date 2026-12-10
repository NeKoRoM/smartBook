package com.applovin.impl;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import com.json.C14170v8;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.applovin.impl.pg */
/* JADX INFO: loaded from: classes4.dex */
public class C4832pg {

    /* JADX INFO: renamed from: a */
    private final C5018j f57371a;

    /* JADX INFO: renamed from: b */
    private final Context f57372b = C5018j.m51984m();

    /* JADX INFO: renamed from: c */
    private String f57373c;

    public C4832pg(C5018j c5018j) {
        this.f57371a = c5018j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m50684f() {
        if (this.f57373c != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f57372b.getResources().openRawResource(C5388R.raw.omsdk_v1_4_12)));
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            this.f57373c = sb.toString();
                            bufferedReader.close();
                            return;
                        }
                        sb.append(line);
                    }
                } catch (IOException e3) {
                    Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e3);
                }
            } catch (Throwable th) {
                try {
                    Log.e("OpenMeasurementService", "Failed to load JavaScript Open Measurement SDK", th);
                    bufferedReader.close();
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e4);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f57371a.m52003I();
            if (C5030n.m52216a()) {
                this.f57371a.m52003I().m52228a("OpenMeasurementService", "Failed to retrieve resource omsdk_v1_4_12.js", th3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m50685g() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Omid.activate(this.f57372b);
        this.f57371a.m52003I();
        if (C5030n.m52216a()) {
            C5030n c5030nM52003I = this.f57371a.m52003I();
            StringBuilder sb = new StringBuilder();
            sb.append("Init ");
            sb.append(m50691d() ? "succeeded" : C14170v8.h.f104200t);
            sb.append(" and took ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms");
            c5030nM52003I.m52227a("OpenMeasurementService", sb.toString());
        }
        m50686h();
    }

    /* JADX INFO: renamed from: h */
    private void m50686h() {
        this.f57371a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f57371a, "OpenMeasurementService", new Runnable() { // from class: com.applovin.impl.a10
            @Override // java.lang.Runnable
            public final void run() {
                this.f52802b.m50684f();
            }
        }), C5137tm.b.OTHER);
    }

    /* JADX INFO: renamed from: a */
    public String m50687a() {
        return this.f57373c;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: a */
    public String m50688a(String str) {
        String strInjectScriptContentIntoHtml;
        try {
            if (m50692e()) {
                String strM50855a = AbstractC4875qg.m50855a(this.f57371a);
                if (StringUtils.isValidString(strM50855a)) {
                    strInjectScriptContentIntoHtml = ScriptInjector.injectScriptContentIntoHtml(strM50855a, str);
                } else {
                    strInjectScriptContentIntoHtml = str;
                }
            } else {
                strInjectScriptContentIntoHtml = str;
            }
            return ScriptInjector.injectScriptContentIntoHtml(this.f57373c, strInjectScriptContentIntoHtml);
        } catch (Throwable th) {
            this.f57371a.m52003I();
            if (C5030n.m52216a()) {
                this.f57371a.m52003I().m52228a("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", th);
            }
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public Partner m50689b() {
        return Partner.createPartner((String) this.f57371a.m52027a(C5097sj.f58951g0), AppLovinSdk.VERSION);
    }

    /* JADX INFO: renamed from: c */
    public String m50690c() {
        return Omid.getVersion();
    }

    /* JADX INFO: renamed from: d */
    public boolean m50691d() {
        return Omid.isActive();
    }

    /* JADX INFO: renamed from: e */
    public boolean m50692e() {
        String str = this.f57371a.m52058f0().getExtraParameters().get("enable_omsdk_testing");
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m50693i() {
        if (((Boolean) this.f57371a.m52027a(C5097sj.f58943f0)).booleanValue()) {
            this.f57371a.m52003I();
            if (C5030n.m52216a()) {
                this.f57371a.m52003I().m52227a("OpenMeasurementService", "Initializing Open Measurement SDK v" + m50690c() + "...");
            }
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.b10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53219b.m50685g();
                }
            });
        }
    }
}
