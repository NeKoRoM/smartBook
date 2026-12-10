package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.p346my.target.common.models.ImageData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.z3 */
/* JADX INFO: loaded from: classes13.dex */
public class C18135z3 {

    /* JADX INFO: renamed from: a */
    public final C18018s f129659a;

    /* JADX INFO: renamed from: b */
    public final C17853j f129660b;

    /* JADX INFO: renamed from: c */
    public final Context f129661c;

    /* JADX INFO: renamed from: d */
    public boolean f129662d = true;

    public C18135z3(C18018s c18018s, C17853j c17853j, Context context) {
        this.f129659a = c18018s;
        this.f129660b = c17853j;
        this.f129661c = context;
    }

    /* JADX INFO: renamed from: a */
    public static C18135z3 m118393a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C18135z3(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public final ImageData m118394a(JSONObject jSONObject, String str) {
        String str2;
        String strOptString = jSONObject.optString("imageLink");
        if (TextUtils.isEmpty(strOptString)) {
            str2 = "InterstitialAdImageBanner no imageLink for image";
        } else {
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (iOptInt > 0 && iOptInt2 > 0) {
                return ImageData.newImageData(strOptString, iOptInt, iOptInt2);
            }
            str2 = "InterstitialAdImageBanner  image has wrong dimensions, w = " + iOptInt + ", h = " + iOptInt2;
        }
        m118395a(str2, "Required field", str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m118395a(String str, String str2, String str3) {
        if (this.f129662d) {
            String str4 = this.f129659a.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str2).m116498e(str).m116491a(this.f129660b.getSlotId()).m116496c(str3);
            if (str4 == null) {
                str4 = this.f129659a.f129083b;
            }
            c17721b5M116496c.m116494b(str4).m116495b(this.f129661c);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118396a(JSONObject jSONObject, C18119y3 c18119y3, C17921n c17921n) {
        ImageData imageDataM118394a;
        ImageData imageDataM118394a2;
        this.f129662d = c18119y3.isLogErrors();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C14170v8.h.f104131D);
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(C14170v8.h.f104129C);
        if ((jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) && (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0)) {
            c17921n.m117358a(C17904m.f128505p);
            m118395a("No images in InterstitialAdImageBanner", "Required field", c18119y3.getId());
            return false;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && (imageDataM118394a2 = m118394a(jSONObjectOptJSONObject, c18119y3.getId())) != null) {
                    c18119y3.addPortraitImage(imageDataM118394a2);
                }
            }
        }
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i4 = 0; i4 < length2; i4++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i4);
                if (jSONObjectOptJSONObject2 != null && (imageDataM118394a = m118394a(jSONObjectOptJSONObject2, c18119y3.getId())) != null) {
                    c18119y3.addLandscapeImage(imageDataM118394a);
                }
            }
        }
        boolean z2 = (c18119y3.getLandscapeImages().isEmpty() && c18119y3.getPortraitImages().isEmpty()) ? false : true;
        if (z2) {
            c17921n.m117358a(C17904m.f128505p);
        }
        return z2;
    }
}
