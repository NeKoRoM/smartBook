package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p045vc;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5496tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.AlY;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.C5478vc;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.C5481wN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5472tN;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
public class YFl {

    /* JADX INFO: renamed from: c */
    public static final boolean f62187c = C5496tN.m55687e();

    /* JADX INFO: renamed from: a */
    private HashMap f62188a;

    /* JADX INFO: renamed from: b */
    private C28250YFl f62189b;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc.YFl$Sg */
    /* JADX INFO: loaded from: classes3.dex */
    private static class C5480Sg {

        /* JADX INFO: renamed from: a */
        private static final YFl f62190a = new YFl();
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes12.dex */
    class C28250YFl extends Thread {

        /* JADX INFO: renamed from: d */
        private final Queue f62193d = new ArrayBlockingQueue(10);

        /* JADX INFO: renamed from: b */
        private Queue f62191b = new LinkedBlockingQueue();

        /* JADX INFO: renamed from: c */
        private boolean f62192c = true;

        /* JADX INFO: renamed from: f */
        private Queue f62194f = new LinkedBlockingQueue();

        /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.vc.YFl$YFl$YFl, reason: collision with other inner class name */
        private class C28251YFl {

            /* JADX INFO: renamed from: a */
            public int f62196a;

            /* JADX INFO: renamed from: b */
            public String f62197b;

            /* JADX INFO: renamed from: c */
            public String[] f62198c;

            /* JADX INFO: renamed from: d */
            public int f62199d;

            /* JADX INFO: renamed from: e */
            public String f62200e;

            /* JADX INFO: renamed from: f */
            public C5501tN f62201f;

            public C28251YFl() {
            }
        }

        public C28250YFl() {
        }

        /* JADX INFO: renamed from: a */
        private synchronized void m55538a(C28251YFl c28251YFl) {
            this.f62194f.add(c28251YFl);
            notify();
        }

        /* JADX INFO: renamed from: b */
        private C28251YFl m55539b(int i3, C5501tN c5501tN) {
            this.f62193d.size();
            C28251YFl c28251YFl = (C28251YFl) this.f62193d.poll();
            if (c28251YFl == null) {
                c28251YFl = new C28251YFl();
            }
            c28251YFl.f62196a = i3;
            c28251YFl.f62201f = c5501tN;
            return c28251YFl;
        }

        /* JADX INFO: renamed from: c */
        private void m55540c() {
            while (true) {
                C28251YFl c28251YFl = (C28251YFl) this.f62194f.poll();
                if (c28251YFl == null) {
                    return;
                }
                c28251YFl.f62197b = c28251YFl.f62201f.m55751GA();
                c28251YFl.f62198c = new String[]{c28251YFl.f62201f.m55751GA()};
                int iYFl = c28251YFl.f62201f.YFl();
                if (iYFl <= 0) {
                    iYFl = c28251YFl.f62201f.m55759tN();
                }
                c28251YFl.f62199d = iYFl;
                c28251YFl.f62200e = c28251YFl.f62201f.pDU();
                if (!TextUtils.isEmpty(c28251YFl.f62201f.pDU())) {
                    c28251YFl.f62197b = c28251YFl.f62201f.pDU();
                }
                c28251YFl.f62201f = null;
                m55542f(c28251YFl);
            }
        }

        /* JADX INFO: renamed from: d */
        private void m55541d(C28251YFl c28251YFl) {
            c28251YFl.f62198c = null;
            c28251YFl.f62197b = null;
            c28251YFl.f62196a = -1;
            c28251YFl.f62201f = null;
            this.f62193d.offer(c28251YFl);
        }

        /* JADX INFO: renamed from: f */
        private void m55542f(C28251YFl c28251YFl) {
            if (c28251YFl == null) {
                return;
            }
            this.f62191b.offer(c28251YFl);
            notify();
        }

        /* JADX INFO: renamed from: e */
        public void m55543e(C5501tN c5501tN) {
            m55538a(m55539b(0, c5501tN));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f62192c) {
                synchronized (this) {
                    try {
                        if (!this.f62194f.isEmpty()) {
                            m55540c();
                        }
                        while (!this.f62191b.isEmpty()) {
                            C28251YFl c28251YFl = (C28251YFl) this.f62191b.poll();
                            if (c28251YFl != null) {
                                int i3 = c28251YFl.f62196a;
                                if (i3 == 0) {
                                    String[] strArr = c28251YFl.f62198c;
                                    if (strArr != null && strArr.length > 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : c28251YFl.f62198c) {
                                            if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55647w(str)) {
                                                arrayList.add(str);
                                            }
                                        }
                                        AlY.m55401o().m55411m(false, !TextUtils.isEmpty(c28251YFl.f62200e), c28251YFl.f62199d, c28251YFl.f62197b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                                    }
                                } else if (i3 == 1) {
                                    AlY.m55401o().m55408j(c28251YFl.f62197b);
                                } else if (i3 == 2) {
                                    AlY.m55401o().m55402a();
                                } else if (i3 == 3) {
                                    AlY.m55401o().m55402a();
                                    if (C5481wN.m55551h() != null) {
                                        C5481wN.m55551h();
                                        throw null;
                                    }
                                    if (C5481wN.m55545b() != null) {
                                        C5481wN.m55545b().m55487j();
                                    }
                                } else if (i3 == 4) {
                                    AlY.m55401o().m55402a();
                                    this.f62192c = false;
                                }
                                m55541d(c28251YFl);
                            }
                        }
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private YFl() {
        this.f62188a = new HashMap();
        m55535b();
    }

    /* JADX INFO: renamed from: c */
    public static YFl m55532c() {
        return C5480Sg.f62190a;
    }

    /* JADX INFO: renamed from: e */
    private static C5472tN m55533e() {
        File file = new File(C5499tN.m55698c().getCacheDir(), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            C5472tN c5472tN = new C5472tN(file);
            try {
                c5472tN.m55488k(104857600L);
                return c5472tN;
            } catch (IOException unused) {
                return c5472tN;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m55534a(C5501tN c5501tN) {
        if (c5501tN == null) {
            return null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(c5501tN.pDU());
        return C5478vc.m55514k().m55526l(false, !zIsEmpty, !zIsEmpty ? c5501tN.pDU() : c5501tN.m55751GA(), c5501tN.m55751GA());
    }

    /* JADX INFO: renamed from: b */
    public boolean m55535b() {
        if (this.f62189b != null) {
            return true;
        }
        C5472tN c5472tNM55533e = m55533e();
        if (c5472tNM55533e == null) {
            return false;
        }
        C5481wN.m55550g(true);
        C5481wN.m55546c(true);
        C5481wN.m55548e(1);
        C5478vc.m55514k().m55524b();
        try {
            C28250YFl c28250YFl = new C28250YFl();
            this.f62189b = c28250YFl;
            c28250YFl.setName("csj_video_cache_preloader");
            this.f62189b.start();
            C5481wN.m55549f(c5472tNM55533e, C5499tN.m55698c());
            AlY.m55401o();
            AlY.m55401o().m55405g(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m55536d(C5501tN c5501tN) {
        if (!m55535b()) {
            return false;
        }
        this.f62189b.m55543e(c5501tN);
        return true;
    }
}
