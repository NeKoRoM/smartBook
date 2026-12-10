package com.bytedance.sdk.component.qsH.YFl;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;

/* JADX INFO: loaded from: classes11.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private Handler f64581Sg;
    private final AlY<HandlerC6108Sg> YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes4.dex */
    private static class C28285YFl {
        private static final YFl YFl = new YFl();
    }

    private YFl() {
        this.YFl = AlY.YFl(2);
    }

    /* JADX INFO: renamed from: Sg */
    private HandlerC6108Sg m57417Sg(HandlerC6128bZ.YFl yFl, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new HandlerC6108Sg(handlerThread, yFl);
    }

    public static YFl YFl() {
        return C28285YFl.YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final Handler handler, final Handler handler2) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (!handler.getLooper().getQueue().isIdle()) {
                handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.qsH.YFl.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.YFl(handler, handler2);
                    }
                }, 1000L);
            } else {
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public Handler m57418Sg() {
        if (this.f64581Sg == null) {
            synchronized (YFl.class) {
                try {
                    if (this.f64581Sg == null) {
                        this.f64581Sg = YFl("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f64581Sg;
    }

    public HandlerC6128bZ YFl(HandlerC6128bZ.YFl yFl, final String str) {
        HandlerC6108Sg handlerC6108Sg = (HandlerC6108Sg) this.YFl.YFl();
        if (handlerC6108Sg == null) {
            return m57417Sg(yFl, str);
        }
        handlerC6108Sg.YFl(yFl);
        handlerC6108Sg.post(new Runnable() { // from class: com.bytedance.sdk.component.qsH.YFl.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                Thread.currentThread().setName(str);
            }
        });
        return handlerC6108Sg;
    }

    public HandlerC6128bZ YFl(String str) {
        return YFl((HandlerC6128bZ.YFl) null, str);
    }

    public boolean YFl(HandlerC6128bZ handlerC6128bZ) {
        if (!(handlerC6128bZ instanceof HandlerC6108Sg)) {
            return false;
        }
        HandlerC6108Sg handlerC6108Sg = (HandlerC6108Sg) handlerC6128bZ;
        if (this.YFl.YFl(handlerC6108Sg)) {
            return true;
        }
        handlerC6108Sg.m57416Sg();
        return true;
    }
}
