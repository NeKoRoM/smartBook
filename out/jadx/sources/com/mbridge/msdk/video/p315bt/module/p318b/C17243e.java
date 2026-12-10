package com.mbridge.msdk.video.p315bt.module.p318b;

import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.video.p315bt.module.MBTempContainer;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.b.e */
/* JADX INFO: loaded from: classes7.dex */
public final class C17243e extends MBTempContainer.InterfaceC17211a.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC17246h f126027a;

    /* JADX INFO: renamed from: b */
    private C16456c f126028b;

    public C17243e(C16456c c16456c, InterfaceC17246h interfaceC17246h) {
        this.f126027a = interfaceC17246h;
        this.f126028b = c16456c;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.MBTempContainer.InterfaceC17211a.a, com.mbridge.msdk.video.p315bt.module.MBTempContainer.InterfaceC17211a
    /* JADX INFO: renamed from: a */
    public final void mo115022a(String str) {
        super.mo115022a(str);
        InterfaceC17246h interfaceC17246h = this.f126027a;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114084a(this.f126028b, str);
        }
    }
}
