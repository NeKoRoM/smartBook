package com.group_ib.sdk;

import android.os.Handler;
import android.os.Looper;
import com.group_ib.sdk.MobileSdkService.HandlerC12505c;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.group_ib.sdk.e */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC12527e implements Runnable {

    /* JADX INFO: renamed from: b */
    public MobileSdkService f94222b = null;

    @Override // java.lang.Runnable
    public final void run() {
        MobileSdkService mobileSdkService = this.f94222b;
        String str = MobileSdkService.f94126O;
        mobileSdkService.getClass();
        C12572n1.m89100n(MobileSdkService.f94126O, "service thread started");
        Looper.prepare();
        mobileSdkService.f94143d = Looper.myLooper();
        mobileSdkService.f94144f = new MobileSdkService.ExecutorC12506d(new Handler(mobileSdkService.f94143d));
        C12534f1.a aVar = C12534f1.f94230c;
        aVar.m89013a(mobileSdkService.f94143d);
        aVar.m89014b(5, mobileSdkService);
        mobileSdkService.f94155q = mobileSdkService.new HandlerC12505c();
        synchronized (mobileSdkService.f94154p) {
            mobileSdkService.f94157s = C12548i0.m89046c(mobileSdkService);
        }
        synchronized (mobileSdkService.f94149k) {
            try {
                mobileSdkService.f94149k.put(HandlerC12533f0.class.toString(), new HandlerC12533f0(mobileSdkService));
                mobileSdkService.f94149k.put(C12539g1.class.toString(), new C12539g1(mobileSdkService));
                mobileSdkService.f94149k.put(HandlerC12513b0.class.toString(), new HandlerC12513b0(mobileSdkService));
                mobileSdkService.f94149k.put(C12567m0.class.toString(), new C12567m0(mobileSdkService));
                mobileSdkService.f94149k.put(C12592s1.class.toString(), new C12592s1(mobileSdkService));
                mobileSdkService.f94149k.put(HandlerC12559k1.class.toString(), new HandlerC12559k1(mobileSdkService));
                mobileSdkService.f94149k.put(C12606w.class.toString(), new C12606w(mobileSdkService));
                mobileSdkService.f94149k.put(C12558k0.class.toString(), new C12558k0(mobileSdkService));
                mobileSdkService.f94149k.put(HandlerC12619z0.class.toString(), new HandlerC12619z0(mobileSdkService));
                mobileSdkService.f94149k.put(C12615y0.class.toString(), new C12615y0(mobileSdkService));
                if (C12610x.m89181i(C12517c.b.PackageCollectionCapability)) {
                    mobileSdkService.f94149k.put("PackageCollectionCapability", new HandlerC12579p0(mobileSdkService));
                }
                if (C12610x.m89181i(C12517c.b.LocationCapability)) {
                    mobileSdkService.f94149k.put("LocationCapability", new C12580p1(mobileSdkService));
                }
                if (C12610x.m89181i(C12517c.b.CellsCollectionCapability)) {
                    mobileSdkService.f94149k.put("CellsCollectionCapability", new C12575o0(mobileSdkService));
                }
                if (C12610x.m89181i(C12517c.b.CloudIdentificationCapability)) {
                    mobileSdkService.f94149k.put("CloudIdentificationCapability", new C12587r0(mobileSdkService));
                }
                if (C12610x.m89181i(C12517c.b.MotionCollectionCapability)) {
                    LinkedHashMap linkedHashMap = mobileSdkService.f94149k;
                    HandlerC12590s handlerC12590s = new HandlerC12590s(mobileSdkService);
                    mobileSdkService.f94156r = handlerC12590s;
                    linkedHashMap.put("MotionCollectionCapability", handlerC12590s);
                }
                Iterator it = mobileSdkService.f94149k.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC12576o1) it.next()).run();
                }
                if (C12610x.m89181i(C12517c.b.GlobalIdentificationCapability)) {
                    mobileSdkService.m88961D();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Looper.loop();
        C12572n1.m89100n(MobileSdkService.f94126O, "service thread exited");
    }
}
