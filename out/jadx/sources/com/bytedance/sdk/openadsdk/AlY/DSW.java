package com.bytedance.sdk.openadsdk.AlY;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DSW {
    private long AlY;

    /* JADX INFO: renamed from: Sg */
    private long f64933Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private long f64934tN;

    /* JADX INFO: renamed from: wN */
    private long f64935wN;

    public void AlY(long j3) {
        if (this.AlY <= 0) {
            this.AlY = j3;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public JSONObject m57837Sg() {
        return YFl((JSONObject) null);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57838Sg(long j3) {
        if (this.f64933Sg <= 0) {
            this.f64933Sg = j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0031 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c A[Catch: Exception -> 0x0042, TRY_LEAVE, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0010 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001b A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    public JSONObject YFl(JSONObject jSONObject) {
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
                j3 = this.YFl;
                if (j3 > 0) {
                    jSONObject.put("show_start", j3);
                    j4 = this.f64933Sg;
                    if (j4 > 0) {
                        jSONObject.put("show_firstQuartile", j4);
                        j5 = this.f64934tN;
                        if (j5 > 0) {
                            jSONObject.put("show_mid", j5);
                            j6 = this.AlY;
                            if (j6 > 0) {
                                jSONObject.put("show_thirdQuartile", j6);
                                j7 = this.f64935wN;
                                if (j7 > 0) {
                                    jSONObject.put("show_full", j7);
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            j3 = this.YFl;
            if (j3 > 0) {
                jSONObject.put("show_start", j3);
                j4 = this.f64933Sg;
                if (j4 > 0) {
                    jSONObject.put("show_firstQuartile", j4);
                    j5 = this.f64934tN;
                    if (j5 > 0) {
                        jSONObject.put("show_mid", j5);
                        j6 = this.AlY;
                        if (j6 > 0) {
                            jSONObject.put("show_thirdQuartile", j6);
                            j7 = this.f64935wN;
                            if (j7 > 0) {
                                jSONObject.put("show_full", j7);
                            }
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    public void YFl(long j3) {
        if (this.YFl <= 0) {
            this.YFl = j3;
        }
    }

    public void YFl(long j3, float f3) {
        if (f3 > 0.0f) {
            YFl(j3);
        }
        double d3 = f3;
        if (d3 >= 0.25d) {
            YFl(j3);
            m57838Sg(j3);
        }
        if (d3 >= 0.5d) {
            YFl(j3);
            m57838Sg(j3);
            m57839tN(j3);
        }
        if (d3 >= 0.75d) {
            YFl(j3);
            m57838Sg(j3);
            m57839tN(j3);
            AlY(j3);
        }
        if (f3 >= 1.0f) {
            YFl(j3);
            m57838Sg(j3);
            m57839tN(j3);
            AlY(j3);
            m57840wN(j3);
        }
    }

    public boolean YFl() {
        return this.YFl > 0;
    }

    /* JADX INFO: renamed from: tN */
    public void m57839tN(long j3) {
        if (this.f64934tN <= 0) {
            this.f64934tN = j3;
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m57840wN(long j3) {
        if (this.f64935wN <= 0) {
            this.f64935wN = j3;
        }
    }
}
