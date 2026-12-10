package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gm */
/* JADX INFO: loaded from: classes5.dex */
class C20680gm {

    /* JADX INFO: renamed from: a */
    @Nullable
    private Runnable f147489a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f147490b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20164Mk f147491c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20040Hl f147492d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20514al f147493e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final a f147494f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final List<InterfaceC20571cm> f147495g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final List<C21138xl> f147496h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20570cl.a f147497i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gm$a */
    /* JADX INFO: loaded from: classes13.dex */
    @VisibleForTesting
    static class a {
        a() {
        }
    }

    C20680gm(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20164Mk c20164Mk, @NonNull C20514al c20514al) {
        this(interfaceExecutorC21005sn, c20164Mk, c20514al, new C20040Hl(), new a(), Collections.emptyList(), new C20570cl.a());
    }

    @VisibleForTesting
    C20680gm(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20164Mk c20164Mk, @NonNull C20514al c20514al, @NonNull C20040Hl c20040Hl, @NonNull a aVar, @NonNull List<C21138xl> list, @NonNull C20570cl.a aVar2) {
        this.f147495g = new ArrayList();
        this.f147490b = interfaceExecutorC21005sn;
        this.f147491c = c20164Mk;
        this.f147493e = c20514al;
        this.f147492d = c20040Hl;
        this.f147494f = aVar;
        this.f147496h = list;
        this.f147497i = aVar2;
    }

    /* JADX INFO: renamed from: a */
    static void m132191a(C20680gm c20680gm, Activity activity, long j3) {
        Iterator<InterfaceC20571cm> it = c20680gm.f147495g.iterator();
        while (it.hasNext()) {
            it.next().mo130846a(activity, j3);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m132192a(C20680gm c20680gm, List list, C20015Gl c20015Gl, List list2, Activity activity, C20065Il c20065Il, C20570cl c20570cl, long j3) {
        c20680gm.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC20515am) it.next()).mo130443a(j3, activity, c20015Gl, list2, c20065Il, c20570cl);
        }
        Iterator<InterfaceC20571cm> it2 = c20680gm.f147495g.iterator();
        while (it2.hasNext()) {
            it2.next().mo130443a(j3, activity, c20015Gl, list2, c20065Il, c20570cl);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m132193a(C20680gm c20680gm, List list, Throwable th, C20543bm c20543bm) {
        c20680gm.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC20515am) it.next()).mo130444a(th, c20543bm);
        }
        Iterator<InterfaceC20571cm> it2 = c20680gm.f147495g.iterator();
        while (it2.hasNext()) {
            it2.next().mo130444a(th, c20543bm);
        }
    }

    /* JADX INFO: renamed from: a */
    void m132197a(@NonNull Activity activity, long j3, @NonNull C20065Il c20065Il, @NonNull C20543bm c20543bm, @NonNull List<InterfaceC20515am> list) {
        boolean z2;
        Iterator<C21138xl> it = this.f147496h.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            } else if (it.next().m133393a(activity, c20543bm)) {
                z2 = true;
                break;
            }
        }
        WeakReference weakReference = new WeakReference(activity);
        C20570cl.a aVar = this.f147497i;
        C20514al c20514al = this.f147493e;
        aVar.getClass();
        RunnableC20653fm runnableC20653fm = new RunnableC20653fm(this, weakReference, list, c20065Il, c20543bm, new C20570cl(c20514al, c20065Il), z2);
        Runnable runnable = this.f147489a;
        if (runnable != null) {
            ((C20978rn) this.f147490b).m132897a(runnable);
        }
        this.f147489a = runnableC20653fm;
        Iterator<InterfaceC20571cm> it2 = this.f147495g.iterator();
        while (it2.hasNext()) {
            it2.next().mo130847a(activity, z2);
        }
        ((C20978rn) this.f147490b).m132898a(runnableC20653fm, j3);
    }

    /* JADX INFO: renamed from: a */
    void m132198a(@NonNull InterfaceC20571cm... interfaceC20571cmArr) {
        this.f147495g.addAll(Arrays.asList(interfaceC20571cmArr));
    }
}
