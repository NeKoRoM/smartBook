package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gc */
/* JADX INFO: loaded from: classes6.dex */
public class C20670gc {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20533bc f147463a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20533bc f147464b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20533bc f147465c;

    public C20670gc() {
        this(new C20533bc(), new C20533bc(), new C20533bc());
    }

    public C20670gc(@NonNull C20533bc c20533bc, @NonNull C20533bc c20533bc2, @NonNull C20533bc c20533bc3) {
        this.f147463a = c20533bc;
        this.f147464b = c20533bc2;
        this.f147465c = c20533bc3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20533bc m132173a() {
        return this.f147463a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20533bc m132174b() {
        return this.f147464b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20533bc m132175c() {
        return this.f147465c;
    }

    public String toString() {
        return "AdvertisingIdsHolder{mGoogle=" + this.f147463a + ", mHuawei=" + this.f147464b + ", yandex=" + this.f147465c + '}';
    }
}
