package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.my.target.w7 */
/* JADX INFO: loaded from: classes3.dex */
public class C18091w7 {

    /* JADX INFO: renamed from: a */
    public boolean f129408a;

    /* JADX INFO: renamed from: b */
    public C18009r7 f129409b;

    /* JADX INFO: renamed from: c */
    public Set f129410c;

    /* JADX INFO: renamed from: d */
    public C17762da f129411d;

    /* JADX INFO: renamed from: e */
    public Context f129412e;

    /* JADX INFO: renamed from: f */
    public String f129413f;

    /* JADX INFO: renamed from: g */
    public a f129414g;

    /* JADX INFO: renamed from: h */
    public float f129415h;

    /* JADX INFO: renamed from: i */
    public boolean f129416i;

    /* JADX INFO: renamed from: com.my.target.w7$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116473a();
    }

    public C18091w7(C17757d5 c17757d5, C18009r7 c18009r7, Context context) {
        this.f129416i = true;
        this.f129409b = c18009r7;
        if (context != null) {
            this.f129412e = context.getApplicationContext();
        }
        if (c17757d5 == null) {
            return;
        }
        this.f129411d = c17757d5.getStatHolder();
        this.f129410c = c17757d5.getStatHolder().m116684a();
        this.f129413f = c17757d5.getId();
        this.f129415h = c17757d5.getDuration();
        this.f129416i = c17757d5.isLogErrors();
    }

    /* JADX INFO: renamed from: a */
    public static C18091w7 m118161a(C17757d5 c17757d5, C18009r7 c18009r7, Context context) {
        return new C18091w7(c17757d5, c18009r7, context);
    }

    /* JADX INFO: renamed from: b */
    public static C18091w7 m118162b() {
        return new C18091w7(null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public void m118163a(float f3, float f4) {
        if (m118169a()) {
            return;
        }
        if (!this.f129408a) {
            C17779ea.m116730a(this.f129411d.m116690b("playbackStarted"), this.f129412e);
            a aVar = this.f129414g;
            if (aVar != null) {
                aVar.mo116473a();
            }
            this.f129408a = true;
        }
        if (!this.f129410c.isEmpty()) {
            Iterator it = this.f129410c.iterator();
            while (it.hasNext()) {
                C17724b8 c17724b8 = (C17724b8) it.next();
                if (AbstractC18020s1.m117868a(c17724b8.m116515e(), f3) != 1) {
                    C17779ea.m116729a(c17724b8, this.f129412e);
                    it.remove();
                }
            }
        }
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117762b(f3, f4);
        }
        if (this.f129415h <= 0.0f || f4 <= 0.0f || TextUtils.isEmpty(this.f129413f) || !this.f129416i || Math.abs(f4 - this.f129415h) <= 1.5f) {
            return;
        }
        C17721b5.m116490a("Bad value").m116498e("Media duration error: expected " + this.f129415h + ", but was " + f4).m116496c(this.f129413f).m116495b(this.f129412e);
        this.f129416i = false;
    }

    /* JADX INFO: renamed from: a */
    public void m118164a(Context context) {
        this.f129412e = context;
    }

    /* JADX INFO: renamed from: a */
    public void m118165a(C17757d5 c17757d5) {
        if (c17757d5 != null) {
            if (c17757d5.getStatHolder() != this.f129411d) {
                this.f129408a = false;
            }
            this.f129411d = c17757d5.getStatHolder();
            this.f129410c = c17757d5.getStatHolder().m116684a();
            this.f129416i = c17757d5.isLogErrors();
        } else {
            this.f129411d = null;
            this.f129410c = null;
        }
        this.f129413f = null;
        this.f129415h = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public void m118166a(C18009r7 c18009r7) {
        this.f129409b = c18009r7;
    }

    /* JADX INFO: renamed from: a */
    public void m118167a(a aVar) {
        this.f129414g = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m118168a(boolean z2) {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b(z2 ? "fullscreenOn" : "fullscreenOff"), this.f129412e);
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117760a(z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m118169a() {
        return this.f129412e == null || this.f129411d == null || this.f129410c == null;
    }

    /* JADX INFO: renamed from: b */
    public void m118170b(float f3, float f4) {
        C17762da c17762da;
        String str;
        if (AbstractC18020s1.m117868a(f3, f4) == 0) {
            return;
        }
        if (!m118169a()) {
            if (AbstractC18020s1.m117868a(0.0f, f3) == 0) {
                c17762da = this.f129411d;
                str = "volumeOn";
            } else if (AbstractC18020s1.m117868a(0.0f, f4) == 0) {
                c17762da = this.f129411d;
                str = "volumeOff";
            }
            C17779ea.m116730a(c17762da.m116690b(str), this.f129412e);
        }
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117755a(f4);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118171b(boolean z2) {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b(z2 ? "volumeOn" : "volumeOff"), this.f129412e);
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117755a(z2 ? 1.0f : 0.0f);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m118172c() {
        if (m118169a()) {
            return;
        }
        this.f129410c = this.f129411d.m116684a();
        this.f129408a = false;
    }

    /* JADX INFO: renamed from: d */
    public void m118173d() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("closedByUser"), this.f129412e);
    }

    /* JADX INFO: renamed from: e */
    public void m118174e() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("playbackCompleted"), this.f129412e);
    }

    /* JADX INFO: renamed from: f */
    public void m118175f() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("playbackPaused"), this.f129412e);
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117756a(0);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m118176g() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("error"), this.f129412e);
        C17779ea.m116730a(this.f129411d.m116690b("playbackError"), this.f129412e);
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117756a(3);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m118177h() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("playbackTimeout"), this.f129412e);
    }

    /* JADX INFO: renamed from: i */
    public void m118178i() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("playbackResumed"), this.f129412e);
        C18009r7 c18009r7 = this.f129409b;
        if (c18009r7 != null) {
            c18009r7.m117756a(1);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m118179j() {
        if (m118169a()) {
            return;
        }
        C17779ea.m116730a(this.f129411d.m116690b("playbackStopped"), this.f129412e);
    }
}
