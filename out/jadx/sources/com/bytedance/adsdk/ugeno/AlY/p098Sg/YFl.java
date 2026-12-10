package com.bytedance.adsdk.ugeno.AlY.p098Sg;

import android.content.Context;
import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.AlY.C5839tN;
import com.bytedance.adsdk.ugeno.AlY.C5840vc;
import com.bytedance.adsdk.ugeno.AlY.DSW;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class YFl {
    protected C5831Sg.YFl AlY;
    protected String DSW;

    /* JADX INFO: renamed from: Sg */
    protected AbstractViewOnTouchListenerC5858Sg f63431Sg;
    protected DSW YFl;
    protected Context qsH;

    /* JADX INFO: renamed from: tN */
    protected C5831Sg f63432tN;

    /* JADX INFO: renamed from: vc */
    protected String f63433vc;

    /* JADX INFO: renamed from: wN */
    protected Map<String, String> f63434wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C28259YFl {
        public static YFl YFl(Context context, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, JSONObject jSONObject, JSONObject jSONObject2) {
            C5831Sg c5831SgYFl;
            C5831Sg.YFl YFl;
            C5839tN c5839tNYFl;
            if (abstractViewOnTouchListenerC5858Sg == null || jSONObject == null || (c5831SgYFl = C5831Sg.YFl(jSONObject, jSONObject2)) == null || (YFl = c5831SgYFl.YFl()) == null || (c5839tNYFl = C5840vc.YFl(YFl.m56472Sg())) == null) {
                return null;
            }
            YFl YFl2 = c5839tNYFl.YFl(context);
            YFl2.YFl(abstractViewOnTouchListenerC5858Sg);
            YFl2.YFl(c5831SgYFl);
            YFl2.YFl();
            return YFl2;
        }
    }

    public YFl(Context context) {
        this.qsH = context;
    }

    /* JADX INFO: renamed from: Sg */
    public String m56475Sg() {
        return this.f63433vc;
    }

    public void YFl() {
        this.AlY = this.f63432tN.YFl();
        C5831Sg c5831Sg = this.f63432tN;
        if (c5831Sg == null) {
            return;
        }
        C5831Sg.YFl YFl = c5831Sg.YFl();
        this.AlY = YFl;
        if (YFl == null) {
            return;
        }
        this.f63434wN = YFl.m56474tN();
        this.f63433vc = this.AlY.m56472Sg();
        this.DSW = this.AlY.YFl();
    }

    public void YFl(DSW dsw) {
        this.YFl = dsw;
    }

    public void YFl(C5831Sg c5831Sg) {
        this.f63432tN = c5831Sg;
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.f63431Sg = abstractViewOnTouchListenerC5858Sg;
    }

    public abstract boolean YFl(Object... objArr);
}
