package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6002nc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.json.C14332zm;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.nc */
/* JADX INFO: loaded from: classes11.dex */
public class C6061nc {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static DSW YFl(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, C6002nc c6002nc, C5982GA c5982ga) {
        DSW c6062qO;
        if (context == null || abstractC6044wN == null || dsw == null) {
            return null;
        }
        String strBPI = dsw.BPI();
        String strM56945bZ = c5982ga.m56945bZ();
        strBPI.hashCode();
        byte b3 = -1;
        switch (strBPI.hashCode()) {
            case 48:
                if (strBPI.equals("0")) {
                    b3 = 0;
                }
                break;
            case 49:
                if (strBPI.equals("1")) {
                    b3 = 1;
                }
                break;
            case 50:
                if (strBPI.equals("2")) {
                    b3 = 2;
                }
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                if (strBPI.equals(CampaignEx.CLICKMODE_ON)) {
                    b3 = 3;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                if (strBPI.equals("6")) {
                    b3 = 4;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                if (strBPI.equals(C14332zm.f104889e)) {
                    b3 = 5;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                if (strBPI.equals("8")) {
                    b3 = 6;
                }
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                if (strBPI.equals("9")) {
                    b3 = 7;
                }
                break;
            case 1567:
                if (strBPI.equals("10")) {
                    b3 = 8;
                }
                break;
            case 1568:
                if (strBPI.equals("11")) {
                    b3 = 9;
                }
                break;
            case 1569:
                if (strBPI.equals("12")) {
                    b3 = 10;
                }
                break;
            case 1570:
                if (strBPI.equals("13")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1571:
                if (strBPI.equals("14")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1573:
                if (strBPI.equals("16")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1574:
                if (strBPI.equals("17")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1575:
                if (strBPI.equals("18")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1598:
                if (strBPI.equals("20")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 1600:
                if (strBPI.equals("22")) {
                    b3 = 17;
                }
                break;
            case 1601:
                if (strBPI.equals("23")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 1602:
                if (strBPI.equals("24")) {
                    b3 = 19;
                }
                break;
            case 1603:
                if (strBPI.equals("25")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 1607:
                if (strBPI.equals("29")) {
                    b3 = Ascii.NAK;
                }
                break;
        }
        switch (b3) {
            case 0:
                return new C6065wN(context, abstractC6044wN, dsw);
            case 1:
                return new C6063tN(context, abstractC6044wN, dsw);
            case 2:
                return new C6052Sg(context, abstractC6044wN, dsw);
            case 3:
                return dsw.m57110ko() == 1 ? new C6060lG(context, abstractC6044wN, dsw, dsw.Hjb()) : new rkt(context, abstractC6044wN, dsw);
            case 4:
            case 9:
                return new pDU(context, abstractC6044wN, dsw);
            case 5:
            case 12:
                return new YoT(context, abstractC6044wN, dsw);
            case 6:
                return new C6048GA(context, abstractC6044wN, dsw);
            case 7:
            case 13:
                return new C6047EH(context, abstractC6044wN, dsw, strBPI, c6002nc.YFl(), c6002nc.m57148Sg(), c6002nc.AlY(), c6002nc.DSW());
            case 8:
                return new AlY(context, abstractC6044wN, dsw);
            case 10:
                return new rkt(context, abstractC6044wN, dsw);
            case 11:
                return new C6060lG(context, abstractC6044wN, dsw);
            case 14:
            case 15:
                c6062qO = new C6062qO(context, abstractC6044wN, dsw, strBPI, c6002nc);
                break;
            case 16:
                if (!AlY.m56889Sg()) {
                    c6062qO = new C6059eT(context, abstractC6044wN, dsw, TextUtils.isEmpty(strM56945bZ) ? null : strM56945bZ + "brush_mask.json", "20");
                } else {
                    c6062qO = new C6059eT(context, abstractC6044wN, dsw, strM56945bZ + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                break;
            case 17:
                if (!AlY.m56889Sg()) {
                    return new Wwa(context, abstractC6044wN, dsw);
                }
                c6062qO = new C6059eT(context, abstractC6044wN, dsw, strM56945bZ + "static/lotties/202327swiper-up-star/index.json", "22");
                break;
                break;
            case 18:
                if (!AlY.m56889Sg()) {
                    return null;
                }
                c6062qO = new C6059eT(context, abstractC6044wN, dsw, strM56945bZ + "static/lotties/202327swiper-up-star/click.json", "23");
                break;
                break;
            case 19:
                if (AlY.m56889Sg()) {
                    return new YFl(context, abstractC6044wN, dsw);
                }
                c6062qO = new C6059eT(context, abstractC6044wN, dsw, TextUtils.isEmpty(strM56945bZ) ? null : strM56945bZ + "swiper_up_star.json", "24");
                break;
            case 20:
                if (!AlY.m56889Sg()) {
                    return null;
                }
                c6062qO = new C6059eT(context, abstractC6044wN, dsw, strM56945bZ + "static/lotties/gesture-slide.json", "25");
                break;
                break;
            case 21:
                return new C6064vc(context, abstractC6044wN, dsw, c6002nc.YFl(), c6002nc.m57148Sg(), c6002nc.AlY(), c6002nc.DSW());
            default:
                return null;
        }
        return c6062qO;
    }
}
