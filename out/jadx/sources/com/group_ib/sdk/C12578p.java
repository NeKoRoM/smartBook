package com.group_ib.sdk;

import android.hardware.SensorEvent;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C14170v8;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.p */
/* JADX INFO: loaded from: classes3.dex */
public class C12578p extends C12600u1.b {

    /* JADX INFO: renamed from: h */
    public static final double f94353h = Math.pow(10.0d, 4.0d);

    /* JADX INFO: renamed from: c */
    public final long f94356c;

    /* JADX INFO: renamed from: f */
    public final int f94359f;

    /* JADX INFO: renamed from: g */
    public final a[] f94360g;

    /* JADX INFO: renamed from: a */
    public int f94354a = 3;

    /* JADX INFO: renamed from: b */
    public int f94355b = 0;

    /* JADX INFO: renamed from: d */
    public long f94357d = 0;

    /* JADX INFO: renamed from: e */
    public float f94358e = 0.0f;

    /* JADX INFO: renamed from: com.group_ib.sdk.p$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public double f94361a = -1.7976931348623157E308d;

        /* JADX INFO: renamed from: b */
        public double f94362b = Double.MAX_VALUE;

        /* JADX INFO: renamed from: c */
        public double f94363c = -1.7976931348623157E308d;

        /* JADX INFO: renamed from: d */
        public double f94364d = -1.7976931348623157E308d;

        /* JADX INFO: renamed from: e */
        public double f94365e = 0.0d;

        /* JADX INFO: renamed from: f */
        public double f94366f = 0.0d;

        /* JADX INFO: renamed from: g */
        public int f94367g = 0;

        /* JADX INFO: renamed from: h */
        public final double[] f94368h;

        /* JADX INFO: renamed from: i */
        public final double[] f94369i;

        public a() {
            double[] dArr = new double[5];
            this.f94368h = dArr;
            double[] dArr2 = new double[6];
            this.f94369i = dArr2;
            Arrays.fill(dArr, -1.7976931348623157E308d);
            Arrays.fill(dArr2, 0.0d);
        }

        /* JADX INFO: renamed from: a */
        public JSONObject mo89061a() throws JSONException {
            if (this.f94367g == 0) {
                return null;
            }
            double d3 = -1.7976931348623157E308d;
            for (double d4 : this.f94368h) {
                if (d4 > d3) {
                    d3 = d4;
                }
            }
            JSONObject jSONObjectPut = new JSONObject().put(AppLovinMediationProvider.MAX, C12578p.m89111e(this.f94361a)).put("max_start", C12578p.m89111e(this.f94363c));
            double[] dArr = this.f94369i;
            return jSONObjectPut.put("max_drift", C12578p.m89111e(dArr[this.f94367g % dArr.length])).put("max_stop", C12578p.m89111e(d3)).put("min", C12578p.m89111e(this.f94362b)).put("mean", C12578p.m89111e(this.f94365e)).put("std", C12578p.m89111e(Math.sqrt(Math.abs(this.f94366f))));
        }

        /* JADX INFO: renamed from: b */
        public void mo89062b(double d3) {
            int i3 = this.f94367g;
            int i4 = i3 + 1;
            this.f94367g = i4;
            if (d3 > this.f94361a) {
                this.f94361a = d3;
            }
            if (d3 < this.f94362b) {
                this.f94362b = d3;
            }
            if (i4 <= 5 && d3 > this.f94363c) {
                this.f94363c = d3;
            }
            double[] dArr = this.f94368h;
            dArr[i3 % dArr.length] = d3;
            if (i4 > 5) {
                if (d3 > this.f94364d) {
                    this.f94364d = d3;
                }
                double[] dArr2 = this.f94369i;
                dArr2[i3 % dArr2.length] = this.f94364d;
            }
            double d4 = this.f94365e;
            double d5 = i3;
            double d6 = i4;
            double d7 = ((d4 * d5) + d3) / d6;
            double d8 = (((d3 * d3) + (((d4 * d4) + this.f94366f) * d5)) / d6) - (d7 * d7);
            this.f94365e = d7;
            this.f94366f = d8;
        }

        public final String toString() {
            if (this.f94367g == 0) {
                return null;
            }
            double d3 = -1.7976931348623157E308d;
            for (double d4 : this.f94368h) {
                if (d4 > d3) {
                    d3 = d4;
                }
            }
            StringBuilder sb = new StringBuilder("max:");
            sb.append(this.f94361a);
            sb.append(",max_start:");
            sb.append(this.f94363c);
            sb.append(",max_drift:");
            double[] dArr = this.f94369i;
            sb.append(dArr[this.f94367g % dArr.length]);
            sb.append(",max_stop:");
            sb.append(d3);
            sb.append(",min:");
            sb.append(this.f94362b);
            sb.append(",mean:");
            sb.append(this.f94365e);
            sb.append(",std:");
            sb.append(Math.sqrt(this.f94366f));
            return sb.toString();
        }
    }

    public C12578p(int i3, long j3, a[] aVarArr) {
        this.f94359f = i3;
        this.f94356c = j3;
        this.f94360g = aVarArr;
    }

    /* JADX INFO: renamed from: e */
    public static double m89111e(double d3) {
        double d4 = f94353h;
        return ((double) ((int) (d3 * d4))) / d4;
    }

    @Override // com.group_ib.sdk.C12600u1.b
    /* JADX INFO: renamed from: a */
    public final int mo89112a() {
        return this.f94354a;
    }

    @Override // com.group_ib.sdk.C12600u1.b
    /* JADX INFO: renamed from: c */
    public void mo89043c(long j3, float[] fArr) {
        if (fArr == null || j3 < this.f94356c) {
            return;
        }
        for (int i3 = 0; i3 < fArr.length; i3++) {
            this.f94360g[i3].mo89062b(fArr[i3]);
        }
        int i4 = this.f94355b;
        int i5 = i4 + 1;
        this.f94355b = i5;
        if (i5 > 1) {
            this.f94358e = ((this.f94358e * (i4 - 1)) + (j3 - this.f94357d)) / i4;
        }
        this.f94357d = j3;
        if (this.f94354a == 1) {
            this.f94354a = 2;
        }
    }

    @Override // com.group_ib.sdk.C12600u1.b
    /* JADX INFO: renamed from: d */
    public final void mo89113d(SensorEvent sensorEvent) {
        float[] fArr;
        if (sensorEvent.sensor == null || (fArr = sensorEvent.values) == null) {
            return;
        }
        mo89043c(sensorEvent.timestamp, fArr);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("type:");
        sb.append(this.f94359f);
        sb.append(",num:");
        sb.append(this.f94355b);
        sb.append(",mean_delay:");
        sb.append(this.f94358e);
        sb.append(",data:[");
        for (a aVar : this.f94360g) {
            sb.append('{');
            sb.append(aVar);
            sb.append("}");
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
