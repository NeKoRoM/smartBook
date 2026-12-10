package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.mbridge.msdk.p244e.C16302e;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.r */
/* JADX INFO: loaded from: classes7.dex */
final class C17188r {

    /* JADX INFO: renamed from: a */
    private final C17128c f125712a;

    /* JADX INFO: renamed from: b */
    private final int f125713b;

    /* JADX INFO: renamed from: c */
    private final int f125714c;

    /* JADX INFO: renamed from: d */
    private final int f125715d;

    /* JADX INFO: renamed from: e */
    private final C17136k f125716e;

    /* JADX INFO: renamed from: i */
    private Handler f125720i;

    /* JADX INFO: renamed from: f */
    private final AtomicInteger f125717f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g */
    private final AtomicInteger f125718g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h */
    private final Object f125719h = new Object();

    /* JADX INFO: renamed from: j */
    private boolean f125721j = true;

    /* JADX INFO: renamed from: k */
    private long f125722k = 0;

    /* JADX INFO: renamed from: l */
    private volatile boolean f125723l = false;

    /* JADX INFO: renamed from: m */
    private volatile boolean f125724m = false;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.r$a */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class a implements InterfaceC17187q {

        /* JADX INFO: renamed from: a */
        private final Handler f125725a;

        /* JADX INFO: renamed from: b */
        private final C17188r f125726b;

        public a(Handler handler, C17188r c17188r) {
            this.f125725a = handler;
            this.f125726b = c17188r;
        }

        @Override // com.mbridge.msdk.tracker.InterfaceC17187q
        /* JADX INFO: renamed from: a */
        public final void mo114811a(C17189s c17189s) {
            C17188r.m114815a(this.f125726b, c17189s.m114836a());
            C17188r.m114824i(this.f125726b);
            this.f125726b.f125722k = 0L;
            if (this.f125726b.m114831e()) {
                Handler handler = this.f125725a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (C17126a.f125474a) {
                Log.d("TrackManager", this.f125726b.f125716e.m114615c() + " report success " + c17189s.m114836a().size() + " 剩余事件数：" + this.f125726b.f125718g.addAndGet(0) + " 个，数据库记录数：" + this.f125726b.f125712a.m114559a() + " 个");
            }
        }

        @Override // com.mbridge.msdk.tracker.InterfaceC17187q
        /* JADX INFO: renamed from: a */
        public final void mo114812a(C17189s c17189s, int i3, String str) {
            C17188r.m114817b(this.f125726b, c17189s.m114836a());
            this.f125726b.f125722k = System.currentTimeMillis();
            int iM114825j = C17188r.m114825j(this.f125726b);
            if (iM114825j <= 10) {
                Handler handler = this.f125725a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) iM114825j) * 1000);
            }
            if (C17126a.f125474a) {
                Log.d("TrackManager", this.f125726b.f125716e.m114615c() + " report failed " + c17189s.m114836a().size() + " 剩余事件数：" + this.f125726b.f125718g.addAndGet(0) + " 个，数据库记录数：" + this.f125726b.f125712a.m114559a() + " 个 连续失败次数： " + iM114825j);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.r$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class b extends Handler {

        /* JADX INFO: renamed from: a */
        private final C17188r f125727a;

        public b(Looper looper, C17188r c17188r) {
            super(looper);
            this.f125727a = c17188r;
        }

        /* JADX INFO: renamed from: a */
        private synchronized void m114833a() {
            try {
                C17188r.m114820e(this.f125727a);
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", this.f125727a.f125716e.m114615c() + " report failed ", e3);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m114834a(String str) {
            Log.d("TrackManager", this.f125727a.f125716e.m114615c() + " " + str + this.f125727a.f125718g.addAndGet(0) + " 数据库记录数：" + this.f125727a.f125712a.m114559a());
        }

        /* JADX INFO: renamed from: b */
        private void m114835b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", this.f125727a.f125716e.m114615c() + " removeMessages failed ", e3);
                }
            }
            if (this.f125727a.m114832f()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), C17195y.m114868a(this.f125727a.f125717f.get(), this.f125727a.f125722k, this.f125727a.f125714c));
            } catch (Exception e4) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", this.f125727a.f125716e.m114615c() + " sendMessageDelayed failed ", e4);
                }
            }
        }

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i3 = message.what;
            if (i3 == 2 || i3 == 3) {
                m114835b();
                if (C17126a.f125474a) {
                    m114834a("触发上报（report result）当前 Event 数量：");
                }
                m114833a();
                return;
            }
            if (i3 == 5) {
                if (C17126a.f125474a) {
                    m114834a("触发删除 当前 Event 数量：");
                }
                C17188r.m114814a(this.f125727a);
                sendMessageDelayed(Message.obtain(this, 5), UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
                return;
            }
            if (i3 != 6) {
                if (i3 != 7) {
                    m114835b();
                    if (C17126a.f125474a) {
                        m114834a("触发上报（timer）当前 Event 数量：");
                    }
                    m114833a();
                    return;
                }
                this.f125727a.m114829c();
                m114835b();
                if (C17126a.f125474a) {
                    m114834a("触发上报（flush）当前 Event 数量：");
                }
                m114833a();
                return;
            }
            Object obj = message.obj;
            C17130e c17130e = obj instanceof C17130e ? (C17130e) obj : null;
            if (C17126a.f125474a && !C17195y.m114871a(c17130e)) {
                m114834a(String.format("收到 Event( %s )，当前 Event 数量：", c17130e.m114567a()));
            }
            if ((C17195y.m114874b(c17130e) && c17130e.m114577c() == 1) || this.f125727a.m114831e()) {
                m114835b();
                if (C17126a.f125474a) {
                    m114834a("触发上报（notice check）当前 Event 数量：");
                }
                m114833a();
            }
        }
    }

    public C17188r(C17136k c17136k) {
        this.f125712a = c17136k.m114619g();
        this.f125713b = c17136k.m114624l();
        this.f125714c = c17136k.m114625m();
        this.f125715d = c17136k.m114626n();
        this.f125716e = c17136k;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114814a(C17188r c17188r) {
        if (C17126a.f125474a && C16302e.f122656b) {
            return;
        }
        int iM114563b = c17188r.f125712a.m114563b();
        if (C17126a.f125474a) {
            Log.d("TrackManager", c17188r.f125716e.m114615c() + " 删除无效数据的数量 = " + iM114563b + " 当前剩余事件数 = " + c17188r.f125718g.addAndGet(0) + " 数据库中剩余事件数 = " + c17188r.f125712a.m114559a());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114815a(C17188r c17188r, List list) {
        if (C17195y.m114872a((List<?>) list)) {
            return;
        }
        c17188r.f125712a.m114564b((List<C17134i>) list);
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m114817b(C17188r c17188r, List list) {
        if (C17195y.m114872a((List<?>) list)) {
            return;
        }
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            C17134i c17134i = (C17134i) it.next();
            if (!C17195y.m114871a(c17134i)) {
                boolean z2 = !c17134i.m114601b() && c17134i.m114603d() >= c17188r.f125715d;
                boolean z3 = !c17134i.m114598a() && c17134i.m114606g() < System.currentTimeMillis();
                if (z2 || z3) {
                    c17134i.m114599b(-1);
                } else {
                    c17134i.m114595a(c17134i.m114603d() + (C17195y.m114870a(c17188r.f125716e.m114617e()) ? 1 : 0));
                    c17134i.m114599b(3);
                    i3++;
                }
            }
        }
        c17188r.f125712a.m114566c((List<C17134i>) list);
        c17188r.f125718g.addAndGet(i3);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ void m114820e(C17188r c17188r) {
        if (c17188r.f125716e.m114632t()) {
            List<C17134i> listM114561a = c17188r.f125712a.m114561a(c17188r.f125713b);
            if (C17195y.m114872a((List<?>) listM114561a)) {
                if (C17126a.f125474a) {
                    Log.d("TrackManager", c17188r.f125716e.m114615c() + " report: 没有可以上报的数据");
                    return;
                }
                return;
            }
            c17188r.f125712a.m114562a(listM114561a);
            int size = listM114561a.size();
            c17188r.f125718g.addAndGet(-size);
            boolean zM114628p = false;
            if (C17126a.f125474a) {
                Log.d("TrackManager", c17188r.f125716e.m114615c() + " report: 上报的数量 = " + size + " 当前剩余事件数 = " + c17188r.f125718g.addAndGet(0) + " 数据库中剩余事件数 = " + c17188r.f125712a.m114559a());
            }
            try {
                zM114628p = c17188r.f125716e.m114628p();
            } catch (IllegalStateException e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", c17188r.f125716e.m114615c() + " report environment check failed ", e3);
                }
            }
            if (!zM114628p) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", c17188r.f125716e.m114615c() + " report 失败，请检查 TrackConfig 配置是否正确");
                    return;
                }
                return;
            }
            C17139n c17139nM114629q = c17188r.f125716e.m114629q();
            c17139nM114629q.m114650a(new a(c17188r.f125720i, c17188r));
            Map<String, String> map = new HashMap<>();
            try {
                map = c17188r.f125716e.m114622j().mo112680a(c17188r.f125716e.m114623k(), listM114561a, c17188r.f125716e.m114618f());
            } catch (Exception e4) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", c17188r.f125716e.m114615c() + " report decorate request params failed ", e4);
                }
            }
            c17139nM114629q.m114651a(new C17189s(listM114561a), map, C17195y.m114875b(listM114561a));
        }
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ void m114824i(C17188r c17188r) {
        c17188r.f125717f.set(0);
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ int m114825j(C17188r c17188r) {
        return c17188r.f125717f.getAndIncrement();
    }

    /* JADX INFO: renamed from: a */
    public final void m114826a() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.f125720i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Handler handler = this.f125720i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.f125714c);
        this.f125721j = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m114827a(C17130e c17130e) {
        Handler handler = this.f125720i;
        handler.sendMessage(Message.obtain(handler, 6, c17130e));
    }

    /* JADX INFO: renamed from: b */
    public final void m114828b() {
        this.f125720i.removeMessages(1);
        Handler handler = this.f125720i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    /* JADX INFO: renamed from: c */
    public final void m114829c() {
        synchronized (this.f125719h) {
            try {
                if (!this.f125723l) {
                    this.f125723l = true;
                    this.f125712a.m114565c();
                }
                if (!this.f125724m) {
                    this.f125724m = true;
                    this.f125718g.addAndGet(this.f125712a.m114559a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m114830d() {
        this.f125718g.incrementAndGet();
    }

    /* JADX INFO: renamed from: e */
    protected final boolean m114831e() {
        return this.f125718g.addAndGet(0) >= this.f125713b;
    }

    /* JADX INFO: renamed from: f */
    final boolean m114832f() {
        return this.f125721j;
    }
}
