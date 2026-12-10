package com.iab.omid.library.ironsrc.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.c */
/* JADX INFO: loaded from: classes13.dex */
public class C12798c implements AbstractAsyncTaskC12797b.a {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<Runnable> f95016a;

    /* JADX INFO: renamed from: b */
    private final ThreadPoolExecutor f95017b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC12797b> f95018c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private AbstractAsyncTaskC12797b f95019d = null;

    public C12798c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f95016a = linkedBlockingQueue;
        this.f95017b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    private void m90112a() {
        AbstractAsyncTaskC12797b abstractAsyncTaskC12797bPoll = this.f95018c.poll();
        this.f95019d = abstractAsyncTaskC12797bPoll;
        if (abstractAsyncTaskC12797bPoll != null) {
            abstractAsyncTaskC12797bPoll.m90108a(this.f95017b);
        }
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC12797b.a
    /* JADX INFO: renamed from: a */
    public void mo90109a(AbstractAsyncTaskC12797b abstractAsyncTaskC12797b) {
        this.f95019d = null;
        m90112a();
    }

    /* JADX INFO: renamed from: b */
    public void m90113b(AbstractAsyncTaskC12797b abstractAsyncTaskC12797b) {
        abstractAsyncTaskC12797b.m90106a(this);
        this.f95018c.add(abstractAsyncTaskC12797b);
        if (this.f95019d == null) {
            m90112a();
        }
    }
}
