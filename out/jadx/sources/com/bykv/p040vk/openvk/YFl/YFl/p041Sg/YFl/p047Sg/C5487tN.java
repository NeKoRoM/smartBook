package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.p047Sg;

import android.content.Context;
import android.os.Build;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.YFl.Sg.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C5487tN {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f62238a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static synchronized void m55595a(Context context, C5501tN c5501tN, YFl.InterfaceC28253YFl interfaceC28253YFl) {
        if (c5501tN == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                ConcurrentHashMap concurrentHashMap = f62238a;
                C5486Sg c5486Sg = (C5486Sg) concurrentHashMap.get(c5501tN.pDU());
                if (c5486Sg == null) {
                    c5486Sg = new C5486Sg(context, c5501tN);
                    concurrentHashMap.put(c5501tN.pDU(), c5486Sg);
                    c5501tN.m55759tN();
                    c5501tN.pDU();
                }
                c5486Sg.m55592n(interfaceC28253YFl);
            }
            c5501tN.m55759tN();
            c5501tN.pDU();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m55596b(C5501tN c5501tN) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                C5486Sg c5486Sg = (C5486Sg) f62238a.remove(c5501tN.pDU());
                if (c5486Sg != null) {
                    c5486Sg.m55593p(true);
                }
                c5501tN.m55759tN();
                c5501tN.pDU();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
