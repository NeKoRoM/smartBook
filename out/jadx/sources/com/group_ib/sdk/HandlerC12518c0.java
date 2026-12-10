package com.group_ib.sdk;

import android.app.Activity;
import android.os.Message;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.json.mediationsdk.metadata.C13781a;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: renamed from: com.group_ib.sdk.c0 */
/* JADX INFO: loaded from: classes10.dex */
public final class HandlerC12518c0 extends HandlerC12549i1 implements C12614y.a, C12534f1.b {

    /* JADX INFO: renamed from: c */
    public C12598u f94205c;

    /* JADX INFO: renamed from: d */
    public boolean f94206d;

    /* JADX INFO: renamed from: f */
    public volatile boolean f94207f;

    /* JADX INFO: renamed from: com.group_ib.sdk.c0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f94208a;

        static {
            int[] iArr = new int[C12582q.a.values().length];
            f94208a = iArr;
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94208a[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94208a[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94208a[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public HandlerC12518c0(MobileSdkService mobileSdkService) {
        super(mobileSdkService);
        this.f94205c = new C12598u();
        this.f94206d = true;
        this.f94207f = false;
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        if (Thread.currentThread() == this.f94289b.getMainLooper().getThread()) {
            C12534f1.f94229b.m89016d(3, this);
            C12614y c12614y = C12610x.f94501w;
            if (c12614y != null) {
                this.f94207f = false;
                c12614y.f94508d = null;
                for (Map.Entry entry : c12614y.f94506b.entrySet()) {
                    Activity activity = (Activity) entry.getKey();
                    WindowCallbackC12566m windowCallbackC12566m = (WindowCallbackC12566m) c12614y.f94506b.get(activity);
                    if (windowCallbackC12566m != null) {
                        activity.getWindow().setCallback(windowCallbackC12566m.f94310c);
                        C12519c1 c12519c1 = c12614y.f94507c;
                        c12519c1.getClass();
                        if (activity instanceof FragmentActivity) {
                            ((FragmentActivity) activity).getSupportFragmentManager().m30980P1(c12519c1);
                        }
                    }
                    entry.setValue(null);
                }
                C12598u c12598u = this.f94205c;
                if (c12598u.f94455b != 0) {
                    MobileSdkService mobileSdkService = this.f94289b;
                    mobileSdkService.getClass();
                    C12572n1.m89100n(MobileSdkService.f94126O, c12598u.f94455b + " activity event(s) added");
                    synchronized (mobileSdkService.f94154p) {
                        try {
                            mobileSdkService.f94135I = c12598u;
                            MobileSdkService.HandlerC12505c handlerC12505c = mobileSdkService.f94155q;
                            if (handlerC12505c != null) {
                                handlerC12505c.m88978b(false);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    this.f94205c = new C12598u();
                }
                C12572n1.m89100n("ActivityProvider", "Activity monitoring stopped");
            }
        }
    }

    @Override // com.group_ib.sdk.C12534f1.b
    /* JADX INFO: renamed from: a */
    public final void mo88969a(int i3, Object obj) {
        if (i3 == 3) {
            C12572n1.m89100n("ActivityProvider", "App WebView has notified to send data from SDK");
            C12598u c12598u = this.f94205c;
            if (c12598u.f94455b != 0) {
                MobileSdkService mobileSdkService = this.f94289b;
                mobileSdkService.getClass();
                C12572n1.m89100n(MobileSdkService.f94126O, c12598u.f94455b + " activity event(s) added");
                synchronized (mobileSdkService.f94154p) {
                    try {
                        mobileSdkService.f94135I = c12598u;
                        MobileSdkService.HandlerC12505c handlerC12505c = mobileSdkService.f94155q;
                        if (handlerC12505c != null) {
                            handlerC12505c.m88978b(false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f94205c = new C12598u();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m88999b(C12582q c12582q) {
        int i3;
        if (c12582q == null) {
            return;
        }
        if (Thread.currentThread() != this.f94289b.getMainLooper().getThread()) {
            sendMessage(obtainMessage(C13781a.f101803n, c12582q));
            return;
        }
        C12598u c12598u = this.f94205c;
        c12598u.getClass();
        C12570n c12570n = c12582q.f94386b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c12598u.f94454a.get(c12570n);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            c12598u.f94454a.put(c12570n, linkedHashMap);
        }
        LinkedList linkedList = (LinkedList) linkedHashMap.get(c12582q.f94385a);
        if (linkedList == null) {
            linkedList = new LinkedList();
            linkedHashMap.put(c12582q.f94385a, linkedList);
        }
        linkedList.add(c12582q);
        boolean z2 = true;
        c12598u.f94455b++;
        boolean z3 = !this.f94207f;
        if (this.f94206d || !((i3 = a.f94208a[c12582q.f94385a.ordinal()]) == 1 || i3 == 2 || i3 == 3 || i3 == 4)) {
            z2 = z3;
        } else {
            this.f94206d = true;
        }
        if (z2 || this.f94205c.f94455b >= 10) {
            C12598u c12598u2 = this.f94205c;
            if (c12598u2.f94455b != 0) {
                MobileSdkService mobileSdkService = this.f94289b;
                mobileSdkService.getClass();
                C12572n1.m89100n(MobileSdkService.f94126O, c12598u2.f94455b + " activity event(s) added");
                synchronized (mobileSdkService.f94154p) {
                    try {
                        mobileSdkService.f94135I = c12598u2;
                        MobileSdkService.HandlerC12505c handlerC12505c = mobileSdkService.f94155q;
                        if (handlerC12505c != null) {
                            handlerC12505c.m88978b(false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f94205c = new C12598u();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m89000c(HandlerC12590s.b bVar) {
        boolean z2;
        MobileSdkService mobileSdkService = this.f94289b;
        synchronized (mobileSdkService.f94149k) {
            try {
                InterfaceC12576o1 interfaceC12576o1 = (InterfaceC12576o1) mobileSdkService.f94149k.get("MotionCollectionCapability");
                z2 = interfaceC12576o1 != null && ((HandlerC12590s) interfaceC12576o1).m89141b(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 2048) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof C12582q) {
            m88999b((C12582q) obj);
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        if (Thread.currentThread() == this.f94289b.getMainLooper().getThread()) {
            C12614y c12614y = C12610x.f94501w;
            if (c12614y != null) {
                c12614y.f94508d = this;
                for (Map.Entry entry : c12614y.f94506b.entrySet()) {
                    Activity activity = (Activity) entry.getKey();
                    if (entry.getValue() == null) {
                        Window window = activity.getWindow();
                        Window.Callback callback = window.getCallback();
                        if (!(callback instanceof WindowCallbackC12566m)) {
                            WindowCallbackC12566m windowCallbackC12566m = new WindowCallbackC12566m(this, activity, callback);
                            window.setCallback(windowCallbackC12566m);
                            callback = windowCallbackC12566m;
                        }
                        entry.setValue((WindowCallbackC12566m) callback);
                        C12519c1 c12519c1 = c12614y.f94507c;
                        c12519c1.getClass();
                        if (activity instanceof FragmentActivity) {
                            ((FragmentActivity) activity).getSupportFragmentManager().m31027r1(c12519c1, true);
                        }
                    }
                }
                this.f94207f = true;
                C12572n1.m89100n("ActivityProvider", "Activity monitoring started");
            }
            C12534f1.f94229b.m89014b(3, this);
        }
    }
}
