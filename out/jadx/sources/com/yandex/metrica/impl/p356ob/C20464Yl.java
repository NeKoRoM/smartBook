package com.yandex.metrica.impl.p356ob;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yl */
/* JADX INFO: loaded from: classes14.dex */
public class C20464Yl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final b f146861a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final a f146862b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yl$a */
    static class a {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yl$b */
    /* JADX INFO: loaded from: classes10.dex */
    static class b {
        b() {
        }
    }

    public C20464Yl() {
        this(new b(), new a());
    }

    @VisibleForTesting
    C20464Yl(@NonNull b bVar, @NonNull a aVar) {
        this.f146861a = bVar;
        this.f146862b = aVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20015Gl m131692a(@NonNull Activity activity, @NonNull InterfaceC20733il interfaceC20733il, @NonNull C20543bm c20543bm, @NonNull C20542bl c20542bl, @NonNull C20599dm c20599dm, @NonNull C20439Xl c20439Xl) {
        ViewGroup viewGroup;
        C20015Gl c20015Gl = new C20015Gl();
        try {
            viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        } catch (Throwable th) {
            c20599dm.m131985a("ui_parsing_root", th);
            viewGroup = null;
        }
        if (viewGroup != null) {
            this.f146861a.getClass();
            C21030tl c21030tl = new C21030tl(c20543bm, new C20788km(c20599dm), new C20338Tk(c20543bm.f147108c), c20542bl, Collections.singletonList(new C20895ol()), Arrays.asList(new C19940Dl(c20543bm.f147107b)), c20599dm, c20439Xl, new C20842mm());
            c20015Gl.m130384a(c21030tl, viewGroup, interfaceC20733il);
            if (c20543bm.f147110e) {
                this.f146862b.getClass();
                C20313Sk c20313Sk = new C20313Sk(c21030tl.m133072a());
                Iterator<C19965El> it = c21030tl.m133074b().iterator();
                while (it.hasNext()) {
                    c20313Sk.m131312a(it.next());
                }
            }
        }
        return c20015Gl;
    }
}
