package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fm */
/* JADX INFO: loaded from: classes11.dex */
class RunnableC20653fm implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WeakReference f147406a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List f147407b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C20065Il f147408c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C20543bm f147409d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C20570cl f147410e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ boolean f147411f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ C20680gm f147412g;

    RunnableC20653fm(C20680gm c20680gm, WeakReference weakReference, List list, C20065Il c20065Il, C20543bm c20543bm, C20570cl c20570cl, boolean z2) {
        this.f147412g = c20680gm;
        this.f147406a = weakReference;
        this.f147407b = list;
        this.f147408c = c20065Il;
        this.f147409d = c20543bm;
        this.f147410e = c20570cl;
        this.f147411f = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC20733il c20264Qk;
        C20015Gl c20015GlM130446a;
        Activity activity = (Activity) this.f147406a.get();
        if (activity == null) {
            return;
        }
        C20680gm.a aVar = this.f147412g.f147494f;
        List list = this.f147407b;
        List list2 = this.f147412g.f147495g;
        C20065Il c20065Il = this.f147408c;
        aVar.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        c20264Qk = new C20264Qk();
                        break;
                    } else if (((InterfaceC20515am) it2.next()).mo130445a(c20065Il)) {
                    }
                }
            } else if (((InterfaceC20515am) it.next()).mo130445a(c20065Il)) {
            }
            c20264Qk = new C21111wl();
            break;
        }
        InterfaceC20733il interfaceC20733il = c20264Qk;
        long jM130803a = this.f147412g.f147491c.m130803a();
        C20680gm.m132191a(this.f147412g, activity, jM130803a);
        try {
            c20015GlM130446a = this.f147412g.f147492d.m130446a(activity, this.f147409d, this.f147410e.m131894c(), interfaceC20733il, this.f147411f);
        } catch (Throwable th) {
            C20680gm.m132193a(this.f147412g, this.f147407b, th, this.f147409d);
            c20015GlM130446a = null;
        }
        C20015Gl c20015Gl = c20015GlM130446a;
        if (c20015Gl != null) {
            C20680gm.m132192a(this.f147412g, this.f147407b, c20015Gl, interfaceC20733il.mo131131a(), activity, this.f147408c, this.f147410e, jM130803a);
        }
    }
}
