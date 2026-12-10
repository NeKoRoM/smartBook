package com.bykv.p040vk.openvk.preload.geckox;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5631d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5632e;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5634g;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5635h;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5611a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5612b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5613c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5614a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5615b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5616c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5617d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5618e;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5620a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5621b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5623d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5624a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5625b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5626c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5627d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5629f;
import com.bykv.p040vk.openvk.preload.geckox.p078e.C5638b;
import com.bykv.p040vk.openvk.preload.geckox.statistic.C5653b;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.C5655a;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C5588a {

    /* JADX INFO: renamed from: c */
    C5598b f62683c;

    /* JADX INFO: renamed from: d */
    File f62684d;

    /* JADX INFO: renamed from: e */
    private final List<String> f62685e = new ArrayList();

    /* JADX INFO: renamed from: a */
    C5638b f62681a = new C5638b();

    /* JADX INFO: renamed from: b */
    Queue<String> f62682b = new LinkedBlockingQueue();

    C5588a(C5598b c5598b) {
        this.f62683c = c5598b;
        File file = c5598b.f62729n;
        this.f62684d = file;
        file.mkdirs();
        C5598b c5598b2 = this.f62683c;
        m56004a(C5632e.class, C5653b.m56095a(c5598b2));
        m56004a(C5631d.class, C5653b.m56095a(c5598b2));
        m56004a(C5616c.class, C5653b.m56096b(c5598b2.f62716a));
        m56004a(C5615b.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.6
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62861i = false;
                c5655aM56092a.f62864l = SystemClock.uptimeMillis();
                c5655aM56092a.f62871s = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel()).f62861i = true;
            }
        });
        m56004a(C5617d.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.7
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = false;
                c5655aM56092a.f62865m = SystemClock.uptimeMillis();
                c5655aM56092a.f62872t = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = true;
                c5655aM56092a.f62865m = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5614a.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.8
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = false;
                c5655aM56092a.f62866n = SystemClock.uptimeMillis();
                c5655aM56092a.f62872t = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = true;
                c5655aM56092a.f62866n = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5618e.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.11
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62863k = false;
                c5655aM56092a.f62873u = th.getMessage();
                c5655aM56092a.f62867o = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62863k = true;
                c5655aM56092a.f62867o = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5612b.class, C5653b.m56094a(c5598b2.f62716a));
        m56004a(C5611a.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.9
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62849C = false;
                c5655aM56092a.f62878z = SystemClock.uptimeMillis();
                c5655aM56092a.f62851E = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62849C = true;
                c5655aM56092a.f62878z = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5613c.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.10
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62850D = false;
                c5655aM56092a.f62847A = SystemClock.uptimeMillis();
                c5655aM56092a.f62852F = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62850D = true;
                c5655aM56092a.f62847A = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5626c.class, C5653b.m56096b(c5598b2.f62716a));
        m56004a(C5625b.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.6
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62861i = false;
                c5655aM56092a.f62864l = SystemClock.uptimeMillis();
                c5655aM56092a.f62871s = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel()).f62861i = true;
            }
        });
        m56004a(C5627d.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.7
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = false;
                c5655aM56092a.f62865m = SystemClock.uptimeMillis();
                c5655aM56092a.f62872t = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = true;
                c5655aM56092a.f62865m = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5624a.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.8
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = false;
                c5655aM56092a.f62866n = SystemClock.uptimeMillis();
                c5655aM56092a.f62872t = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62862j = true;
                c5655aM56092a.f62866n = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5629f.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.3
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62863k = false;
                c5655aM56092a.f62867o = SystemClock.uptimeMillis();
                c5655aM56092a.f62873u = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55980b(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62863k = false;
                c5655aM56092a.f62867o = SystemClock.uptimeMillis();
                c5655aM56092a.f62852F = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: c */
            public final <T> void mo55981c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55981c(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62863k = true;
                c5655aM56092a.f62867o = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5621b.class, C5653b.m56094a(c5598b2.f62716a));
        m56004a(C5620a.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.9
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62849C = false;
                c5655aM56092a.f62878z = SystemClock.uptimeMillis();
                c5655aM56092a.f62851E = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62849C = true;
                c5655aM56092a.f62878z = SystemClock.uptimeMillis();
            }
        });
        m56004a(C5623d.class, new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.2
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62850D = false;
                c5655aM56092a.f62847A = SystemClock.uptimeMillis();
                c5655aM56092a.f62852F = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55980b(interfaceC5570b, abstractC5574d, th);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62850D = false;
                c5655aM56092a.f62847A = SystemClock.uptimeMillis();
                c5655aM56092a.f62852F = th.getMessage();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: c */
            public final <T> void mo55981c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55981c(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62850D = true;
                c5655aM56092a.f62847A = SystemClock.uptimeMillis();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m56004a(Class<? extends AbstractC5574d<?, ?>> cls, AbstractC5571a abstractC5571a) {
        this.f62681a.m56060a(cls, abstractC5571a);
    }

    /* JADX INFO: renamed from: a */
    final boolean m56005a() {
        C5598b c5598b = this.f62683c;
        List<String> list = c5598b.f62721f;
        List<String> list2 = c5598b.f62720e;
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return false;
        }
        for (String str : list2) {
            Iterator<String> it = list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next())) {
                    z2 = true;
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    final boolean m56006a(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map.isEmpty()) {
            return true;
        }
        List<String> list = this.f62683c.f62720e;
        for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
            Iterator<String> it = list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                if (TextUtils.equals(it.next(), entry.getKey())) {
                    z2 = true;
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }
}
