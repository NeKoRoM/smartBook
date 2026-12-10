package com.mbridge.msdk.newreward.function.command.p300a;

import com.mbridge.msdk.newreward.function.command.AbstractC16722a;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16729e;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.ReportReceiver;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16724b extends AbstractC16722a {

    /* JADX INFO: renamed from: a */
    private InterfaceC16737b f124622a;

    public C16724b(Object obj) {
        this.f124622a = new ReportReceiver(obj);
    }

    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final <T extends C16729e> T mo113985a(C16726b c16726b) {
        InterfaceC16737b interfaceC16737b;
        if (c16726b != null && (interfaceC16737b = this.f124622a) != null) {
            interfaceC16737b.mo114062a(c16726b);
        }
        return null;
    }

    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final void mo113986a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
    }
}
