package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.tracker.network.toolbox.C17170f;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.l */
/* JADX INFO: loaded from: classes11.dex */
public final class C17156l extends AbstractC17153i<String> implements C17181w.a {

    /* JADX INFO: renamed from: b */
    private final InterfaceC17155k<String> f125584b;

    public C17156l(int i3, String str, String str2, long j3, InterfaceC17155k<String> interfaceC17155k) {
        super(i3, str, 0, str2, j3);
        this.f125584b = interfaceC17155k;
        m114760a((C17181w.a) this);
    }

    /* JADX INFO: renamed from: b */
    private void m114679b(C17181w<String> c17181w) {
        InterfaceC17155k<String> interfaceC17155k = this.f125584b;
        if (interfaceC17155k != null) {
            try {
                interfaceC17155k.mo112624b(this, c17181w, c17181w.f125706c.f125546a);
            } catch (Exception e3) {
                C16489af.m112968b(AbstractC17153i.f125577a, "parseNetworkResponse error: ", e3);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final C17181w<String> mo113922a(C17162r c17162r) {
        try {
            C17181w<String> c17181wM114807a = C17181w.m114807a(new String(c17162r.f125640b, StandardCharsets.UTF_8), C17170f.m114737a(c17162r));
            InterfaceC17155k<String> interfaceC17155k = this.f125584b;
            if (interfaceC17155k != null) {
                try {
                    interfaceC17155k.mo112623a(this, c17181wM114807a, c17162r);
                } catch (Exception e3) {
                    C16489af.m112968b(AbstractC17153i.f125577a, "parseNetworkResponse error: ", e3);
                }
            }
            return c17181wM114807a;
        } catch (Throwable th) {
            C16489af.m112968b(AbstractC17153i.f125577a, "parseNetworkResponse error: ", th);
            C17181w<String> c17181wM114806a = C17181w.m114806a(new C17143ac(th));
            m114679b(c17181wM114806a);
            return c17181wM114806a;
        }
    }

    @Override // com.mbridge.msdk.tracker.network.C17181w.a
    /* JADX INFO: renamed from: a */
    public final void mo113925a(AbstractC17144ad abstractC17144ad) {
        m114679b(C17181w.m114806a(abstractC17144ad));
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final /* bridge */ /* synthetic */ void mo113926a(Object obj) {
    }
}
