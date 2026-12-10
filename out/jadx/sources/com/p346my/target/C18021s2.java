package com.p346my.target;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.s2 */
/* JADX INFO: loaded from: classes5.dex */
public class C18021s2 extends AbstractC17951o {
    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m117869a() {
        return new C18021s2();
    }

    /* JADX INFO: renamed from: a */
    public static C18054u2 m117870a(String str, C18018s c18018s, C18054u2 c18054u2, C17853j c17853j, C17921n c17921n) {
        C17932na c17932naM117425a = C17932na.m117425a(c17853j, c18018s);
        c17932naM117425a.m117458c(str);
        String strM117860u = c18018s.m117860u();
        if (strM117860u == null) {
            strM117860u = InstreamAdBreakType.PREROLL;
        }
        if (c18054u2 == null) {
            c18054u2 = C18054u2.m117997e();
        }
        C17857j3 c17857j3M117998a = c18054u2.m117998a(strM117860u);
        if (c17857j3M117998a == null) {
            return c18054u2;
        }
        if (c17932naM117425a.m117457c().isEmpty()) {
            c17921n.m117358a(C17904m.f128501l);
            C18018s c18018sM117461d = c17932naM117425a.m117461d();
            if (c18018sM117461d != null) {
                c18018sM117461d.m117836e(c17857j3M117998a.m117047h());
                int iM117796A = c18018s.m117796A();
                if (iM117796A < 0) {
                    iM117796A = c17857j3M117998a.mo116565a();
                }
                c18018sM117461d.m117830d(iM117796A);
                c17857j3M117998a.m117040a(c18018sM117461d);
            }
        } else {
            m117872a(c17932naM117425a, c17857j3M117998a, c18018s);
        }
        return c18054u2;
    }

