package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.C19776a;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.PreloadInfo;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1 */
/* JADX INFO: loaded from: classes12.dex */
public class C20983s1 extends AbstractC20068J implements InterfaceC20343U0 {

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C19776a f148588p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C19910Cg f148589q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C21199l f148590r;

    /* JADX INFO: renamed from: s */
    @NonNull
    private final C20062Ii f148591s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private C20684h f148592t;

    /* JADX INFO: renamed from: u */
    @NonNull
    private final C20489Zl f148593u;

    /* JADX INFO: renamed from: v */
    @NonNull
    private final C21170z f148594v;

    /* JADX INFO: renamed from: w */
    private final AtomicBoolean f148595w;

    /* JADX INFO: renamed from: x */
    private final C19947E3 f148596x;

    /* JADX INFO: renamed from: y */
    @NonNull
    private final C20275R7 f148597y;

    /* JADX INFO: renamed from: z */
    private static final InterfaceC21060uo<String> f148587z = new C20979ro(new C20925po("Referral url"));

    /* JADX INFO: renamed from: A */
    private static final Long f148586A = Long.valueOf(TimeUnit.SECONDS.toMillis(5));

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements C20684h.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceExecutorC21005sn f148598a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C20848n1 f148599b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C20295S2 f148600c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C20295S2 f148601d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes5.dex */
        class RunnableC28391a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C20611e7 f148603a;

            RunnableC28391a(C20611e7 c20611e7) {
                this.f148603a = c20611e7;
            }

