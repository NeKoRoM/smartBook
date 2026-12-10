package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g5 */
/* JADX INFO: loaded from: classes5.dex */
public class C24123g5 implements InterfaceC23632Ma, InterfaceC23365Ba, InterfaceC24416r9, InterfaceC23421Dg {

    /* JADX INFO: renamed from: a */
    public final Context f164837a;

    /* JADX INFO: renamed from: b */
    public final C23937Z4 f164838b;

    /* JADX INFO: renamed from: c */
    public final C24317ne f164839c;

    /* JADX INFO: renamed from: d */
    public final C24395qe f164840d;

    /* JADX INFO: renamed from: e */
    public final C23639Mh f164841e;

    /* JADX INFO: renamed from: f */
    public final C23604L6 f164842f;

    /* JADX INFO: renamed from: g */
    public final C23591Kh f164843g;

    /* JADX INFO: renamed from: h */
    public final C23845V8 f164844h;

    /* JADX INFO: renamed from: i */
    public final C23984b0 f164845i;

    /* JADX INFO: renamed from: j */
    public final C24011c0 f164846j;

    /* JADX INFO: renamed from: k */
    public final C23832Uj f164847k;

    /* JADX INFO: renamed from: l */
    public final C24161hg f164848l;

    /* JADX INFO: renamed from: m */
    public final C23534I8 f164849m;

    /* JADX INFO: renamed from: n */
    public final PublicLogger f164850n;

    /* JADX INFO: renamed from: o */
    public final C24181i9 f164851o;

    /* JADX INFO: renamed from: p */
    public final C23989b5 f164852p;

    /* JADX INFO: renamed from: q */
    public final C24338o9 f164853q;

    /* JADX INFO: renamed from: r */
    public final C23410D5 f164854r;

    /* JADX INFO: renamed from: s */
    public final C23408D3 f164855s;

    /* JADX INFO: renamed from: t */
    public final TimePassedChecker f164856t;

    /* JADX INFO: renamed from: u */
    public final C23588Ke f164857u;

    /* JADX INFO: renamed from: v */
    public final C24482tn f164858v;

    /* JADX INFO: renamed from: w */
    public final C23641Mj f164859w;

