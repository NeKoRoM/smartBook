package com.bytedance.sdk.component.p129vc.YFl.p131Sg.p133tN;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.p129vc.YFl.AlY.C6143Sg;
import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;
import com.bytedance.sdk.component.p129vc.YFl.C6145Sg;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN;
import com.bytedance.sdk.component.p129vc.YFl.YFl.AlY;
import com.bytedance.sdk.component.p129vc.YFl.YFl.C6155Sg;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6149Sg;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6151tN;
import com.bytedance.sdk.component.p129vc.YFl.p135tN.C6172Sg;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.AbstractRunnableC6181wN;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.Sg.tN.tN */
/* JADX INFO: loaded from: classes.dex */
public class HandlerThreadC6153tN extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: lG */
    private static int f64712lG = 10;

    /* JADX INFO: renamed from: qO */
    private static int f64713qO = 200;
    private InterfaceC6151tN AlY;
    private volatile long DSW;

    /* JADX INFO: renamed from: EH */
    private final AtomicInteger f64714EH;

    /* JADX INFO: renamed from: GA */
    private volatile Handler f64715GA;

    /* JADX INFO: renamed from: Ne */
    private final int f64716Ne;
    private final AtomicInteger NjR;

    /* JADX INFO: renamed from: Sg */
    private volatile boolean f64717Sg;
    private long Wwa;
    protected AlY YFl;
    private final AtomicInteger YoT;
    private final int aIu;

    /* JADX INFO: renamed from: eT */
    private final long f64718eT;

    /* JADX INFO: renamed from: nc */
    private final long f64719nc;
    private final List<YFl> pDU;
    private volatile long qsH;
    private final AtomicInteger rkt;

    /* JADX INFO: renamed from: tN */
    private final Object f64720tN;

    /* JADX INFO: renamed from: vc */
    private volatile int f64721vc;

    /* JADX INFO: renamed from: wN */
    private final PriorityBlockingQueue<YFl> f64722wN;
    private final int wXo;

    public HandlerThreadC6153tN(PriorityBlockingQueue<YFl> priorityBlockingQueue) {
        super("csj_log");
        this.f64717Sg = true;
        this.f64720tN = new Object();
        this.DSW = 0L;
        this.qsH = 0L;
        this.NjR = new AtomicInteger(0);
        this.f64719nc = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.f64718eT = 5000000000L;
        this.YoT = new AtomicInteger(0);
        this.pDU = new ArrayList();
        this.f64714EH = new AtomicInteger(0);
        this.rkt = new AtomicInteger(0);
        this.Wwa = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        this.aIu = 1;
        this.wXo = 2;
        this.f64716Ne = 3;
        this.f64722wN = priorityBlockingQueue;
        this.YFl = new C6155Sg();
        if (C6145Sg.m57546Sg()) {
            return;
        }
        long jMo57691EH = qsH.DSW().rkt().mo57691EH();
        if (jMo57691EH > 0) {
            this.Wwa = jMo57691EH;
        }
    }

    private void AlY() {
        if (!isAlive()) {
            com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.AlY();
        } else {
            if (YFl()) {
                return;
            }
            m57612tN(6);
        }
    }

    private boolean AlY(int i3) {
        if (i3 < 4 || this.YoT.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
        return (alY.f64664Sg || alY.f64667tN) ? false : true;
    }

    private void DSW() {
        if (this.f64722wN.size() >= 100) {
            for (int i3 = 0; i3 < 100; i3++) {
                YFl yFlPoll = this.f64722wN.poll();
                if (!(yFlPoll instanceof C6143Sg) && yFlPoll != null) {
                    YFl(yFlPoll);
                }
            }
        }
    }

    private void NjR() {
        try {
            if (this.f64722wN.size() == 0 && this.f64715GA.hasMessages(11) && YFl()) {
                YFl(false);
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m57602Sg() {
        long jM57657lG = qsH.DSW().m57657lG();
        if (jM57657lG <= 0) {
            return;
        }
        this.YFl.YFl(Integer.MAX_VALUE, jM57657lG);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57603Sg(int i3) {
        f64713qO = i3;
    }

    /* JADX INFO: renamed from: Sg */
    private void m57604Sg(YFl yFl) {
        List<YFl> listYFl;
        if (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57665Sg() && qsH.DSW().YFl()) {
            return;
        }
        int i3 = 0;
        if (qsH()) {
            com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(this.f64721vc);
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.YoT(), 1);
            if (this.f64722wN.size() != 0) {
                return;
            }
            if (this.f64715GA.hasMessages(2)) {
                YFl(false);
                return;
            }
            com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.f64664Sg = false;
            this.qsH = 0L;
            this.DSW = 0L;
            this.f64714EH.set(0);
            this.rkt.set(0);
        }
        do {
            boolean zYFl = YFl(this.f64721vc, com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.f64664Sg);
            com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(zYFl, this.f64721vc, yFl);
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57564GA(), 1);
            if (!zYFl || (listYFl = this.YFl.YFl(this.f64721vc, -1, null)) == null) {
                NjR();
            } else {
                listYFl.size();
                YFl(listYFl);
            }
            i3++;
            if (!zYFl) {
                return;
            }
        } while (i3 <= 6);
    }

    /* JADX INFO: renamed from: Sg */
    private void m57605Sg(List<YFl> list) {
        this.pDU.addAll(list);
        this.pDU.size();
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt != null && interfaceC6178wNRkt.YoT() != null) {
            f64712lG = interfaceC6178wNRkt.YoT().m57543Sg();
        }
        if (this.pDU.size() >= f64712lG) {
            if (this.f64715GA.hasMessages(11)) {
                this.f64715GA.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.pDU);
            this.pDU.clear();
            YFl((List<YFl>) arrayList, false, "max_size_dispatch");
            m57607nc();
            return;
        }
        if (this.f64722wN.size() != 0) {
            this.pDU.size();
            return;
        }
        YFl(false);
        if (this.f64715GA.hasMessages(11)) {
            this.f64715GA.removeMessages(11);
        }
        if (this.f64715GA.hasMessages(1)) {
            this.f64715GA.removeMessages(1);
        }
        long jYFl = f64713qO;
        if (interfaceC6178wNRkt != null && interfaceC6178wNRkt.YoT() != null) {
            jYFl = interfaceC6178wNRkt.YoT().YFl();
        }
        this.f64715GA.sendEmptyMessageDelayed(11, jYFl);
    }

    /* JADX INFO: renamed from: Sg */
    private void m57606Sg(List<YFl> list, final boolean z2, final long j3) {
        this.YoT.incrementAndGet();
        C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57586lL(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<YFl> it = list.iterator();
            while (it.hasNext()) {
                YFl next = it.next();
                int iMo57531nc = next == null ? 0 : next.mo57531nc();
                if (map.get(Integer.valueOf(iMo57531nc)) == null) {
                    map.put(Integer.valueOf(iMo57531nc), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iMo57531nc))).add(next);
            }
            for (Integer num : map.keySet()) {
                if (num.intValue() == 0 || qsH.DSW().m57659tN() == null || qsH.DSW().m57659tN().get(num) == null) {
                    this.AlY.YFl(list, new InterfaceC6149Sg() { // from class: com.bytedance.sdk.component.vc.YFl.Sg.tN.tN.2
                        @Override // com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6149Sg
                        public void YFl(List<YFl> list2) {
                            try {
                                HandlerThreadC6153tN.this.YoT.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    YFl yFl = list2.get(i3);
                                    if (yFl != null) {
                                        HandlerThreadC6153tN.this.YFl(z2, yFl.YFl(), yFl.m57600Sg(), j3);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    qsH.DSW().m57659tN().get(num).YFl(list, new InterfaceC6149Sg() { // from class: com.bytedance.sdk.component.vc.YFl.Sg.tN.tN.3
                        @Override // com.bytedance.sdk.component.p129vc.YFl.p131Sg.InterfaceC6149Sg
                        public void YFl(List<YFl> list2) {
                            try {
                                HandlerThreadC6153tN.this.YoT.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    YFl yFl = list2.get(i3);
                                    if (yFl != null) {
                                        HandlerThreadC6153tN.this.YFl(z2, yFl.YFl(), yFl.m57600Sg(), j3);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e3) {
            e3.getMessage();
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57588mB(), 1);
            this.YoT.decrementAndGet();
        }
    }

    public static void YFl(int i3) {
        f64712lG = i3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008d A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd A[Catch: all -> 0x0040, DONT_GENERATE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0040, DONT_GENERATE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    private void YFl(int i3, List<YFl> list, long j3) {
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY;
        synchronized (this.f64720tN) {
            if (list != null) {
                try {
                    if (this.f64715GA != null) {
                        com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(i3, list, j3);
                        this.YFl.YFl(i3, list);
                        qsH.DSW().rkt();
                        if (i3 == -2) {
                            com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY2 = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
                            alY2.f64664Sg = false;
                            alY2.f64667tN = true;
                            if (this.f64715GA.hasMessages(3)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.qsH < 15000) {
                                return;
                            }
                            this.qsH = System.currentTimeMillis();
                            if (this.f64715GA.hasMessages(2)) {
                                this.f64715GA.removeMessages(2);
                            }
                            YFl(3, 15000L);
                        } else if (i3 == -1) {
                            alY = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
                            if (alY.f64664Sg || alY.f64667tN) {
                                alY.f64664Sg = false;
                                alY.f64667tN = false;
                                if (this.f64715GA.hasMessages(2)) {
                                    this.f64715GA.removeMessages(2);
                                }
                                if (this.f64715GA.hasMessages(3)) {
                                    this.f64715GA.removeMessages(3);
                                }
                                this.qsH = 0L;
                                this.DSW = 0L;
                                this.f64714EH.set(0);
                                this.rkt.set(0);
                                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57573UI(), 1);
                                m57612tN(2);
                            }
                        } else if (i3 == 0) {
                            com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY3 = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
                            alY3.f64664Sg = false;
                            alY3.f64667tN = true;
                            if (this.f64715GA.hasMessages(3)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.qsH < 15000) {
                                return;
                            }
                            this.qsH = System.currentTimeMillis();
                            if (this.f64715GA.hasMessages(2)) {
                                this.f64715GA.removeMessages(2);
                            }
                            YFl(3, 15000L);
                        } else if (i3 == 200) {
                            alY = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
                            if (alY.f64664Sg) {
                                alY.f64664Sg = false;
                                alY.f64667tN = false;
                                if (this.f64715GA.hasMessages(2)) {
                                    this.f64715GA.removeMessages(2);
                                }
                                if (this.f64715GA.hasMessages(3)) {
                                    this.f64715GA.removeMessages(3);
                                }
                                this.qsH = 0L;
                                this.DSW = 0L;
                                this.f64714EH.set(0);
                                this.rkt.set(0);
                                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57573UI(), 1);
                                m57612tN(2);
                            } else {
                                alY.f64664Sg = false;
                                alY.f64667tN = false;
                                if (this.f64715GA.hasMessages(2)) {
                                    this.f64715GA.removeMessages(2);
                                }
                                if (this.f64715GA.hasMessages(3)) {
                                    this.f64715GA.removeMessages(3);
                                }
                                this.qsH = 0L;
                                this.DSW = 0L;
                                this.f64714EH.set(0);
                                this.rkt.set(0);
                                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57573UI(), 1);
                                m57612tN(2);
                            }
                        } else if (i3 == 509) {
                            com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY4 = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
                            alY4.f64664Sg = true;
                            alY4.f64667tN = false;
                            if (this.f64715GA.hasMessages(2)) {
                                return;
                            }
                            if (System.currentTimeMillis() - this.DSW < 30000) {
                                return;
                            }
                            this.DSW = System.currentTimeMillis();
                            if (this.f64715GA.hasMessages(3)) {
                                this.f64715GA.removeMessages(3);
                            }
                            YFl(2, 30000L);
                        }
                        if (this.f64721vc == 2) {
                            this.f64720tN.notify();
                        }
                        this.f64722wN.size();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void YFl(YFl yFl) {
        this.NjR.set(0);
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
        if (alY.f64664Sg) {
            this.f64721vc = 5;
        } else if (alY.f64667tN) {
            this.f64721vc = 7;
        } else {
            this.f64721vc = 4;
        }
        C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57568Ld(), 1);
        this.YFl.YFl(yFl, this.f64721vc);
        com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.DSW(yFl);
    }

    private void YFl(YFl yFl, int i3) {
        this.NjR.set(0);
        if (i3 == 0) {
            this.f64721vc = ((C6143Sg) yFl).m57530eT();
            if (this.f64721vc != 6) {
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.BPI(), 1);
                m57604Sg(yFl);
                return;
            }
            return;
        }
        C6143Sg c6143Sg = (C6143Sg) yFl;
        if (c6143Sg.m57530eT() == 1) {
            this.f64721vc = 1;
            m57604Sg(yFl);
        } else if (c6143Sg.m57530eT() == 2) {
            DSW();
            this.f64721vc = 2;
            m57604Sg(yFl);
        }
    }

    private void YFl(C6152Sg c6152Sg, List<YFl> list) {
        if (c6152Sg == null || !c6152Sg.YFl) {
            return;
        }
        List<Object> listYFl = C6145Sg.YFl();
        if (list == null || listYFl == null || listYFl.size() == 0) {
            return;
        }
        for (YFl yFl : list) {
            if (yFl.mo57535wN() == 1) {
                com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(yFl);
                com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57673wN(yFl);
                Iterator<Object> it = listYFl.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    private void YFl(String str) {
        if (this.f64715GA.hasMessages(11)) {
            this.f64715GA.removeMessages(11);
        }
        if (this.pDU.size() != 0) {
            ArrayList arrayList = new ArrayList(this.pDU);
            this.pDU.clear();
            YFl((List<YFl>) arrayList, false, "before_".concat(String.valueOf(str)));
            m57607nc();
            arrayList.size();
        }
    }

    private void YFl(List<YFl> list) {
        if (list.size() == 0) {
            NjR();
            return;
        }
        com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(list, this.f64722wN.size());
        if (list.size() > 1 || com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57670tN()) {
            YFl(list, "batchRead");
            return;
        }
        YFl yFl = list.get(0);
        if (yFl != null) {
            if (yFl.mo57535wN() == 1) {
                YFl(list, "highPriority");
                return;
            }
            if (yFl.AlY() == 0 && yFl.mo57535wN() == 2) {
                if (yFl.mo57525Sg() == 3) {
                    YFl(list, "version_v3");
                    return;
                } else {
                    m57605Sg(list);
                    return;
                }
            }
            if (yFl.AlY() == 1) {
                YFl(list, "stats");
            } else if (yFl.AlY() == 3) {
                YFl(list, "adType_v3");
            } else if (yFl.AlY() == 2) {
                YFl(list, "other");
            }
        }
    }

    private void YFl(List<YFl> list, String str) {
        YFl(str);
        YFl(list, false, str);
        m57607nc();
    }

    private void YFl(final List<YFl> list, final boolean z2, final long j3) {
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt != null) {
            Executor executorMo57700wN = interfaceC6178wNRkt.mo57700wN();
            if (list.get(0).mo57535wN() == 1) {
                executorMo57700wN = interfaceC6178wNRkt.AlY();
            }
            if (executorMo57700wN == null) {
                return;
            }
            this.YoT.incrementAndGet();
            executorMo57700wN.execute(new AbstractRunnableC6181wN("csj_log_upload") { // from class: com.bytedance.sdk.component.vc.YFl.Sg.tN.tN.1
                @Override // java.lang.Runnable
                public void run() {
                    HandlerThreadC6153tN handlerThreadC6153tN = HandlerThreadC6153tN.this;
                    handlerThreadC6153tN.YFl((List<YFl>) list, z2, j3, handlerThreadC6153tN.f64721vc);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(List<YFl> list, boolean z2, long j3, int i3) {
        C6152Sg c6152SgYFl;
        try {
            YFl yFl = list.get(0);
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57586lL(), 1);
            if (yFl.AlY() == 0) {
                c6152SgYFl = qsH.m57650wN().YFl(list);
                YFl(c6152SgYFl, list);
                if (c6152SgYFl != null) {
                    com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(list, c6152SgYFl.AlY);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<YFl> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().DSW());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e3) {
                    e3.getMessage();
                }
                c6152SgYFl = qsH.m57650wN().YFl(jSONObject);
            }
            C6152Sg c6152Sg = c6152SgYFl;
            this.YoT.decrementAndGet();
            YFl(z2, c6152Sg, list, j3);
        } catch (Throwable th) {
            th.getMessage();
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57588mB(), 1);
            this.YoT.decrementAndGet();
        }
    }

    private void YFl(List<YFl> list, boolean z2, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl(list, this.f64721vc, str);
        InterfaceC6151tN interfaceC6151tNQsH = qsH.DSW().qsH();
        this.AlY = interfaceC6151tNQsH;
        if (interfaceC6151tNQsH != null) {
            m57606Sg(list, z2, jCurrentTimeMillis);
        } else {
            YFl(list, z2, jCurrentTimeMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2, C6152Sg c6152Sg, List<YFl> list, long j3) {
        if (z2 || c6152Sg == null) {
            return;
        }
        int i3 = c6152Sg.f64708Sg;
        int i4 = -2;
        if (c6152Sg.f64710wN) {
            i3 = -1;
        } else if (i3 < 0) {
            i3 = -2;
        }
        if (i3 == 510 || i3 == 511) {
            i3 = -2;
        }
        if (c6152Sg.YFl || ((i3 < 500 || i3 >= 509) && i3 <= 513)) {
            i4 = i3;
        }
        if (list != null) {
            list.size();
            this.YoT.get();
        }
        YFl(i4, list, j3);
    }

    /* JADX INFO: renamed from: nc */
    private void m57607nc() {
        if (this.f64715GA.hasMessages(11)) {
            NjR();
        } else {
            m57611wN(1);
        }
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl yFl = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY;
        C6172Sg.YFl(yFl.m57571Sg(), 1);
        if (this.f64721vc != 2) {
            return;
        }
        C6172Sg.YFl(yFl.DSW(), 1);
        synchronized (this.f64720tN) {
            try {
                try {
                    long jNanoTime = System.nanoTime();
                    this.f64720tN.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY alY = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl;
                    if (!alY.f64664Sg) {
                        boolean z2 = alY.f64667tN;
                    }
                    if (jNanoTime2 < 5000000000L && 5000000000L - jNanoTime2 >= 50000000) {
                        if (!alY.f64664Sg && !alY.f64667tN) {
                            C6172Sg.YFl(yFl.m57587lu(), 1);
                            m57612tN(2);
                            return;
                        }
                        C6172Sg.YFl(yFl.m57579eT(), 1);
                        return;
                    }
                    C6172Sg.YFl(yFl.m57590nc(), 1);
                } catch (InterruptedException e3) {
                    e3.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean qsH() {
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.f64664Sg) {
            return this.f64721vc == 4 || this.f64721vc == 7 || this.f64721vc == 6 || this.f64721vc == 5 || this.f64721vc == 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    private void m57608tN() {
        AlY();
        C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57565GS(), 1);
        m57612tN(1);
    }

    /* JADX INFO: renamed from: vc */
    private void m57609vc() {
        C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57569Ne(), 1);
        YFl(false);
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.m57550tN();
    }

    /* JADX INFO: renamed from: wN */
    private void m57610wN() {
        while (YFl()) {
            try {
                com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl yFl = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY;
                C6172Sg.YFl(yFl.qsH(), 1);
                YFl yFlPoll = this.f64722wN.poll(this.Wwa, TimeUnit.MILLISECONDS);
                int size = this.f64722wN.size();
                if (yFlPoll instanceof C6143Sg) {
                    YFl(yFlPoll, size);
                } else if (yFlPoll == null) {
                    int iIncrementAndGet = this.NjR.incrementAndGet();
                    C6172Sg.YFl(yFl.m57598zG(), 1);
                    if (AlY(iIncrementAndGet)) {
                        m57609vc();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        this.f64721vc = 1;
                        m57604Sg((YFl) null);
                    }
                } else {
                    YFl(yFlPoll);
                    m57604Sg(yFlPoll);
                }
            } catch (Throwable th) {
                th.getMessage();
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57588mB(), 1);
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m57611wN(int i3) {
        if (YFl()) {
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.YFl(), 1);
            return;
        }
        if (this.f64715GA == null) {
            return;
        }
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl yFl = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY;
        C6172Sg.YFl(yFl.m57593tN(), 1);
        if (this.f64715GA.hasMessages(1)) {
            return;
        }
        if (i3 == 1) {
            C6172Sg.YFl(yFl.m57595vc(), 1);
        } else if (i3 == 2) {
            C6172Sg.YFl(yFl.AlY(), 1);
        } else if (i3 == 3) {
            C6172Sg.YFl(yFl.m57596wN(), 1);
        }
        this.f64715GA.sendEmptyMessage(1);
    }

    public void YFl(int i3, long j3) {
        if (this.f64715GA == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i3;
        if (i3 == 2) {
            this.f64715GA.sendMessageDelayed(messageObtain, ((long) (((this.f64714EH.incrementAndGet() - 1) % 4) + 1)) * j3);
        } else if (i3 == 3) {
            this.f64715GA.sendMessageDelayed(messageObtain, ((long) (((this.rkt.incrementAndGet() - 1) % 4) + 1)) * j3);
        }
    }

    public void YFl(YFl yFl, boolean z2) {
        if (yFl == null) {
            return;
        }
        yFl.AlY();
        if (!z2) {
            this.f64722wN.add(yFl);
            m57611wN(2);
        } else if (this.f64715GA != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(yFl);
            YFl((List<YFl>) arrayList, true, "ignore_result_dispatch");
        }
    }

    public void YFl(boolean z2) {
        this.f64717Sg = z2;
    }

    public boolean YFl() {
        return this.f64717Sg;
    }

    public boolean YFl(int i3, boolean z2) {
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || !interfaceC6178wNRkt.YFl(qsH.DSW().m57661vc())) {
            return false;
        }
        return this.YFl.YFl(i3, z2);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i3 = message.what;
        try {
            if (i3 == 1) {
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.NjR(), 1);
                m57602Sg();
                YFl(true);
                m57610wN();
            } else {
                if (i3 != 2 && i3 != 3) {
                    if (i3 == 11) {
                        ArrayList arrayList = new ArrayList(this.pDU);
                        this.pDU.clear();
                        YFl((List<YFl>) arrayList, false, "timeout_dispatch");
                        m57607nc();
                    }
                    return true;
                }
                m57608tN();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.f64715GA = new Handler(getLooper(), this);
        com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.YFl(this.f64715GA);
        this.f64715GA.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: tN */
    public void m57612tN(int i3) {
        try {
            boolean zYFl = YFl(i3, com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.YFl.f64664Sg);
            if (i3 == 6 || zYFl) {
                C6143Sg c6143Sg = new C6143Sg();
                c6143Sg.m57527Sg(i3);
                this.f64722wN.add(c6143Sg);
                m57611wN(3);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
