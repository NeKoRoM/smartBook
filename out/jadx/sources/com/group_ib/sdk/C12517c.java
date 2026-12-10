package com.group_ib.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.net.URL;
import java.util.Iterator;
import java.util.UUID;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: renamed from: com.group_ib.sdk.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C12517c {

    /* JADX INFO: renamed from: h */
    public static final long f94184h = System.currentTimeMillis();

    /* JADX INFO: renamed from: i */
    public static C12517c f94185i = null;

    /* JADX INFO: renamed from: j */
    public static boolean f94186j = false;

    /* JADX INFO: renamed from: k */
    public static boolean f94187k = false;

    /* JADX INFO: renamed from: a */
    public final Context f94188a;

    /* JADX INFO: renamed from: b */
    public boolean f94189b = false;

    /* JADX INFO: renamed from: c */
    public MobileSdkService f94190c = null;

    /* JADX INFO: renamed from: d */
    public final HandlerC12571n0 f94191d = new HandlerC12571n0();

    /* JADX INFO: renamed from: e */
    public C12614y f94192e = null;

    /* JADX INFO: renamed from: f */
    public Activity f94193f = null;

    /* JADX INFO: renamed from: g */
    public final c f94194g = new c();

    /* JADX INFO: renamed from: com.group_ib.sdk.c$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C12614y.a aVar;
            C12582q.a aVar2;
            Activity activity;
            C12614y c12614y = C12610x.f94501w;
            if (c12614y != null && (aVar = c12614y.f94508d) != null) {
                int eventType = accessibilityEvent.getEventType();
                C12552j c12552j = null;
                if (eventType == 1) {
                    aVar2 = C12582q.a.accessibility_click;
                } else if (eventType == 2) {
                    aVar2 = C12582q.a.accessibility_long_click;
                } else if (eventType != 16) {
                    if (eventType == 32) {
                        aVar2 = C12582q.a.accessibility_window_state_changed;
                    }
                    ((HandlerC12518c0) aVar).m88999b(c12552j);
                } else {
                    aVar2 = C12582q.a.accessibility_text_change;
                }
                Context context = view.getContext();
                char[] cArr = C12548i0.f94288a;
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
                if (activity != null) {
                    c12552j = new C12552j(aVar2, new C12570n(activity), accessibilityEvent);
                }
                ((HandlerC12518c0) aVar).m88999b(c12552j);
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.c$b */
    /* JADX INFO: loaded from: classes9.dex */
    public enum b {
        CellsCollectionCapability,
        AccessPointsCollectionCapability,
        LocationCapability,
        GlobalIdentificationCapability,
        CloudIdentificationCapability,
        ActivityCollectionCapability,
        MotionCollectionCapability,
        PackageCollectionCapability
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.c$c */
    /* JADX INFO: loaded from: classes14.dex */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder instanceof MobileSdkService.BinderC12504b) {
                C12517c c12517c = C12517c.this;
                MobileSdkService mobileSdkService = MobileSdkService.this;
                c12517c.getClass();
                C12572n1.m89098l("MobileSdk", "Starting MobileSdk service...");
                c12517c.f94190c = mobileSdkService;
                mobileSdkService.getClass();
                try {
                    C12610x.f94486h = UUID.randomUUID().toString();
                    mobileSdkService.f94152n = new C12603v0(mobileSdkService);
                    if (C12610x.m89183k() == null) {
                        C12610x.m89180h(mobileSdkService);
                    }
                    if (mobileSdkService.f94148j == null) {
                        HandlerThread handlerThread = new HandlerThread("GIBSDK Network Thread");
                        mobileSdkService.f94145g = handlerThread;
                        handlerThread.start();
                        mobileSdkService.f94148j = new HandlerC12586r(mobileSdkService.f94145g.getLooper(), mobileSdkService);
                        try {
                            HandlerC12586r handlerC12586r = mobileSdkService.f94148j;
                            URL url = C12610x.f94480b;
                            handlerC12586r.m89134c(url != null ? url.toString() : null);
                        } catch (Exception e3) {
                            C12572n1.m89095i(MobileSdkService.f94126O, "failed to initialize NetworkAgent", e3);
                        }
                    }
                    synchronized (mobileSdkService.f94149k) {
                        try {
                            if (C12610x.m89181i(b.ActivityCollectionCapability)) {
                                mobileSdkService.f94149k.put("ActivityCollectionCapability", new HandlerC12518c0(mobileSdkService));
                            }
                            Iterator it = mobileSdkService.f94149k.values().iterator();
                            while (it.hasNext()) {
                                ((InterfaceC12576o1) it.next()).run();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (mobileSdkService.f94142c == null) {
                        RunnableC12527e runnableC12527e = new RunnableC12527e();
                        runnableC12527e.f94222b = mobileSdkService;
                        mobileSdkService.f94142c = new Thread(runnableC12527e);
                        if (C12548i0.m89047d(mobileSdkService)) {
                            mobileSdkService.f94142c.setName("GIBSDK Service Thread");
                        }
                        mobileSdkService.f94142c.start();
                    }
                    C12534f1.a aVar = C12534f1.f94229b;
                    aVar.m89014b(2, mobileSdkService);
                    aVar.m89014b(1, mobileSdkService);
                } catch (Exception e4) {
                    C12572n1.m89095i(MobileSdkService.f94126O, e4.toString(), e4);
                }
                c12517c.f94191d.m89081b(mobileSdkService);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C12517c c12517c = C12517c.this;
            c12517c.f94188a.unbindService(c12517c.f94194g);
            c12517c.f94188a.stopService(new Intent(c12517c.f94188a, (Class<?>) MobileSdkService.class));
            c12517c.f94190c = null;
            c12517c.f94191d.m89081b(null);
        }
    }

    public C12517c(Context context) {
        this.f94188a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final C12517c m88994a() throws C12574o {
        if (f94186j && !this.f94189b) {
            if (C12610x.f94479a == null) {
                throw new C12574o("Customer id is not specified");
            }
            if (C12610x.f94480b == null) {
                throw new C12574o("Target URL is not specified");
            }
            Application application = (Application) this.f94188a.getApplicationContext();
            if (this.f94192e == null) {
                C12614y c12614y = new C12614y();
                this.f94192e = c12614y;
                Activity activity = this.f94193f;
                if (activity != null) {
                    f94187k = true;
                    c12614y.m89191a(activity);
                    this.f94193f = null;
                }
                C12610x.f94501w = this.f94192e;
                application.registerActivityLifecycleCallbacks(this.f94192e);
            }
            if (f94187k) {
                synchronized (this) {
                    this.f94188a.bindService(new Intent(this.f94188a, (Class<?>) MobileSdkService.class), this.f94194g, 1);
                    C12572n1.f94342c.sendEmptyMessage(9);
                }
            } else {
                C12572n1.m89100n("MobileSdk", "Process is not running the foreground UI, logs sending disabled");
                C12534f1.f94229b.m89014b(4, new C12522d(this));
            }
            this.f94189b = true;
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C12517c m88995b(b bVar) {
        MobileSdkService mobileSdkService;
        C12610x.m89175c(bVar);
        C12572n1.m89100n("MobileSdk", "Capability '" + bVar.name() + "' enabled");
        synchronized (this) {
            try {
                if (this.f94189b && (mobileSdkService = this.f94190c) != null) {
                    mobileSdkService.m88971u(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C12517c m88996c(String str) throws C12574o {
        if (str == null) {
            throw new C12574o("sessionId is unspecified");
        }
        C12572n1.m89098l("MobileSdk", "setSessionId(" + str + ")");
        HandlerC12571n0 handlerC12571n0 = this.f94191d;
        synchronized (handlerC12571n0) {
            handlerC12571n0.m89084e("csid", str, false);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final C12517c m88997d() {
        C12572n1.m89098l("MobileSdk", "setTargetURL (" + YooProfilerImpl.TARGET_URL + ")");
        synchronized (C12610x.class) {
            C12610x.f94480b = new URL(YooProfilerImpl.TARGET_URL);
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m88998e() {
        synchronized (this) {
            try {
                if (this.f94192e != null) {
                    ((Application) this.f94188a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f94192e);
                    this.f94192e = null;
                }
                if (this.f94189b) {
                    this.f94188a.unbindService(this.f94194g);
                    this.f94188a.stopService(new Intent(this.f94188a, (Class<?>) MobileSdkService.class));
                    this.f94190c = null;
                    this.f94191d.m89081b(null);
                    this.f94189b = false;
                }
                C12572n1.m89100n("MobileSdk", "Stopped");
                C12572n1.m89087a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
