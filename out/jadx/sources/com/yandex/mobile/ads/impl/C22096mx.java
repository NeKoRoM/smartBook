package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mx */
/* JADX INFO: loaded from: classes11.dex */
public final class C22096mx implements ds0.InterfaceC21497a {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mx$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final HashMap f155732a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final HashMap f155733b;

        /* JADX INFO: renamed from: c */
        private InterfaceC21568et.a f155734c;

        public a(C21505dx c21505dx) {
            new HashSet();
            this.f155733b = new HashMap();
        }

        /* JADX INFO: renamed from: a */
        public final void m138998a(C22861yw.a aVar) {
            if (aVar != this.f155734c) {
                this.f155734c = aVar;
                this.f155732a.clear();
                this.f155733b.clear();
            }
        }
    }

    public C22096mx(C22861yw.a aVar, C21505dx c21505dx) {
        new a(c21505dx).m138998a(aVar);
    }
}
