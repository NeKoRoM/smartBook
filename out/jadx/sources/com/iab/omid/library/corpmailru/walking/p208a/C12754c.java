package com.iab.omid.library.corpmailru.walking.p208a;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12754c implements AbstractAsyncTaskC12753b.a {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<Runnable> f94891a;

    /* JADX INFO: renamed from: b */
    private final ThreadPoolExecutor f94892b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC12753b> f94893c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private AbstractAsyncTaskC12753b f94894d = null;

    public C12754c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f94891a = linkedBlockingQueue;
        this.f94892b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    private void m89877a() {
        AbstractAsyncTaskC12753b abstractAsyncTaskC12753bPoll = this.f94893c.poll();
        this.f94894d = abstractAsyncTaskC12753bPoll;
        if (abstractAsyncTaskC12753bPoll != null) {
            abstractAsyncTaskC12753bPoll.m89873a(this.f94892b);
        }
    }

    @Override // com.iab.omid.library.corpmailru.walking.p208a.AbstractAsyncTaskC12753b.a
    /* JADX INFO: renamed from: a */
    public void mo89874a(AbstractAsyncTaskC12753b abstractAsyncTaskC12753b) {
        this.f94894d = null;
        m89877a();
    }

    /* JADX INFO: renamed from: b */
    public void m89878b(AbstractAsyncTaskC12753b abstractAsyncTaskC12753b) {
        abstractAsyncTaskC12753b.m89871a(this);
        this.f94893c.add(abstractAsyncTaskC12753b);
        if (this.f94894d == null) {
            m89877a();
        }
    }
}