    /* JADX INFO: renamed from: a */
    public static C18054u2 m117871a(String str, C18018s c18018s, C18054u2 c18054u2, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObjectM117485a.optJSONObject(c17853j.getFormat());
            if (jSONObjectOptJSONObject == null) {
                c17904m = C17904m.f128502m;
            } else {
                if (c18054u2 == null) {
                    c18054u2 = C18054u2.m117997e();
                }
                C18070v2.m118061a().m118063a(jSONObjectOptJSONObject, c18054u2);
                C18115y c18115yM118261a = C18115y.m118261a(c18018s, c17853j, context);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sections");
                if (jSONObjectOptJSONObject2 != null) {
                    String strM117860u = c18018s.m117860u();
                    if (strM117860u != null) {
                        C17857j3 c17857j3M117998a = c18054u2.m117998a(strM117860u);
                        if (c17857j3M117998a != null) {
                            m117875a(jSONObjectOptJSONObject2, c18115yM118261a, c17857j3M117998a, C17753d1.m116646a(c18018s, c17853j, context), C17734c1.m116554a(c18018s, c17853j, context), c18018s, c17921n);
                        }
                    } else {
                        Iterator it = c18054u2.m117999c().iterator();
                        while (it.hasNext()) {
                            m117875a(jSONObjectOptJSONObject2, c18115yM118261a, (C17857j3) it.next(), C17753d1.m116646a(c18018s, c17853j, context), C17734c1.m116554a(c18018s, c17853j, context), c18018s, c17921n);
                        }
                    }
                    return c18054u2;
                }
                c17904m = C17904m.f128498i;
            }
        }
        c17921n.m117358a(c17904m);
        return c18054u2;
    }

    /* JADX INFO: renamed from: a */
    public static void m117872a(C17932na c17932na, C17857j3 c17857j3, C18018s c18018s) {
        int iM117796A = c18018s.m117796A();
        for (C17757d5 c17757d5 : c17932na.m117457c()) {
            Boolean boolM117829d = c18018s.m117829d();
            if (boolM117829d != null) {
                c17757d5.setAllowClose(boolM117829d.booleanValue());
            }
            Boolean boolM117837f = c18018s.m117837f();
            if (boolM117837f != null) {
                c17757d5.setAllowPause(boolM117837f.booleanValue());
            }
            Boolean boolM117856q = c18018s.m117856q();
            if (boolM117856q != null) {
                c17757d5.setDirectLink(boolM117856q.booleanValue());
            }
            Boolean boolM117863x = c18018s.m117863x();
            if (boolM117863x != null) {
                c17757d5.setOpenInBrowser(boolM117863x.booleanValue());
            }
            Boolean boolM117840g = c18018s.m117840g();
            if (boolM117840g != null) {
                c17757d5.setAllowReplay(boolM117840g.booleanValue());
            }
            float fM117833e = c18018s.m117833e();
            if (fM117833e >= 0.0f) {
                c17757d5.setAllowCloseDelay(fM117833e);
            }
            c17757d5.setCloseActionText("Close");
            c17757d5.setPoint(c18018s.m117864y());
            c17757d5.setPointP(c18018s.m117865z());
            if (iM117796A >= 0) {
                c17857j3.m117038a(c17757d5, iM117796A);
                iM117796A++;
            } else {
                c17857j3.m117037a(c17757d5);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m117873a(C18018s c18018s, C18115y c18115y, JSONObject jSONObject, C17857j3 c17857j3, ArrayList arrayList, ArrayList arrayList2, C17921n c17921n) {
        C18018s c18018sM118263a = c18115y.m118263a(jSONObject, c17921n);
        if (c18018sM118263a == null) {
            return;
        }
        c18018sM118263a.m117836e(c17857j3.m117047h());
        c18018sM118263a.m117808a(c18018s.m117804a());
        if (c18018sM118263a.m117857r() != -1) {
            arrayList2.add(c18018sM118263a);
            return;
        }
        arrayList.add(c18018sM118263a);
        if (!c18018sM118263a.m117803H() && !c18018sM118263a.m117801F()) {
            c18018s.m117811a(c18018sM118263a);
            int iM117796A = c18018s.m117796A();
            if (iM117796A < 0) {
                iM117796A = c17857j3.mo116565a();
            }
            c18018sM118263a.m117830d(iM117796A);
        }
        c17857j3.m117040a(c18018sM118263a);
    }

    /* JADX INFO: renamed from: a */
    public static void m117874a(ArrayList arrayList, ArrayList arrayList2) {
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C18018s c18018s = (C18018s) it.next();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C18018s c18018s2 = (C18018s) it2.next();
                if (c18018s.m117857r() == c18018s2.m117858s()) {
                    c18018s2.m117818b(c18018s);
                    break;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[PHI: r0
      0x00a3: PHI (r0v7 ??) = (r0v6 ??), (r0v9 ??) binds: [B:36:0x00a1, B:25:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[PHI: r0
      0x00aa: PHI (r0v8 ??) = (r0v6 ??), (r0v9 ??) binds: [B:36:0x00a1, B:25:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.my.target.d5, com.my.target.f0] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.my.target.f0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.my.target.f0] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.my.target.f0, com.my.target.ta] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.my.target.j3] */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.my.target.d1] */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.my.target.c1] */
    /* JADX INFO: renamed from: a */
    public static void m117875a(JSONObject jSONObject, C18115y c18115y, C17857j3 c17857j3, C17753d1 c17753d1, C17734c1 c17734c1, C18018s c18018s, C17921n c17921n) {
        ?? NewVideoBanner;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(c17857j3.m117047h());
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int iM117796A = c18018s.m117796A();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i3 = iM117796A;
        for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("type");
                if ("additionalData".equals(strOptString)) {
                    m117873a(c18018s, c18115y, jSONObjectOptJSONObject, (C17857j3) c17857j3, arrayList2, arrayList, c17921n);
                } else if ("video-motion".equals(strOptString)) {
                    NewVideoBanner = C18046ta.newBanner();
                    if (c17734c1.m116557a(jSONObjectOptJSONObject, NewVideoBanner)) {
                        float fM117864y = c18018s.m117864y();
                        if (fM117864y >= 0.0f) {
                            NewVideoBanner.setPoint(fM117864y);
                        }
                        float fM117865z = c18018s.m117865z();
                        if (fM117865z >= 0.0f) {
                            NewVideoBanner.setPointP(fM117865z);
                        }
                        if (i3 >= 0) {
                            c17857j3.m117038a(NewVideoBanner, i3);
                            i3++;
                        } else {
                            c17857j3.m117037a(NewVideoBanner);
                        }
                    }
                } else {
                    NewVideoBanner = C17757d5.newVideoBanner();
                    if (c17753d1.m116647a(jSONObjectOptJSONObject, NewVideoBanner)) {
                        float fM117864y2 = c18018s.m117864y();
                        if (fM117864y2 >= 0.0f) {
                            NewVideoBanner.setPoint(fM117864y2);
                        }
                        float fM117865z2 = c18018s.m117865z();
                        if (fM117865z2 >= 0.0f) {
                            NewVideoBanner.setPointP(fM117865z2);
                        }
                        if (i3 >= 0) {
                            c17857j3.m117038a(NewVideoBanner, i3);
                            i3++;
                        } else {
                            c17857j3.m117037a(NewVideoBanner);
                        }
                    }
                }
            }
        }
        m117874a(arrayList2, arrayList);
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C18054u2 mo116413a(String str, C18018s c18018s, C18054u2 c18054u2, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        return AbstractC17951o.isVast(str) ? m117870a(str, c18018s, c18054u2, c17853j, c17921n) : m117871a(str, c18018s, c18054u2, c17853j, aVar, c18024s5, list, c17921n, context);
    }
}
