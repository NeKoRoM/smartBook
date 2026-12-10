package com.squareup.picasso;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
class Dispatcher {

    /* JADX INFO: renamed from: a */
    final DispatcherThread f130960a;

    /* JADX INFO: renamed from: b */
    final Context f130961b;

    /* JADX INFO: renamed from: c */
    final ExecutorService f130962c;

    /* JADX INFO: renamed from: d */
    final Downloader f130963d;

    /* JADX INFO: renamed from: e */
    final Map f130964e;

    /* JADX INFO: renamed from: f */
    final Map f130965f;

    /* JADX INFO: renamed from: g */
    final Map f130966g;

    /* JADX INFO: renamed from: h */
    final Set f130967h;

    /* JADX INFO: renamed from: i */
    final Handler f130968i;

    /* JADX INFO: renamed from: j */
    final Handler f130969j;

    /* JADX INFO: renamed from: k */
    final Cache f130970k;

    /* JADX INFO: renamed from: l */
    final Stats f130971l;

    /* JADX INFO: renamed from: m */
    final List f130972m;

    /* JADX INFO: renamed from: n */
    final NetworkBroadcastReceiver f130973n;

    /* JADX INFO: renamed from: o */
    final boolean f130974o;

    /* JADX INFO: renamed from: p */
    boolean f130975p;

    /* JADX INFO: renamed from: com.squareup.picasso.Dispatcher$1 */
    class RunnableC183861 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Dispatcher f130976b;

        @Override // java.lang.Runnable
        public void run() {
            this.f130976b.f130973n.m119571b();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class DispatcherHandler extends Handler {

        /* JADX INFO: renamed from: a */
        private final Dispatcher f130977a;

        DispatcherHandler(Looper looper, Dispatcher dispatcher) {
            super(looper);
            this.f130977a = dispatcher;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message message) {
            switch (message.what) {
                case 1:
                    this.f130977a.m119568v((Action) message.obj);
                    break;
                case 2:
                    this.f130977a.m119561o((Action) message.obj);
                    break;
                case 3:
                case 8:
                default:
                    Picasso.f131019p.post(new Runnable() { // from class: com.squareup.picasso.Dispatcher.DispatcherHandler.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unknown handler message received: " + message.what);
                        }
                    });
                    break;
                case 4:
                    this.f130977a.m119562p((BitmapHunter) message.obj);
                    break;
                case 5:
                    this.f130977a.m119567u((BitmapHunter) message.obj);
                    break;
                case 6:
                    this.f130977a.m119563q((BitmapHunter) message.obj, false);
                    break;
                case 7:
                    this.f130977a.m119560n();
                    break;
                case 9:
                    this.f130977a.m119564r((NetworkInfo) message.obj);
                    break;
                case 10:
                    this.f130977a.m119559m(message.arg1 == 1);
                    break;
                case 11:
                    this.f130977a.m119565s(message.obj);
                    break;
                case 12:
                    this.f130977a.m119566t(message.obj);
                    break;
            }
        }
    }

    static class DispatcherThread extends HandlerThread {
        DispatcherThread() {
            super("Picasso-Dispatcher", 10);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class NetworkBroadcastReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private final Dispatcher f130980a;

        NetworkBroadcastReceiver(Dispatcher dispatcher) {
            this.f130980a = dispatcher;
        }

        /* JADX INFO: renamed from: a */
        void m119570a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.f130980a.f130974o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.f130980a.f130961b.registerReceiver(this, intentFilter);
        }

