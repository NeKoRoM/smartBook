package com.bykv.p040vk.openvk.preload.p062b;

import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5578h {

    /* JADX INFO: renamed from: a */
    Class<? extends AbstractC5574d> f62659a;

    /* JADX INFO: renamed from: b */
    AbstractC5571a f62660b;

    /* JADX INFO: renamed from: c */
    Object[] f62661c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.h$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        Class<? extends AbstractC5574d> f62662a;

        /* JADX INFO: renamed from: b */
        public AbstractC5571a f62663b;

        /* JADX INFO: renamed from: c */
        public Object[] f62664c;

        /* JADX INFO: renamed from: a */
        public final a m55989a(Class<? extends AbstractC5574d> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("interceptor class == null");
            }
            this.f62662a = cls;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C5578h m55990a() {
            return new C5578h(this, (byte) 0);
        }
    }

    private C5578h(a aVar) {
        Class<? extends AbstractC5574d> cls = aVar.f62662a;
        this.f62659a = cls;
        this.f62660b = aVar.f62663b;
        this.f62661c = aVar.f62664c;
        if (cls == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }

    /* synthetic */ C5578h(a aVar, byte b3) {
        this(aVar);
    }
}
