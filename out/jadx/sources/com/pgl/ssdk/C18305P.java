package com.pgl.ssdk;

import com.pgl.ssdk.InterfaceC18304O;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.pgl.ssdk.P */
/* JADX INFO: loaded from: classes7.dex */
public class C18305P<T extends InterfaceC18304O> {

    /* JADX INFO: renamed from: a */
    private BlockingQueue<T> f130470a = new LinkedBlockingQueue();

    private C18305P(int i3) {
    }

    /* JADX INFO: renamed from: a */
    public static C18305P m119238a(int i3) {
        return new C18305P(i3);
    }

    /* JADX INFO: renamed from: a */
    public T m119239a() {
        return this.f130470a.poll();
    }
}
