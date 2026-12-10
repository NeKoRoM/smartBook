package com.mbridge.msdk.tracker;

import android.util.Log;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.p */
/* JADX INFO: loaded from: classes12.dex */
final class C17186p implements InterfaceC17137l {

    /* JADX INFO: renamed from: a */
    private final C17132g f125711a;

    public C17186p(C17132g c17132g) {
        this.f125711a = c17132g;
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17137l
    /* JADX INFO: renamed from: a */
    public final void mo114591a(C17130e c17130e) {
        if (C17195y.m114871a(this.f125711a)) {
            return;
        }
        this.f125711a.mo114591a(c17130e);
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17137l
    /* JADX INFO: renamed from: a */
    public final long[] mo114592a() {
        return C17195y.m114871a(this.f125711a) ? new long[]{0, 0} : this.f125711a.mo114592a();
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17137l
    /* JADX INFO: renamed from: b */
    public final void mo114593b(C17130e c17130e) {
        if (C17195y.m114871a(this.f125711a)) {
            return;
        }
        try {
            InterfaceC17133h interfaceC17133hM114584i = c17130e.m114584i();
            if (C17195y.m114874b(interfaceC17133hM114584i)) {
                c17130e.m114572a(interfaceC17133hM114584i.mo112675a(c17130e));
            }
            this.f125711a.mo114593b(c17130e);
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "process event error", e3);
            }
        }
    }
}
