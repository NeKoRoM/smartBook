package com.mbridge.msdk.newreward.p288a.p289a;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.p265e.C16430c;
import com.mbridge.msdk.newreward.function.command.C16727c;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.a.b */
/* JADX INFO: loaded from: classes13.dex */
public final class C16654b extends AbstractC16653a {
    public C16654b(C16727c c16727c) {
        super(c16727c);
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public final void reqFailed(C16309b c16309b) {
        if (c16309b != null && this.f124273c != null) {
            try {
                if (c16309b.m111965i() == -1) {
                    this.f124273c.m113685a(System.currentTimeMillis());
                }
                this.f124273c.m113715b(c16309b.m111965i() + "");
                C16430c.m112581a().m112585a(this.f124273c.m113657B() + "_" + this.f124273c.m113658C() + "_" + this.f124273c.m113663H() + "_" + this.f124273c.m113738h(), c16309b.m111965i(), c16309b.m111967k(), System.currentTimeMillis());
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
        if (this.f124273c.m113725d() || this.f124273c.m113729e() || this.f124273c.m113733f()) {
            m113589a(this.f124272b, c16309b);
        } else {
            m113587a(c16309b);
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public final void reqSuccessful(Object obj) {
        Map map = (Map) obj;
        m113586a(((Integer) map.get("type")).intValue(), map.get("object"));
    }
}
