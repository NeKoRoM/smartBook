package com.mbridge.msdk.click.p232a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.json.C14170v8;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16463f;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.click.a.a */
/* JADX INFO: loaded from: classes9.dex */
public final class C16186a {

    /* JADX INFO: renamed from: a */
    public static String f121937a = "mtg_retry_report=1";

    /* JADX INFO: renamed from: b */
    public static int f121938b = 10000;

    /* JADX INFO: renamed from: c */
    public static int f121939c = 3;

    /* JADX INFO: renamed from: d */
    public static int f121940d = 50;

    /* JADX INFO: renamed from: e */
    public static int f121941e = 600000;

    /* JADX INFO: renamed from: f */
    public static int f121942f = 0;

    /* JADX INFO: renamed from: g */
    public static int f121943g = 1;

    /* JADX INFO: renamed from: h */
    public static int f121944h = 2;

    /* JADX INFO: renamed from: i */
    public static int f121945i = 3;

    /* JADX INFO: renamed from: j */
    public static int f121946j = 4;

    /* JADX INFO: renamed from: k */
    public static int f121947k = 5;

    /* JADX INFO: renamed from: l */
    private static String f121948l = "RetryReportControl";

    /* JADX INFO: renamed from: o */
    private static int f121949o;

    /* JADX INFO: renamed from: p */
    private static int f121950p;

    /* JADX INFO: renamed from: m */
    private ConcurrentHashMap<String, C16187b> f121951m;

    /* JADX INFO: renamed from: n */
    private C16188c f121952n;

    /* JADX INFO: renamed from: q */
    private BroadcastReceiver f121953q;

    /* JADX INFO: renamed from: r */
    private final Handler f121954r;

