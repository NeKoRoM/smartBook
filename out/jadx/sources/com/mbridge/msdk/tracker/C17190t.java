package com.mbridge.msdk.tracker;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.json.C14170v8;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.t */
/* JADX INFO: loaded from: classes3.dex */
public class C17190t {

    /* JADX INFO: renamed from: d */
    private static volatile C17190t f125729d;

    /* JADX INFO: renamed from: b */
    private C17138m f125731b;

    /* JADX INFO: renamed from: c */
    private C17193w f125732c;

    /* JADX INFO: renamed from: e */
    private volatile boolean f125733e = false;

    /* JADX INFO: renamed from: f */
    private int f125734f = 30000;

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f125735g = new HashMap<>();

    /* JADX INFO: renamed from: a */
    Handler f125730a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.tracker.t.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                C17190t.this.m114842c();
                C17190t.this.f125730a.removeMessages(1);
                C17190t.this.m114839d();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    };

    private C17190t() {
    }

    /* JADX INFO: renamed from: a */
    public static C17190t m114837a() {
        if (f125729d == null) {
            synchronized (C17190t.class) {
                try {
                    if (f125729d == null) {
                        f125729d = new C17190t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f125729d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m114839d() {
        try {
            this.f125730a.sendEmptyMessageDelayed(1, this.f125734f);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114840a(Context context, C17193w c17193w, int i3, JSONObject jSONObject) {
        this.f125732c = c17193w;
        this.f125734f = i3;
        C17138m c17138mM114634a = C17138m.m114634a("monitor", context, c17193w);
        this.f125731b = c17138mM114634a;
        if (c17138mM114634a != null) {
            c17138mM114634a.m114641a(jSONObject);
            this.f125731b.m114639a();
        }
        m114841b();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m114841b() {
        if (this.f125733e) {
            return;
        }
        this.f125733e = true;
        m114839d();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0008, B:7:0x000d, B:9:0x001b, B:12:0x002e, B:15:0x003a, B:20:0x005a, B:25:0x00a6, B:22:0x0072), top: B:29:0x0008, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x005a, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public final void m114842c() {
        C17138m[] c17138mArrM114638d = C17138m.m114638d();
        if (c17138mArrM114638d.length == 0) {
            return;
        }
        try {
            for (C17138m c17138m : c17138mArrM114638d) {
                String strM114644c = c17138m.m114644c();
                if (!"monitor".equals(strM114644c)) {
                    String strM114643b = c17138m.m114643b();
                    long[] jArrM114648h = c17138m.m114648h();
                    long j3 = jArrM114648h[1];
                    if (j3 != 0) {
                        long j4 = jArrM114648h[0];
                        if (this.f125735g.containsKey(strM114644c)) {
                            if (!(j4 + "").equals(this.f125735g.get(strM114644c))) {
                                this.f125735g.put(strM114644c, j4 + "");
                                if (this.f125731b != null) {
                                    try {
                                        C17130e c17130e = new C17130e("event_lib_monitor");
                                        c17130e.m114575b(1);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put(C14170v8.h.f104159W, "m_report_rate");
                                        jSONObject.put("task_name", strM114644c);
                                        jSONObject.put("task_count", j3);
                                        jSONObject.put("task_session_id", strM114643b);
                                        jSONObject.put("task_ts", j4);
                                        c17130e.m114572a(jSONObject);
                                        this.f125731b.m114640a(c17130e);
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            }
                        } else {
                            this.f125735g.put(strM114644c, j4 + "");
                            if (this.f125731b != null) {
                                C17130e c17130e2 = new C17130e("event_lib_monitor");
                                c17130e2.m114575b(1);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(C14170v8.h.f104159W, "m_report_rate");
                                jSONObject2.put("task_name", strM114644c);
                                jSONObject2.put("task_count", j3);
                                jSONObject2.put("task_session_id", strM114643b);
                                jSONObject2.put("task_ts", j4);
                                c17130e2.m114572a(jSONObject2);
                                this.f125731b.m114640a(c17130e2);
                            }
                        }
                    }
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
