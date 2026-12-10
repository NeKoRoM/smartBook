package com.bytedance.sdk.openadsdk.wXo;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.json.C13832nb;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.wXo.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C6996tN {
    private YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private C6995Sg f67617Sg;

    /* JADX INFO: renamed from: tN */
    private AlY f67618tN;
    private final String YFl = "StrategyCenter";

    /* JADX INFO: renamed from: wN */
    private int f67620wN = 0;

    /* JADX INFO: renamed from: vc */
    private Runnable f67619vc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wXo.tN.2
        @Override // java.lang.Runnable
        public void run() {
            C6996tN.this.m60227Sg();
        }
    };

    public C6996tN(AlY alY) {
        this.f67617Sg = null;
        C6997wN c6997wN = new C6997wN(alY);
        this.f67618tN = c6997wN;
        String strMo58047tN = c6997wN.mo58047tN();
        if (!TextUtils.isEmpty(strMo58047tN) && !strMo58047tN.startsWith("pag")) {
            strMo58047tN = "pag_".concat(strMo58047tN);
        }
        this.f67617Sg = new C6995Sg(this.f67618tN.mo58046Sg(), strMo58047tN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m60227Sg() {
        AlY alY = this.f67618tN;
        if (alY == null || alY.mo58049wN() == null || this.f67618tN.mo58048vc() == null) {
            return;
        }
        this.f67618tN.YFl().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wXo.tN.1
            @Override // java.lang.Runnable
            public void run() {
                OutputStream outputStream;
                C6996tN.this.f67620wN++;
                try {
                    if (C6996tN.this.AlY != null) {
                        C6996tN.this.AlY.YFl();
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(C6996tN.this.f67618tN.mo58049wN()).openConnection()));
                    if (C6996tN.this.f67618tN.DSW() != null && C6996tN.this.f67618tN.DSW().size() > 0) {
                        for (Map.Entry<String, String> entry : C6996tN.this.f67618tN.DSW().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod(C13293am.f99295b);
                    httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(C6996tN.this.f67618tN.mo58048vc().toString().getBytes());
                            outputStream.close();
                            int responseCode = httpURLConnection.getResponseCode();
                            Log.i("StrategyCenter", "executing strategy fetch");
                            if (responseCode == 200) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        stringBuffer.append(line);
                                    }
                                }
                                bufferedReader.close();
                                JSONObject jSONObjectYFl = C6996tN.this.f67618tN.YFl(new JSONObject(stringBuffer.toString()));
                                C6996tN.this.f67617Sg.YFl();
                                C6996tN.this.f67617Sg.YFl(jSONObjectYFl);
                                if (C6996tN.this.AlY != null) {
                                    C6996tN.this.AlY.mo58050Sg();
                                }
                            } else if (C6996tN.this.AlY != null) {
                                C6996tN.this.AlY.YFl(responseCode, httpURLConnection.getResponseMessage());
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                    }
                } catch (Throwable th3) {
                    Log.e("StrategyCenter", th3.getMessage() == null ? "error " : th3.getMessage());
                    if (C6996tN.this.AlY != null) {
                        C6996tN.this.AlY.YFl(-1, th3.getMessage());
                    }
                }
                C6996tN.this.f67617Sg.YFl("local_last_update_time", System.currentTimeMillis());
                C6996tN.this.YFl();
            }
        });
    }

    public int YFl(String str, int i3) {
        C6995Sg c6995Sg = this.f67617Sg;
        return c6995Sg == null ? i3 : c6995Sg.YFl(str, i3);
    }

    public String YFl(String str, String str2) {
        C6995Sg c6995Sg = this.f67617Sg;
        return c6995Sg == null ? str2 : c6995Sg.YFl(str, str2);
    }

    public void YFl() {
        if (this.f67618tN != null) {
            int i3 = 3600000;
            int iYFl = this.f67617Sg.YFl("req_interval", 3600000);
            long j3 = 0;
            long jM60225Sg = this.f67617Sg.m60225Sg("local_last_update_time", 0L);
            if (iYFl >= 600000 && iYFl <= 86400000) {
                i3 = iYFl;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jM60225Sg;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            if (jCurrentTimeMillis >= 0) {
                long j4 = i3;
                if (jCurrentTimeMillis <= j4) {
                    j3 = j4 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j3)));
            this.f67618tN.AlY().removeCallbacks(this.f67619vc);
            if (this.f67620wN > 24) {
                return;
            }
            this.f67618tN.AlY().postDelayed(this.f67619vc, j3);
        }
    }

    public void YFl(YFl yFl) {
        this.AlY = yFl;
    }

    public boolean YFl(String str, boolean z2) {
        C6995Sg c6995Sg = this.f67617Sg;
        return c6995Sg == null ? z2 : c6995Sg.YFl(str, z2);
    }
}