    /* JADX INFO: renamed from: com.mbridge.msdk.click.a.a$a */
    /* JADX INFO: loaded from: classes.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static C16186a f121956a = new C16186a();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.click.a.a$b */
    private static class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i3 = message.what;
            if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                C16186a.m111566a(C16186a.m111564a());
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    C16186a.m111564a().m111570a((String) obj, C16187b.f121957a);
                }
            }
        }
    }

    private C16186a() {
        this.f121951m = new ConcurrentHashMap<>();
        this.f121952n = new C16188c(f121940d);
        this.f121954r = new b(Looper.getMainLooper());
        C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
        f121939c = c16180gM111485a.m111310ag();
        f121938b = c16180gM111485a.m111312ai() * 1000;
        f121941e = c16180gM111485a.m111313aj() * 1000;
        f121949o = c16180gM111485a.m111309af();
        f121950p = c16180gM111485a.m111311ah();
        try {
            if (this.f121953q == null) {
                this.f121953q = new BroadcastReceiver() { // from class: com.mbridge.msdk.click.a.a.1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                            C16186a.this.f121954r.sendEmptyMessage(2);
                        }
                    }
                };
                Context contextM111984c = C16315c.m112030m().m111984c();
                if (contextM111984c != null) {
                    contextM111984c.registerReceiver(this.f121953q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16186a m111564a() {
        return a.f121956a;
    }

    /* JADX INFO: renamed from: a */
    private static void m111565a(Context context, String str, String str2, String str3, String str4, int i3) {
        C16463f.m112791a().m112792a(context, str, str2, str3, str4, i3);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111566a(C16186a c16186a) {
        C16188c c16188c = c16186a.f121952n;
        if (c16188c != null) {
            Iterator<String> it = c16188c.m111595a().iterator();
            while (it.hasNext()) {
                c16186a.m111570a(it.next(), C16187b.f121958b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111568a(C16187b c16187b) {
        String str;
        String requestIdNotice;
        try {
            CampaignEx campaignExM111588f = c16187b.m111588f();
            if (campaignExM111588f != null) {
                String requestId = campaignExM111588f.getRequestId();
                requestIdNotice = campaignExM111588f.getRequestIdNotice();
                str = requestId;
            } else {
                str = "";
                requestIdNotice = str;
            }
            m111565a(C16315c.m112030m().m111984c(), c16187b.m111591i().toString(), c16187b.m111589g(), str, requestIdNotice, c16187b.m111586d());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111569a(String str) {
        Message messageObtainMessage = this.f121954r.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = str;
        this.f121954r.sendMessageDelayed(messageObtainMessage, f121938b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m111570a(String str, int i3) {
        String str2;
        C16188c c16188c = this.f121952n;
        if (c16188c != null) {
            C16187b c16187bM111594a = c16188c.m111594a(str);
            this.f121952n.m111597b(str);
            if (c16187bM111594a == null) {
                C16187b c16187b = this.f121951m.get(str);
                if (c16187b == null || System.currentTimeMillis() > c16187b.m111592j() + ((long) f121941e) || c16187b.m111590h() >= f121939c || i3 == C16187b.f121958b) {
                    return;
                }
                m111569a(str);
                return;
            }
            if (System.currentTimeMillis() > c16187bM111594a.m111592j() + ((long) f121941e)) {
                if (i3 != C16187b.f121958b) {
                    m111568a(c16187bM111594a);
                    return;
                }
                return;
            }
            c16187bM111594a.m111576a(i3);
            this.f121951m.put(str, c16187bM111594a);
            if (C16500aq.m113100c(str) == 0) {
                str2 = str + "?" + f121937a;
            } else {
                str2 = str + C14170v8.i.f104244c + f121937a;
            }
            C16185a.m111528a(C16315c.m112030m().m111984c(), c16187bM111594a.m111588f(), c16187bM111594a.m111587e(), str2, c16187bM111594a.m111580a(), c16187bM111594a.m111584b(), c16187bM111594a.m111586d());
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m111571a(int i3) {
        return i3 == f121946j || i3 == f121945i;
    }

    /* JADX INFO: renamed from: b */
    private boolean m111573b(int i3) {
        return i3 == f121943g || i3 == f121944h;
    }

    /* JADX INFO: renamed from: a */
    public final void m111574a(String str, String str2, CampaignEx campaignEx, String str3, boolean z2, boolean z3, int i3) {
        if ((m111571a(i3) || m111573b(i3) || i3 == f121947k) && !TextUtils.isEmpty(str)) {
            String strReplace = str.replace("?" + f121937a, "").replace(C14170v8.i.f104244c + f121937a, "");
            if (this.f121951m == null) {
                this.f121951m = new ConcurrentHashMap<>();
            }
            C16187b c16187bRemove = this.f121951m.remove(strReplace);
            if (c16187bRemove == null) {
                c16187bRemove = new C16187b(str, str2);
                c16187bRemove.m111581b(i3);
                c16187bRemove.m111579a(z2);
                c16187bRemove.m111583b(z3);
                c16187bRemove.m111577a(campaignEx);
                c16187bRemove.m111578a(str3);
            } else if (c16187bRemove.m111585c() != C16187b.f121958b) {
                c16187bRemove.m111582b(str2);
            }
            if ((!m111571a(i3) || f121949o == 0) && ((!m111573b(i3) || f121950p == 0) && i3 != f121947k)) {
                m111568a(c16187bRemove);
                return;
            }
            if (System.currentTimeMillis() >= c16187bRemove.m111592j() + ((long) f121941e)) {
                if (c16187bRemove.m111585c() == C16187b.f121957a) {
                    m111568a(c16187bRemove);
                    return;
                }
                return;
            }
            if (this.f121952n == null) {
                this.f121952n = new C16188c(f121940d);
            }
            this.f121952n.m111596a(strReplace, c16187bRemove);
            if (c16187bRemove.m111585c() == C16187b.f121957a) {
                if (c16187bRemove.m111590h() <= f121939c) {
                    m111569a(strReplace);
                } else {
                    m111568a(c16187bRemove);
                }
            }
        }
    }
}
