package com.iab.omid.library.unity3d.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.async.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12895c implements AbstractAsyncTaskC12894b.a {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<Runnable> f95279a;

    /* JADX INFO: renamed from: b */
    private final ThreadPoolExecutor f95280b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC12894b> f95281c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private AbstractAsyncTaskC12894b f95282d = null;

    public C12895c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f95279a = linkedBlockingQueue;
        this.f95280b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    private void m90599a() {
        AbstractAsyncTaskC12894b abstractAsyncTaskC12894bPoll = this.f95281c.poll();
        this.f95282d = abstractAsyncTaskC12894bPoll;
        if (abstractAsyncTaskC12894bPoll != null) {
            abstractAsyncTaskC12894bPoll.m90595a(this.f95280b);
        }
    }

    @Override // com.iab.omid.library.unity3d.walking.async.AbstractAsyncTaskC12894b.a
    /* JADX INFO: renamed from: a */
    public void mo90596a(AbstractAsyncTaskC12894b abstractAsyncTaskC12894b) {
        this.f95282d = null;
        m90599a();
    }

    /* JADX INFO: renamed from: b */
    public void m90600b(AbstractAsyncTaskC12894b abstractAsyncTaskC12894b) {
        abstractAsyncTaskC12894b.m90593a(this);
        this.f95281c.add(abstractAsyncTaskC12894b);
        if (this.f95282d == null) {
            m90599a();
        }
    }
}