            @Override // java.lang.Runnable
            public void run() {
                C20983s1.this.mo130550a(this.f148603a);
                if (a.this.f148599b.m132629a(this.f148603a.f147285a.f148208f)) {
                    a.this.f148600c.mo131280a().mo130550a(this.f148603a);
                }
                if (a.this.f148599b.m132630b(this.f148603a.f147285a.f148208f)) {
                    a.this.f148601d.mo131280a().mo130550a(this.f148603a);
                }
            }
        }

        a(InterfaceExecutorC21005sn interfaceExecutorC21005sn, C20848n1 c20848n1, C20295S2 c20295s2, C20295S2 c20295s3) {
            this.f148598a = interfaceExecutorC21005sn;
            this.f148599b = c20848n1;
            this.f148600c = c20295s2;
            this.f148601d = c20295s3;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20684h.b
        /* JADX INFO: renamed from: a */
        public void mo132208a() {
            C20611e7 c20611e7M130204a = C20983s1.this.f148596x.m130204a();
            ((C20978rn) this.f148598a).execute(new RunnableC28391a(c20611e7M130204a));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$b */
    class b implements C19776a.a {
        b() {
        }

        @Override // com.yandex.metrica.C19776a.a
        /* JADX INFO: renamed from: a */
        public void mo129903a() {
            C20983s1 c20983s1 = C20983s1.this;
            c20983s1.f145426i.m132634a(c20983s1.f145419b.m131341a());
        }

        @Override // com.yandex.metrica.C19776a.a
        /* JADX INFO: renamed from: b */
        public void mo129904b() {
            C20983s1 c20983s1 = C20983s1.this;
            c20983s1.f145426i.m132653b(c20983s1.f145419b.m131341a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s1$c */
    /* JADX INFO: loaded from: classes8.dex */
    static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        C20489Zl m132910a(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C19978F9 c19978f9, @NonNull C20983s1 c20983s1, @NonNull C20062Ii c20062Ii) {
            return new C20489Zl(context, c19978f9, c20983s1, interfaceExecutorC21005sn, c20062Ii.m130538d());
        }
    }

    @VisibleForTesting
    @WorkerThread
    C20983s1(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C21199l c21199l, @NonNull C20849n2 c20849n2, @NonNull C20275R7 c20275r7, @NonNull C20062Ii c20062Ii, @NonNull C20295S2 c20295s2, @NonNull C20295S2 c20295s3, @NonNull C19978F9 c19978f9, @NonNull C19910Cg c19910Cg, @NonNull C20442Y c20442y, @NonNull C20094K0 c20094k0) {
        C20768k2 c20768k2 = new C20768k2(c20346u3, new CounterConfiguration(c21199l, CounterConfiguration.EnumC19767b.MAIN), c21199l.userProfileID);
        Integer num = c21199l.sessionTimeout;
        this(context, c21199l, c20849n2, c20275r7, c20768k2, new C19776a(num == null ? TimeUnit.SECONDS.toMillis(10L) : num.intValue()), c19910Cg, c20062Ii, new C20848n1(), c20442y.m131625j(), c20295s2, c20295s3, c19978f9, c20442y.m131619c(), c20094k0, new c(), new C21170z(), new C21134xh(), new C21107wh(c21199l.appVersion, c21199l.f149432a), new C20500a7(c20094k0), new C19976F7(), new C19851A7(), new C21043u7(), new C20989s7());
    }

    @VisibleForTesting
    @WorkerThread
    C20983s1(@NonNull Context context, @NonNull C21199l c21199l, @NonNull C20849n2 c20849n2, @NonNull C20275R7 c20275r7, @NonNull C20768k2 c20768k2, @NonNull C19776a c19776a, @NonNull C19910Cg c19910Cg, @NonNull C20062Ii c20062Ii, @NonNull C20848n1 c20848n1, @NonNull InterfaceC20041Hm interfaceC20041Hm, @NonNull C20295S2 c20295s2, @NonNull C20295S2 c20295s3, @NonNull C19978F9 c19978f9, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20094K0 c20094k0, @NonNull c cVar, @NonNull C21170z c21170z, @NonNull C21134xh c21134xh, @NonNull C21107wh c21107wh, @NonNull C20500a7 c20500a7, @NonNull C19976F7 c19976f7, @NonNull C19851A7 c19851a7, @NonNull C21043u7 c21043u7, @NonNull C20989s7 c20989s7) {
        super(context, c20849n2, c20768k2, c20094k0, interfaceC20041Hm, c21134xh.m133384a(c20849n2.m132652b(), c21199l.apiKey, true), c21107wh, c19976f7, c19851a7, c21043u7, c20989s7, c20500a7);
        this.f148595w = new AtomicBoolean(false);
        this.f148596x = new C19947E3();
        this.f145419b.m132440a(m132905a(c21199l));
        this.f148588p = c19776a;
        this.f148589q = c19910Cg;
        this.f148597y = c20275r7;
        this.f148590r = c21199l;
        this.f148594v = c21170z;
        C20489Zl c20489ZlM132910a = cVar.m132910a(context, interfaceExecutorC21005sn, c19978f9, this, c20062Ii);
        this.f148593u = c20489ZlM132910a;
        this.f148591s = c20062Ii;
        c20062Ii.m130531a(c20489ZlM132910a);
        m132907a(c21199l.nativeCrashReporting, this.f145419b);
        c20062Ii.m130535b();
        c19910Cg.m130144a();
        this.f148592t = m132906a(interfaceExecutorC21005sn, c20848n1, c20295s2, c20295s3);
        if (C20711i.m132252a(c21199l.f149442k)) {
            m132909g();
        }
        m132908h();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20233Pe m132905a(@NonNull C21199l c21199l) {
        PreloadInfo preloadInfo = c21199l.preloadInfo;
        C20066Im c20066Im = this.f145420c;
        Boolean bool = c21199l.f149440i;
        Boolean bool2 = Boolean.FALSE;
        if (bool == null) {
            bool = bool2;
        }
        return new C20233Pe(preloadInfo, c20066Im, bool.booleanValue());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20684h m132906a(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20848n1 c20848n1, @NonNull C20295S2 c20295s2, @NonNull C20295S2 c20295s3) {
        return new C20684h(new a(interfaceExecutorC21005sn, c20848n1, c20295s2, c20295s3));
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    private void m132907a(@Nullable Boolean bool, C20768k2 c20768k2) {
        Boolean bool2 = Boolean.TRUE;
        if (bool == null) {
            bool = bool2;
        }
        this.f148597y.m131148a(bool.booleanValue(), c20768k2.m131342b().m129857c(), c20768k2.f147858c.m130389a());
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Set report native crashes enabled: %b", bool);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m132908h() {
        this.f145426i.m132634a(this.f145419b.m131341a());
        this.f148588p.m129901b(new b(), f148586A.longValue());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130657a(@Nullable Activity activity) {
        if (this.f148594v.m133512a(activity, C21170z.a.RESUMED)) {
            m130562e(activity != null ? activity.getClass().getSimpleName() : null);
            this.f148588p.m129902c();
            if (activity != null) {
                this.f148593u.m131739b(activity);
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130658a(@Nullable Location location) {
        this.f145419b.m131342b().m129858d(location);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133563a("Set location: %s", location);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130659a(@NonNull InterfaceC20215Ol interfaceC20215Ol, boolean z2) {
        this.f148593u.m131738a(interfaceC20215Ol, z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130660a(@NonNull C20420X2 c20420x2) {
        c20420x2.m131586a(this.f145420c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130661a(@NonNull C21143y.c cVar) {
        if (cVar == C21143y.c.WATCHING) {
            if (this.f145420c.m133570c()) {
                this.f145420c.m133566b("Enable activity auto tracking");
            }
        } else if (this.f145420c.m133570c()) {
            this.f145420c.m133568c("Could not enable activity auto tracking. " + cVar.f149234a);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130662a(@NonNull String str) {
        ((C20979ro) f148587z).mo130566a(str);
        this.f145426i.m132641a(C20069J0.m130571a("referral", str, false, this.f145420c), this.f145419b);
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("Referral URL received: " + m130564f(str));
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: a */
    public void mo130663a(@NonNull String str, boolean z2) {
        if (this.f145420c.m133570c()) {
            this.f145420c.m133566b("App opened via deeplink: " + m130564f(str));
        }
        this.f145426i.m132641a(C20069J0.m130571a("open", str, z2, this.f145420c), this.f145419b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20761jm
    /* JADX INFO: renamed from: a */
    public void mo130664a(@NonNull JSONObject jSONObject) {
        C20849n2 c20849n2 = this.f145426i;
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S(jSONObject.toString(), "view_tree", EnumC20767k1.EVENT_TYPE_RAW_VIEW_TREE.m132437b(), 0, c20066Im), this.f145419b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: a */
    public void mo130665a(boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20343U0
    /* JADX INFO: renamed from: b */
    public void mo130666b(@Nullable Activity activity) {
        if (this.f148594v.m133512a(activity, C21170z.a.PAUSED)) {
            m130561d(activity != null ? activity.getClass().getSimpleName() : null);
            this.f148588p.m129900a();
            if (activity != null) {
                this.f148593u.m131737a(activity);
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20761jm
    /* JADX INFO: renamed from: b */
    public void mo130667b(@NonNull JSONObject jSONObject) {
        C20849n2 c20849n2 = this.f145426i;
        C20066Im c20066Im = this.f145420c;
        List<Integer> list = C20069J0.f145440i;
        c20849n2.m132641a(new C20292S(jSONObject.toString(), "view_tree", EnumC20767k1.EVENT_TYPE_VIEW_TREE.m132437b(), 0, c20066Im), this.f145419b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: b */
    public void mo130668b(boolean z2) {
        this.f145419b.m131342b().m129863t(z2);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20068J, com.yandex.metrica.impl.p356ob.InterfaceC21091w1
    /* JADX INFO: renamed from: c */
    public void mo130560c(String str, String str2) {
        super.mo130560c(str, str2);
        this.f148597y.m131147a(this.f145419b.f147858c.m130389a());
    }

    /* JADX INFO: renamed from: g */
    public final void m132909g() {
        if (this.f148595w.compareAndSet(false, true)) {
            this.f148592t.m132207c();
        }
    }
}
