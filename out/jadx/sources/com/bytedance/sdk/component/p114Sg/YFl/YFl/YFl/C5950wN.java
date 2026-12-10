package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import com.bytedance.sdk.component.p114Sg.YFl.AlY;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C5950wN extends AlY {
    private ExecutorService YFl;

    /* JADX INFO: renamed from: Sg */
    private List<InterfaceC5942Sg> f63999Sg = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: tN */
    private List<InterfaceC5942Sg> f64000tN = new CopyOnWriteArrayList();
    private AtomicInteger AlY = new AtomicInteger(64);

    public C5950wN() {
        if (this.YFl == null) {
            this.YFl = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.wN.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    public List<InterfaceC5942Sg> AlY() {
        return this.f64000tN;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    /* JADX INFO: renamed from: Sg */
    public ExecutorService mo56803Sg() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    public int YFl() {
        return this.AlY.get();
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    public void YFl(int i3) {
        this.AlY.set(i3);
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    /* JADX INFO: renamed from: tN */
    public List<InterfaceC5942Sg> mo56804tN() {
        return this.f63999Sg;
    }
}
