package com.bykv.p040vk.openvk.preload.p062b;

import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.p062b.p063a.C5569a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.g */
/* JADX INFO: loaded from: classes5.dex */
public class C5577g<T> extends AbstractC5574d<List<T>, T> {
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo55971a(final InterfaceC5570b interfaceC5570b, Object obj) throws Throwable {
        List list = (List) obj;
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (final Object obj2 : list) {
            C5598b.m56022c().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.b.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        try {
                            try {
                                copyOnWriteArrayList.add(interfaceC5570b.mo55975a(obj2));
                            } catch (Throwable th) {
                                copyOnWriteArrayList2.add(th);
                                C5577g.this.m55987b(th);
                            }
                        } catch (C5579i.a e3) {
                            Throwable cause = e3.getCause();
                            copyOnWriteArrayList2.add(cause);
                            C5577g.this.m55987b(cause);
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }
            });
        }
        countDownLatch.await();
        if (copyOnWriteArrayList2.isEmpty()) {
            return copyOnWriteArrayList;
        }
        throw new C5569a(copyOnWriteArrayList2);
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    protected final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        if (objArr != null) {
            if (objArr.length != 1) {
                throw new IllegalArgumentException("ParallelInterceptor only need one param");
            }
            if (!(objArr[0] instanceof Executor)) {
                throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
            }
        }
    }
}
