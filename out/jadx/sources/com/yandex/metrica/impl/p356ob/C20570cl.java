package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cl */
/* JADX INFO: loaded from: classes11.dex */
class C20570cl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20542bl f147152a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20542bl f147153b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20542bl f147154c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20542bl f147155d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cl$a */
    /* JADX INFO: loaded from: classes7.dex */
    static class a {
        a() {
        }
    }

    C20570cl(@NonNull C20514al c20514al, @NonNull C20065Il c20065Il) {
        this(new C20542bl(c20514al.m131794c(), m131891a(c20065Il.f145410e)), new C20542bl(c20514al.m131793b(), m131891a(c20065Il.f145411f)), new C20542bl(c20514al.m131795d(), m131891a(c20065Il.f145413h)), new C20542bl(c20514al.m131791a(), m131891a(c20065Il.f145412g)));
    }

    @VisibleForTesting
    C20570cl(@NonNull C20542bl c20542bl, @NonNull C20542bl c20542bl2, @NonNull C20542bl c20542bl3, @NonNull C20542bl c20542bl4) {
        this.f147152a = c20542bl;
        this.f147153b = c20542bl2;
        this.f147154c = c20542bl3;
        this.f147155d = c20542bl4;
    }

    /* JADX INFO: renamed from: a */
    private static int m131891a(@Nullable Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20542bl m131892a() {
        return this.f147155d;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    C20542bl m131893b() {
        return this.f147153b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    C20542bl m131894c() {
        return this.f147152a;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    C20542bl m131895d() {
        return this.f147154c;
    }
}
