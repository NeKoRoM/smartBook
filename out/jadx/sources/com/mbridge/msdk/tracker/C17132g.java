package com.mbridge.msdk.tracker;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.g */
/* JADX INFO: loaded from: classes12.dex */
final class C17132g implements InterfaceC17137l {

    /* JADX INFO: renamed from: a */
    private final C17128c f125490a;

    /* JADX INFO: renamed from: b */
    private final C17188r f125491b;

    /* JADX INFO: renamed from: c */
    private final C17135j f125492c;

    /* JADX INFO: renamed from: d */
    private final AtomicLong f125493d = new AtomicLong(0);

    /* JADX INFO: renamed from: e */
    private final long[] f125494e = new long[2];

    /* JADX INFO: renamed from: f */
    private volatile C17134i f125495f;

    public C17132g(C17128c c17128c, C17188r c17188r, C17135j c17135j) {
        this.f125490a = c17128c;
        this.f125491b = c17188r;
        this.f125492c = c17135j;
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17137l
    /* JADX INFO: renamed from: a */
    public final void mo114591a(C17130e c17130e) {
        long jIncrementAndGet = this.f125493d.incrementAndGet();
        this.f125494e[0] = System.currentTimeMillis();
        this.f125494e[1] = jIncrementAndGet;
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17137l
    /* JADX INFO: renamed from: a */
    public final long[] mo114592a() {
        long[] jArr = this.f125494e;
        return jArr.length == 0 ? new long[]{0, 0} : jArr;
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17137l
    /* JADX INFO: renamed from: b */
    public final void mo114593b(final C17130e c17130e) {
        this.f125492c.m114608b(new Runnable() { // from class: com.mbridge.msdk.tracker.g.1
            /* JADX INFO: renamed from: a */
            private void m114594a(C17134i c17134i, int i3) {
                while (i3 > 0) {
                    if (C17132g.this.f125490a.m114560a(c17134i) > 0) {
                        C17132g.this.f125491b.m114829c();
                        C17132g.this.f125491b.m114830d();
                        C17132g.this.f125491b.m114827a(c17130e);
                        return;
                    }
                    i3--;
                }
                C17132g.this.f125495f = c17134i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C17134i c17134i = new C17134i(c17130e);
                c17134i.m114595a(1);
                c17134i.m114599b(0);
                c17134i.m114596a(System.currentTimeMillis() + c17130e.m114583h());
                if (C17132g.this.f125495f != null) {
                    m114594a(C17132g.this.f125495f, 5);
                    C17132g.this.f125495f = null;
                }
                m114594a(c17134i, 5);
            }
        });
    }
}
