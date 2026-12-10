package com.iab.omid.library.mmadbridge.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.c */
/* JADX INFO: loaded from: classes3.dex */
public class C12849c implements AbstractAsyncTaskC12848b.a {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<Runnable> f95151a;

    /* JADX INFO: renamed from: b */
    private final ThreadPoolExecutor f95152b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC12848b> f95153c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private AbstractAsyncTaskC12848b f95154d = null;

    public C12849c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f95151a = linkedBlockingQueue;
        this.f95152b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    private void m90365a() {
        AbstractAsyncTaskC12848b abstractAsyncTaskC12848bPoll = this.f95153c.poll();
        this.f95154d = abstractAsyncTaskC12848bPoll;
        if (abstractAsyncTaskC12848bPoll != null) {
            abstractAsyncTaskC12848bPoll.m90361a(this.f95152b);
        }
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC12848b.a
    /* JADX INFO: renamed from: a */
    public void mo90362a(AbstractAsyncTaskC12848b abstractAsyncTaskC12848b) {
        this.f95154d = null;
        m90365a();
    }

    /* JADX INFO: renamed from: b */
    public void m90366b(AbstractAsyncTaskC12848b abstractAsyncTaskC12848b) {
        abstractAsyncTaskC12848b.m90359a(this);
        this.f95153c.add(abstractAsyncTaskC12848b);
        if (this.f95154d == null) {
            m90365a();
        }
    }
}
