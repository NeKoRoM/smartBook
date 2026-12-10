package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.p5 */
/* JADX INFO: loaded from: classes10.dex */
public class C17974p5 {

    /* JADX INFO: renamed from: a */
    public final a f128806a;

    /* JADX INFO: renamed from: b */
    public final C18018s f128807b;

    /* JADX INFO: renamed from: c */
    public final C17853j f128808c;

    /* JADX INFO: renamed from: d */
    public final Context f128809d;

    /* JADX INFO: renamed from: e */
    public final C17813ga f128810e;

    /* JADX INFO: renamed from: com.my.target.p5$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC17985q mo116718a(JSONObject jSONObject, C18018s c18018s, C17853j c17853j, C17921n c17921n, Context context);
    }

    public C17974p5(a aVar, C18018s c18018s, C17853j c17853j, Context context) {
        this.f128806a = aVar;
        this.f128807b = c18018s;
        this.f128808c = c17853j;
        this.f128809d = context;
        this.f128810e = C17813ga.m116866a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17974p5 m117597a(a aVar, C18018s c18018s, C17853j c17853j, Context context) {
        return new C17974p5(aVar, c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public final C17859j5 m117598a(JSONObject jSONObject, C17921n c17921n) {
        JSONObject jSONObjectOptJSONObject;
        StringBuilder sb;
        String str;
        String string;
        String strOptString = jSONObject.optString("name");
        if (TextUtils.isEmpty(strOptString)) {
            string = "no name in mediationAdNetwork";
        } else {
            String strOptString2 = jSONObject.optString(C14170v8.f103971j);
            if (TextUtils.isEmpty(strOptString2)) {
                sb = new StringBuilder();
                str = "no placementId for ";
            } else {
                String strOptString3 = jSONObject.optString("adapter");
                if (!TextUtils.isEmpty(strOptString3)) {
                    C17859j5 c17859j5M117056a = C17859j5.m117056a(strOptString, strOptString2, strOptString3);
                    if ("myTarget".equals(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("banner")) != null) {
                        c17859j5M117056a.m117060a(this.f128806a.mo116718a(jSONObjectOptJSONObject, this.f128807b, this.f128808c, c17921n, this.f128809d));
                    }
                    String strOptString4 = jSONObject.optString("payload");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        c17859j5M117056a.m117061a(strOptString4);
                    }
                    int iOptInt = jSONObject.optInt("timeout", c17859j5M117056a.m117070i());
                    if (iOptInt > 0) {
                        c17859j5M117056a.m117059a(iOptInt);
                    } else {
                        m117599a("Bad value", "timeout <= 0 for " + strOptString + " mediationAdNetwork");
                    }
                    c17859j5M117056a.m117058a((float) jSONObject.optDouble(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, c17859j5M117056a.m117067f()));
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next)) {
                                c17859j5M117056a.m117062a(next, jSONObjectOptJSONObject2.optString(next));
                            }
                        }
                    }
                    this.f128810e.m116870a(c17859j5M117056a.m117069h(), jSONObject, strOptString, -1.0f);
                    return c17859j5M117056a;
                }
                sb = new StringBuilder();
                str = "no adapter for ";
            }
            sb.append(str);
            sb.append(strOptString);
            sb.append(" mediationAdNetwork");
            string = sb.toString();
        }
        m117599a("Required field", string);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m117599a(String str, String str2) {
        String str3 = this.f128807b.f129082a;
        C17721b5 c17721b5M116491a = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f128808c.getSlotId());
        if (str3 == null) {
            str3 = this.f128807b.f129083b;
        }
        c17721b5M116491a.m116494b(str3).m116495b(this.f128809d);
    }

    /* JADX INFO: renamed from: b */
    public C17842i5 m117600b(JSONObject jSONObject, C17921n c17921n) {
        C17859j5 c17859j5M117598a;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("networks");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            C17842i5 c17842i5M116989c = C17842i5.m116989c();
            int iOptInt = jSONObject.optInt("refreshTimeout", c17842i5M116989c.m116990a());
            if (iOptInt >= 0) {
                c17842i5M116989c.m116991a(iOptInt);
            } else {
                m117599a("Bad value", "refreshTimeout < 0");
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && (c17859j5M117598a = m117598a(jSONObjectOptJSONObject, c17921n)) != null) {
                    c17842i5M116989c.m116992a(c17859j5M117598a);
                }
            }
            if (c17842i5M116989c.m116993b()) {
                return c17842i5M116989c;
            }
        }
        c17921n.m117358a(C17904m.f128510u);
        return null;
    }
}
