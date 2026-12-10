package com.bytedance.sdk.openadsdk.core.DSW;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes12.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile boolean f66082Sg;
    private static volatile YFl YFl;

    /* JADX INFO: renamed from: tN */
    private static volatile long f66083tN;
    private final Queue<C28296YFl> AlY = new LinkedList();

    /* JADX INFO: renamed from: vc */
    private final InterfaceC6798vc f66084vc = C6707lG.AlY();

    /* JADX INFO: renamed from: wN */
    private Handler f66085wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.DSW.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes10.dex */
    private static class C28296YFl {

        /* JADX INFO: renamed from: Sg */
        private final String f66086Sg;
        private final long YFl;

        private C28296YFl(long j3, String str) {
            this.YFl = j3;
            this.f66086Sg = str;
        }
    }

    private YFl() {
    }

    /* JADX INFO: renamed from: Sg */
    private synchronized void m58662Sg(long j3) {
        f66083tN = j3;
    }

    /* JADX INFO: renamed from: Sg */
    private synchronized boolean m58663Sg(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iMo59649bZ = this.f66084vc.mo59649bZ();
        long jVOe = this.f66084vc.VOe();
        if (this.AlY.size() <= 0 || this.AlY.size() < iMo59649bZ) {
            this.AlY.offer(new C28296YFl(jCurrentTimeMillis, str));
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - this.AlY.peek().YFl);
            if (jAbs <= jVOe) {
                m58662Sg(jVOe - jAbs);
                return true;
            }
            this.AlY.poll();
            this.AlY.offer(new C28296YFl(jCurrentTimeMillis, str));
        }
        return false;
    }

    public static YFl YFl() {
        if (YFl == null) {
            synchronized (YFl.class) {
                try {
                    if (YFl == null) {
                        YFl = new YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    private synchronized void YFl(long j3) {
        try {
            if (this.f66085wN == null) {
                this.f66085wN = new Handler(Looper.getMainLooper());
            }
            this.f66085wN.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DSW.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl.this.YFl(false);
                }
            }, j3);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void YFl(boolean z2) {
        f66082Sg = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public synchronized boolean m58664Sg() {
        return f66082Sg;
    }

    public synchronized boolean YFl(String str) {
        try {
            if (m58663Sg(str)) {
                YFl(true);
                YFl(f66083tN);
            } else {
                YFl(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f66082Sg;
    }

    /* JADX INFO: renamed from: tN */
    public synchronized String m58665tN() {
        String str;
        try {
            HashMap map = new HashMap();
            for (C28296YFl c28296YFl : this.AlY) {
                if (map.containsKey(c28296YFl.f66086Sg)) {
                    map.put(c28296YFl.f66086Sg, Integer.valueOf(((Integer) map.get(c28296YFl.f66086Sg)).intValue() + 1));
                } else {
                    map.put(c28296YFl.f66086Sg, 1);
                }
            }
            str = "";
            int i3 = Integer.MIN_VALUE;
            for (String str2 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str2)).intValue();
                if (i3 < iIntValue) {
                    str = str2;
                    i3 = iIntValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }
}
