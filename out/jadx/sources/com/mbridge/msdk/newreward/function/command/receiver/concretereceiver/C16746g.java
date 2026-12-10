package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeSharedPreferenceModel;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.function.p302d.InterfaceC16767b;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.g */
/* JADX INFO: loaded from: classes9.dex */
public final class C16746g implements InterfaceC16731a {
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(C16726b c16726b, final InterfaceC16657b interfaceC16657b) {
        try {
            Map map = (Map) c16726b.m113993b();
            int iIntValue = ((Integer) map.get("mb_ad_type")).intValue();
            String str = (String) map.get("mb_ad_pid");
            String str2 = (String) map.get("mb_ad_unit_id");
            C16768c.m114128a().m114130b().m114118a(iIntValue, str, str2, ((Boolean) map.get("mb_ad_is_header_bidding")).booleanValue(), MBridgeSharedPreferenceModel.getInstance().getInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, str2), 1), new InterfaceC16767b() { // from class: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.g.1
                @Override // com.mbridge.msdk.newreward.function.p302d.InterfaceC16767b
                /* JADX INFO: renamed from: a */
                public final void mo114080a() {
                    try {
                        InterfaceC16657b interfaceC16657b2 = interfaceC16657b;
                        if (interfaceC16657b2 != null) {
                            interfaceC16657b2.reqFailed(new C16309b(880040, "no cached campaign in db"));
                        }
                    } catch (Exception e3) {
                        C16489af.m112968b("RestoreFromDBReceiver", "action", e3);
                    }
                }

                @Override // com.mbridge.msdk.newreward.function.p302d.InterfaceC16767b
                /* JADX INFO: renamed from: a */
                public final void mo114081a(List<C16686b> list) {
                    try {
                        InterfaceC16657b interfaceC16657b2 = interfaceC16657b;
                        if (interfaceC16657b2 != null) {
                            interfaceC16657b2.reqSuccessful(list);
                        }
                    } catch (Exception e3) {
                        C16489af.m112968b("RestoreFromDBReceiver", "action", e3);
                    }
                }
            });
        } catch (Exception e3) {
            C16489af.m112968b("RestoreFromDBReceiver", "action", e3);
        }
    }
}
