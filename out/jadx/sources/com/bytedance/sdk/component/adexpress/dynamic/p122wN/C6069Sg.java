package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6005wN;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.Sg */
/* JADX INFO: loaded from: classes6.dex */
public class C6069Sg {
    private double DSW;
    private C5982GA NjR;
    private String qsH;

    /* JADX INFO: renamed from: vc */
    private int f64421vc;

    /* JADX INFO: renamed from: wN */
    private double f64422wN;
    public Map<String, tN> YFl = new HashMap();

    /* JADX INFO: renamed from: Sg */
    public Map<String, tN> f64419Sg = new HashMap();

    /* JADX INFO: renamed from: tN */
    public Map<String, tN> f64420tN = new HashMap();
    private double AlY = Math.random();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.Sg$Sg */
    /* JADX INFO: loaded from: classes7.dex */
    static class Sg {
        double AlY;

        /* JADX INFO: renamed from: Sg */
        int f64423Sg;
        float YFl;

        /* JADX INFO: renamed from: tN */
        int f64424tN;

        /* JADX INFO: renamed from: wN */
        float f64425wN;

        Sg() {
        }

        static JSONObject YFl(Sg sg) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, sg.YFl);
                jSONObject.put("letterSpacing", sg.f64423Sg);
                jSONObject.put("lineHeight", sg.AlY);
                jSONObject.put("maxWidth", sg.f64425wN);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, sg.f64424tN);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.Sg$YFl */
    /* JADX INFO: loaded from: classes8.dex */
    static class YFl implements Cloneable {

        /* JADX INFO: renamed from: Sg */
        boolean f64426Sg;
        float YFl;

        /* JADX INFO: renamed from: tN */
        float f64427tN;

        YFl() {
        }

        public Object clone() {
            try {
                return (YFl) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.Sg$tN */
    /* JADX INFO: loaded from: classes5.dex */
    static class tN {

        /* JADX INFO: renamed from: Sg */
        float f64428Sg;
        float YFl;

        public tN() {
        }

        public tN(float f3, float f4) {
            this.YFl = f3;
            this.f64428Sg = f4;
        }

        public String toString() {
            return "UnitSize{width=" + this.YFl + ", height=" + this.f64428Sg + '}';
        }
    }

    public C6069Sg(double d3, int i3, double d4, String str, C5982GA c5982ga) {
        this.f64422wN = d3;
        this.f64421vc = i3;
        this.DSW = d4;
        this.qsH = str;
        this.NjR = c5982ga;
    }

    private String AlY(List<qsH> list) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String strM57169tN = list.get(i3).m57169tN();
            if (i3 < list.size() - 1) {
                sb.append(strM57169tN);
                sb.append("-");
            } else {
                sb.append(strM57169tN);
            }
        }
        return sb.toString();
    }

    private void AlY(qsH qsh) {
        this.YFl.remove(m57339wN(qsh));
        List<List<qsH>> listM57166lG = qsh.m57166lG();
        if (listM57166lG == null || listM57166lG.size() <= 0) {
            return;
        }
        Iterator<List<qsH>> it = listM57166lG.iterator();
        while (it.hasNext()) {
            m57335tN(it.next());
        }
    }

    /* JADX INFO: renamed from: Sg */
    private tN m57331Sg(List<qsH> list, float f3, float f4) {
        tN tNVarYFl = YFl(list);
        if (tNVarYFl != null && (tNVarYFl.YFl != 0.0f || tNVarYFl.f64428Sg != 0.0f)) {
            return tNVarYFl;
        }
        tN tNVarM57334tN = m57334tN(list, f3, f4);
        YFl(list, tNVarM57334tN);
        return tNVarM57334tN;
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m57332Sg(qsH qsh) {
        if (qsh == null) {
            return false;
        }
        if (TextUtils.equals(qsh.m57167nc().m57294wN().m57191Ga(), "flex")) {
            return true;
        }
        return m57336tN(qsh);
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m57333Sg(List<qsH> list) {
        List<List<qsH>> listM57166lG;
        Iterator<qsH> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().m57167nc().m57294wN().dXO(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z2 = false;
            for (qsH qsh : list) {
                if (TextUtils.equals(qsh.m57167nc().m57294wN().dXO(), "auto") && (listM57166lG = qsh.m57166lG()) != null) {
                    Iterator<List<qsH>> it2 = listM57166lG.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            List<qsH> next = it2.next();
                            i3++;
                            if (m57333Sg(next)) {
                                if (i3 == next.size()) {
                                    z2 = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return z2;
        }
    }

    private tN YFl(String str, Sg sg, boolean z2, boolean z3, int i3, qsH qsh) {
        return C6070eT.YFl(str, qsh.m57167nc().m57288Sg(), Sg.YFl(sg).toString(), z2, z3, i3, qsh, this.f64422wN, this.f64421vc, this.DSW, this.qsH, this.NjR);
    }

    private void YFl(qsH qsh, tN tNVar) {
        this.YFl.put(m57339wN(qsh), tNVar);
    }

    private void YFl(List<List<qsH>> list, float f3, float f4) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<qsH>> it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (YFl(it.next(), false)) {
                z2 = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<qsH> list2 : list) {
            YFl yFl = new YFl();
            boolean zYFl = YFl(list2, !z2);
            yFl.YFl = zYFl ? 1.0f : m57331Sg(list2, f3, f4).f64428Sg;
            yFl.f64426Sg = !zYFl;
            arrayList.add(yFl);
        }
        List<YFl> listYFl = C6071nc.YFl(f4, arrayList);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((YFl) arrayList.get(i3)).YFl != listYFl.get(i3).YFl) {
                List<qsH> list3 = list.get(i3);
                m57335tN(list3);
                m57331Sg(list3, f3, listYFl.get(i3).YFl);
            }
        }
    }

    private void YFl(List<YFl> list, float f3, List<qsH> list2) {
        float f4 = 0.0f;
        for (YFl yFl : list) {
            if (yFl.f64426Sg) {
                f4 += yFl.YFl;
            }
        }
        if (f4 > f3) {
            int i3 = 0;
            for (int i4 = 0; i4 < list2.size(); i4++) {
                if (list.get(i4).f64426Sg && list2.get(i4).m57159Ne()) {
                    i3++;
                }
            }
            if (i3 > 0) {
                float fCeil = (float) (Math.ceil(((f4 - f3) / i3) * 1000.0f) / 1000.0d);
                for (int i5 = 0; i5 < list2.size(); i5++) {
                    YFl yFl2 = list.get(i5);
                    if (yFl2.f64426Sg && list2.get(i5).m57159Ne()) {
                        yFl2.YFl -= fCeil;
                    }
                }
            }
        }
    }

    private void YFl(List<qsH> list, tN tNVar) {
        this.f64419Sg.put(AlY(list), tNVar);
    }

    private boolean YFl(List<qsH> list, boolean z2) {
        for (qsH qsh : list) {
            C6004vc c6004vcM57294wN = qsh.m57167nc().m57294wN();
            String strM57191Ga = c6004vcM57294wN.m57191Ga();
            if (TextUtils.equals(strM57191Ga, "flex") || (z2 && ((TextUtils.equals(c6004vcM57294wN.dXO(), "flex") && TextUtils.equals(c6004vcM57294wN.m57191Ga(), "scale") && C6005wN.YFl.get(qsh.m57167nc().m57288Sg()).intValue() == 7) || TextUtils.equals(strM57191Ga, "flex")))) {
                return true;
            }
        }
        Iterator<qsH> it = list.iterator();
        while (it.hasNext()) {
            if (m57336tN(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    private tN m57334tN(List<qsH> list, float f3, float f4) {
        float fMax;
        AlY(list);
        tN tNVar = new tN();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (qsH qsh : list) {
            C6004vc c6004vcM57294wN = qsh.m57167nc().m57294wN();
            if (c6004vcM57294wN.m57267tQ() == 1 || c6004vcM57294wN.m57267tQ() == 2) {
                arrayList.add(qsh);
            }
            if (c6004vcM57294wN.m57267tQ() != 1 && c6004vcM57294wN.m57267tQ() != 2) {
                arrayList2.add(qsh);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m57341tN((qsH) it.next(), f3, f4);
        }
        if (arrayList2.size() <= 0) {
            return tNVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<qsH> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(m57341tN(it2.next(), f3, f4).YFl));
        }
        ArrayList arrayList4 = new ArrayList();
        int i3 = 0;
        while (true) {
            fMax = 0.0f;
            if (i3 >= arrayList2.size()) {
                break;
            }
            qsH qsh2 = arrayList2.get(i3);
            String strDXO = qsh2.m57167nc().m57294wN().dXO();
            float fQsH = qsh2.qsH();
            boolean zEquals = TextUtils.equals(strDXO, "flex");
            if (TextUtils.equals(strDXO, "auto")) {
                List<List<qsH>> listM57166lG = qsh2.m57166lG();
                if (listM57166lG == null || listM57166lG.size() <= 0) {
                    zEquals = false;
                    break;
                }
                Iterator<List<qsH>> it3 = listM57166lG.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        zEquals = false;
                        break;
                    }
                    if (m57333Sg(it3.next())) {
                        zEquals = true;
                        break;
                    }
                }
            }
            YFl yFl = new YFl();
            if (!zEquals) {
                fQsH = ((Float) arrayList3.get(i3)).floatValue();
            }
            yFl.YFl = fQsH;
            yFl.f64426Sg = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i3)).floatValue();
            }
            yFl.f64427tN = fMax;
            arrayList4.add(yFl);
            i3++;
        }
        YFl(arrayList4, f3, arrayList2);
        List<YFl> listYFl = C6071nc.YFl(f3, arrayList4);
        float f5 = 0.0f;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            f5 += listYFl.get(i4).YFl;
            if (((Float) arrayList3.get(i4)).floatValue() != listYFl.get(i4).YFl) {
                AlY(arrayList2.get(i4));
            }
        }
        Iterator<qsH> it4 = arrayList2.iterator();
        int i5 = 0;
        boolean z2 = false;
        while (it4.hasNext()) {
            i5++;
            if (!m57332Sg(it4.next())) {
                z2 = false;
                break;
            }
            if (i5 == arrayList2.size()) {
                z2 = true;
            }
        }
        fMax = z2 ? f4 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            qsH qsh3 = arrayList2.get(i6);
            tN tNVarM57341tN = m57341tN(qsh3, listYFl.get(i6).YFl, f4);
            if (!m57332Sg(qsh3)) {
                fMax = Math.max(fMax, tNVarM57341tN.f64428Sg);
            }
            arrayList5.add(tNVarM57341tN);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((tN) it5.next()).f64428Sg));
        }
        if (!z2) {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                qsH qsh4 = arrayList2.get(i7);
                if (m57332Sg(qsh4) && ((Float) arrayList6.get(i7)).floatValue() != fMax) {
                    AlY(qsh4);
                    m57341tN(qsh4, listYFl.get(i7).YFl, fMax);
                }
            }
        }
        tNVar.YFl = f5;
        tNVar.f64428Sg = fMax;
        return tNVar;
    }

    /* JADX INFO: renamed from: tN */
    private void m57335tN(List<qsH> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f64419Sg.remove(AlY(list));
        Iterator<qsH> it = list.iterator();
        while (it.hasNext()) {
            AlY(it.next());
        }
    }

    /* JADX INFO: renamed from: tN */
    private boolean m57336tN(qsH qsh) {
        List<List<qsH>> listM57166lG;
        if (!qsh.Wwa() && TextUtils.equals(qsh.m57167nc().m57294wN().m57191Ga(), "auto") && (listM57166lG = qsh.m57166lG()) != null && listM57166lG.size() > 0) {
            if (listM57166lG.size() == 1) {
                Iterator<qsH> it = listM57166lG.get(0).iterator();
                while (it.hasNext()) {
                    if (!m57332Sg(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<qsH>> it2 = listM57166lG.iterator();
            while (it2.hasNext()) {
                if (YFl(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vc */
    private tN m57337vc(qsH qsh, float f3, float f4) {
        new tN();
        C6004vc c6004vcM57294wN = qsh.m57167nc().m57294wN();
        qsh.m57167nc().m57291tN();
        c6004vcM57294wN.m57212VB();
        float fWwa = c6004vcM57294wN.Wwa();
        int iCqy = c6004vcM57294wN.Cqy();
        double dM57196Ld = c6004vcM57294wN.m57196Ld();
        int iM57194Jc = c6004vcM57294wN.m57194Jc();
        boolean zM57285zG = c6004vcM57294wN.m57285zG();
        boolean zM57202RX = c6004vcM57294wN.m57202RX();
        int iM57237ko = c6004vcM57294wN.m57237ko();
        Sg sg = new Sg();
        sg.YFl = fWwa;
        sg.f64423Sg = iCqy;
        sg.f64424tN = iM57194Jc;
        sg.AlY = dM57196Ld;
        sg.f64425wN = f3;
        return YFl(qsh.m57167nc().m57291tN(), sg, zM57285zG, zM57202RX, iM57237ko, qsh);
    }

    /* JADX INFO: renamed from: wN */
    private tN m57338wN(qsH qsh, float f3, float f4) {
        String str = qsh.m57169tN() + "_" + f3 + "_" + f4;
        if (this.f64420tN.containsKey(str)) {
            return this.f64420tN.get(str);
        }
        tN tNVarM57337vc = m57337vc(qsh, f3, f4);
        this.f64420tN.put(str, tNVarM57337vc);
        return tNVarM57337vc;
    }

    /* JADX INFO: renamed from: wN */
    private String m57339wN(qsH qsh) {
        return qsh.m57169tN();
    }

    public tN AlY(qsH qsh, float f3, float f4) {
        float fMin;
        tN tNVar = new tN();
        float f5 = 0.0f;
        if (f4 <= 0.0f || f3 <= 0.0f) {
            tNVar.YFl = 0.0f;
            tNVar.f64428Sg = 0.0f;
            return tNVar;
        }
        if (qsh.Wwa()) {
            return YFl(qsh, f3, f4);
        }
        float fQsH = qsh.qsH();
        float fNjR = qsh.NjR();
        float fM57157EH = qsh.m57157EH();
        float fRkt = qsh.rkt();
        C6004vc c6004vcM57294wN = qsh.m57167nc().m57294wN();
        String strDXO = c6004vcM57294wN.dXO();
        String strM57191Ga = c6004vcM57294wN.m57191Ga();
        float fMin2 = ((TextUtils.equals(strDXO, "flex") || TextUtils.equals(strDXO, "auto")) ? f3 : Math.min(fQsH, f3)) - fM57157EH;
        if (TextUtils.equals(strM57191Ga, "scale")) {
            fMin = Math.round(fMin2 / fNjR) + fRkt;
            if (fMin > f4) {
                fMin2 = Math.round((f4 - fRkt) * fNjR);
            }
        } else {
            fMin = (TextUtils.equals(strM57191Ga, "auto") || TextUtils.equals(strM57191Ga, "flex")) ? f4 : Math.min(fNjR, f4);
        }
        float f6 = fMin - fRkt;
        List<List<qsH>> listM57166lG = qsh.m57166lG();
        Iterator<List<qsH>> it = listM57166lG.iterator();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        while (it.hasNext()) {
            Iterator<List<qsH>> it2 = it;
            List<qsH> next = it.next();
            tN tNVar2 = tNVar;
            tN tNVarM57331Sg = m57331Sg(next, fMin2, f6);
            if (m57333Sg(next)) {
                f5 += 1.0f;
            } else {
                fMax = Math.max(fMax, tNVarM57331Sg.YFl);
            }
            float f7 = f5;
            fMax2 = qsh.m57167nc().m57288Sg().equals("carousel") ? Math.max(qsh.NjR(), tNVarM57331Sg.f64428Sg) : fMax2 + tNVarM57331Sg.f64428Sg;
            tNVar = tNVar2;
            it = it2;
            f5 = f7;
        }
        tN tNVar3 = tNVar;
        if (TextUtils.equals(strDXO, "auto")) {
            if (f5 == listM57166lG.size()) {
                fMin2 = f3;
            } else {
                for (List<qsH> list : listM57166lG) {
                    m57335tN(list);
                    m57331Sg(list, fMax, f6);
                }
                fMin2 = fMax;
            }
        }
        if (TextUtils.equals(strM57191Ga, "auto")) {
            if (fMax2 <= f4) {
                f6 = fMax2;
            } else {
                YFl(listM57166lG, fMin2, f6);
            }
        } else if ((TextUtils.equals(strM57191Ga, "fixed") || TextUtils.equals(strM57191Ga, "flex")) && f6 < fMax2) {
            YFl(listM57166lG, fMin2, f6);
        }
        tNVar3.YFl = Math.min(fMin2 + fM57157EH, f3);
        tNVar3.f64428Sg = Math.min(f6 + fRkt, f4);
        return tNVar3;
    }

    /* JADX INFO: renamed from: Sg */
    public tN m57340Sg(qsH qsh, float f3, float f4) {
        tN tNVar = new tN();
        if (qsh.m57167nc().m57294wN() == null) {
            return tNVar;
        }
        tN tNVarM57338wN = m57338wN(qsh, f3, f4);
        float f5 = tNVarM57338wN.YFl;
        float f6 = tNVarM57338wN.f64428Sg;
        tNVar.YFl = Math.min(f5, f3);
        tNVar.f64428Sg = Math.min(f6, f4);
        return tNVar;
    }

    public tN YFl(qsH qsh) {
        return this.YFl.get(m57339wN(qsh));
    }

    public tN YFl(qsH qsh, float f3, float f4) {
        float f5;
        if ((!TextUtils.isEmpty(qsh.m57167nc().m57291tN()) || qsh.m57167nc().m57294wN().Vmj() != null) && !TextUtils.equals(qsh.m57167nc().m57288Sg(), "creative-playable-bait")) {
            float fQsH = qsh.qsH();
            float fNjR = qsh.NjR();
            C6004vc c6004vcM57294wN = qsh.m57167nc().m57294wN();
            String strDXO = c6004vcM57294wN.dXO();
            String strM57191Ga = c6004vcM57294wN.m57191Ga();
            float fM57158GA = qsh.m57158GA();
            float fPDU = qsh.pDU();
            float fM57157EH = qsh.m57157EH();
            float fRkt = qsh.rkt();
            if (TextUtils.equals(strDXO, "fixed")) {
                f3 = Math.min(fQsH, f3);
                if (TextUtils.equals(strM57191Ga, "auto")) {
                    f5 = m57340Sg(qsh, f3 - fM57157EH, f4 - fRkt).f64428Sg;
                    fNjR = f5 + fRkt;
                }
            } else if (TextUtils.equals(strDXO, "auto")) {
                tN tNVarM57340Sg = m57340Sg(qsh, f3 - fM57157EH, f4 - fRkt);
                f3 = tNVarM57340Sg.YFl + fM57157EH;
                if (TextUtils.equals(strM57191Ga, "auto")) {
                    f5 = tNVarM57340Sg.f64428Sg;
                    fNjR = f5 + fRkt;
                }
            } else if (!TextUtils.equals(strDXO, "flex")) {
                f3 = fQsH;
            } else if (TextUtils.equals(strM57191Ga, "auto")) {
                f5 = m57340Sg(qsh, f3 - fM57157EH, f4 - fRkt).f64428Sg;
                fNjR = f5 + fRkt;
            }
            if (TextUtils.equals(strM57191Ga, "scale")) {
                float fRound = Math.round((f3 - fM57158GA) / fNjR) + fPDU;
                if (fRound > f4) {
                    f3 = Math.round((f4 - fPDU) * fNjR) + fM57158GA;
                } else {
                    f4 = fRound;
                }
            } else if (TextUtils.equals(strM57191Ga, "fixed")) {
                f4 = Math.min(fNjR + fPDU, f4);
            } else if (!TextUtils.equals(strM57191Ga, "flex")) {
                f4 = fNjR;
            }
            tN tNVar = new tN();
            tNVar.YFl = f3;
            tNVar.f64428Sg = f4;
            return tNVar;
        }
        return new tN(0.0f, 0.0f);
    }

    public tN YFl(List<qsH> list) {
        return this.f64419Sg.get(AlY(list));
    }

    public void YFl() {
        this.f64420tN.clear();
        this.YFl.clear();
        this.f64419Sg.clear();
    }

    /* JADX INFO: renamed from: tN */
    public tN m57341tN(qsH qsh, float f3, float f4) {
        if (qsh == null) {
            return null;
        }
        tN tNVarYFl = YFl(qsh);
        if (tNVarYFl != null && (tNVarYFl.YFl != 0.0f || tNVarYFl.f64428Sg != 0.0f)) {
            return tNVarYFl;
        }
        tN tNVarAlY = AlY(qsh, f3, f4);
        YFl(qsh, tNVarAlY);
        return tNVarAlY;
    }
}
