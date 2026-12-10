package com.bytedance.adsdk.ugeno.AlY;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.AlY.p098Sg.C5832Sg;
import com.bytedance.adsdk.ugeno.AlY.p098Sg.C5833tN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.wN */
/* JADX INFO: loaded from: classes5.dex */
public class C5841wN implements DSW {

    /* JADX INFO: renamed from: Sg */
    private AbstractViewOnTouchListenerC5858Sg f63441Sg;
    private Map<String, com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl> YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f63442tN;

    public C5841wN(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, Map<String, com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl> map) {
        this.f63441Sg = abstractViewOnTouchListenerC5858Sg;
        this.YFl = map;
    }

    private com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl(String str) {
        Map<String, com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl> map = this.YFl;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.YFl.get(str);
    }

    public static C5841wN YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str) {
        com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl;
        if (abstractViewOnTouchListenerC5858Sg != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                HashMap map = new HashMap();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null && (YFl = com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl.C28259YFl.YFl(abstractViewOnTouchListenerC5858Sg.NjR().getContext(), abstractViewOnTouchListenerC5858Sg, jSONObjectOptJSONObject, abstractViewOnTouchListenerC5858Sg.m56539nc())) != null) {
                        map.put(YFl.m56475Sg(), YFl);
                    }
                }
                return new C5841wN(abstractViewOnTouchListenerC5858Sg, map);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private void YFl(String str, List<C5831Sg.YFl> list) {
        com.bytedance.adsdk.ugeno.AlY.YFl.YFl YFl;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C5831Sg.YFl yFl : list) {
            if (yFl != null && (YFl = com.bytedance.adsdk.ugeno.AlY.YFl.YFl.C28260YFl.YFl(this.f63441Sg, str, yFl)) != null) {
                YFl.YFl();
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m56477Sg() {
        com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl = YFl("twist");
        if (YFl != null) {
            YFl.YFl(this);
            YFl.YFl(new Object[0]);
        }
    }

    public void YFl() {
        com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl = YFl("shake");
        if (YFl != null) {
            YFl.YFl(this);
            YFl.YFl(new Object[0]);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.AlY.DSW
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, List<C5831Sg.YFl> list) {
        YFl(str, list);
    }

    public boolean YFl(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl = YFl("tap");
        if (YFl instanceof C5833tN) {
            YFl.YFl(this);
            this.f63442tN = YFl.YFl(motionEvent);
        }
        if (this.f63442tN) {
            return true;
        }
        com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl2 = YFl("slide");
        if (!(YFl2 instanceof C5832Sg)) {
            return this.f63442tN;
        }
        YFl2.YFl(this);
        return YFl2.YFl(motionEvent);
    }

    /* JADX INFO: renamed from: tN */
    public void m56478tN() {
        com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl = YFl("shake");
        if (YFl != null) {
            YFl.YFl(this);
            YFl.YFl(new Object[0]);
        }
    }
}