        /* JADX INFO: renamed from: b */
        void m119571b() {
            this.f130980a.f130961b.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra("state")) {
                    this.f130980a.m119552b(intent.getBooleanExtra("state", false));
                }
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.f130980a.m119556f(((ConnectivityManager) Utils.m119677n(context, "connectivity")).getActiveNetworkInfo());
            }
        }
    }

    Dispatcher(Context context, ExecutorService executorService, Handler handler, Downloader downloader, Cache cache, Stats stats) {
        DispatcherThread dispatcherThread = new DispatcherThread();
        this.f130960a = dispatcherThread;
        dispatcherThread.start();
        Utils.m119671h(dispatcherThread.getLooper());
        this.f130961b = context;
        this.f130962c = executorService;
        this.f130964e = new LinkedHashMap();
        this.f130965f = new WeakHashMap();
        this.f130966g = new WeakHashMap();
        this.f130967h = new LinkedHashSet();
        this.f130968i = new DispatcherHandler(dispatcherThread.getLooper(), this);
        this.f130963d = downloader;
        this.f130969j = handler;
        this.f130970k = cache;
        this.f130971l = stats;
        this.f130972m = new ArrayList(4);
        this.f130975p = Utils.m119679p(context);
        this.f130974o = Utils.m119678o(context, "android.permission.ACCESS_NETWORK_STATE");
        NetworkBroadcastReceiver networkBroadcastReceiver = new NetworkBroadcastReceiver(this);
        this.f130973n = networkBroadcastReceiver;
        networkBroadcastReceiver.m119570a();
    }

    /* JADX INFO: renamed from: a */
    private void m119547a(BitmapHunter bitmapHunter) {
        if (bitmapHunter.m119537u()) {
            return;
        }
        Bitmap bitmap = bitmapHunter.f130942o;
        if (bitmap != null) {
            bitmap.prepareToDraw();
        }
        this.f130972m.add(bitmapHunter);
        if (this.f130968i.hasMessages(7)) {
            return;
        }
        this.f130968i.sendEmptyMessageDelayed(7, 200L);
    }

    /* JADX INFO: renamed from: i */
    private void m119548i() {
        if (this.f130965f.isEmpty()) {
            return;
        }
        Iterator it = this.f130965f.values().iterator();
        while (it.hasNext()) {
            Action action = (Action) it.next();
            it.remove();
            if (action.m119504g().f131034n) {
                Utils.m119682s("Dispatcher", "replaying", action.m119506i().m119621d());
            }
            m119569w(action, false);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m119549j(List list) {
        if (list == null || list.isEmpty() || !((BitmapHunter) list.get(0)).m119533q().f131034n) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BitmapHunter bitmapHunter = (BitmapHunter) it.next();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(Utils.m119673j(bitmapHunter));
        }
        Utils.m119682s("Dispatcher", "delivered", sb.toString());
    }

    /* JADX INFO: renamed from: k */
    private void m119550k(Action action) {
        Object objMo119508k = action.mo119508k();
        if (objMo119508k != null) {
            action.f130919k = true;
            this.f130965f.put(objMo119508k, action);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m119551l(BitmapHunter bitmapHunter) {
        Action actionM119526h = bitmapHunter.m119526h();
        if (actionM119526h != null) {
            m119550k(actionM119526h);
        }
        List listM119527i = bitmapHunter.m119527i();
        if (listM119527i != null) {
            int size = listM119527i.size();
            for (int i3 = 0; i3 < size; i3++) {
                m119550k((Action) listM119527i.get(i3));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m119552b(boolean z2) {
        Handler handler = this.f130968i;
        handler.sendMessage(handler.obtainMessage(10, z2 ? 1 : 0, 0));
    }

    /* JADX INFO: renamed from: c */
    void m119553c(Action action) {
        Handler handler = this.f130968i;
        handler.sendMessage(handler.obtainMessage(2, action));
    }

    /* JADX INFO: renamed from: d */
    void m119554d(BitmapHunter bitmapHunter) {
        Handler handler = this.f130968i;
        handler.sendMessage(handler.obtainMessage(4, bitmapHunter));
    }

    /* JADX INFO: renamed from: e */
    void m119555e(BitmapHunter bitmapHunter) {
        Handler handler = this.f130968i;
        handler.sendMessage(handler.obtainMessage(6, bitmapHunter));
    }

    /* JADX INFO: renamed from: f */
    void m119556f(NetworkInfo networkInfo) {
        Handler handler = this.f130968i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    /* JADX INFO: renamed from: g */
    void m119557g(BitmapHunter bitmapHunter) {
        Handler handler = this.f130968i;
        handler.sendMessageDelayed(handler.obtainMessage(5, bitmapHunter), 500L);
    }

    /* JADX INFO: renamed from: h */
    void m119558h(Action action) {
        Handler handler = this.f130968i;
        handler.sendMessage(handler.obtainMessage(1, action));
    }

    /* JADX INFO: renamed from: m */
    void m119559m(boolean z2) {
        this.f130975p = z2;
    }

    /* JADX INFO: renamed from: n */
    void m119560n() {
        ArrayList arrayList = new ArrayList(this.f130972m);
        this.f130972m.clear();
        Handler handler = this.f130969j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        m119549j(arrayList);
    }

    /* JADX INFO: renamed from: o */
    void m119561o(Action action) {
        String strM119501d = action.m119501d();
        BitmapHunter bitmapHunter = (BitmapHunter) this.f130964e.get(strM119501d);
        if (bitmapHunter != null) {
            bitmapHunter.m119525f(action);
            if (bitmapHunter.m119524c()) {
                this.f130964e.remove(strM119501d);
                if (action.m119504g().f131034n) {
                    Utils.m119682s("Dispatcher", "canceled", action.m119506i().m119621d());
                }
            }
        }
        if (this.f130967h.contains(action.m119507j())) {
            this.f130966g.remove(action.mo119508k());
            if (action.m119504g().f131034n) {
                Utils.m119683t("Dispatcher", "canceled", action.m119506i().m119621d(), "because paused request got canceled");
            }
        }
        Action action2 = (Action) this.f130965f.remove(action.mo119508k());
        if (action2 == null || !action2.m119504g().f131034n) {
            return;
        }
        Utils.m119683t("Dispatcher", "canceled", action2.m119506i().m119621d(), "from replaying");
    }

    /* JADX INFO: renamed from: p */
    void m119562p(BitmapHunter bitmapHunter) {
        if (MemoryPolicy.m119583b(bitmapHunter.m119532p())) {
            this.f130970k.mo119542b(bitmapHunter.m119530n(), bitmapHunter.m119535s());
        }
        this.f130964e.remove(bitmapHunter.m119530n());
        m119547a(bitmapHunter);
        if (bitmapHunter.m119533q().f131034n) {
            Utils.m119683t("Dispatcher", "batched", Utils.m119673j(bitmapHunter), "for completion");
        }
    }

    /* JADX INFO: renamed from: q */
    void m119563q(BitmapHunter bitmapHunter, boolean z2) {
        if (bitmapHunter.m119533q().f131034n) {
            String strM119673j = Utils.m119673j(bitmapHunter);
            StringBuilder sb = new StringBuilder();
            sb.append("for error");
            sb.append(z2 ? " (will replay)" : "");
            Utils.m119683t("Dispatcher", "batched", strM119673j, sb.toString());
        }
        this.f130964e.remove(bitmapHunter.m119530n());
        m119547a(bitmapHunter);
    }

    /* JADX INFO: renamed from: r */
    void m119564r(NetworkInfo networkInfo) {
        ExecutorService executorService = this.f130962c;
        if (executorService instanceof PicassoExecutorService) {
            ((PicassoExecutorService) executorService).m119613a(networkInfo);
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return;
        }
        m119548i();
    }

    /* JADX INFO: renamed from: s */
    void m119565s(Object obj) {
        if (this.f130967h.add(obj)) {
            Iterator it = this.f130964e.values().iterator();
            while (it.hasNext()) {
                BitmapHunter bitmapHunter = (BitmapHunter) it.next();
                boolean z2 = bitmapHunter.m119533q().f131034n;
                Action actionM119526h = bitmapHunter.m119526h();
                List listM119527i = bitmapHunter.m119527i();
                boolean z3 = (listM119527i == null || listM119527i.isEmpty()) ? false : true;
                if (actionM119526h != null || z3) {
                    if (actionM119526h != null && actionM119526h.m119507j().equals(obj)) {
                        bitmapHunter.m119525f(actionM119526h);
                        this.f130966g.put(actionM119526h.mo119508k(), actionM119526h);
                        if (z2) {
                            Utils.m119683t("Dispatcher", C14170v8.h.f104171e0, actionM119526h.f130910b.m119621d(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z3) {
                        for (int size = listM119527i.size() - 1; size >= 0; size--) {
                            Action action = (Action) listM119527i.get(size);
                            if (action.m119507j().equals(obj)) {
                                bitmapHunter.m119525f(action);
                                this.f130966g.put(action.mo119508k(), action);
                                if (z2) {
                                    Utils.m119683t("Dispatcher", C14170v8.h.f104171e0, action.f130910b.m119621d(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (bitmapHunter.m119524c()) {
                        it.remove();
                        if (z2) {
                            Utils.m119683t("Dispatcher", "canceled", Utils.m119673j(bitmapHunter), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    void m119566t(Object obj) {
        if (this.f130967h.remove(obj)) {
            Iterator it = this.f130966g.values().iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                Action action = (Action) it.next();
                if (action.m119507j().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(action);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.f130969j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    /* JADX INFO: renamed from: u */
    void m119567u(BitmapHunter bitmapHunter) {
        if (bitmapHunter.m119537u()) {
            return;
        }
        boolean z2 = false;
        if (this.f130962c.isShutdown()) {
            m119563q(bitmapHunter, false);
            return;
        }
        if (bitmapHunter.m119538w(this.f130975p, this.f130974o ? ((ConnectivityManager) Utils.m119677n(this.f130961b, "connectivity")).getActiveNetworkInfo() : null)) {
            if (bitmapHunter.m119533q().f131034n) {
                Utils.m119682s("Dispatcher", "retrying", Utils.m119673j(bitmapHunter));
            }
            if (bitmapHunter.m119529k() instanceof NetworkRequestHandler.ContentLengthException) {
                bitmapHunter.f130938k |= NetworkPolicy.NO_CACHE.f131011b;
            }
            bitmapHunter.f130943p = this.f130962c.submit(bitmapHunter);
            return;
        }
        if (this.f130974o && bitmapHunter.m119539x()) {
            z2 = true;
        }
        m119563q(bitmapHunter, z2);
        if (z2) {
            m119551l(bitmapHunter);
        }
    }

    /* JADX INFO: renamed from: v */
    void m119568v(Action action) {
        m119569w(action, true);
    }

    /* JADX INFO: renamed from: w */
    void m119569w(Action action, boolean z2) {
        if (this.f130967h.contains(action.m119507j())) {
            this.f130966g.put(action.mo119508k(), action);
            if (action.m119504g().f131034n) {
                Utils.m119683t("Dispatcher", C14170v8.h.f104171e0, action.f130910b.m119621d(), "because tag '" + action.m119507j() + "' is paused");
                return;
            }
            return;
        }
        BitmapHunter bitmapHunter = (BitmapHunter) this.f130964e.get(action.m119501d());
        if (bitmapHunter != null) {
            bitmapHunter.m119523b(action);
            return;
        }
        if (this.f130962c.isShutdown()) {
            if (action.m119504g().f131034n) {
                Utils.m119683t("Dispatcher", "ignored", action.f130910b.m119621d(), "because shut down");
                return;
            }
            return;
        }
        BitmapHunter bitmapHunterM119517g = BitmapHunter.m119517g(action.m119504g(), this, this.f130970k, this.f130971l, action);
        bitmapHunterM119517g.f130943p = this.f130962c.submit(bitmapHunterM119517g);
        this.f130964e.put(action.m119501d(), bitmapHunterM119517g);
        if (z2) {
            this.f130965f.remove(action.mo119508k());
        }
        if (action.m119504g().f131034n) {
            Utils.m119682s("Dispatcher", "enqueued", action.f130910b.m119621d());
        }
    }
}
