package com.bykv.p040vk.openvk.preload.geckox.p082h;

import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5619b;
import com.bykv.p040vk.openvk.preload.geckox.p078e.AbstractC5637a;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.h.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C5647a {
    /* JADX INFO: renamed from: a */
    public static AbstractC5571a m56078a(final C5598b c5598b) {
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.7
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55977a(interfaceC5570b, abstractC5574d);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55980b(interfaceC5570b, abstractC5574d, th);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5571a m56079a(final AbstractC5637a abstractC5637a) {
        if (abstractC5637a == null) {
            return null;
        }
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.3
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                interfaceC5570b.mo55974a(C5619b.class);
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                interfaceC5570b.mo55976b(C5619b.class);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5571a m56080a(final AbstractC5637a abstractC5637a, final C5598b c5598b) {
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.4
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55977a(interfaceC5570b, abstractC5574d);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                if (abstractC5637a != null) {
                    interfaceC5570b.mo55974a(C5619b.class);
                }
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55980b(interfaceC5570b, abstractC5574d, th);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5571a m56081b(final AbstractC5637a abstractC5637a, final C5598b c5598b) {
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.5
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55977a(interfaceC5570b, abstractC5574d);
                if (abstractC5637a != null) {
                    interfaceC5570b.mo55974a(C5619b.class);
                }
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                if (abstractC5637a != null) {
                    interfaceC5570b.mo55974a(C5619b.class);
                }
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                if (abstractC5637a != null) {
                    interfaceC5570b.mo55976b(C5619b.class);
                }
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55980b(interfaceC5570b, abstractC5574d, th);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }
}
