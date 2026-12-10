package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public class Picasso {

    /* JADX INFO: renamed from: p */
    static final Handler f131019p = new Handler(Looper.getMainLooper()) { // from class: com.squareup.picasso.Picasso.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 3) {
                Action action = (Action) message.obj;
                if (action.m119504g().f131034n) {
                    Utils.m119683t("Main", "canceled", action.f130910b.m119621d(), "target got garbage collected");
                }
                action.f130909a.m119593a(action.mo119508k());
                return;
            }
            int i4 = 0;
            if (i3 == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i4 < size) {
                    BitmapHunter bitmapHunter = (BitmapHunter) list.get(i4);
                    bitmapHunter.f130931c.m119596d(bitmapHunter);
                    i4++;
                }
                return;
            }
            if (i3 != 13) {
                throw new AssertionError("Unknown handler message received: " + message.what);
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            while (i4 < size2) {
                Action action2 = (Action) list2.get(i4);
                action2.f130909a.m119602l(action2);
                i4++;
            }
        }
    };

    /* JADX INFO: renamed from: q */
    static volatile Picasso f131020q = null;

    /* JADX INFO: renamed from: a */
    private final Listener f131021a;

    /* JADX INFO: renamed from: b */
    private final RequestTransformer f131022b;

    /* JADX INFO: renamed from: c */
    private final CleanupThread f131023c;

    /* JADX INFO: renamed from: d */
    private final List f131024d;

    /* JADX INFO: renamed from: e */
    final Context f131025e;

    /* JADX INFO: renamed from: f */
    final Dispatcher f131026f;

    /* JADX INFO: renamed from: g */
    final Cache f131027g;

    /* JADX INFO: renamed from: h */
    final Stats f131028h;

    /* JADX INFO: renamed from: i */
    final Map f131029i;

    /* JADX INFO: renamed from: j */
    final Map f131030j;

    /* JADX INFO: renamed from: k */
    final ReferenceQueue f131031k;

    /* JADX INFO: renamed from: l */
    final Bitmap.Config f131032l;

    /* JADX INFO: renamed from: m */
    boolean f131033m;

    /* JADX INFO: renamed from: n */
    volatile boolean f131034n;

    /* JADX INFO: renamed from: o */
    boolean f131035o;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final Context f131036a;

        /* JADX INFO: renamed from: b */
        private Downloader f131037b;

        /* JADX INFO: renamed from: c */
        private ExecutorService f131038c;

        /* JADX INFO: renamed from: d */
        private Cache f131039d;

        /* JADX INFO: renamed from: e */
        private Listener f131040e;

        /* JADX INFO: renamed from: f */
        private RequestTransformer f131041f;

        /* JADX INFO: renamed from: g */
        private List f131042g;

        /* JADX INFO: renamed from: h */
        private Bitmap.Config f131043h;

        /* JADX INFO: renamed from: i */
        private boolean f131044i;

        /* JADX INFO: renamed from: j */
        private boolean f131045j;

        public Builder(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.f131036a = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: a */
        public Picasso m119605a() {
            Context context = this.f131036a;
            if (this.f131037b == null) {
                this.f131037b = new OkHttp3Downloader(context);
            }
            if (this.f131039d == null) {
                this.f131039d = new LruCache(context);
            }
            if (this.f131038c == null) {
                this.f131038c = new PicassoExecutorService();
            }
            if (this.f131041f == null) {
                this.f131041f = RequestTransformer.f131059a;
            }
            Stats stats = new Stats(this.f131039d);
            return new Picasso(context, new Dispatcher(context, this.f131038c, Picasso.f131019p, this.f131037b, this.f131039d, stats), this.f131039d, this.f131040e, this.f131041f, this.f131042g, stats, this.f131043h, this.f131044i, this.f131045j);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class CleanupThread extends Thread {

        /* JADX INFO: renamed from: b */
        private final ReferenceQueue f131046b;

        /* JADX INFO: renamed from: c */
        private final Handler f131047c;

        CleanupThread(ReferenceQueue referenceQueue, Handler handler) {
            this.f131046b = referenceQueue;
            this.f131047c = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    Action.RequestWeakReference requestWeakReference = (Action.RequestWeakReference) this.f131046b.remove(1000L);
                    Message messageObtainMessage = this.f131047c.obtainMessage();
                    if (requestWeakReference != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = requestWeakReference.f130921a;
                        this.f131047c.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e3) {
                    this.f131047c.post(new Runnable() { // from class: com.squareup.picasso.Picasso.CleanupThread.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new RuntimeException(e3);
                        }
                    });
                    return;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void m119606a(Picasso picasso, Uri uri, Exception exc);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum LoadedFrom {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);


        /* JADX INFO: renamed from: b */
        final int f131054b;

        LoadedFrom(int i3) {
            this.f131054b = i3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum Priority {
        LOW,
        NORMAL,
        HIGH
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface RequestTransformer {

        /* JADX INFO: renamed from: a */
        public static final RequestTransformer f131059a = new RequestTransformer() { // from class: com.squareup.picasso.Picasso.RequestTransformer.1
            @Override // com.squareup.picasso.Picasso.RequestTransformer
            /* JADX INFO: renamed from: a */
            public Request mo119607a(Request request) {
                return request;
            }
        };

        /* JADX INFO: renamed from: a */
        Request mo119607a(Request request);
    }

    Picasso(Context context, Dispatcher dispatcher, Cache cache, Listener listener, RequestTransformer requestTransformer, List list, Stats stats, Bitmap.Config config, boolean z2, boolean z3) {
        this.f131025e = context;
        this.f131026f = dispatcher;
        this.f131027g = cache;
        this.f131021a = listener;
        this.f131022b = requestTransformer;
        this.f131032l = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new ResourceRequestHandler(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new ContactsPhotoRequestHandler(context));
        arrayList.add(new MediaStoreRequestHandler(context));
        arrayList.add(new ContentStreamRequestHandler(context));
        arrayList.add(new AssetRequestHandler(context));
        arrayList.add(new FileRequestHandler(context));
        arrayList.add(new NetworkRequestHandler(dispatcher.f130963d, stats));
        this.f131024d = Collections.unmodifiableList(arrayList);
        this.f131028h = stats;
        this.f131029i = new WeakHashMap();
        this.f131030j = new WeakHashMap();
        this.f131033m = z2;
        this.f131034n = z3;
        ReferenceQueue referenceQueue = new ReferenceQueue();
        this.f131031k = referenceQueue;
        CleanupThread cleanupThread = new CleanupThread(referenceQueue, f131019p);
        this.f131023c = cleanupThread;
        cleanupThread.start();
    }

    /* JADX INFO: renamed from: f */
    private void m119591f(Bitmap bitmap, LoadedFrom loadedFrom, Action action, Exception exc) {
        if (action.m119509l()) {
            return;
        }
        if (!action.m119510m()) {
            this.f131029i.remove(action.mo119508k());
        }
        if (bitmap == null) {
            action.mo119500c(exc);
            if (this.f131034n) {
                Utils.m119683t("Main", "errored", action.f130910b.m119621d(), exc.getMessage());
                return;
            }
            return;
        }
        if (loadedFrom == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        action.mo119499b(bitmap, loadedFrom);
        if (this.f131034n) {
            Utils.m119683t("Main", "completed", action.f130910b.m119621d(), "from " + loadedFrom);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Picasso m119592h() {
        if (f131020q == null) {
            synchronized (Picasso.class) {
                try {
                    if (f131020q == null) {
                        Context context = PicassoProvider.f131069b;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        f131020q = new Builder(context).m119605a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f131020q;
    }

    /* JADX INFO: renamed from: a */
    void m119593a(Object obj) {
        Utils.m119666c();
        Action action = (Action) this.f131029i.remove(obj);
        if (action != null) {
            action.mo119498a();
            this.f131026f.m119553c(action);
        }
        if (obj instanceof ImageView) {
            DeferredRequestCreator deferredRequestCreator = (DeferredRequestCreator) this.f131030j.remove((ImageView) obj);
            if (deferredRequestCreator != null) {
                deferredRequestCreator.m119546a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m119594b(ImageView imageView) {
        if (imageView == null) {
            throw new IllegalArgumentException("view cannot be null.");
        }
        m119593a(imageView);
    }

    /* JADX INFO: renamed from: c */
    public void m119595c(Target target) {
        if (target == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        m119593a(target);
    }

    /* JADX INFO: renamed from: d */
    void m119596d(BitmapHunter bitmapHunter) {
        Action actionM119526h = bitmapHunter.m119526h();
        List listM119527i = bitmapHunter.m119527i();
        boolean z2 = (listM119527i == null || listM119527i.isEmpty()) ? false : true;
        if (actionM119526h != null || z2) {
            Uri uri = bitmapHunter.m119528j().f131084d;
            Exception excM119529k = bitmapHunter.m119529k();
            Bitmap bitmapM119535s = bitmapHunter.m119535s();
            LoadedFrom loadedFromM119531o = bitmapHunter.m119531o();
            if (actionM119526h != null) {
                m119591f(bitmapM119535s, loadedFromM119531o, actionM119526h, excM119529k);
            }
            if (z2) {
                int size = listM119527i.size();
                for (int i3 = 0; i3 < size; i3++) {
                    m119591f(bitmapM119535s, loadedFromM119531o, (Action) listM119527i.get(i3), excM119529k);
                }
            }
            Listener listener = this.f131021a;
            if (listener == null || excM119529k == null) {
                return;
            }
            listener.m119606a(this, uri, excM119529k);
        }
    }

    /* JADX INFO: renamed from: e */
    void m119597e(ImageView imageView, DeferredRequestCreator deferredRequestCreator) {
        if (this.f131030j.containsKey(imageView)) {
            m119593a(imageView);
        }
        this.f131030j.put(imageView, deferredRequestCreator);
    }

    /* JADX INFO: renamed from: g */
    void m119598g(Action action) {
        Object objMo119508k = action.mo119508k();
        if (objMo119508k != null && this.f131029i.get(objMo119508k) != action) {
            m119593a(objMo119508k);
            this.f131029i.put(objMo119508k, action);
        }
        m119603m(action);
    }

    /* JADX INFO: renamed from: i */
    List m119599i() {
        return this.f131024d;
    }

    /* JADX INFO: renamed from: j */
    public RequestCreator m119600j(Uri uri) {
        return new RequestCreator(this, uri, 0);
    }

    /* JADX INFO: renamed from: k */
    Bitmap m119601k(String str) {
        Bitmap bitmap = this.f131027g.get(str);
        if (bitmap != null) {
            this.f131028h.m119655d();
        } else {
            this.f131028h.m119656e();
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: l */
    void m119602l(Action action) {
        Bitmap bitmapM119601k = MemoryPolicy.m119582a(action.f130913e) ? m119601k(action.m119501d()) : null;
        if (bitmapM119601k == null) {
            m119598g(action);
            if (this.f131034n) {
                Utils.m119682s("Main", "resumed", action.f130910b.m119621d());
                return;
            }
            return;
        }
        LoadedFrom loadedFrom = LoadedFrom.MEMORY;
        m119591f(bitmapM119601k, loadedFrom, action, null);
        if (this.f131034n) {
            Utils.m119683t("Main", "completed", action.f130910b.m119621d(), "from " + loadedFrom);
        }
    }

    /* JADX INFO: renamed from: m */
    void m119603m(Action action) {
        this.f131026f.m119558h(action);
    }

    /* JADX INFO: renamed from: n */
    Request m119604n(Request request) {
        Request requestMo119607a = this.f131022b.mo119607a(request);
        if (requestMo119607a != null) {
            return requestMo119607a;
        }
        throw new IllegalStateException("Request transformer " + this.f131022b.getClass().getCanonicalName() + " returned null for " + request);
    }
}
