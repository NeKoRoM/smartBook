package com.iab.omid.library.bytedance2.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12710c implements AbstractAsyncTaskC12709b.a {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<Runnable> f94778a;

    /* JADX INFO: renamed from: b */
    private final ThreadPoolExecutor f94779b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC12709b> f94780c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private AbstractAsyncTaskC12709b f94781d = null;

    public C12710c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f94778a = linkedBlockingQueue;
        this.f94779b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX INFO: renamed from: a */
    private void m89668a() {
        AbstractAsyncTaskC12709b abstractAsyncTaskC12709bPoll = this.f94780c.poll();
        this.f94781d = abstractAsyncTaskC12709bPoll;
        if (abstractAsyncTaskC12709bPoll != null) {
            abstractAsyncTaskC12709bPoll.m89664a(this.f94779b);
        }
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC12709b.a
    /* JADX INFO: renamed from: a */
    public void mo89665a(AbstractAsyncTaskC12709b abstractAsyncTaskC12709b) {
        this.f94781d = null;
        m89668a();
    }

    /* JADX INFO: renamed from: b */
    public void m89669b(AbstractAsyncTaskC12709b abstractAsyncTaskC12709b) {
        abstractAsyncTaskC12709b.m89662a(this);
        this.f94780c.add(abstractAsyncTaskC12709b);
        if (this.f94781d == null) {
            m89668a();
        }
    }
}
