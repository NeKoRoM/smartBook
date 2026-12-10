package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.view.moreoffer.TemplateMoreOffer;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C16757d implements InterfaceC16731a {
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        if (c16726b != null) {
            try {
                if (c16726b.m113993b() instanceof Map) {
                    Map map = (Map) c16726b.m113993b();
                    int iIntValue = ((Integer) map.get("add_temple")).intValue();
                    ViewGroup viewGroup = (ViewGroup) map.get("parent_temple");
                    int iIntValue2 = ((Integer) map.get("more_offer_type")).intValue();
                    if (iIntValue != 295) {
                        return;
                    }
                    new TemplateMoreOffer(viewGroup.getContext(), interfaceC16657b, iIntValue2).show(viewGroup);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
