package com.mbridge.msdk.tracker;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17149e;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.C17181w;
import com.mbridge.msdk.tracker.network.InterfaceC17184z;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C17191u<T> extends AbstractC17179u<T> {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f125737a;

    /* JADX INFO: renamed from: b */
    private AbstractC17179u.b f125738b;

    /* JADX INFO: renamed from: c */
    private C17181w.b<T> f125739c;

    /* JADX INFO: renamed from: d */
    private AbstractC17192v f125740d;

    /* JADX INFO: renamed from: e */
    private C17149e f125741e;

    public C17191u(String str, int i3) {
        super(i3, str);
    }

    public C17191u(String str, int i3, int i4) {
        super(i3, str, i4);
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final C17181w<T> mo113922a(C17162r c17162r) {
        return this.f125740d.mo112846a(c17162r);
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final Map<String, String> mo113923a() {
        return this.f125737a;
    }

    /* JADX INFO: renamed from: a */
    public final void m114843a(AbstractC17179u.b bVar) {
        this.f125738b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m114844a(C17181w.b<T> bVar) {
        this.f125739c = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m114845a(AbstractC17192v abstractC17192v) {
        this.f125740d = abstractC17192v;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final void mo113926a(T t2) {
        C17181w.b<T> bVar = this.f125739c;
        this.f125739c = bVar;
        if (bVar != null) {
            bVar.mo114652a(t2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114846a(Map<String, String> map) {
        this.f125737a = map;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: b */
    public final InterfaceC17184z mo113930b() {
        if (C17195y.m114871a(this.f125741e)) {
            this.f125741e = new C17149e(30000, 5);
        }
        return this.f125741e;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo113933c() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Charset", C16907C.UTF8_NAME);
        return map;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: d */
    public final boolean mo113934d() {
        return false;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: e */
    public final AbstractC17179u.b mo114771e() {
        return this.f125738b;
    }
}
