package com.bytedance.sdk.openadsdk.pDU.YFl;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.bytedance.sdk.component.p114Sg.YFl.pDU;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pDU.YFl.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C6896wN {
    public static int YFl = -10;
    private long AlY;
    private int DSW;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private final int f67233Sg;

    /* JADX INFO: renamed from: eT */
    private int f67234eT;

    /* JADX INFO: renamed from: nc */
    private String f67235nc;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private String f67236tN;

    /* JADX INFO: renamed from: vc */
    private long f67237vc;

    /* JADX INFO: renamed from: wN */
    private long f67238wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pDU.YFl.wN$YFl */
    /* JADX INFO: loaded from: classes4.dex */
    private static class YFl {
        private long AlY;
        private int DSW;

        /* JADX INFO: renamed from: Sg */
        private int f67239Sg;
        private int YFl;
        private final SparseIntArray qsH;

        /* JADX INFO: renamed from: tN */
        private int f67240tN;

        /* JADX INFO: renamed from: vc */
        private int f67241vc;

        /* JADX INFO: renamed from: wN */
        private long f67242wN;

        public YFl() {
            this.YFl = 0;
            this.f67239Sg = 0;
            this.f67240tN = 0;
            this.AlY = 0L;
            this.f67242wN = 0L;
            this.f67241vc = 0;
            this.DSW = 0;
            this.qsH = new SparseIntArray();
        }

        public YFl(int i3, boolean z2, long j3, int i4, int i5, int i6) {
            this.YFl = 0;
            this.f67239Sg = 0;
            this.f67240tN = 0;
            this.AlY = 0L;
            this.f67242wN = 0L;
            this.f67241vc = 0;
            this.DSW = 0;
            SparseIntArray sparseIntArray = new SparseIntArray();
            this.qsH = sparseIntArray;
            this.YFl = i3;
            if (z2) {
                this.f67239Sg++;
                this.AlY = j3;
            } else {
                this.f67240tN++;
                this.f67242wN = j3;
                sparseIntArray.put(i6, 1);
            }
            this.f67241vc = i4;
            this.DSW = i5;
        }

        public static YFl YFl(JSONObject jSONObject) {
            YFl yFl = new YFl();
            yFl.YFl = jSONObject.optInt("type", 0);
            yFl.f67239Sg = jSONObject.optInt("suc_times", 0);
            yFl.f67240tN = jSONObject.optInt("fail_times", 0);
            yFl.AlY = jSONObject.optLong("suc_duration", 0L);
            yFl.f67242wN = jSONObject.optLong("fail_duration", 0L);
            yFl.f67241vc = jSONObject.optInt("req_size", 0);
            yFl.DSW = jSONObject.optInt("res_size", 0);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("codes");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    yFl.qsH.put(Integer.parseInt(next), jSONObjectOptJSONObject.optInt(next));
                }
            }
            return yFl;
        }

        public JSONObject YFl() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", this.YFl);
                jSONObject.put("suc_times", this.f67239Sg);
                jSONObject.put("fail_times", this.f67240tN);
                jSONObject.put("suc_duration", this.AlY);
                jSONObject.put("fail_duration", this.f67242wN);
                jSONObject.put("req_size", this.f67241vc);
                jSONObject.put("res_size", this.DSW);
                JSONObject jSONObject2 = new JSONObject();
                for (int i3 = 0; i3 < this.qsH.size(); i3++) {
                    jSONObject2.put(String.valueOf(this.qsH.keyAt(i3)), this.qsH.valueAt(i3));
                }
                jSONObject.put("codes", jSONObject2);
            } catch (Exception e3) {
                YoT.m57490Sg(e3.getMessage());
            }
            return jSONObject;
        }

        public void YFl(boolean z2, long j3, int i3, int i4, int i5) {
            if (!z2) {
                this.qsH.put(i5, this.qsH.get(i5) + 1);
            }
            int i6 = this.f67239Sg;
            int i7 = this.f67240tN;
            int i8 = i6 + i7;
            int i9 = (this.f67241vc * i8) + i3;
            int i10 = i8 + 1;
            this.f67241vc = i9 / i10;
            this.DSW = ((this.DSW * i8) + i4) / i10;
            if (z2) {
                long j4 = (this.AlY * ((long) i6)) + j3;
                int i11 = i6 + 1;
                this.f67239Sg = i11;
                this.AlY = j4 / ((long) i11);
                return;
            }
            long j5 = (this.f67242wN * ((long) i7)) + j3;
            int i12 = i7 + 1;
            this.f67240tN = i12;
            this.f67242wN = j5 / ((long) i12);
        }
    }

    public C6896wN(int i3) {
        this.f67233Sg = i3;
    }

    public static void AlY() {
        synchronized (C6896wN.class) {
            try {
                long jYFl = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_req_monitor", "req_monitor_las_req", 0L);
                if (jYFl <= 0) {
                    com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_req_monitor", "req_monitor_las_req", Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                if (System.currentTimeMillis() - jYFl >= 86400000) {
                    String strM59799Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tt_sdk_req_monitor", "req_monitor_data", null);
                    if (!TextUtils.isEmpty(strM59799Sg)) {
                        C6897tN.m59899tN(strM59799Sg);
                        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_req_monitor");
                        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_req_monitor", "req_monitor_las_req", Long.valueOf(System.currentTimeMillis()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C6896wN AlY(String str) {
        this.f67235nc = str;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public C6896wN m59892Sg(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.DSW = bytes.length;
        }
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59893Sg() {
        this.f67237vc = SystemClock.elapsedRealtime() - this.AlY;
    }

    public C6896wN YFl(int i3) {
        this.f67234eT = i3;
        return this;
    }

    public C6896wN YFl(pDU pdu) {
        byte[] bArr;
        if (pdu != null) {
            if (pdu.f64018vc == pDU.YFl.STRING_TYPE && !TextUtils.isEmpty(pdu.YFl())) {
                this.DSW = pdu.YFl().getBytes().length;
            }
            if (pdu.f64018vc == pDU.YFl.BYTE_ARRAY_TYPE && (bArr = pdu.f64019wN) != null) {
                this.DSW = bArr.length;
            }
        }
        return this;
    }

    public C6896wN YFl(String str) {
        this.f67236tN = str;
        return this;
    }

    public C6896wN YFl(boolean z2) {
        this.NjR = z2;
        return this;
    }

    public void YFl() {
        this.AlY = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: tN */
    public C6896wN m59894tN(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.qsH = bytes.length;
        }
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public void m59895tN() {
        this.f67238wN = SystemClock.elapsedRealtime() - this.AlY;
        C6979mn.m60180tN().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pDU.YFl.wN.1
            @Override // java.lang.Runnable
            public void run() {
                YFl YFl2;
                JSONObject jSONObjectOptJSONObject;
                synchronized (C6896wN.class) {
                    try {
                        String strM59799Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tt_sdk_req_monitor", "req_monitor_data", null);
                        try {
                            JSONObject jSONObject = TextUtils.isEmpty(strM59799Sg) ? new JSONObject() : new JSONObject(strM59799Sg);
                            if (!jSONObject.has(C6896wN.this.f67236tN) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(C6896wN.this.f67236tN)) == null) {
                                YFl yFl = new YFl(C6896wN.this.f67233Sg, C6896wN.this.NjR, C6896wN.this.f67238wN, C6896wN.this.DSW, C6896wN.this.qsH, C6896wN.this.f67234eT);
                                YFl2 = yFl;
                            } else {
                                YFl2 = YFl.YFl(jSONObjectOptJSONObject);
                                YFl2.YFl(C6896wN.this.NjR, C6896wN.this.f67238wN, C6896wN.this.DSW, C6896wN.this.qsH, C6896wN.this.f67234eT);
                            }
                            jSONObject.put(C6896wN.this.f67236tN, YFl2.YFl());
                            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_req_monitor", "req_monitor_data", jSONObject.toString());
                        } catch (Exception e3) {
                            YoT.m57490Sg(e3.getMessage());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
