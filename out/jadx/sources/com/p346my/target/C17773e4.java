package com.p346my.target;

import android.content.Context;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.e4 */
/* JADX INFO: loaded from: classes5.dex */
public class C17773e4 extends AbstractC17951o implements C17974p5.a {

    /* JADX INFO: renamed from: a */
    public String f128023a;

    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m116713a() {
        return new C17773e4();
    }

    /* JADX INFO: renamed from: b */
    public static void m116714b(JSONObject jSONObject, C18018s c18018s, C17853j c17853j, C17921n c17921n, Context context) {
        C18018s c18018sM118263a = C18115y.m118261a(c18018s, c17853j, context).m118263a(jSONObject, c17921n);
        if (c18018sM118263a != null) {
            c18018s.m117811a(c18018sM118263a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17807g4 m116715a(C17807g4 c17807g4, C17932na c17932na, C18018s c18018s) {
        if (c17807g4 == null) {
            c17807g4 = C17807g4.m116830d();
        }
        C17757d5 c17757d5 = (C17757d5) c17932na.m117457c().get(0);
        C17720b4 c17720b4NewBanner = C17720b4.newBanner();
        c17720b4NewBanner.setCtaText(c17757d5.getCtaText());
        c17720b4NewBanner.setVideoBanner(c17757d5);
        c17720b4NewBanner.setStyle(1);
        c17720b4NewBanner.setTrackingLink(c17757d5.getTrackingLink());
        c17720b4NewBanner.setCtaLink(c17757d5.getCtaLink());
        c17720b4NewBanner.setAdChoices(c18018s.m117804a());
        Boolean boolM117829d = c18018s.m117829d();
        if (boolM117829d != null) {
            c17757d5.setAllowClose(boolM117829d.booleanValue());
        }
        Boolean boolM117837f = c18018s.m117837f();
        if (boolM117837f != null) {
            c17757d5.setAllowPause(boolM117837f.booleanValue());
        }
        Boolean boolM117840g = c18018s.m117840g();
        if (boolM117840g != null) {
            c17757d5.setAllowReplay(boolM117840g.booleanValue());
        }
        Boolean boolM117856q = c18018s.m117856q();
        if (boolM117856q != null) {
            c17720b4NewBanner.setDirectLink(boolM117856q.booleanValue());
        }
        Boolean boolM117863x = c18018s.m117863x();
        if (boolM117863x != null) {
            c17720b4NewBanner.setOpenInBrowser(boolM117863x.booleanValue());
        }
        float fM117833e = c18018s.m117833e();
        if (fM117833e >= 0.0f) {
            c17757d5.setAllowCloseDelay(fM117833e);
        }
        c17720b4NewBanner.getStatHolder().m116688a((List) c17757d5.getStatHolder().m116690b("click"));
        c17720b4NewBanner.getStatHolder().m116688a((List) c17757d5.getStatHolder().m116690b("ctaClick"));
        c17807g4.m116831a(c17720b4NewBanner);
        if (c17720b4NewBanner.getOmData() == null) {
            c17720b4NewBanner.setOmData(c17757d5.getOmData());
        }
        for (C17770e1 c17770e1 : c17757d5.getCompanionBanners()) {
            AbstractC18005r3 abstractC18005r3FromCompanion = c17770e1.getHtmlResource() != null ? C18087w3.fromCompanion(c17770e1) : c17770e1.getStaticResource() != null ? C18119y3.fromCompanion(c17770e1) : null;
            if (abstractC18005r3FromCompanion != null) {
                c17720b4NewBanner.setEndCard(abstractC18005r3FromCompanion);
                break;
            }
        }
        return c17807g4;
    }

    /* JADX INFO: renamed from: a */
    public final C17807g4 m116716a(String str, C18018s c18018s, C17807g4 c17807g4, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        JSONObject jSONObjectOptJSONObject;
        C17842i5 c17842i5M117600b;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            if (c17807g4 == null) {
                c17807g4 = C17807g4.m116830d();
            }
            this.f128023a = jSONObjectM117485a.optString("mraid.js");
            JSONObject jSONObjectM116719a = m116719a(jSONObjectM117485a, c17853j.getFormat());
            if (jSONObjectM116719a == null) {
                if (c17853j.isMediationEnabled() && (jSONObjectOptJSONObject = jSONObjectM117485a.optJSONObject("mediation")) != null && (c17842i5M117600b = C17974p5.m117597a(this, c18018s, c17853j, context).m117600b(jSONObjectOptJSONObject, c17921n)) != null) {
                    c17807g4.m117613a(c17842i5M117600b);
                }
                c17904m = C17904m.f128502m;
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectM116719a.optJSONArray("banners");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
                    if (jSONObjectOptJSONObject2 != null) {
                        if ("additionalData".equals(jSONObjectOptJSONObject2.optString("type", ""))) {
                            m116714b(jSONObjectOptJSONObject2, c18018s, c17853j, c17921n, context);
                        } else {
                            AbstractC18005r3 abstractC18005r3M117878a = C18022s3.m117877a(c18018s, c17853j, context).m117878a(jSONObjectOptJSONObject2, this.f128023a, c17921n);
                            if (abstractC18005r3M117878a != null) {
                                c17807g4.m116831a(abstractC18005r3M117878a);
                            }
                        }
                    }
                    return c17807g4;
                }
                c17904m = C17904m.f128507r;
            }
        }
        c17921n.m117358a(c17904m);
        return c17807g4;
    }

    /* JADX INFO: renamed from: a */
    public final C17807g4 m116717a(String str, C18018s c18018s, C17853j c17853j, C17807g4 c17807g4, C17921n c17921n) {
        C17932na c17932naM117425a = C17932na.m117425a(c17853j, c18018s);
        c17932naM117425a.m117458c(str);
        if (!c17932naM117425a.m117457c().isEmpty()) {
            return m116715a(c17807g4, c17932naM117425a, c18018s);
        }
        c17921n.m117358a(C17904m.f128501l);
        return c17807g4;
    }

    @Override // com.p346my.target.C17974p5.a
    /* JADX INFO: renamed from: a */
    public AbstractC17985q mo116718a(JSONObject jSONObject, C18018s c18018s, C17853j c17853j, C17921n c17921n, Context context) {
        AbstractC18005r3 abstractC18005r3M117878a = C18022s3.m117877a(c18018s, c17853j, context).m117878a(jSONObject, this.f128023a, c17921n);
        if (abstractC18005r3M117878a == null) {
            c17921n.m117358a(C17904m.f128507r);
            return null;
        }
        C17807g4 c17807g4M116830d = C17807g4.m116830d();
        c17807g4M116830d.m116831a(abstractC18005r3M117878a);
        return c17807g4M116830d;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m116719a(JSONObject jSONObject, String str) {
        if (!"fullscreen".equals(str) && !"rewarded".equals(str)) {
            return jSONObject.optJSONObject(str);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("fullscreen");
        return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObject.optJSONObject("rewarded");
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C17807g4 mo116413a(String str, C18018s c18018s, C17807g4 c17807g4, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        return AbstractC17951o.isVast(str) ? m116717a(str, c18018s, c17853j, c17807g4, c17921n) : m116716a(str, c18018s, c17807g4, c17853j, aVar, c18024s5, list, c17921n, context);
    }
}
