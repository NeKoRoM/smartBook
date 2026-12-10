package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.DSW.C5842Sg;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class YFl {
    private long AlY;

    /* JADX INFO: renamed from: Sg */
    private float f63638Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private List<C28266YFl> f63639tN;

    /* JADX INFO: renamed from: vc */
    private String f63640vc;

    /* JADX INFO: renamed from: wN */
    private long f63641wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C28266YFl {
        private long AlY;
        private float DSW;
        private String NjR;

        /* JADX INFO: renamed from: Sg */
        private float f63642Sg;
        private long YFl;

        /* JADX INFO: renamed from: nc */
        private String f63643nc;
        private float[] qsH;

        /* JADX INFO: renamed from: tN */
        private String f63644tN;

        /* JADX INFO: renamed from: vc */
        private float f63645vc;

        /* JADX INFO: renamed from: wN */
        private String f63646wN;

        public static C28266YFl YFl(JSONObject jSONObject, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
            if (jSONObject == null) {
                return null;
            }
            C28266YFl c28266YFl = new C28266YFl();
            c28266YFl.YFl(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c28266YFl.YFl(-1.0f);
            } else {
                try {
                    c28266YFl.YFl(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c28266YFl.YFl(0.0f);
                }
            }
            c28266YFl.YFl(jSONObject.optString("loopMode"));
            c28266YFl.m56584Sg(jSONObject.optString("type"));
            if (TextUtils.equals(c28266YFl.m56590wN(), "ripple")) {
                c28266YFl.m56588tN(jSONObject.optString("rippleColor"));
            }
            View viewNjR = abstractViewOnTouchListenerC5858Sg.NjR();
            Context context = viewNjR != null ? viewNjR.getContext() : null;
            if (TextUtils.equals(c28266YFl.m56590wN(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                String strYFl = C5888Sg.YFl(jSONObject.optString("valueTo"), abstractViewOnTouchListenerC5858Sg.m56539nc());
                int iYFl = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(jSONObject.optString("valueFrom"));
                int iYFl2 = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(strYFl);
                c28266YFl.m56582Sg(iYFl);
                c28266YFl.m56587tN(iYFl2);
            } else if ((TextUtils.equals(c28266YFl.m56590wN(), "translateX") || TextUtils.equals(c28266YFl.m56590wN(), "translateY")) && context != null) {
                try {
                    float fYFl = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, (float) jSONObject.optDouble("valueFrom"));
                    float fYFl2 = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, (float) jSONObject.optDouble("valueTo"));
                    c28266YFl.m56582Sg(fYFl);
                    c28266YFl.m56587tN(fYFl2);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                c28266YFl.m56582Sg((float) jSONObject.optDouble("valueFrom"));
                c28266YFl.m56587tN((float) jSONObject.optDouble("valueTo"));
            }
            c28266YFl.AlY(jSONObject.optString("interpolator"));
            String strYFl2 = C5888Sg.YFl(jSONObject.optString("startDelay"), abstractViewOnTouchListenerC5858Sg.m56539nc());
            Log.d("TAG", "createAnimationModel: ");
            c28266YFl.m56583Sg(C5843tN.YFl(strYFl2, 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i3 = 0;
                if ((TextUtils.equals(c28266YFl.m56590wN(), "translateX") || TextUtils.equals(c28266YFl.m56590wN(), "translateY")) && context != null) {
                    while (i3 < jSONArrayOptJSONArray.length()) {
                        fArr[i3] = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, (float) jSONArrayOptJSONArray.optDouble(i3));
                        i3++;
                    }
                } else {
                    while (i3 < jSONArrayOptJSONArray.length()) {
                        fArr[i3] = (float) jSONArrayOptJSONArray.optDouble(i3);
                        i3++;
                    }
                }
                c28266YFl.YFl(fArr);
            }
            return c28266YFl;
        }

        public long AlY() {
            return this.AlY;
        }

        public void AlY(String str) {
            this.NjR = str;
        }

        public float DSW() {
            return this.DSW;
        }

        public String NjR() {
            return this.NjR;
        }

        /* JADX INFO: renamed from: Sg */
        public float m56581Sg() {
            return this.f63642Sg;
        }

        /* JADX INFO: renamed from: Sg */
        public void m56582Sg(float f3) {
            this.f63645vc = f3;
        }

        /* JADX INFO: renamed from: Sg */
        public void m56583Sg(long j3) {
            this.AlY = j3;
        }

        /* JADX INFO: renamed from: Sg */
        public void m56584Sg(String str) {
            this.f63646wN = str;
        }

        public long YFl() {
            return this.YFl;
        }

        public void YFl(float f3) {
            this.f63642Sg = f3;
        }

        public void YFl(long j3) {
            this.YFl = j3;
        }

        public void YFl(String str) {
            this.f63644tN = str;
        }

        public void YFl(float[] fArr) {
            this.qsH = fArr;
        }

        /* JADX INFO: renamed from: nc */
        public String m56585nc() {
            return this.f63643nc;
        }

        public float[] qsH() {
            return this.qsH;
        }

        /* JADX INFO: renamed from: tN */
        public String m56586tN() {
            return this.f63644tN;
        }

        /* JADX INFO: renamed from: tN */
        public void m56587tN(float f3) {
            this.DSW = f3;
        }

        /* JADX INFO: renamed from: tN */
        public void m56588tN(String str) {
            this.f63643nc = str;
        }

        /* JADX INFO: renamed from: vc */
        public float m56589vc() {
            return this.f63645vc;
        }

        /* JADX INFO: renamed from: wN */
        public String m56590wN() {
            return this.f63646wN;
        }
    }

    public static YFl YFl(String str, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return YFl(new JSONObject(str), abstractViewOnTouchListenerC5858Sg);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static YFl YFl(JSONObject jSONObject, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        return YFl(jSONObject, null, abstractViewOnTouchListenerC5858Sg);
    }

    public static YFl YFl(JSONObject jSONObject, JSONObject jSONObject2, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        if (jSONObject == null) {
            return null;
        }
        YFl yFl = new YFl();
        yFl.YFl(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            yFl.YFl(-1.0f);
        } else {
            try {
                yFl.YFl(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                yFl.YFl(0.0f);
            }
        }
        yFl.YFl(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, 0L));
        yFl.m56576Sg(C5843tN.YFl(C5888Sg.YFl(jSONObject.optString("startDelay"), abstractViewOnTouchListenerC5858Sg.m56539nc()), 0L));
        yFl.m56577Sg(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObject2 != null) {
                    C5842Sg.YFl(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C28266YFl.YFl(jSONObjectOptJSONObject, abstractViewOnTouchListenerC5858Sg));
            }
            yFl.YFl(arrayList);
        }
        return yFl;
    }

    public long AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public float m56575Sg() {
        return this.f63638Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56576Sg(long j3) {
        this.f63641wN = j3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56577Sg(String str) {
        this.f63640vc = str;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(float f3) {
        this.f63638Sg = f3;
    }

    public void YFl(long j3) {
        this.AlY = j3;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(List<C28266YFl> list) {
        this.f63639tN = list;
    }

    /* JADX INFO: renamed from: tN */
    public List<C28266YFl> m56578tN() {
        return this.f63639tN;
    }

    /* JADX INFO: renamed from: vc */
    public String m56579vc() {
        return this.f63640vc;
    }

    /* JADX INFO: renamed from: wN */
    public long m56580wN() {
        return this.f63641wN;
    }
}
