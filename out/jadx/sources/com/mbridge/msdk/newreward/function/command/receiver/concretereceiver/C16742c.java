package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16752e;
import com.mbridge.msdk.newreward.function.p303e.C16770b;
import com.mbridge.msdk.newreward.p288a.C16672d;
import com.mbridge.msdk.newreward.p292b.C16677b;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.c */
/* JADX INFO: loaded from: classes.dex */
public final class C16742c implements InterfaceC16752e {

    /* JADX INFO: renamed from: a */
    private C16770b f124736a;

    /* JADX INFO: renamed from: a */
    public final Object m114065a(Object obj) {
        if (this.f124736a != null || obj == null) {
            return null;
        }
        try {
            Map map = (Map) obj;
            C16677b c16677b = (C16677b) map.get("controller_model");
            C16727c c16727c = (C16727c) map.get("command_manager");
            C16672d c16672d = (C16672d) map.get("adapter_manager");
            if (c16677b != null && c16727c != null && c16672d != null) {
                C16770b c16770b = new C16770b(c16677b.m113779e(), c16677b.m113778d(), c16677b.m113777c(), c16677b.m113780f());
                this.f124736a = c16770b;
                c16770b.m114149a(c16727c, c16672d);
                return null;
            }
            return null;
        } catch (Exception e3) {
            C16489af.m112968b("LoadCheckReceiver", "action", e3);
        }
    }
}
