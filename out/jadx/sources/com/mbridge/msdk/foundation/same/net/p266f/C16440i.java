package com.mbridge.msdk.foundation.same.net.p266f;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.InterfaceC16421b;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.tracker.network.AbstractC17144ad;
import com.mbridge.msdk.tracker.network.AbstractC17153i;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.C17181w;
import com.mbridge.msdk.tracker.network.InterfaceC17155k;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C16440i<T> implements InterfaceC17155k<T> {

    /* JADX INFO: renamed from: a */
    private final InterfaceC16421b<T> f123309a;

    /* JADX INFO: renamed from: b */
    private final Handler f123310b = new Handler(Looper.getMainLooper());

    public C16440i(InterfaceC16421b<T> interfaceC16421b) {
        this.f123309a = interfaceC16421b;
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17155k
    /* JADX INFO: renamed from: a */
    public final void mo112623a(AbstractC17153i<T> abstractC17153i, final C17181w<T> c17181w, final C17162r c17162r) {
        C16489af.m112964a("MBridgeRequestListenerWrapper", "onResponseSuccess: " + c17181w.f125704a);
        this.f123310b.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.f.i.1
            @Override // java.lang.Runnable
            public final void run() {
                C16425d<T> c16425dM112568a;
                try {
                    if (C16440i.this.f123309a != null) {
                        InterfaceC16421b interfaceC16421b = C16440i.this.f123309a;
                        C17181w c17181w2 = c17181w;
                        C17162r c17162r2 = c17162r;
                        if (c17181w2 == null) {
                            c16425dM112568a = null;
                        } else {
                            c16425dM112568a = C16425d.m112568a(c17181w2.f125704a, new C16426a(c17162r2.f125639a, c17162r2.f125640b, c17162r2.f125642d));
                        }
                        interfaceC16421b.onSuccess(c16425dM112568a);
                    }
                } catch (Exception e3) {
                    C16489af.m112968b("MBridgeRequestListenerWrapper", "onResponseSuccess error", e3);
                }
            }
        });
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17155k
    /* JADX INFO: renamed from: b */
    public final void mo112624b(AbstractC17153i<T> abstractC17153i, final C17181w<T> c17181w, final C17162r c17162r) {
        C16489af.m112964a("MBridgeRequestListenerWrapper", "onResponseError: " + c17181w.f125706c.mo114653a() + " " + c17181w.f125706c.getMessage());
        this.f123310b.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.f.i.2
            @Override // java.lang.Runnable
            public final void run() {
                C16420a c16420a;
                try {
                    if (C16440i.this.f123309a != null) {
                        InterfaceC16421b interfaceC16421b = C16440i.this.f123309a;
                        AbstractC17144ad abstractC17144ad = c17181w.f125706c;
                        C17162r c17162r2 = c17162r;
                        C16420a c16420a2 = null;
                        if (abstractC17144ad != null) {
                            C16426a c16426a = c17162r2 != null ? new C16426a(c17162r2.f125639a, c17162r2.f125640b, c17162r2.f125642d) : new C16426a(0, null, null);
                            if (abstractC17144ad.mo114653a() == 0) {
                                c16420a = new C16420a(2, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 1) {
                                c16420a = new C16420a(6, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 2) {
                                c16420a = new C16420a(8, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 4) {
                                c16420a = new C16420a(880041, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 5) {
                                c16420a = new C16420a(8, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 6) {
                                c16420a = new C16420a(15, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 7) {
                                c16420a = new C16420a(7, c16426a, abstractC17144ad.getMessage());
                            } else if (abstractC17144ad.mo114653a() == 8) {
                                c16420a = new C16420a(10, c16426a, abstractC17144ad.getMessage());
                            } else {
                                c16420a = abstractC17144ad.mo114653a() == 9 ? new C16420a(4, c16426a, abstractC17144ad.getMessage()) : new C16420a(2, c16426a, abstractC17144ad.getMessage());
                            }
                            c16420a2 = c16420a;
                        }
                        interfaceC16421b.onError(c16420a2);
                    }
                } catch (Exception e3) {
                    C16489af.m112968b("MBridgeRequestListenerWrapper", "onResponseError error", e3);
                }
            }
        });
    }
}
