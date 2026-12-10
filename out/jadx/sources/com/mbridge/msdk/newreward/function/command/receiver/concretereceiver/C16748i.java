package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.function.p293a.C16682b;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.i */
/* JADX INFO: loaded from: classes11.dex */
public final class C16748i implements InterfaceC16731a {

    /* JADX INFO: renamed from: a */
    private C16309b f124770a;

    /* JADX INFO: renamed from: a */
    private static void m114090a(InterfaceC16657b interfaceC16657b, C16309b c16309b) {
        if (interfaceC16657b != null) {
            try {
                interfaceC16657b.reqFailed(c16309b);
            } catch (Exception e3) {
                C16489af.m112968b("SmartLoadReceiver", "handlerCandidateFailed", e3);
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        if (c16726b == null || c16726b.m113993b() == null) {
            m114090a(interfaceC16657b, new C16309b(-1, "command or object is null"));
            return;
        }
        try {
            Map map = (Map) c16726b.m113993b();
            this.f124770a = (C16309b) map.get("reason");
            C16673e c16673e = (C16673e) map.get("adapter_model");
            C16727c c16727c = (C16727c) map.get("command_manager");
            map.put("candidate_type", 0);
            map.put("scene", 2);
            C16682b c16682b = (C16682b) c16727c.m114002b(map);
            if (!C16787c.m114222c(c16673e.m113665J())) {
                m114090a(interfaceC16657b, this.f124770a);
                return;
            }
            c16673e.m113716b(true);
            if (c16682b == null) {
                m114090a(interfaceC16657b, this.f124770a);
                return;
            }
            if (c16682b.m113827h() != C16682b.f124465d) {
                m114090a(interfaceC16657b, new C16309b(c16682b.m113826g(), c16682b.m113818b()));
                return;
            }
            c16673e.m113659D().m114135a(c16682b.m113814a());
            if (interfaceC16657b != null) {
                try {
                    interfaceC16657b.reqSuccessful(c16682b.m113814a());
                } catch (Exception e3) {
                    C16489af.m112968b("SmartLoadReceiver", "handlerCandidateSuccess", e3);
                }
            }
        } catch (Exception e4) {
            C16489af.m112968b("SmartLoadReceiver", "action", e4);
            if (interfaceC16657b != null) {
                C16309b c16309b = this.f124770a;
                if (c16309b == null) {
                    m114090a(interfaceC16657b, new C16309b(-1, "SmartLoadReceiver action exception"));
                } else {
                    m114090a(interfaceC16657b, c16309b);
                }
            }
        }
    }
}
