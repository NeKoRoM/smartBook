package com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.YFl.tN.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C5501tN implements Serializable {
    public int AlY;
    private String DSW;

    /* JADX INFO: renamed from: EH */
    private long f62306EH;

    /* JADX INFO: renamed from: GA */
    private int f62307GA;

    /* JADX INFO: renamed from: Sg */
    public int f62309Sg;
    private int Wwa;
    public String YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private String f62311eT;

    /* JADX INFO: renamed from: lG */
    private boolean f62312lG;
    private String pDU;

    /* JADX INFO: renamed from: qO */
    private int f62314qO;
    private boolean rkt;

    /* JADX INFO: renamed from: vc */
    private C5500Sg f62316vc;

    /* JADX INFO: renamed from: wN */
    private C5500Sg f62317wN;
    private int qsH = 204800;
    private int NjR = 0;

    /* JADX INFO: renamed from: nc */
    private int f62313nc = 0;

    /* JADX INFO: renamed from: tN */
    public final HashMap<String, Object> f62315tN = new HashMap<>();
    private int aIu = 10000;
    private int wXo = 10000;

    /* JADX INFO: renamed from: Ne */
    private int f62308Ne = 10000;
    private int VOe = 0;

    /* JADX INFO: renamed from: bZ */
    private JSONObject f62310bZ = new JSONObject();

    public C5501tN(String str, C5500Sg c5500Sg, C5500Sg c5500Sg2, int i3, int i4) {
        this.Wwa = 0;
        this.f62314qO = 0;
        this.DSW = str;
        this.f62317wN = c5500Sg;
        this.f62316vc = c5500Sg2;
        this.Wwa = i3;
        this.f62314qO = i4;
    }

    public void AlY(int i3) {
        this.aIu = i3;
    }

    public void AlY(String str) {
        this.YFl = str;
    }

    public boolean AlY() {
        return this.f62312lG;
    }

    public long DSW() {
        return this.f62306EH;
    }

    public void DSW(int i3) {
        this.VOe = i3;
    }

    /* JADX INFO: renamed from: EH */
    public int m55750EH() {
        return this.Wwa;
    }

    /* JADX INFO: renamed from: GA */
    public String m55751GA() {
        if (m55755eT()) {
            return this.f62316vc.m55741v();
        }
        C5500Sg c5500Sg = this.f62317wN;
        if (c5500Sg != null) {
            return c5500Sg.m55741v();
        }
        return null;
    }

    public long NjR() {
        if (m55755eT()) {
            return this.f62316vc.m55716K();
        }
        C5500Sg c5500Sg = this.f62317wN;
        if (c5500Sg != null) {
            return c5500Sg.m55716K();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: Sg */
    public String m55752Sg() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: Sg */
    public void m55753Sg(int i3) {
        this.f62307GA = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m55754Sg(String str) {
        this.f62311eT = str;
    }

    public int Wwa() {
        return this.f62308Ne;
    }

    public int YFl() {
        return this.f62310bZ.optInt("pitaya_cache_size", 0);
    }

    public void YFl(int i3) {
        this.YoT = i3;
    }

    public void YFl(long j3) {
        this.f62306EH = j3;
    }

    public void YFl(String str) {
        this.DSW = str;
    }

    public synchronized void YFl(String str, Object obj) {
        this.f62315tN.put(str, obj);
    }

    public void YFl(boolean z2) {
        this.rkt = z2;
    }

    public float YoT() {
        if (m55755eT()) {
            return this.f62316vc.m55707B();
        }
        C5500Sg c5500Sg = this.f62317wN;
        if (c5500Sg != null) {
            return c5500Sg.m55707B();
        }
        return -1.0f;
    }

    public C5500Sg aIu() {
        return this.f62317wN;
    }

    /* JADX INFO: renamed from: eT */
    public boolean m55755eT() {
        C5500Sg c5500Sg;
        if (this.f62314qO == 1 && (c5500Sg = this.f62316vc) != null && !TextUtils.isEmpty(c5500Sg.m55741v())) {
            if (C5499tN.m55704i() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.Wwa == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lG */
    public int m55756lG() {
        return this.wXo;
    }

    /* JADX INFO: renamed from: nc */
    public boolean m55757nc() {
        if (m55755eT()) {
            return this.f62316vc.m55719N();
        }
        C5500Sg c5500Sg = this.f62317wN;
        if (c5500Sg != null) {
            return c5500Sg.m55719N();
        }
        return true;
    }

    public String pDU() {
        if (m55755eT()) {
            return this.f62316vc.m55745z();
        }
        C5500Sg c5500Sg = this.f62317wN;
        if (c5500Sg != null) {
            return c5500Sg.m55745z();
        }
        return null;
    }

    /* JADX INFO: renamed from: qO */
    public int m55758qO() {
        return this.VOe;
    }

    public boolean qsH() {
        return this.rkt;
    }

    public int rkt() {
        return this.aIu;
    }

    /* JADX INFO: renamed from: tN */
    public int m55759tN() {
        if (m55755eT()) {
            return this.f62316vc.m55725f();
        }
        C5500Sg c5500Sg = this.f62317wN;
        if (c5500Sg != null) {
            return c5500Sg.m55725f();
        }
        return 0;
    }

    /* JADX INFO: renamed from: tN */
    public void m55760tN(int i3) {
        this.f62309Sg = i3;
    }

    /* JADX INFO: renamed from: tN */
    public void m55761tN(String str) {
        this.pDU = str;
    }

    /* JADX INFO: renamed from: vc */
    public int m55762vc() {
        return this.f62307GA;
    }

    /* JADX INFO: renamed from: vc */
    public void m55763vc(int i3) {
        this.f62308Ne = i3;
    }

    /* JADX INFO: renamed from: wN */
    public int m55764wN() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: wN */
    public synchronized Object m55765wN(String str) {
        return this.f62315tN.get(str);
    }

    /* JADX INFO: renamed from: wN */
    public void m55766wN(int i3) {
        this.wXo = i3;
    }

    public C5500Sg wXo() {
        return this.f62316vc;
    }
}
