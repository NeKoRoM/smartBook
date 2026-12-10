package com.group_ib.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.l */
/* JADX INFO: loaded from: classes14.dex */
public final class C12562l extends C12578p {

    /* JADX INFO: renamed from: com.group_ib.sdk.l$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a extends C12578p.a {

        /* JADX INFO: renamed from: j */
        public double f94303j = Double.MAX_VALUE;

        @Override // com.group_ib.sdk.C12578p.a
        /* JADX INFO: renamed from: a */
        public final JSONObject mo89061a() throws JSONException {
            JSONObject jSONObjectMo89061a = super.mo89061a();
            if (jSONObjectMo89061a != null) {
                double d3 = Double.MAX_VALUE;
                for (double d4 : this.f94368h) {
                    if (d4 < d3) {
                        d3 = d4;
                    }
                }
                jSONObjectMo89061a.put("min_start", C12578p.m89111e(this.f94303j)).put("min_stop", C12578p.m89111e(d3));
            }
            return jSONObjectMo89061a;
        }

        @Override // com.group_ib.sdk.C12578p.a
        /* JADX INFO: renamed from: b */
        public final void mo89062b(double d3) {
            double dAcos = Math.acos(d3 / 9.81d);
            super.mo89062b(dAcos);
            if (this.f94367g > 5 || dAcos >= this.f94303j) {
                return;
            }
            this.f94303j = dAcos;
        }
    }

    public C12562l(long j3) {
        super(9, j3, new C12578p.a[]{new a(), new a(), new a()});
    }
}
