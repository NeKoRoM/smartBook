package com.p346my.target;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.a3 */
/* JADX INFO: loaded from: classes5.dex */
public class C17697a3 extends AbstractC17951o {
    /* JADX INFO: renamed from: a */
    public static C17736c3 m116406a(String str, C18018s c18018s, C17736c3 c17736c3, C17853j c17853j, C17921n c17921n) {
        C17932na c17932naM117425a = C17932na.m117425a(c17853j, c18018s);
        c17932naM117425a.m117458c(str);
        String strM117860u = c18018s.m117860u();
        if (strM117860u == null) {
            strM117860u = InstreamAdBreakType.PREROLL;
        }
        if (c17736c3 == null) {
            c17736c3 = C17736c3.m116564e();
        }
        C17808g5 c17808g5M116566a = c17736c3.m116566a(strM117860u);
        if (c17808g5M116566a == null) {
            return c17736c3;
        }
        if (c17932naM117425a.m117457c().isEmpty()) {
            c17921n.m117358a(C17904m.f128501l);
            C18018s c18018sM117461d = c17932naM117425a.m117461d();
            if (c18018sM117461d != null) {
                c18018sM117461d.m117836e(c17808g5M116566a.m116847h());
                int iM117796A = c18018s.m117796A();
                if (iM117796A < 0) {
                    iM117796A = c17808g5M116566a.mo116565a();
                }
                c18018sM117461d.m117830d(iM117796A);
                c17808g5M116566a.m116840a(c18018sM117461d);
            }
        } else {
            m116409a(c17932naM117425a, c17808g5M116566a, c18018s);
        }
        return c17736c3;
    }

    /* JADX INFO: renamed from: a */
    public static C17736c3 m116407a(String str, C18018s c18018s, C17736c3 c17736c3, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObjectM117485a.optJSONObject(c17853j.getFormat());
            if (jSONObjectOptJSONObject == null) {
                c17904m = C17904m.f128502m;
            } else {
                if (c17736c3 == null) {
                    c17736c3 = C17736c3.m116564e();
                }
                C17755d3.m116652a().m116653a(jSONObjectOptJSONObject, c17736c3);
                C18115y c18115yM118261a = C18115y.m118261a(c18018s, c17853j, context);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sections");
                if (jSONObjectOptJSONObject2 != null) {
                    String strM117860u = c18018s.m117860u();
                    if (strM117860u != null) {
                        C17808g5 c17808g5M116566a = c17736c3.m116566a(strM117860u);
                        if (c17808g5M116566a != null) {
                            m116412a(jSONObjectOptJSONObject2, c18115yM118261a, c17808g5M116566a, C17752d0.m116642a(c18018s, c17853j, context), c18018s, c17921n);
                        }
                    } else {
                        Iterator it = c17736c3.m116567c().iterator();
                        while (it.hasNext()) {
                            m116412a(jSONObjectOptJSONObject2, c18115yM118261a, (C17808g5) it.next(), C17752d0.m116642a(c18018s, c17853j, context), c18018s, c17921n);
                        }
                    }
                    return c17736c3;
                }
                c17904m = C17904m.f128498i;
            }
        }
        c17921n.m117358a(c17904m);
        return c17736c3;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m116408a() {
        return new C17697a3();
    }

