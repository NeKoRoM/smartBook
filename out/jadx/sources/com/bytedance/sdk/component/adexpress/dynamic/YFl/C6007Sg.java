package com.bytedance.sdk.component.adexpress.dynamic.YFl;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6027EH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6028GA;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6030Ne;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6033YI;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6034bZ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6035eT;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6036hQ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6037lG;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6038mn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6039nc;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6040pq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6042tN;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6045zB;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cfr;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NjR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.UZM;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.VOe;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Wwa;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YoT;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.aIu;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dXO;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pDU;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rkt;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wXo;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.google.api.Service;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.YFl.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6007Sg {
    public static AbstractC6044wN YFl(Context context, DynamicRootView dynamicRootView, qsH qsh) {
        C5982GA renderRequest;
        if (context == null || dynamicRootView == null || qsh == null || qsh.m57167nc() == null) {
            return null;
        }
        switch (qsh.m57167nc().YFl()) {
            case -1:
                return new C6040pq(context, dynamicRootView, qsh);
            case 0:
                return new UZM(context, dynamicRootView, qsh);
            case 1:
                return new C6035eT(context, dynamicRootView, qsh);
            case 2:
                return new DSW(context, dynamicRootView, qsh);
            case 3:
                return new NjR(context, dynamicRootView, qsh);
            case 4:
                return new C6028GA(context, dynamicRootView, qsh);
            case 5:
                return new pDU(context, dynamicRootView, qsh);
            case 6:
            case 9:
            case 17:
                return new C6043vc(context, dynamicRootView, qsh);
            case 7:
                return new C6045zB(context, dynamicRootView, qsh);
            case 8:
                return new Wwa(context, dynamicRootView, qsh);
            case 10:
                return new rkt(context, dynamicRootView, qsh);
            case 11:
                return new C6034bZ(context, dynamicRootView, qsh);
            case 12:
                return new C6039nc(context, dynamicRootView, qsh);
            case 13:
                return new C6033YI(context, dynamicRootView, qsh);
            case 14:
                return new dXO(context, dynamicRootView, qsh);
            case 15:
                return AlY.m56889Sg() ? new Cfr(context, dynamicRootView, qsh) : new C6036hQ(context, dynamicRootView, qsh);
            case 16:
                return new C6035eT(context, dynamicRootView, qsh);
            case 18:
                return new VOe(context, dynamicRootView, qsh);
            case 19:
                return new C6030Ne(context, dynamicRootView, qsh);
            case 20:
                return new aIu(context, dynamicRootView, qsh);
            case 21:
                return new wXo(context, dynamicRootView, qsh);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qsH(context, dynamicRootView, qsh);
            case 23:
                return new C6037lG(context, dynamicRootView, qsh);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AlY(context, dynamicRootView, qsh);
            case 25:
                return new YoT(context, dynamicRootView, qsh);
            case 26:
                return "vertical".equals(qsh.m57167nc().m57294wN().SVa()) ? new C6038mn(context, dynamicRootView, qsh) : new C6042tN(context, dynamicRootView, qsh);
            case 27:
                return new C6036hQ(context, dynamicRootView, qsh);
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                if (!AlY.m56889Sg() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new C6027EH(context, dynamicRootView, qsh, renderRequest.m56945bZ());
            default:
                return null;
        }
    }
}
