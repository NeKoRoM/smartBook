package com.bytedance.sdk.openadsdk.VOe.YFl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.YoT;

/* JADX INFO: loaded from: classes8.dex */
public class DSW {

    /* JADX INFO: renamed from: Sg */
    private static HandlerThread f65258Sg;
    private static YFl YFl;

    /* JADX INFO: loaded from: classes14.dex */
    private static class YFl extends Handler {
        public YFl(Looper looper) {
            super(looper);
        }

        public void YFl(AbstractC6284Sg abstractC6284Sg) {
            if (abstractC6284Sg == null) {
                return;
            }
            int iIntValue = abstractC6284Sg.m57997eT().intValue();
            if (hasMessages(iIntValue)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iIntValue;
            messageObtain.obj = abstractC6284Sg;
            sendMessageDelayed(messageObtain, abstractC6284Sg.mo58000vc());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AbstractC6284Sg abstractC6284Sg = (AbstractC6284Sg) message.obj;
            if (abstractC6284Sg == null) {
                return;
            }
            int iM57995Sg = abstractC6284Sg.m57995Sg();
            if (iM57995Sg == 1) {
                abstractC6284Sg.DSW();
            } else {
                if (iM57995Sg != 2) {
                    C6287wN.m58004Sg(abstractC6284Sg.m57997eT());
                    return;
                }
                abstractC6284Sg.qsH();
            }
            if (abstractC6284Sg.NjR()) {
                C6287wN.m58004Sg(abstractC6284Sg.m57997eT());
            } else if (abstractC6284Sg.YoT()) {
                YFl(abstractC6284Sg);
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57992Sg() {
        if (YFl != null) {
            return;
        }
        try {
            HandlerThread handlerThread = f65258Sg;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (DSW.class) {
                try {
                    HandlerThread handlerThread2 = f65258Sg;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("csj_MRC");
                        f65258Sg = handlerThread3;
                        handlerThread3.start();
                        YFl = new YFl(f65258Sg.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            YoT.YFl("MRC", th2.getMessage());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57993Sg(AbstractC6284Sg abstractC6284Sg) {
        if (abstractC6284Sg == null || YFl == null) {
            return;
        }
        try {
            int iIntValue = abstractC6284Sg.m57997eT().intValue();
            if (YFl.hasMessages(iIntValue)) {
                YFl.removeMessages(iIntValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void YFl() {
    }

    public static void YFl(AbstractC6284Sg abstractC6284Sg) {
        if (abstractC6284Sg == null) {
            return;
        }
        m57992Sg();
        YFl yFl = YFl;
        if (yFl != null) {
            yFl.YFl(abstractC6284Sg);
        }
    }
}
