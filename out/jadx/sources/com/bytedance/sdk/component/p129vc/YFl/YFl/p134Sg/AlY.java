package com.bytedance.sdk.component.p129vc.YFl.YFl.p134Sg;

import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AlY<T extends YFl> {
    private String AlY;

    /* JADX INFO: renamed from: Sg */
    private Queue<T> f64744Sg = new ConcurrentLinkedQueue();
    private com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl YFl;

    /* JADX INFO: renamed from: tN */
    private Queue<String> f64745tN;

    public AlY(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl yFl, Queue<String> queue, String str) {
        this.YFl = yFl;
        this.f64745tN = queue;
        this.AlY = str;
    }

    /* JADX INFO: renamed from: Sg */
    public synchronized boolean m57627Sg(int i3, int i4) {
        int size = this.f64744Sg.size();
        int iYFl = this.YFl.YFl();
        if (i3 != 2 && i3 != 1) {
            return size >= iYFl;
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57670tN()) {
            return size > 0;
        }
        return size >= iYFl;
    }

    public synchronized List<YFl> YFl(int i3, int i4) {
        if (!m57627Sg(i3, i4)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.YFl.YFl());
        do {
            T tPoll = this.f64744Sg.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        } while (arrayList.size() != this.YFl.m57538Sg());
        return arrayList;
    }

    public synchronized void YFl(int i3, List<T> list) {
        try {
            if (i3 == -1 || i3 == 200 || i3 == 509) {
                this.f64744Sg.size();
            } else {
                this.f64744Sg.addAll(list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void YFl(T t2) {
        Queue<T> queue = this.f64744Sg;
        if (queue == null || t2 == null) {
            return;
        }
        queue.offer(t2);
    }
}
