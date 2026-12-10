package com.iab.omid.library.applovin.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.async.c */
/* JADX INFO: loaded from: classes3.dex */
public class C12664c implements AbstractAsyncTaskC12663b.a {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<Runnable> f94652a;

    /* JADX INFO: renamed from: b */
    private final ThreadPoolExecutor f94653b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC12663b> f94654c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private AbstractAsyncTaskC12663b f94655d = null;

    public C12664c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f94652a = linkedBlockingQueue;
        this.f94653b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    private void m89433a() {
        AbstractAsyncTaskC12663b abstractAsyncTaskC12663bPoll = this.f94654c.poll();
        this.f94655d = abstractAsyncTaskC12663bPoll;
        if (abstractAsyncTaskC12663bPoll != null) {
            abstractAsyncTaskC12663bPoll.m89429a(this.f94653b);
        }
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC12663b.a
    /* JADX INFO: renamed from: a */
    public void mo89430a(AbstractAsyncTaskC12663b abstractAsyncTaskC12663b) {
        this.f94655d = null;
        m89433a();
    }

    /* JADX INFO: renamed from: b */
    public void m89434b(AbstractAsyncTaskC12663b abstractAsyncTaskC12663b) {
        abstractAsyncTaskC12663b.m89427a(this);
        this.f94654c.add(abstractAsyncTaskC12663b);
        if (this.f94655d == null) {
            m89433a();
        }
    }
}