    public C24123g5(Context context, C23937Z4 c23937z4, C24011c0 c24011c0, TimePassedChecker timePassedChecker, C24256l5 c24256l5) {
        this.f164837a = context.getApplicationContext();
        this.f164838b = c23937z4;
        this.f164846j = c24011c0;
        this.f164856t = timePassedChecker;
        C24482tn c24482tnM145432f = c24256l5.m145432f();
        this.f164858v = c24482tnM145432f;
        this.f164857u = C24235ka.m145367h().m145385q();
        C24161hg c24161hgM145425a = c24256l5.m145425a(this);
        this.f164848l = c24161hgM145425a;
        PublicLogger publicLoggerM145340a = c24256l5.m145430d().m145340a();
        this.f164850n = publicLoggerM145340a;
        C24317ne c24317neM145358a = c24256l5.m145431e().m145358a();
        this.f164839c = c24317neM145358a;
        this.f164840d = C24235ka.m145367h().m145391w();
        C23984b0 c23984b0M144959a = c24011c0.m144959a(c23937z4, publicLoggerM145340a, c24317neM145358a);
        this.f164845i = c23984b0M144959a;
        this.f164849m = c24256l5.m145424a();
        C23604L6 c23604l6M145427b = c24256l5.m145427b(this);
        this.f164842f = c23604l6M145427b;
        C23639Mh c23639MhM145429d = c24256l5.m145429d(this);
        this.f164841e = c23639MhM145429d;
        this.f164852p = C24256l5.m145421b();
        C24367pc c24367pcM145420a = C24256l5.m145420a(c23604l6M145427b, c24161hgM145425a);
        C23410D5 c23410d5M145416a = C24256l5.m145416a(c23604l6M145427b);
        this.f164854r = c23410d5M145416a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c24367pcM145420a);
        arrayList.add(c23410d5M145416a);
        this.f164853q = C24256l5.m145419a(arrayList, this);
        m145185w();
        C23832Uj c23832UjM145418a = C24256l5.m145418a(this, c24482tnM145432f, new C24096f5(this));
        this.f164847k = c23832UjM145418a;
        publicLoggerM145340a.info("Read app environment for component %s. Value: %s", c23937z4.toString(), c23984b0M144959a.m144884a().f164330a);
        C23641Mj c23641MjM145428c = c24256l5.m145428c();
        this.f164859w = c23641MjM145428c;
        this.f164851o = c24256l5.m145426a(c24317neM145358a, c24482tnM145432f, c23832UjM145418a, c23604l6M145427b, c23984b0M144959a, c23641MjM145428c, c23639MhM145429d);
        C23845V8 c23845v8M145422c = C24256l5.m145422c(this);
        this.f164844h = c23845v8M145422c;
        this.f164843g = C24256l5.m145417a(this, c23845v8M145422c);
        this.f164855s = c24256l5.m145423a(c24317neM145358a);
        c23604l6M145427b.m144343d();
    }

    public C24123g5(@NonNull Context context, @NonNull C24139gl c24139gl, @NonNull C23937Z4 c23937z4, @NonNull C23384C4 c23384c4, @NonNull InterfaceC23371Bg interfaceC23371Bg, @NonNull AbstractC24069e5 abstractC24069e5) {
        this(context, c23937z4, new C24011c0(), new TimePassedChecker(), new C24256l5(context, c23937z4, c23384c4, abstractC24069e5, c24139gl, interfaceC23371Bg, C24235ka.m145367h().m145389u().m145896d(), PackageManagerUtils.getAppVersionCodeInt(context), C24235ka.m145367h().m145377i()));
    }

    /* JADX INFO: renamed from: A */
    public final boolean m145162A() {
        C23446Eg c23446Eg = (C23446Eg) this.f164848l.m145868a();
        return c23446Eg.f163188o && this.f164856t.didTimePassSeconds(this.f164851o.f165049l, c23446Eg.f163194u, "should force send permissions");
    }

    /* JADX INFO: renamed from: B */
    public final boolean m145163B() {
        C24139gl c24139gl;
        C23588Ke c23588Ke = this.f164857u;
        c23588Ke.f163571h.mo144148a(c23588Ke.f163564a);
        boolean z2 = ((C23516He) c23588Ke.m144382c()).f163351d;
        C24161hg c24161hg = this.f164848l;
        synchronized (c24161hg) {
            c24139gl = c24161hg.f165813c.f163699a;
        }
        return !(z2 && c24139gl.f164913q);
    }

    /* JADX INFO: renamed from: C */
    public void mo145098C() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23632Ma, io.appmetrica.analytics.impl.InterfaceC23365Ba
    /* JADX INFO: renamed from: a */
    public synchronized void mo143978a(@NonNull C23384C4 c23384c4) {
        try {
            this.f164848l.m144634a(c23384c4);
            if (Boolean.TRUE.equals(c23384c4.f163042h)) {
                this.f164850n.setEnabled(true);
            } else {
                if (Boolean.FALSE.equals(c23384c4.f163042h)) {
                    this.f164850n.setEnabled(false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23632Ma, io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public final void mo144321a(@NonNull EnumC23594Kk enumC23594Kk, @Nullable C24139gl c24139gl) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23632Ma
    /* JADX INFO: renamed from: a */
    public final void mo144385a(@NonNull C23794T5 c23794t5) {
        String strM145141a = AbstractC24106ff.m145141a("Event received on service", EnumC23871Wa.m144697a(c23794t5.f163861d), c23794t5.getName(), c23794t5.getValue());
        if (strM145141a != null) {
            this.f164850n.info(strM145141a, new Object[0]);
        }
        String str = this.f164838b.f164242b;
        if (TextUtils.isEmpty(str) || "-1".equals(str)) {
            return;
        }
        this.f164843g.m144395a(c23794t5, new C23567Jh());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23632Ma, io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public synchronized void mo144324a(@NonNull C24139gl c24139gl) {
        this.f164848l.m145870a(c24139gl);
        this.f164853q.m145614b();
    }

    /* JADX INFO: renamed from: a */
    public final void m145164a(@Nullable String str) {
        this.f164839c.m145587j(str).m145629b();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23937Z4 mo143979b() {
        return this.f164838b;
    }

    /* JADX INFO: renamed from: b */
    public final void m145165b(C23794T5 c23794t5) {
        this.f164845i.m144885a(c23794t5.f163863f);
        C23957a0 c23957a0M144884a = this.f164845i.m144884a();
        C24011c0 c24011c0 = this.f164846j;
        C24317ne c24317ne = this.f164839c;
        synchronized (c24011c0) {
            if (c23957a0M144884a.f164331b > c24317ne.m145578d().f164331b) {
                c24317ne.m145574a(c23957a0M144884a).m145629b();
                this.f164850n.info("Save new app environment for %s. Value: %s", this.f164838b, c23957a0M144884a.f164330a);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public CounterConfigurationReporterType mo143980c() {
        return CounterConfigurationReporterType.MANUAL;
    }

    /* JADX INFO: renamed from: d */
    public final void m145166d() {
        C23984b0 c23984b0 = this.f164845i;
        synchronized (c23984b0) {
            c23984b0.f164376a = new C24393qc();
        }
        this.f164846j.m144960a(this.f164845i.m144884a(), this.f164839c);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m145167e() {
        this.f164841e.m145335b();
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final C23408D3 m145168f() {
        return this.f164855s;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final C24317ne m145169g() {
        return this.f164839c;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    public final Context getContext() {
        return this.f164837a;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public final C23604L6 m145170h() {
        return this.f164842f;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final C23534I8 m145171i() {
        return this.f164849m;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final C23845V8 m145172j() {
        return this.f164844h;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public final C24181i9 m145173k() {
        return this.f164851o;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public final C24338o9 m145174l() {
        return this.f164853q;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public final C23446Eg m145175m() {
        return (C23446Eg) this.f164848l.m145868a();
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final String m145176n() {
        return this.f164839c.m145586i();
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public final PublicLogger m145177o() {
        return this.f164850n;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public final InterfaceC23678O8 m145178p() {
        return this.f164854r;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public final C24395qe m145179q() {
        return this.f164840d;
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public final C23641Mj m145180r() {
        return this.f164859w;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public final C23832Uj m145181s() {
        return this.f164847k;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public final C24139gl m145182t() {
        C24139gl c24139gl;
        C24161hg c24161hg = this.f164848l;
        synchronized (c24161hg) {
            c24139gl = c24161hg.f165813c.f163699a;
        }
        return c24139gl;
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public final C24482tn m145183u() {
        return this.f164858v;
    }

    /* JADX INFO: renamed from: v */
    public final void m145184v() {
        C24181i9 c24181i9 = this.f164851o;
        int i3 = c24181i9.f165048k;
        c24181i9.f165050m = i3;
        c24181i9.f165038a.m145572a(i3).m145629b();
    }

    /* JADX INFO: renamed from: w */
    public final void m145185w() {
        int iOptInt;
        int libraryApiLevel = AppMetrica.getLibraryApiLevel();
        C24482tn c24482tn = this.f164858v;
        synchronized (c24482tn) {
            iOptInt = c24482tn.f165794a.m145906a().optInt("last_migration_api_level", 0);
        }
        if (iOptInt < libraryApiLevel) {
            this.f164852p.getClass();
            Iterator it = CollectionsKt.m151033e(new C24043d5(this)).iterator();
            while (it.hasNext()) {
                ((AbstractC24016c5) it.next()).m144963a(iOptInt);
            }
            this.f164858v.m145855b(libraryApiLevel);
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m145186x() {
        C23446Eg c23446Eg = (C23446Eg) this.f164848l.m145868a();
        return c23446Eg.f163188o && c23446Eg.isIdentifiersValid() && this.f164856t.didTimePassSeconds(this.f164851o.f165049l, c23446Eg.f163193t, "need to check permissions");
    }

    /* JADX INFO: renamed from: y */
    public final boolean m145187y() {
        C24181i9 c24181i9 = this.f164851o;
        return c24181i9.f165050m < c24181i9.f165048k && ((C23446Eg) this.f164848l.m145868a()).f163189p && ((C23446Eg) this.f164848l.m145868a()).isIdentifiersValid();
    }

    /* JADX INFO: renamed from: z */
    public final void m145188z() {
        C24161hg c24161hg = this.f164848l;
        synchronized (c24161hg) {
            c24161hg.f165811a = null;
        }
    }
}
