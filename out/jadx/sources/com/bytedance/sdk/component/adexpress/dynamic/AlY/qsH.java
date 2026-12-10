package com.bytedance.sdk.component.adexpress.dynamic.AlY;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class qsH {
    private float AlY;
    private float DSW;

    /* JADX INFO: renamed from: GA */
    private String f64199GA;
    private C6005wN NjR;

    /* JADX INFO: renamed from: Sg */
    private float f64200Sg;
    private String YFl;
    private List<List<qsH>> YoT;

    /* JADX INFO: renamed from: eT */
    private qsH f64201eT;

    /* JADX INFO: renamed from: nc */
    private List<qsH> f64202nc;
    private boolean pDU;
    private float qsH;

    /* JADX INFO: renamed from: tN */
    private float f64203tN;

    /* JADX INFO: renamed from: vc */
    private float f64204vc;

    /* JADX INFO: renamed from: wN */
    private float f64205wN;

    /* JADX INFO: renamed from: EH */
    private Map<String, String> f64198EH = new HashMap();
    private Map<Integer, String> rkt = new HashMap();

    public float AlY() {
        return this.AlY;
    }

    public void AlY(float f3) {
        this.f64203tN = f3;
    }

    public float DSW() {
        return this.f64203tN;
    }

    public void DSW(float f3) {
        this.qsH = f3;
    }

    /* JADX INFO: renamed from: EH */
    public float m57157EH() {
        C6004vc c6004vcM57294wN = this.NjR.m57294wN();
        return m57158GA() + c6004vcM57294wN.m57181EH() + c6004vcM57294wN.rkt() + (c6004vcM57294wN.YoT() * 2.0f);
    }

    /* JADX INFO: renamed from: GA */
    public int m57158GA() {
        C6004vc c6004vcM57294wN = this.NjR.m57294wN();
        return c6004vcM57294wN.m57179Bh() + c6004vcM57294wN.dGX();
    }

    /* JADX INFO: renamed from: Ne */
    public boolean m57159Ne() {
        return TextUtils.equals(this.NjR.m57294wN().dXO(), "flex");
    }

    public float NjR() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: Sg */
    public Map<Integer, String> m57160Sg() {
        return this.rkt;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57161Sg(float f3) {
        this.f64205wN = f3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57162Sg(String str) {
        this.YFl = str;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57163Sg(List<List<qsH>> list) {
        this.YoT = list;
    }

    public String VOe() {
        return this.NjR.m57294wN().VOe();
    }

    public boolean Wwa() {
        List<qsH> list = this.f64202nc;
        return list == null || list.size() <= 0;
    }

    public String YFl() {
        return this.f64199GA;
    }

    public String YFl(int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.NjR.m57288Sg());
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(this.YFl);
        if (this.NjR.m57294wN() != null) {
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(this.NjR.m57294wN().m57252pm());
        }
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(i3);
        return sb.toString();
    }

    public void YFl(float f3) {
        this.AlY = f3;
    }

    public void YFl(qsH qsh) {
        this.f64201eT = qsh;
    }

    public void YFl(C6005wN c6005wN) {
        this.NjR = c6005wN;
    }

    public void YFl(String str) {
        this.f64199GA = str;
    }

    public void YFl(String str, String str2) {
        this.f64198EH.put(str, str2);
    }

    public void YFl(List<qsH> list) {
        this.f64202nc = list;
    }

    public void YFl(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    this.rkt.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void YFl(boolean z2) {
        this.pDU = z2;
    }

    public qsH YoT() {
        return this.f64201eT;
    }

    public Map<String, String> aIu() {
        return this.f64198EH;
    }

    /* JADX INFO: renamed from: bZ */
    public boolean m57164bZ() {
        return this.NjR.m57294wN().m57259rE() < 0 || this.NjR.m57294wN().AfY() < 0 || this.NjR.m57294wN().DjU() < 0 || this.NjR.m57294wN().m57216YP() < 0;
    }

    /* JADX INFO: renamed from: eT */
    public List<qsH> m57165eT() {
        return this.f64202nc;
    }

    /* JADX INFO: renamed from: lG */
    public List<List<qsH>> m57166lG() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: nc */
    public C6005wN m57167nc() {
        return this.NjR;
    }

    public int pDU() {
        C6004vc c6004vcM57294wN = this.NjR.m57294wN();
        return c6004vcM57294wN.fIu() + c6004vcM57294wN.m57232iY();
    }

    /* JADX INFO: renamed from: qO */
    public boolean m57168qO() {
        return this.pDU;
    }

    public float qsH() {
        return this.f64204vc;
    }

    public float rkt() {
        C6004vc c6004vcM57294wN = this.NjR.m57294wN();
        return pDU() + c6004vcM57294wN.m57238lG() + c6004vcM57294wN.pDU() + (c6004vcM57294wN.YoT() * 2.0f);
    }

    /* JADX INFO: renamed from: tN */
    public String m57169tN() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public void m57170tN(float f3) {
        this.f64200Sg = f3;
    }

    /* JADX INFO: renamed from: tN */
    public void m57171tN(String str) {
        this.NjR.m57294wN().m57272vc(str);
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.YFl + "', x=" + this.f64200Sg + ", y=" + this.f64203tN + ", width=" + this.f64204vc + ", height=" + this.DSW + ", remainWidth=" + this.qsH + ", rootBrick=" + this.NjR + ", childrenBrickUnits=" + this.f64202nc + '}';
    }

    /* JADX INFO: renamed from: vc */
    public float m57172vc() {
        return this.f64200Sg;
    }

    /* JADX INFO: renamed from: vc */
    public void m57173vc(float f3) {
        this.DSW = f3;
    }

    /* JADX INFO: renamed from: wN */
    public float m57174wN() {
        return this.f64205wN;
    }

    /* JADX INFO: renamed from: wN */
    public void m57175wN(float f3) {
        this.f64204vc = f3;
    }

    public void wXo() {
        List<List<qsH>> list = this.YoT;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<qsH> list2 : this.YoT) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.YoT = arrayList;
    }
}
