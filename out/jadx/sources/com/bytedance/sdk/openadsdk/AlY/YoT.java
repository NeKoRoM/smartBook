package com.bytedance.sdk.openadsdk.AlY;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.C6594EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.google.android.gms.games.GamesStatusCodes;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class YoT {
    private static volatile YoT YFl;

    /* JADX INFO: renamed from: Sg */
    private HandlerThread f64998Sg;

    /* JADX INFO: renamed from: tN */
    private final Handler f64999tN;

    /* JADX INFO: renamed from: vc */
    private Map<String, Object> f65000vc;
    private final Executor AlY = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: wN */
    private C6243Sg f65001wN = C6243Sg.YFl();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YoT$Sg */
    /* JADX INFO: loaded from: classes14.dex */
    private static class C6243Sg {
        public int YFl = 300;

        /* JADX INFO: renamed from: Sg */
        public int f65002Sg = GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED;

        private C6243Sg() {
        }

        public static C6243Sg YFl() {
            return new C6243Sg();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class YFl implements Serializable, Runnable {
        public String AlY;

        /* JADX INFO: renamed from: tN */
        public Wwa f65004tN;

        /* JADX INFO: renamed from: wN */
        public Map<String, Object> f65005wN;
        public final AtomicInteger YFl = new AtomicInteger(0);

        /* JADX INFO: renamed from: Sg */
        public final AtomicBoolean f65003Sg = new AtomicBoolean(false);

        public YFl(Wwa wwa, String str, Map<String, Object> map) {
            this.f65004tN = wwa;
            this.AlY = str;
            this.f65005wN = map;
        }

        public static YFl YFl(Wwa wwa, String str, Map<String, Object> map) {
            return new YFl(wwa, str, map);
        }

        /* JADX INFO: renamed from: Sg */
        public void m57880Sg() {
            this.YFl.incrementAndGet();
        }

        public int YFl() {
            return this.YFl.get();
        }

        public YFl YFl(boolean z2) {
            this.f65003Sg.set(z2);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f65004tN == null || TextUtils.isEmpty(this.AlY)) {
                return;
            }
            String str = this.f65003Sg.get() ? "dpl_success" : "dpl_failed";
            if (this.f65005wN == null) {
                this.f65005wN = new HashMap();
            }
            Wwa wwa = this.f65004tN;
            if (wwa != null && wwa.mo59257Ja() == 0) {
                Map<String, Object> map = this.f65005wN;
                Wwa wwa2 = this.f65004tN;
                map.put("auto_click", Boolean.valueOf((wwa2 == null || wwa2.AlY()) ? false : true));
            }
            this.f65005wN.put("lifeCycleInit", Boolean.valueOf(C6594EH.YFl().m58669tN()));
            C6247tN.YFl(this.f65004tN, this.AlY, str, this.f65005wN);
        }
    }

    private YoT() {
        if (this.f64998Sg == null) {
            HandlerThread handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.f64998Sg = handlerThread;
            handlerThread.start();
        }
        this.f64999tN = new Handler(this.f64998Sg.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.AlY.YoT.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                Object obj = message.obj;
                YFl yFl = (obj == null || !(obj instanceof YFl)) ? null : (YFl) obj;
                if (yFl == null) {
                    return true;
                }
                YoT.this.m57878Sg(yFl);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m57878Sg(YFl yFl) {
        if (yFl == null) {
            return;
        }
        boolean zAlY = C6594EH.YFl().AlY();
        boolean zYFl = C6594EH.YFl().YFl(true);
        if (!zAlY && zYFl) {
            YFl(yFl);
            return;
        }
        if (yFl.f65005wN == null) {
            yFl.f65005wN = new HashMap();
        }
        yFl.f65005wN.put("is_background", Boolean.valueOf(zAlY));
        yFl.f65005wN.put("has_focus", Boolean.valueOf(zYFl));
        m57879tN(yFl.YFl(true));
    }

    public static YoT YFl() {
        if (YFl == null) {
            synchronized (YoT.class) {
                try {
                    if (YFl == null) {
                        YFl = new YoT();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    private void YFl(YFl yFl) {
        if (yFl == null) {
            return;
        }
        yFl.m57880Sg();
        int iYFl = yFl.YFl();
        C6243Sg c6243Sg = this.f65001wN;
        if (iYFl * c6243Sg.YFl > c6243Sg.f65002Sg) {
            m57879tN(yFl.YFl(false));
            return;
        }
        Message messageObtainMessage = this.f64999tN.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = yFl;
        this.f64999tN.sendMessageDelayed(messageObtainMessage, this.f65001wN.YFl);
    }

    /* JADX INFO: renamed from: tN */
    private void m57879tN(YFl yFl) {
        if (yFl == null) {
            return;
        }
        this.AlY.execute(yFl);
    }

    public YoT YFl(Map<String, Object> map) {
        this.f65000vc = map;
        return YFl();
    }

    public void YFl(Wwa wwa, String str) {
        Message messageObtainMessage = this.f64999tN.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = YFl.YFl(wwa, str, this.f65000vc);
        messageObtainMessage.sendToTarget();
    }
}