    /* JADX INFO: renamed from: a */
    public static void m116409a(C17932na c17932na, C17808g5 c17808g5, C18018s c18018s) {
        int iM117796A = c18018s.m117796A();
        for (C17757d5 c17757d5 : c17932na.m117457c()) {
            float fM117833e = c18018s.m117833e();
            if (fM117833e >= 0.0f) {
                c17757d5.setAllowCloseDelay(fM117833e);
            }
            C17732c c17732cM117804a = c18018s.m117804a();
            if (c17732cM117804a != null) {
                c17757d5.setAdChoices(c17732cM117804a);
            }
            String strM117815b = c18018s.m117815b();
            if (strM117815b != null) {
                c17757d5.setAdvertisingLabel(strM117815b);
            }
            Boolean boolM117829d = c18018s.m117829d();
            if (boolM117829d != null) {
                c17757d5.setAllowClose(boolM117829d.booleanValue());
            }
            Boolean boolM117837f = c18018s.m117837f();
            if (boolM117837f != null) {
                c17757d5.setAllowPause(boolM117837f.booleanValue());
            }
            Boolean boolM117842h = c18018s.m117842h();
            if (boolM117842h != null) {
                c17757d5.setAllowSeek(boolM117842h.booleanValue());
            }
            Boolean boolM117844i = c18018s.m117844i();
            if (boolM117844i != null) {
                c17757d5.setAllowSkip(boolM117844i.booleanValue());
            }
            Boolean boolM117846j = c18018s.m117846j();
            if (boolM117846j != null) {
                c17757d5.setAllowTrackChange(boolM117846j.booleanValue());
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
            c17757d5.setCloseActionText("Close");
            float fM117864y = c18018s.m117864y();
            if (fM117864y >= 0.0f) {
                c17757d5.setPoint(fM117864y);
            }
            float fM117865z = c18018s.m117865z();
            if (fM117865z >= 0.0f) {
                c17757d5.setPointP(fM117865z);
            }
            if (iM117796A >= 0) {
                c17808g5.m116838a(c17757d5, iM117796A);
                iM117796A++;
            } else {
                c17808g5.m116837a(c17757d5);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m116410a(C18018s c18018s, C18115y c18115y, JSONObject jSONObject, C17808g5 c17808g5, ArrayList arrayList, ArrayList arrayList2, C17921n c17921n) {
        C18018s c18018sM118263a = c18115y.m118263a(jSONObject, c17921n);
        if (c18018sM118263a == null) {
            return;
        }
        c18018sM118263a.m117836e(c17808g5.m116847h());
        if (c18018sM118263a.m117857r() != -1) {
            arrayList2.add(c18018sM118263a);
            return;
        }
        arrayList.add(c18018sM118263a);
        if (!c18018sM118263a.m117803H() && !c18018sM118263a.m117801F()) {
            c18018s.m117811a(c18018sM118263a);
            int iM117796A = c18018s.m117796A();
            if (iM117796A < 0) {
                iM117796A = c17808g5.mo116565a();
            }
            c18018sM118263a.m117830d(iM117796A);
        }
        c17808g5.m116840a(c18018sM118263a);
    }

    /* JADX INFO: renamed from: a */
    private static void m116411a(ArrayList arrayList, ArrayList arrayList2) {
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

    /* JADX INFO: renamed from: a */
    public static void m116412a(JSONObject jSONObject, C18115y c18115y, C17808g5 c17808g5, C17752d0 c17752d0, C18018s c18018s, C17921n c17921n) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(c17808g5.m116847h());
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
                if ("additionalData".equals(jSONObjectOptJSONObject.optString("type"))) {
                    m116410a(c18018s, c18115y, jSONObjectOptJSONObject, c17808g5, arrayList2, arrayList, c17921n);
                } else {
                    C17757d5 c17757d5NewAudioBanner = C17757d5.newAudioBanner();
                    if (c17752d0.m116644b(jSONObjectOptJSONObject, c17757d5NewAudioBanner)) {
                        if (c18018s.m117803H()) {
                            c17757d5NewAudioBanner.setPoint(c18018s.m117864y());
                            c17757d5NewAudioBanner.setPointP(c18018s.m117865z());
                        }
                        if (i3 >= 0) {
                            c17808g5.m116838a(c17757d5NewAudioBanner, i3);
                            i3++;
                        } else {
                            c17808g5.m116837a(c17757d5NewAudioBanner);
                        }
                    }
                }
            }
        }
        m116411a(arrayList2, arrayList);
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C17736c3 mo116413a(String str, C18018s c18018s, C17736c3 c17736c3, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        return AbstractC17951o.isVast(str) ? m116406a(str, c18018s, c17736c3, c17853j, c17921n) : m116407a(str, c18018s, c17736c3, c17853j, aVar, c18024s5, list, c17921n, context);
    }
}
