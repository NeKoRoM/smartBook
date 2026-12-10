package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.video.p315bt.module.p318b.C17244f;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.j */
/* JADX INFO: loaded from: classes12.dex */
public final class C16749j implements InterfaceC16731a {
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(final C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        MBridgeTaskManager.commonExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.j.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C17244f.m115099a(C16315c.m112030m().m111984c(), (String) ((Map) c16726b.m113993b()).get("mb_ad_unit_id"));
                    C16487ad.m112946a();
                    C16487ad.m112948a(C16401e.m112503a(EnumC16399c.MBRIDGE_700_RES));
                    C16487ad.m112948a(C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML));
                } catch (Exception unused) {
                }
            }
        });
    }
}
