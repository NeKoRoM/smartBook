package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16729e;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.newreward.function.common.MBridgeOffsetManager;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16741b implements InterfaceC16737b {
    /* JADX INFO: renamed from: a */
    private boolean m114064a(String str, C16729e c16729e, Map map) {
        if (map.get(str) == null) {
            return false;
        }
        c16729e.m114027a(map.get(str));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        byte b3;
        try {
            Map map = (Map) obj;
            C16729e c16729e = (C16729e) map.get("result");
            Map map2 = (Map) map.get("obj_map");
            String str = (String) map.get("type");
            int iHashCode = str.hashCode();
            if (iHashCode != -2057274110) {
                if (iHashCode != -1019779949) {
                    if (iHashCode == 95346201 && str.equals("daily")) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                } else if (str.equals("offset")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (str.equals("bridge_ids")) {
                b3 = 2;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                if (m114064a("daily", c16729e, map2)) {
                    return;
                }
                MBridgeDailyPlayModel mBridgeDailyPlayModel = new MBridgeDailyPlayModel(((Integer) map.get("mb_ad_type")).intValue(), (String) map.get("mb_ad_pid"), (String) map.get("mb_ad_unit_id"));
                map2.put("daily", mBridgeDailyPlayModel);
                c16729e.m114027a(mBridgeDailyPlayModel);
                return;
            }
            if (b3 == 1) {
                if (m114064a("offset", c16729e, map2)) {
                    return;
                }
                MBridgeOffsetManager mBridgeOffsetManager = new MBridgeOffsetManager();
                map2.put("offset", mBridgeOffsetManager);
                c16729e.m114027a(mBridgeOffsetManager);
                return;
            }
            if (b3 == 2 && !m114064a("bridge_ids", c16729e, map2)) {
                MBridgeIds mBridgeIds = new MBridgeIds((String) map.get("mb_ad_pid"), (String) map.get("mb_ad_unit_id"));
                map2.put("bridge_ids", mBridgeIds);
                c16729e.m114027a(mBridgeIds);
            }
        } catch (Exception e3) {
            C16489af.m112968b("CreateObjectReceiver", "action", e3);
        }
    }
}
