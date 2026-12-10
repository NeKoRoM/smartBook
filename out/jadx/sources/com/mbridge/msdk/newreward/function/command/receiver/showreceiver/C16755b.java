package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.view.ViewGroup;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.view.Template102;
import com.mbridge.msdk.newreward.player.view.Template202;
import com.mbridge.msdk.newreward.player.view.Template302;
import com.mbridge.msdk.newreward.player.view.Template5002010;
import com.mbridge.msdk.newreward.player.view.Template802;
import com.mbridge.msdk.newreward.player.view.Template902;
import com.mbridge.msdk.newreward.player.view.Template904;
import com.mbridge.msdk.newreward.player.view.bigtemplate.Template201;
import com.mbridge.msdk.newreward.player.view.ectemplate.TemplateEC1302;
import com.mbridge.msdk.newreward.player.view.ectemplate.TemplateEC404;
import com.mbridge.msdk.newreward.player.view.ectemplate.TemplateEC704;
import com.mbridge.msdk.newreward.player.view.ectemplate.TemplateHalfEC;
import com.mbridge.msdk.newreward.player.view.ectemplate.TemplateVastEC;
import com.mbridge.msdk.newreward.player.view.halfoffer.TemplateEndCover;
import com.mbridge.msdk.newreward.player.view.halfoffer.TemplateHalf;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C16755b implements InterfaceC16737b {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        Map map = (Map) obj;
        String strValueOf = String.valueOf(map.get("add_temple"));
        ViewGroup viewGroup = (ViewGroup) map.get("parent_temple");
        C16673e c16673e = (C16673e) map.get("adapter_model");
        C16727c c16727cM114024b = C16728d.m114020a().m114024b();
        byte b3 = -1;
        switch (strValueOf.hashCode()) {
            case -1738448503:
                if (strValueOf.equals("WEB_EC")) {
                    b3 = 0;
                }
                break;
            case -1623688923:
                if (strValueOf.equals("WEB_TEMPLATE")) {
                    b3 = 1;
                }
                break;
            case -1517363552:
                if (strValueOf.equals("HALF_END_CARD")) {
                    b3 = 2;
                }
                break;
            case -1207348799:
                if (strValueOf.equals("ONLY_PLAYABLE")) {
                    b3 = 3;
                }
                break;
            case -298533114:
                if (strValueOf.equals("HALF_TEMPLATE")) {
                    b3 = 4;
                }
                break;
            case 48627:
                if (strValueOf.equals(MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE)) {
                    b3 = 5;
                }
                break;
            case 49587:
                if (strValueOf.equals("201")) {
                    b3 = 6;
                }
                break;
            case 49588:
                if (strValueOf.equals("202")) {
                    b3 = 7;
                }
                break;
            case 50549:
                if (strValueOf.equals("302")) {
                    b3 = 8;
                }
                break;
            case 51512:
                if (strValueOf.equals("404")) {
                    b3 = 9;
                }
                break;
            case 54395:
                if (strValueOf.equals("704")) {
                    b3 = 10;
                }
                break;
            case 55354:
                if (strValueOf.equals("802")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 56315:
                if (strValueOf.equals("902")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 56317:
                if (strValueOf.equals("904")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1510308:
                if (strValueOf.equals("1302")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 2627148:
                if (strValueOf.equals("VAST")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 563693366:
                if (strValueOf.equals("SHOW_CLICK_URL")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 1213120338:
                if (strValueOf.equals("5002010")) {
                    b3 = 17;
                }
                break;
            case 1277364343:
                if (strValueOf.equals("HALF_TEMPLATE_EC")) {
                    b3 = Ascii.DC2;
                }
                break;
        }
        switch (b3) {
            case 0:
                c16727cM114024b.m114019i(c16727cM114024b.m113995a("web_resource_action", 2, "parent_temple", viewGroup, "adapter_model", c16673e, "command_manager", c16727cM114024b, "bridge_ids", c16673e != null ? c16673e.m113677V() : ""), EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
                break;
            case 1:
                c16727cM114024b.m114019i(c16727cM114024b.m113995a("web_resource_action", 2, "parent_temple", viewGroup, "adapter_model", c16673e, "command_manager", c16727cM114024b, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, c16673e != null ? c16673e.m113662G() : "", "bridge_ids", c16673e != null ? c16673e.m113677V() : ""), EnumC16730f.SHOW_OR_PRELOAD_WEB_TEMPLATE);
                break;
            case 2:
                new TemplateHalfEC(viewGroup.getContext()).show(viewGroup);
                break;
            case 3:
                c16727cM114024b.m114019i(c16727cM114024b.m113995a("web_resource_action", 3, "parent_temple", viewGroup, "adapter_model", c16673e, "command_manager", c16727cM114024b, "bridge_ids", c16673e != null ? c16673e.m113677V() : ""), EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
                break;
            case 4:
                new TemplateHalf(viewGroup.getContext()).show(viewGroup);
                break;
            case 5:
                new Template102(viewGroup.getContext()).show(viewGroup);
                break;
            case 6:
                new Template201(viewGroup.getContext()).show(viewGroup);
                break;
            case 7:
                new Template202(viewGroup.getContext()).show(viewGroup);
                break;
            case 8:
                new Template302(viewGroup.getContext()).show(viewGroup);
                break;
            case 9:
                new TemplateEC404(viewGroup.getContext()).show(viewGroup);
                break;
            case 10:
                new TemplateEC704(viewGroup.getContext()).show(viewGroup);
                break;
            case 11:
                new Template802(viewGroup.getContext()).show(viewGroup);
                break;
            case 12:
                new Template902(viewGroup.getContext()).show(viewGroup);
                break;
            case 13:
                new Template904(viewGroup.getContext()).show(viewGroup);
                break;
            case 14:
                new TemplateEC1302(viewGroup.getContext()).show(viewGroup);
                break;
            case 15:
                new TemplateVastEC(viewGroup.getContext()).show(viewGroup);
                break;
            case 16:
                c16727cM114024b.m114019i(c16727cM114024b.m113995a("web_resource_action", 4, "parent_temple", viewGroup, "adapter_model", c16673e, "command_manager", c16727cM114024b, "bridge_ids", c16673e != null ? c16673e.m113677V() : ""), EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
                break;
            case 17:
                new Template5002010(viewGroup.getContext()).show(viewGroup);
                break;
            case 18:
                new TemplateEndCover(viewGroup.getContext()).show(viewGroup);
                break;
            default:
                Object obj2 = map.get("template_type");
                if (obj2 instanceof Integer) {
                    int iIntValue = ((Integer) obj2).intValue();
                    if (iIntValue == 17) {
                        new Template904(viewGroup.getContext()).show(viewGroup);
                    } else if (iIntValue == 18) {
                        new TemplateEC404(viewGroup.getContext()).show(viewGroup);
                    }
                }
                break;
        }
    }
}
