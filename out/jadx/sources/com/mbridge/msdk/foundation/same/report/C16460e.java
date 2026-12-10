package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.p252db.BatchReportDao;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p272e.AbstractC16462b;
import com.mbridge.msdk.foundation.same.report.p272e.C16461a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.p229c.C16168a;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.tracker.C17130e;
import com.mbridge.msdk.tracker.C17138m;
import com.mbridge.msdk.tracker.C17185o;
import com.mbridge.msdk.tracker.C17193w;
import com.mbridge.msdk.tracker.network.toolbox.C17172h;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C16460e {

    /* JADX INFO: renamed from: a */
    private static final String f123408a = "e";

    /* JADX INFO: renamed from: b */
    private static String f123409b = "roas";

    /* JADX INFO: renamed from: c */
    private static volatile C16460e f123410c;

    /* JADX INFO: renamed from: d */
    private AtomicInteger f123411d;

    /* JADX INFO: renamed from: e */
    private BatchReportDao f123412e;

    /* JADX INFO: renamed from: f */
    private int f123413f;

    /* JADX INFO: renamed from: g */
    private long f123414g;

    /* JADX INFO: renamed from: h */
    private String f123415h;

    /* JADX INFO: renamed from: i */
    private volatile int f123416i;

    /* JADX INFO: renamed from: j */
    private boolean f123417j;

    /* JADX INFO: renamed from: k */
    private Executor f123418k = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: l */
    private Handler f123419l;

    /* JADX INFO: renamed from: m */
    private Stack<Long> f123420m;

    /* JADX INFO: renamed from: n */
    private C17138m f123421n;

    private C16460e() {
        C16168a c16168aM111373q;
        this.f123413f = 1;
        this.f123414g = 0L;
        this.f123415h = C16431d.m112589f().f123241F;
        this.f123416i = 0;
        this.f123417j = false;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b != null && (c16168aM111373q = c16180gM111490b.m111373q()) != null) {
            this.f123413f = c16168aM111373q.m111249a();
            this.f123414g = ((long) c16168aM111373q.m111251c()) * 1000;
            this.f123415h = C16431d.m112589f().f123241F;
            this.f123416i = c16168aM111373q.m111250b();
            boolean z2 = c16168aM111373q.m111252d() == 1;
            this.f123417j = z2;
            if (z2 && this.f123416i != 1) {
                int iM112987a = C16491ah.m112977a().m112987a("bcp", "type", C16491ah.m112977a().m112986a("t_r_t", 1));
                if (iM112987a != 0 && iM112987a != 1) {
                    iM112987a = 0;
                }
                this.f123421n = C17138m.m114634a(f123409b, C16315c.m112030m().m111984c(), new C17193w.a().m114859a(new C16452d()).m114861a(new C16470m()).m114858a(iM112987a, iM112987a == 1 ? new C17185o(new C16469l((byte) 2), C16431d.m112589f().f123278k, C16431d.m112589f().f123282o) : new C17185o(new C17172h(), C16431d.m112589f().f123241F, 0)).m114866e(C16491ah.m112977a().m112986a("t_m_e_t", 604800000)).m114857a(C16491ah.m112977a().m112986a("t_m_e_s", 50)).m114865d(C16491ah.m112977a().m112986a("t_m_r_c", 50)).m114863b(C16491ah.m112977a().m112986a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).m114864c(C16491ah.m112977a().m112986a("t_m_r_t_s", 1)).m114862a());
                JSONObject jSONObjectM112668a = C16450c.m112668a();
                try {
                    jSONObjectM112668a.put(CommonUrlParts.DEVICE_TYPE, C16485ab.m112935w(C16315c.m112030m().m111984c()) ? "pad" : "phone");
                    if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
                        jSONObjectM112668a.put(C16436e.f123302g, C16485ab.m112916n());
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                this.f123421n.m114641a(jSONObjectM112668a);
                this.f123421n.m114639a();
            }
        }
        C16489af.m112964a(f123408a, "初始化批量上报： " + this.f123415h + " " + this.f123413f + " " + this.f123414g + " " + this.f123416i);
        this.f123411d = new AtomicInteger(0);
        this.f123420m = new Stack<>();
        this.f123412e = BatchReportDao.getInstance(C16315c.m112030m().m111984c());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.f123419l = new Handler(handlerThread.getLooper()) { // from class: com.mbridge.msdk.foundation.same.report.e.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i3 = message.what;
                if (i3 == 1) {
                    Bundle data = message.getData();
                    if (C16460e.this.f123419l == null || C16460e.this.f123412e == null || data == null) {
                        return;
                    }
                    C16460e.this.f123419l.removeMessages(2);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList<BatchReportMessage> batchReportMessages = C16460e.this.f123412e.getBatchReportMessages(jCurrentTimeMillis, 2);
                    C16460e.m112778a(C16460e.this, batchReportMessages, jCurrentTimeMillis);
                    C16460e.this.f123411d.set(0);
                    String str = C16460e.f123408a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("超时上报触发了，需要上报的数据： ");
                    sb.append(batchReportMessages != null ? batchReportMessages.size() : 0);
                    C16489af.m112964a(str, sb.toString());
                    return;
                }
                if (i3 == 2) {
                    Bundle data2 = message.getData();
                    if (C16460e.this.f123419l == null || C16460e.this.f123412e == null || data2 == null) {
                        return;
                    }
                    C16460e.this.f123419l.removeMessages(1);
                    long j3 = data2.getLong("last_report_time");
                    ArrayList<BatchReportMessage> batchReportMessages2 = C16460e.this.f123412e.getBatchReportMessages(j3, 2);
                    C16460e.m112778a(C16460e.this, batchReportMessages2, j3);
                    String str2 = C16460e.f123408a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("队列上报触发了，需要上报的数据： ");
                    sb2.append(batchReportMessages2 != null ? batchReportMessages2.size() : 0);
                    C16489af.m112964a(str2, sb2.toString());
                    return;
                }
                if (i3 == 3) {
                    Bundle data3 = message.getData();
                    if (data3 != null) {
                        C16460e.m112781b(C16460e.this, data3.getParcelableArrayList("report_message"), data3.getLong("last_report_time"));
                        return;
                    }
                    return;
                }
                if (i3 != 4) {
                    return;
                }
                Bundle data4 = message.getData();
                if (C16460e.this.f123419l == null || C16460e.this.f123412e == null || data4 == null || !C16460e.this.f123417j) {
                    return;
                }
                C16460e.this.f123419l.removeMessages(4);
                ArrayList<BatchReportMessage> batchReportMessages3 = C16460e.this.f123412e.getBatchReportMessages(System.currentTimeMillis(), 2);
                if (batchReportMessages3 != null && batchReportMessages3.size() > 0) {
                    for (int i4 = 0; i4 < batchReportMessages3.size(); i4++) {
                        BatchReportMessage batchReportMessage = batchReportMessages3.get(i4);
                        C16460e.m112777a(C16460e.this, batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                    }
                }
                String str3 = C16460e.f123408a;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("切换上报lib，需要上报的数据： ");
                sb3.append(batchReportMessages3 != null ? batchReportMessages3.size() : 0);
                C16489af.m112964a(str3, sb3.toString());
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C16460e m112773a() {
        try {
            if (f123410c == null) {
                f123410c = new C16460e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f123410c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m112774a(int i3, String str) {
        C16458e c16458e = new C16458e();
        c16458e.m112758a("state", Integer.valueOf(i3));
        if (i3 == 2) {
            c16458e.m112758a("reason", str);
        }
        C16456c c16456c = new C16456c();
        c16456c.m112686a("m_ad_rev_s_s", c16458e);
        C16457d.m112733a().m112743a("m_ad_rev_s_s", c16456c);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112776a(C16460e c16460e, String str) {
        c16460e.f123412e.addReportMessage(str, 2);
        Handler handler = c16460e.f123419l;
        if (handler != null && !handler.hasMessages(1)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            c16460e.f123419l.sendMessageDelayed(messageObtain, c16460e.f123414g);
        }
        if (c16460e.f123411d.incrementAndGet() < c16460e.f123413f || c16460e.f123419l == null) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putLong("last_report_time", System.currentTimeMillis());
        messageObtain2.setData(bundle);
        messageObtain2.what = 2;
        c16460e.f123419l.sendMessage(messageObtain2);
        c16460e.f123411d.set(0);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112777a(C16460e c16460e, String str, long j3) {
        if (c16460e.f123421n != null) {
            C17130e c17130e = new C17130e("roas");
            c17130e.m114573a(true);
            if (j3 != 0) {
                c17130e.m114569a(j3);
            }
            c17130e.m114575b(1);
            try {
                c17130e.m114572a(c16460e.m112780b(str));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            c16460e.f123421n.m114640a(c17130e);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112778a(C16460e c16460e, ArrayList arrayList, long j3) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j3);
        messageObtain.setData(bundle);
        messageObtain.what = 3;
        c16460e.f123419l.sendMessage(messageObtain);
    }

    /* JADX INFO: renamed from: b */
    private JSONObject m112780b(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split(C14170v8.i.f104244c)) {
                String[] strArrSplit = str2.split(C14170v8.i.f104242b);
                if (strArrSplit.length == 2) {
                    jSONObject.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m112781b(C16460e c16460e, final ArrayList arrayList, final long j3) {
        if (arrayList == null || arrayList.size() <= 0) {
            C16489af.m112964a(f123408a, "需要上报的数据条数： 0");
            return;
        }
        C16489af.m112964a(f123408a, "需要上报的数据条数： " + arrayList.size());
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c == null) {
            return;
        }
        C16436e c16436eM112812a = C16466i.m112812a(contextM111984c);
        c16436eM112812a.m112603a("app_id", C16315c.m112030m().m111997k());
        c16436eM112812a.m112603a("m_sdk", "msdk");
        c16436eM112812a.m112603a("lqswt", String.valueOf(1));
        c16436eM112812a.m112603a(CommonUrlParts.DEVICE_TYPE, C16485ab.m112935w(contextM111984c) ? "pad" : "phone");
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
            c16436eM112812a.m112603a(C16436e.f123302g, C16485ab.m112916n());
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                BatchReportMessage batchReportMessage = (BatchReportMessage) arrayList.get(i3);
                if (batchReportMessage != null) {
                    sb.append(batchReportMessage.getReportMessage() + "&ts=" + batchReportMessage.getTimestamp());
                    if (i3 >= 0 && i3 < size - 1) {
                        sb.append("\n");
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b(f123408a, th.getMessage());
            }
        }
        try {
            String strEncode = URLEncoder.encode(sb.toString(), C13832nb.f102272N);
            c16436eM112812a.m112603a("data", strEncode);
            C16489af.m112964a(f123408a, "需要批量上报的数据： " + strEncode);
            C16461a c16461a = new C16461a(C16315c.m112030m().m111984c());
            c16460e.m112774a(0, "");
            c16461a.post(0, c16460e.f123415h, c16436eM112812a, new AbstractC16462b() { // from class: com.mbridge.msdk.foundation.same.report.e.2
                @Override // com.mbridge.msdk.foundation.same.report.p272e.AbstractC16462b
                /* JADX INFO: renamed from: a */
                public final void mo112789a(String str) {
                    C16489af.m112964a(C16460e.f123408a, "批量上报成功");
                    C16460e.this.m112774a(1, "");
                    try {
                        if (C16460e.this.f123412e != null) {
                            C16460e.this.f123412e.deleteBatchReportMessagesByTimestamp(j3);
                        }
                    } catch (Exception e3) {
                        C16489af.m112967b(C16460e.f123408a, e3.getMessage());
                    }
                    synchronized (C16460e.this.f123420m) {
                        C16460e.this.f123420m.clear();
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.report.p272e.AbstractC16462b
                /* JADX INFO: renamed from: b */
                public final void mo112790b(String str) {
                    Stack stack;
                    C16489af.m112964a(C16460e.f123408a, "批量上报失败： " + str);
                    C16460e.this.m112774a(2, str);
                    synchronized (C16460e.this.f123420m) {
                        try {
                            C16460e.this.f123420m.add(Long.valueOf(j3));
                            if (C16460e.this.f123412e != null) {
                                C16460e.this.f123412e.updateMessagesReportState(arrayList);
                            }
                            if (C16460e.this.f123420m.size() >= 5) {
                                C16489af.m112964a(C16460e.f123408a, "批量上报失败，上报失败的数据超过阈值");
                                try {
                                    try {
                                        C16460e.this.f123420m.pop();
                                        long jLongValue = ((Long) C16460e.this.f123420m.pop()).longValue();
                                        C16460e.this.f123420m.clear();
                                        if (C16460e.this.f123412e != null) {
                                            C16460e.this.f123412e.deleteBatchReportMessagesByTimestamp(jLongValue);
                                        }
                                        stack = C16460e.this.f123420m;
                                    } catch (Throwable th2) {
                                        C16460e.this.f123420m.clear();
                                        throw th2;
                                    }
                                } catch (Exception e3) {
                                    C16489af.m112967b(C16460e.f123408a, e3.getMessage());
                                    stack = C16460e.this.f123420m;
                                }
                                stack.clear();
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }, "roas", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        } catch (Exception e3) {
            C16489af.m112967b(f123408a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112787a(final String str) {
        try {
            if (this.f123416i == 1) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.e.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (C16460e.this.f123412e == null) {
                        return;
                    }
                    C16489af.m112964a(C16460e.f123408a, "接收到上报数据： " + str);
                    if (!C16460e.this.f123417j) {
                        if (C16460e.this.f123416i != 1) {
                            C16460e.m112776a(C16460e.this, str);
                        }
                    } else {
                        C16460e.m112777a(C16460e.this, str, 0L);
                        if (((Integer) C16497an.m113093a(C16315c.m112030m().m111984c(), "roas_use_event", 0)).intValue() == 0) {
                            C16497an.m113094b(C16315c.m112030m().m111984c(), "roas_use_event", 1);
                            C16460e.this.f123419l.sendEmptyMessage(4);
                        }
                    }
                }
            };
            C16316d.m112031a();
            Executor executor = this.f123418k;
            if (executor != null) {
                executor.execute(runnable);
            } else {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112788b() {
        Handler handler = this.f123419l;
        if (handler == null || handler.hasMessages(1) || this.f123416i == 1 || this.f123417j) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        this.f123419l.sendMessageDelayed(messageObtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }
}
