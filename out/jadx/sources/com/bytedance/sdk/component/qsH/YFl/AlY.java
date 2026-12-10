package com.bytedance.sdk.component.qsH.YFl;

import com.bytedance.sdk.component.qsH.YFl.InterfaceC6112tN;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes11.dex */
public class AlY<T extends InterfaceC6112tN> {

    /* JADX INFO: renamed from: Sg */
    private BlockingQueue<T> f64579Sg = new LinkedBlockingQueue();
    private int YFl;

    private AlY(int i3) {
        this.YFl = i3;
    }

    public static AlY YFl(int i3) {
        return new AlY(i3);
    }

    public T YFl() {
        return this.f64579Sg.poll();
    }

    public boolean YFl(T t2) {
        if (t2 == null) {
            return false;
        }
        t2.YFl();
        if (this.f64579Sg.size() >= this.YFl) {
            return false;
        }
        return this.f64579Sg.offer(t2);
    }
}
