package com.mbridge.msdk.newreward.function.command.receiver.p301a;

import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.newreward.function.command.p300a.C16723a;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C16734c {

    /* JADX INFO: renamed from: a */
    private C16723a f124711a;

    /* JADX INFO: renamed from: b */
    private C16732a f124712b;

    /* JADX INFO: renamed from: c */
    private C16733b f124713c;

    /* JADX INFO: renamed from: d */
    private C16735d f124714d;

    /* JADX INFO: renamed from: e */
    private boolean f124715e = false;

    /* JADX INFO: renamed from: f */
    private boolean f124716f = false;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    private class a implements InterfaceC16657b {

        /* JADX INFO: renamed from: b */
        private final C16734c f124720b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC16657b f124721c;

        public a(C16734c c16734c, InterfaceC16657b interfaceC16657b) {
            this.f124720b = c16734c;
            this.f124721c = interfaceC16657b;
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            if (c16309b.m111943a() == 1) {
                if (!C16734c.this.f124712b.m114036a() || !C16734c.this.f124713c.m114043a() || this.f124720b.f124716f) {
                    return;
                } else {
                    this.f124720b.f124716f = true;
                }
            }
            this.f124721c.reqFailed(c16309b);
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            if (this.f124720b.f124715e) {
                return;
            }
            this.f124720b.f124715e = true;
            this.f124721c.reqSuccessful(obj);
        }
    }

    public C16734c(C16723a c16723a) {
        this.f124711a = c16723a;
    }

    /* JADX INFO: renamed from: a */
    private void m114044a() {
        this.f124712b = new C16732a(this.f124711a);
    }

    /* JADX INFO: renamed from: a */
    public final void m114051a(C16736e c16736e, final InterfaceC16657b interfaceC16657b) {
        int iM114060c = c16736e.m114060c();
        if (iM114060c == 1) {
            if (this.f124712b == null) {
                m114044a();
            }
            this.f124712b.m114035a(c16736e, new a(this, interfaceC16657b));
        } else if (iM114060c == 2) {
            if (this.f124714d == null) {
                this.f124714d = new C16735d();
            }
            this.f124714d.m114055a(c16736e, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.command.receiver.a.c.1
                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public final void reqFailed(C16309b c16309b) {
                    InterfaceC16657b interfaceC16657b2 = interfaceC16657b;
                    if (interfaceC16657b2 != null) {
                        interfaceC16657b2.reqFailed(c16309b);
                    }
                }

                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public final void reqSuccessful(Object obj) {
                    InterfaceC16657b interfaceC16657b2 = interfaceC16657b;
                    if (interfaceC16657b2 != null) {
                        interfaceC16657b2.reqSuccessful(obj);
                    }
                }
            });
        } else {
            if (iM114060c != 3) {
                return;
            }
            if (this.f124713c == null) {
                this.f124713c = new C16733b(this.f124711a);
            }
            this.f124713c.m114042a(c16736e, new a(this, interfaceC16657b));
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114052a(C16736e c16736e) {
        if (c16736e.m114060c() == 1) {
            if (this.f124712b == null) {
                m114044a();
            }
            return this.f124712b.m114037a(c16736e.m114057a(), c16736e, c16736e.m114059b());
        }
        if (c16736e.m114060c() == 2) {
            if (this.f124714d == null) {
                this.f124714d = new C16735d();
            }
            return this.f124714d.m114056a(c16736e);
        }
        if (c16736e.m114060c() != 3) {
            return false;
        }
        if (this.f124713c == null) {
            this.f124713c = new C16733b(this.f124711a);
        }
        return true;
    }
}
