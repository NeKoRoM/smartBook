package com.mbridge.msdk.newreward.p288a;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.p288a.p289a.AbstractC16653a;
import com.mbridge.msdk.newreward.p288a.p289a.C16654b;
import com.mbridge.msdk.p244e.C16299b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.g */
/* JADX INFO: loaded from: classes12.dex */
public final class C16675g extends AbstractC16652a implements InterfaceC16655b {

    /* JADX INFO: renamed from: b */
    AbstractC16653a f124431b;

    public C16675g(C16727c c16727c) {
        super(c16727c);
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16655b
    /* JADX INFO: renamed from: a */
    public final void mo113590a(C16673e c16673e) {
        C16654b c16654b = new C16654b(this.f124270a);
        this.f124431b = c16654b;
        c16654b.m113588a(c16673e);
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16655b
    /* JADX INFO: renamed from: b */
    public final void mo113591b(C16673e c16673e) {
        if (C16299b.m111872a()) {
            this.f124270a.m113997a(c16673e);
            return;
        }
        try {
            if (c16673e.m113659D().m114137b().m113854C() == 501) {
                this.f124270a.m113997a(c16673e);
                return;
            }
            if (c16673e.m113659D().m114137b().m113908o() == 5002010) {
                this.f124270a.m113997a(c16673e);
                return;
            }
            if (C16396b.m112487a().m112488a("new_bridge_reward_show")) {
                this.f124270a.m114001a(c16673e, "NewShowReceiver");
            } else {
                this.f124270a.m113997a(c16673e);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
