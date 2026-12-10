package com.mbridge.msdk.p234d;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16385i;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p252db.C16327e;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16335m;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.reward.adapter.C17047c;
import com.mbridge.msdk.reward.adapter.InterfaceC17045a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.d.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C16206a {

    /* JADX INFO: renamed from: a */
    private long f122089a;

    /* JADX INFO: renamed from: b */
    private boolean f122090b;

    /* JADX INFO: renamed from: c */
    private LinkedList<C16385i> f122091c;

    /* JADX INFO: renamed from: d */
    private LinkedList<C16385i> f122092d;

    /* JADX INFO: renamed from: e */
    private int f122093e;

    /* JADX INFO: renamed from: f */
    private int f122094f;

    /* JADX INFO: renamed from: g */
    private C16327e f122095g;

    /* JADX INFO: renamed from: h */
    private C17517a f122096h;

    /* JADX INFO: renamed from: i */
    private C16335m f122097i;

    /* JADX INFO: renamed from: j */
    private C16329g f122098j;

    /* JADX INFO: renamed from: k */
    private Handler f122099k;

    /* JADX INFO: renamed from: com.mbridge.msdk.d.a$a */
    /* JADX INFO: loaded from: classes8.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        static C16206a f122103a = new C16206a();
    }

    private C16206a() {
        this.f122090b = false;
        this.f122091c = new LinkedList<>();
        this.f122092d = new LinkedList<>();
        this.f122093e = 0;
        this.f122094f = 0;
        this.f122099k = new Handler() { // from class: com.mbridge.msdk.d.a.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                synchronized (C16206a.this) {
                    try {
                        int i3 = message.what;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                C16206a.m111702c(C16206a.this);
                            }
                        } else {
                            if (C16206a.this.f122090b) {
                                return;
                            }
                            C16206a c16206a = C16206a.this;
                            C16206a.m111697a(c16206a, c16206a.f122089a);
                            sendMessageDelayed(obtainMessage(1), C16206a.this.f122089a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111697a(C16206a c16206a, long j3) {
        LinkedList<C16385i> linkedList = c16206a.f122091c;
        if (linkedList == null || linkedList.size() <= 0 || c16206a.f122093e == 0 || c16206a.f122091c.size() <= c16206a.f122093e) {
            LinkedList<C16385i> linkedList2 = c16206a.f122092d;
            if (linkedList2 == null || linkedList2.size() <= 0 || c16206a.f122094f == 0 || c16206a.f122092d.size() == c16206a.f122094f) {
                c16206a.f122094f = 0;
                c16206a.f122093e = 0;
                Handler handler = c16206a.f122099k;
                handler.sendMessage(handler.obtainMessage(2));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111698a(String str, String str2, boolean z2) {
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            if (contextM111984c == null) {
                return;
            }
            final C17047c c17047c = new C17047c(contextM111984c, str, str2);
            c17047c.m114365b(z2);
            c17047c.m114354a(new InterfaceC17045a() { // from class: com.mbridge.msdk.d.a.2
                @Override // com.mbridge.msdk.reward.adapter.InterfaceC17045a
                /* JADX INFO: renamed from: a */
                public final void mo111707a(String str3, C16456c c16456c) {
                    C16206a.this.f122099k.sendMessage(C16206a.this.f122099k.obtainMessage(2));
                    c17047c.m114354a((InterfaceC17045a) null);
                }

                @Override // com.mbridge.msdk.reward.adapter.InterfaceC17045a
                /* JADX INFO: renamed from: a */
                public final void mo111708a(List<CampaignEx> list, C16309b c16309b, C16456c c16456c) {
                    C16206a.this.f122099k.sendMessage(C16206a.this.f122099k.obtainMessage(2));
                    c17047c.m114354a((InterfaceC17045a) null);
                }

                @Override // com.mbridge.msdk.reward.adapter.InterfaceC17045a
                /* JADX INFO: renamed from: a */
                public final void mo111709a(List<CampaignEx> list, C16456c c16456c) {
                }
            });
            C16456c c16456c = new C16456c();
            c16456c.m112698c(SameMD5.getMD5(C16494ak.m113061d()));
            c16456c.m112702d(str2);
            if (z2) {
                c16456c.m112692b(287);
            } else {
                c16456c.m112692b(94);
            }
            c16456c.m112716i("0");
            c16456c.m112693b("1");
            c17047c.m114352a(1, 8000, false, c16456c);
        } catch (Exception e3) {
            C16489af.m112968b("LoopTimer", e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m111700a(C16385i c16385i) {
        boolean z2 = false;
        if (c16385i == null || TextUtils.isEmpty(c16385i.m112342b())) {
            return false;
        }
        String strM112342b = c16385i.m112342b();
        try {
            if (this.f122095g != null) {
                C17517a c17517a = this.f122096h;
                int iM112144a = this.f122095g.m112144a(strM112342b, c17517a != null ? c17517a.m115774f() : 0L);
                if (iM112144a != -1) {
                    if (iM112144a != 1) {
                    }
                } else if (!TextUtils.isEmpty(strM112342b)) {
                    LinkedList<C16385i> linkedList = this.f122091c;
                    if (linkedList == null || !linkedList.contains(strM112342b)) {
                        LinkedList<C16385i> linkedList2 = this.f122092d;
                        if (linkedList2 != null && linkedList2.contains(strM112342b)) {
                            this.f122092d.remove(strM112342b);
                        }
                    } else {
                        this.f122091c.remove(strM112342b);
                    }
                    C16335m c16335m = this.f122097i;
                    if (c16335m != null) {
                        c16335m.m112221a(strM112342b);
                    }
                }
                try {
                    Handler handler = this.f122099k;
                    handler.sendMessage(handler.obtainMessage(2));
                    return false;
                } catch (Throwable th) {
                    th = th;
                    C16489af.m112968b("LoopTimer", th.getMessage(), th);
                    return z2;
                }
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m111702c(C16206a c16206a) {
        try {
            LinkedList<C16385i> linkedList = c16206a.f122091c;
            if (linkedList == null || linkedList.size() <= 0 || c16206a.f122093e >= c16206a.f122091c.size()) {
                LinkedList<C16385i> linkedList2 = c16206a.f122092d;
                if (linkedList2 != null && linkedList2.size() > 0 && c16206a.f122094f < c16206a.f122092d.size()) {
                    C16385i c16385i = c16206a.f122092d.get(c16206a.f122094f);
                    c16206a.f122094f++;
                    if (c16206a.m111700a(c16385i)) {
                        c16206a.m111698a(c16385i.m112341a(), c16385i.m112342b(), true);
                    }
                }
            } else {
                C16385i c16385i2 = c16206a.f122091c.get(c16206a.f122093e);
                c16206a.f122093e++;
                if (c16206a.m111700a(c16385i2)) {
                    c16206a.m111698a(c16385i2.m112341a(), c16385i2.m112342b(), false);
                }
            }
        } catch (Throwable th) {
            C16489af.m112968b("LoopTimer", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111704a(long j3) {
        if (this.f122098j == null) {
            this.f122098j = C16329g.m112189a(C16315c.m112030m().m111984c());
        }
        if (this.f122097i == null) {
            this.f122097i = C16335m.m112219a(this.f122098j);
        }
        List<C16385i> listM112220a = this.f122097i.m112220a(287);
        if (listM112220a != null) {
            this.f122092d.addAll(listM112220a);
            for (C16385i c16385i : listM112220a) {
                m111706b(c16385i.m112341a(), c16385i.m112342b());
            }
        }
        List<C16385i> listM112220a2 = this.f122097i.m112220a(94);
        if (listM112220a2 != null) {
            this.f122091c.addAll(listM112220a2);
            for (C16385i c16385i2 : listM112220a2) {
                m111705a(c16385i2.m112341a(), c16385i2.m112342b());
            }
        }
        if (this.f122095g == null) {
            this.f122095g = C16327e.m112141a(this.f122098j);
        }
        if (this.f122096h == null) {
            this.f122096h = C17518b.m115780a().m115791b();
        }
        this.f122089a = j3;
        this.f122090b = false;
        Handler handler = this.f122099k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.f122089a);
    }

    /* JADX INFO: renamed from: a */
    public final void m111705a(String str, String str2) {
        if (this.f122091c.contains(str2)) {
            return;
        }
        this.f122091c.add(new C16385i(str, str2, 94));
        C16335m c16335m = this.f122097i;
        if (c16335m != null) {
            c16335m.m112222a(str, str2, 94);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m111706b(String str, String str2) {
        if (this.f122092d.contains(str2)) {
            return;
        }
        this.f122092d.add(new C16385i(str, str2, 287));
        C16335m c16335m = this.f122097i;
        if (c16335m != null) {
            c16335m.m112222a(str, str2, 287);
        }
    }
}
