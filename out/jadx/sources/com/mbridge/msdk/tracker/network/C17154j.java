package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.tracker.network.toolbox.C17170f;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.j */
/* JADX INFO: loaded from: classes12.dex */
public final class C17154j extends AbstractC17153i<JSONObject> implements C17181w.a {

    /* JADX INFO: renamed from: b */
    private final InterfaceC17155k<JSONObject> f125583b;

    public C17154j(int i3, String str, String str2, long j3, InterfaceC17155k<JSONObject> interfaceC17155k) {
        super(i3, str, 0, str2, j3);
        this.f125583b = interfaceC17155k;
        m114760a((C17181w.a) this);
    }

    /* JADX INFO: renamed from: a */
    private void m114677a(C17181w<JSONObject> c17181w, C17162r c17162r) {
        InterfaceC17155k<JSONObject> interfaceC17155k = this.f125583b;
        if (interfaceC17155k != null) {
            try {
                interfaceC17155k.mo112623a(this, c17181w, c17162r);
            } catch (Exception e3) {
                C16489af.m112967b(AbstractC17153i.f125577a, e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m114678b(C17181w<JSONObject> c17181w) {
        InterfaceC17155k<JSONObject> interfaceC17155k = this.f125583b;
        if (interfaceC17155k != null) {
            try {
                interfaceC17155k.mo112624b(this, c17181w, c17181w.f125706c.f125546a);
            } catch (Exception e3) {
                C16489af.m112967b(AbstractC17153i.f125577a, e3.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final C17181w<JSONObject> mo113922a(C17162r c17162r) {
        try {
            String str = new String(c17162r.f125640b, StandardCharsets.UTF_8);
            if (c17162r.f125639a == 204) {
                C17181w<JSONObject> c17181wM114807a = C17181w.m114807a(new JSONObject(), C17170f.m114737a(c17162r));
                m114677a(c17181wM114807a, c17162r);
                return c17181wM114807a;
            }
            C17181w<JSONObject> c17181wM114807a2 = C17181w.m114807a(new JSONObject(str), C17170f.m114737a(c17162r));
            m114677a(c17181wM114807a2, c17162r);
            return c17181wM114807a2;
        } catch (JSONException e3) {
            C16489af.m112967b(AbstractC17153i.f125577a, e3.getMessage());
            C17181w<JSONObject> c17181wM114806a = C17181w.m114806a(new C17164t(e3));
            m114678b(c17181wM114806a);
            return c17181wM114806a;
        } catch (Throwable th) {
            C17181w<JSONObject> c17181wM114806a2 = C17181w.m114806a(new C17143ac(th));
            m114678b(c17181wM114806a2);
            return c17181wM114806a2;
        }
    }

    @Override // com.mbridge.msdk.tracker.network.C17181w.a
    /* JADX INFO: renamed from: a */
    public final void mo113925a(AbstractC17144ad abstractC17144ad) {
        m114678b(C17181w.m114806a(abstractC17144ad));
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final /* bridge */ /* synthetic */ void mo113926a(Object obj) {
    }
}
