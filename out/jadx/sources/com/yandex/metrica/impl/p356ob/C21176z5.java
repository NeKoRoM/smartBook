package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z5 */
/* JADX INFO: loaded from: classes2.dex */
public class C21176z5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    private final C20753je f149359b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20253Q9 f149360c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20043I f149361d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C19918D f149362e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C19968F f149363f;

    public C21176z5(C20635f4 c20635f4, C20753je c20753je) {
        this(c20635f4, c20753je, InterfaceC20154Ma.b.m130783a(C20507ae.class).mo130781a(c20635f4.m132090g()), new C20043I(c20635f4.m132090g()), new C19918D(), new C19968F(c20635f4.m132090g()));
    }

    @VisibleForTesting
    C21176z5(C20635f4 c20635f4, C20753je c20753je, @NonNull C20253Q9 c20253q9, @NonNull C20043I c20043i, @NonNull C19918D c19918d, @NonNull C19968F c19968f) {
        super(c20635f4);
        this.f149359b = c20753je;
        this.f149360c = c20253q9;
        this.f149361d = c20043i;
        this.f149362e = c19918d;
        this.f149363f = c19968f;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        C20507ae c20507ae;
        C20635f4 c20635f4M132911a = m132911a();
        c20635f4M132911a.m132088e().toString();
        if (!c20635f4M132911a.m132105w().m130476m() || !c20635f4M132911a.m132107z()) {
            return false;
        }
        C20507ae c20507ae2 = (C20507ae) this.f149360c.m130988b();
        List<C20726ie> list = c20507ae2.f147006a;
        C20018H c20018h = c20507ae2.f147007b;
        C20018H c20018hM130447a = this.f149361d.m130447a();
        List<String> list2 = c20507ae2.f147008c;
        List<String> listM130227a = this.f149363f.m130227a();
        List<C20726ie> listM132310a = this.f149359b.m132310a(m132911a().m132090g(), list);
        if (listM132310a == null && C20345U2.m131419a(c20018h, c20018hM130447a) && C20711i.m132254a(list2, listM130227a)) {
            c20507ae = null;
        } else {
            if (listM132310a != null) {
                list = listM132310a;
            }
            c20507ae = new C20507ae(list, c20018hM130447a, listM130227a);
        }
        if (c20507ae != null) {
            c20635f4M132911a.m132101r().m133093e(C20766k0.m132402a(c20766k0, c20507ae.f147006a, c20507ae.f147007b, this.f149362e, c20507ae.f147008c));
            this.f149360c.m130987a(c20507ae);
            return false;
        }
        if (!c20635f4M132911a.m132079D()) {
            return false;
        }
        c20635f4M132911a.m132101r().m133093e(C20766k0.m132402a(c20766k0, c20507ae2.f147006a, c20507ae2.f147007b, this.f149362e, c20507ae2.f147008c));
        return false;
    }
}
