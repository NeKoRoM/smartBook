package com.bytedance.sdk.component.p129vc.YFl.p131Sg;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;
import com.bytedance.sdk.component.p129vc.YFl.C6145Sg;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p133tN.HandlerThreadC6153tN;
import com.bytedance.sdk.component.p129vc.YFl.p135tN.C6172Sg;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.AbstractRunnableC6181wN;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class AlY {
    private volatile HandlerThreadC6153tN NjR;
    private final PriorityBlockingQueue<YFl> YoT;

    /* JADX INFO: renamed from: eT */
    private final Comparator<YFl> f64665eT;

    /* JADX INFO: renamed from: nc */
    private volatile Handler f64666nc;
    public static final AlY YFl = new AlY();
    public static final com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl AlY = new com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl();

    /* JADX INFO: renamed from: wN */
    public static final AtomicLong f64663wN = new AtomicLong(0);

    /* JADX INFO: renamed from: vc */
    public static final AtomicLong f64662vc = new AtomicLong(0);
    public static final long DSW = System.currentTimeMillis();
    public static long qsH = 0;

    /* JADX INFO: renamed from: Sg */
    public volatile boolean f64664Sg = false;

    /* JADX INFO: renamed from: tN */
    public volatile boolean f64667tN = false;

    private AlY() {
        Comparator<YFl> comparator = new Comparator<YFl>() { // from class: com.bytedance.sdk.component.vc.YFl.Sg.AlY.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public int compare(YFl yFl, YFl yFl2) {
                return AlY.this.YFl(yFl, yFl2);
            }
        };
        this.f64665eT = comparator;
        this.YoT = new PriorityBlockingQueue<>(8, comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int YFl(YFl yFl, YFl yFl2) {
        long jYFl;
        long jMo57539Sg;
        long jMo57539Sg2;
        long jYFl2;
        if (yFl == null) {
            return yFl2 == null ? 0 : -1;
        }
        if (yFl2 == null) {
            return 1;
        }
        if (yFl.mo57535wN() != yFl2.mo57535wN()) {
            return yFl.mo57535wN() - yFl2.mo57535wN();
        }
        if (yFl.YFl() != null) {
            jYFl = yFl.YFl().YFl();
            jMo57539Sg = yFl.YFl().mo57539Sg();
        } else {
            jYFl = 0;
            jMo57539Sg = 0;
        }
        if (yFl2.YFl() != null) {
            jYFl2 = yFl2.YFl().YFl();
            jMo57539Sg2 = yFl2.YFl().mo57539Sg();
        } else {
            jMo57539Sg2 = 0;
            jYFl2 = 0;
        }
        if (jYFl == 0 || jYFl2 == 0) {
            return 0;
        }
        long j3 = jYFl - jYFl2;
        if (Math.abs(j3) > 2147483647L) {
            return 0;
        }
        if (j3 != 0) {
            return (int) j3;
        }
        if (jMo57539Sg == 0 || jMo57539Sg2 == 0) {
            return 0;
        }
        return (int) (jMo57539Sg - jMo57539Sg2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(InterfaceC6178wN interfaceC6178wN, long j3) {
        HandlerThreadC6153tN handlerThreadC6153tN = this.NjR;
        if (interfaceC6178wN == null || handlerThreadC6153tN == null) {
            return;
        }
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl yFl = AlY;
        handlerThreadC6153tN.YFl(interfaceC6178wN.YFl(yFl.m57572Sg(j3)), true);
        yFl.m57584ko();
    }

    private void YFl(final InterfaceC6178wN interfaceC6178wN, YFl yFl) {
        if (interfaceC6178wN != null) {
            try {
                if (interfaceC6178wN.DSW()) {
                    final long jMo57539Sg = (yFl == null || yFl.YFl() == null) ? 0L : yFl.YFl().mo57539Sg();
                    if (jMo57539Sg == 1) {
                        qsH = System.currentTimeMillis();
                    }
                    AtomicLong atomicLongM57582ib = AlY.m57582ib();
                    C6172Sg.YFl(atomicLongM57582ib, 1);
                    if (atomicLongM57582ib.get() == 200) {
                        if (Looper.getMainLooper() != Looper.myLooper()) {
                            YFl(interfaceC6178wN, jMo57539Sg);
                            return;
                        }
                        Executor executorAlY = interfaceC6178wN.AlY();
                        if (executorAlY == null) {
                            executorAlY = interfaceC6178wN.mo57700wN();
                        }
                        if (executorAlY != null) {
                            executorAlY.execute(new AbstractRunnableC6181wN("report") { // from class: com.bytedance.sdk.component.vc.YFl.Sg.AlY.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    AlY.this.YFl(interfaceC6178wN, jMo57539Sg);
                                }
                            });
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean AlY() {
        try {
            if (this.NjR != null || C6145Sg.m57546Sg()) {
                return false;
            }
            synchronized (this) {
                if (this.NjR != null) {
                    return false;
                }
                this.NjR = new HandlerThreadC6153tN(this.YoT);
                this.NjR.start();
                return true;
            }
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m57549Sg() {
        AlY();
        m57551wN();
    }

    public PriorityBlockingQueue<YFl> YFl() {
        return this.YoT;
    }

    public void YFl(Handler handler) {
        this.f64666nc = handler;
    }

    public void YFl(YFl yFl, int i3) {
        AlY();
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        HandlerThreadC6153tN handlerThreadC6153tN = this.NjR;
        if (handlerThreadC6153tN != null) {
            YFl(interfaceC6178wNRkt, yFl);
            handlerThreadC6153tN.YFl(yFl, yFl.mo57535wN() == 4);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m57550tN() {
        if (this.NjR == null || !this.NjR.isAlive()) {
            return;
        }
        synchronized (this) {
            try {
                if (this.NjR != null && this.NjR.isAlive()) {
                    if (this.f64666nc != null) {
                        this.f64666nc.removeCallbacksAndMessages(null);
                    }
                    this.NjR.YFl(false);
                    this.NjR.quitSafely();
                    this.NjR = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m57551wN() {
        C6172Sg.YFl(AlY.Sco(), 1);
        final HandlerThreadC6153tN handlerThreadC6153tN = this.NjR;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (handlerThreadC6153tN != null) {
                handlerThreadC6153tN.m57612tN(2);
                return;
            }
            return;
        }
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt != null) {
            Executor executorAlY = interfaceC6178wNRkt.AlY();
            if (executorAlY == null) {
                executorAlY = interfaceC6178wNRkt.mo57700wN();
            }
            if (executorAlY != null) {
                executorAlY.execute(new AbstractRunnableC6181wN("flush") { // from class: com.bytedance.sdk.component.vc.YFl.Sg.AlY.3
                    @Override // java.lang.Runnable
                    public void run() {
                        HandlerThreadC6153tN handlerThreadC6153tN2 = handlerThreadC6153tN;
                        if (handlerThreadC6153tN2 != null) {
                            handlerThreadC6153tN2.m57612tN(2);
                        }
                    }
                });
            }
        }
    }
}
