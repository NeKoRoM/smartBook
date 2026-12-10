package com.bytedance.adsdk.ugeno.YFl.YFl;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class YFl {

    /* JADX INFO: renamed from: Sg */
    protected AbstractViewOnTouchListenerC5858Sg f63605Sg;
    protected JSONObject YFl;

    /* JADX INFO: renamed from: tN */
    private String f63606tN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes9.dex */
    public static class C28265YFl {
        public static YFl YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, JSONObject jSONObject) {
            if (abstractViewOnTouchListenerC5858Sg == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.hashCode();
            if (strOptString.equals("ripple")) {
                return new C5864Sg(abstractViewOnTouchListenerC5858Sg, jSONObject);
            }
            if (strOptString.equals("shine")) {
                return new C5865tN(abstractViewOnTouchListenerC5858Sg, jSONObject);
            }
            return null;
        }
    }

    public YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, JSONObject jSONObject) {
        this.YFl = jSONObject;
        this.f63605Sg = abstractViewOnTouchListenerC5858Sg;
        YFl();
    }

    public String AlY() {
        return this.f63606tN;
    }

    /* JADX INFO: renamed from: Sg */
    public abstract void mo56563Sg();

    public void YFl() {
        this.f63606tN = this.YFl.optString("type");
        mo56563Sg();
    }

    public abstract void YFl(int i3, int i4);

    public abstract void YFl(Canvas canvas);

    /* JADX INFO: renamed from: tN */
    public abstract List<PropertyValuesHolder> mo56564tN();
}
