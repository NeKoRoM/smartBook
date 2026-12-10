package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.al */
/* JADX INFO: loaded from: classes4.dex */
class C20514al {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21084vl f147026a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20140Ll f147027b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20140Ll f147028c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20140Ll f147029d;

    C20514al(@Nullable C20065Il c20065Il) {
        this(new C21084vl(c20065Il == null ? null : c20065Il.f145410e), new C20140Ll(c20065Il == null ? null : c20065Il.f145411f), new C20140Ll(c20065Il == null ? null : c20065Il.f145413h), new C20140Ll(c20065Il != null ? c20065Il.f145412g : null));
    }

    @VisibleForTesting
    C20514al(@NonNull C21084vl c21084vl, @NonNull C20140Ll c20140Ll, @NonNull C20140Ll c20140Ll2, @NonNull C20140Ll c20140Ll3) {
        this.f147026a = c21084vl;
        this.f147027b = c20140Ll;
        this.f147028c = c20140Ll2;
        this.f147029d = c20140Ll3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    synchronized AbstractC20488Zk<?> m131791a() {
        return this.f147029d;
    }

    /* JADX INFO: renamed from: a */
    void m131792a(@NonNull C20065Il c20065Il) {
        this.f147026a.m131735d(c20065Il.f145410e);
        this.f147027b.m131735d(c20065Il.f145411f);
        this.f147028c.m131735d(c20065Il.f145413h);
        this.f147029d.m131735d(c20065Il.f145412g);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    AbstractC20488Zk<?> m131793b() {
        return this.f147027b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    AbstractC20488Zk<?> m131794c() {
        return this.f147026a;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    AbstractC20488Zk<?> m131795d() {
        return this.f147028c;
    }
}
