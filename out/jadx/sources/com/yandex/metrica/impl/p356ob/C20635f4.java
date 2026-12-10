package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.YandexMetrica;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f4 */
/* JADX INFO: loaded from: classes12.dex */
public class C20635f4 implements InterfaceC20824m4, InterfaceC20743j4, InterfaceC20404Wb, C20756jh.d {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147355a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20553c4 f147356b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20003G9 f147357c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20053I9 f147358d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C19953E9 f147359e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20822m2 f147360f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C21017t8 f147361g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20663g5 f147362h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20582d5 f147363i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C19843A f147364j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20371V3 f147365k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C21069v6 f147366l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C21013t4 f147367m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private final C20664g6 f147368n;

    /* JADX INFO: renamed from: o */
    @NonNull
    private final C20066Im f147369o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C21139xm f147370p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C21040u4 f147371q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20608e4.b f147372r;

    /* JADX INFO: renamed from: s */
    @NonNull
    private final C20379Vb f147373s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private final C20304Sb f147374t;

    /* JADX INFO: renamed from: u */
    @NonNull
    private final C20429Xb f147375u;

    /* JADX INFO: renamed from: v */
    @NonNull
    private final C20218P f147376v;

    /* JADX INFO: renamed from: w */
    @NonNull
    private final C20270R2 f147377w;

    /* JADX INFO: renamed from: x */
    @NonNull
    private final C20551c2 f147378x;

    /* JADX INFO: renamed from: y */
    @NonNull
    private final C20052I8 f147379y;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f4$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements C21069v6.a {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C21069v6.a
        /* JADX INFO: renamed from: a */
        public void mo132108a(@NonNull C20766k0 c20766k0, @NonNull C21096w6 c21096w6) {
            C20635f4.this.f147371q.m133086a(c20766k0, c21096w6);
        }
    }

    @VisibleForTesting
    C20635f4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20371V3 c20371v3, @NonNull C20270R2 c20270r2, @NonNull C20662g4 c20662g4) {
        this.f147355a = context.getApplicationContext();
        this.f147356b = c20553c4;
        this.f147365k = c20371v3;
        this.f147377w = c20270r2;
        C20052I8 c20052i8M132154d = c20662g4.m132154d();
        this.f147379y = c20052i8M132154d;
        this.f147378x = C20219P0.m130902i().m130916m();
        C21013t4 c21013t4M132147a = c20662g4.m132147a(this);
        this.f147367m = c21013t4M132147a;
        C20066Im c20066ImM132158b = c20662g4.m132150b().m132158b();
        this.f147369o = c20066ImM132158b;
        C21139xm c21139xmM132157a = c20662g4.m132150b().m132157a();
        this.f147370p = c21139xmM132157a;
        C20003G9 c20003g9M132159a = c20662g4.m132153c().m132159a();
        this.f147357c = c20003g9M132159a;
        this.f147359e = c20662g4.m132153c().m132160b();
        this.f147358d = C20219P0.m130902i().m130924u();
        C19843A c19843aM131474a = c20371v3.m131474a(c20553c4, c20066ImM132158b, c20003g9M132159a);
        this.f147364j = c19843aM131474a;
        this.f147368n = c20662g4.m132146a();
        C21017t8 c21017t8M132151b = c20662g4.m132151b(this);
        this.f147361g = c21017t8M132151b;
        C20822m2<C20635f4> c20822m2M132156e = c20662g4.m132156e(this);
        this.f147360f = c20822m2M132156e;
        this.f147372r = c20662g4.m132155d(this);
        C20429Xb c20429XbM132144a = c20662g4.m132144a(c21017t8M132151b, c21013t4M132147a);
        this.f147375u = c20429XbM132144a;
        C20304Sb c20304SbM132142a = c20662g4.m132142a(c21017t8M132151b);
        this.f147374t = c20304SbM132142a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c20429XbM132144a);
        arrayList.add(c20304SbM132142a);
        this.f147373s = c20662g4.m132143a(arrayList, this);
        m132075y();
        C21069v6 c21069v6M132149a = c20662g4.m132149a(this, c20052i8M132154d, new a());
        this.f147366l = c21069v6M132149a;
        if (c21139xmM132157a.m133570c()) {
            c21139xmM132157a.m133563a("Read app environment for component %s. Value: %s", c20553c4.toString(), c19843aM131474a.m130012a().f144783a);
        }
        this.f147371q = c20662g4.m132148a(c20003g9M132159a, c20052i8M132154d, c21069v6M132149a, c21017t8M132151b, c19843aM131474a, c20822m2M132156e);
        C20582d5 c20582d5M132152c = c20662g4.m132152c(this);
        this.f147363i = c20582d5M132152c;
        this.f147362h = c20662g4.m132145a(this, c20582d5M132152c);
        this.f147376v = c20662g4.m132141a(c20003g9M132159a);
        c21017t8M132151b.m133036e();
    }

    /* JADX INFO: renamed from: y */
    private void m132075y() {
        int libraryApiLevel = YandexMetrica.getLibraryApiLevel();
        Integer numM130354i = this.f147357c.m130354i();
        if (numM130354i == null) {
            numM130354i = Integer.valueOf(this.f147379y.m130468e());
        }
        if (numM130354i.intValue() < libraryApiLevel) {
            this.f147372r.m132000a(new C20915pe(new C20942qe(this.f147355a, this.f147356b.m131878a()))).m131999a();
            this.f147379y.m130461b(libraryApiLevel);
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m132076A() {
        return this.f147371q.m133092d() && m132096m().m131981y();
    }

    /* JADX INFO: renamed from: B */
    public boolean m132077B() {
        return this.f147371q.m133090c() && m132096m().m132328P() && m132096m().m131981y();
    }

    /* JADX INFO: renamed from: C */
    public void m132078C() {
        this.f147367m.m132127e();
    }

    /* JADX INFO: renamed from: D */
    public boolean m132079D() {
        C20756jh c20756jhM132096m = m132096m();
        return c20756jhM132096m.m132331S() && this.f147377w.m131144b(this.f147371q.m133084a(), c20756jhM132096m.m132325M(), "should force send permissions");
    }

    /* JADX INFO: renamed from: E */
    public boolean m132080E() {
        return !(this.f147378x.m130051a().f145599d && this.f147367m.m132126d().m131039N());
    }

    /* JADX INFO: renamed from: F */
    public void mo132081F() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public synchronized void mo130718a(@NonNull EnumC20037Hi enumC20037Hi, @Nullable C20262Qi c20262Qi) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public synchronized void mo130719a(@NonNull C20262Qi c20262Qi) {
        this.f147367m.m132121a(c20262Qi);
        this.f147361g.m133034b(c20262Qi);
        this.f147373s.m131479c();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20824m4
    /* JADX INFO: renamed from: a */
    public synchronized void mo131344a(@NonNull C20421X3.a aVar) {
        try {
            C21013t4 c21013t4 = this.f147367m;
            synchronized (c21013t4) {
                c21013t4.m132123a(aVar);
            }
            if (Boolean.TRUE.equals(aVar.f146719k)) {
                this.f147369o.m133572e();
            } else {
                if (Boolean.FALSE.equals(aVar.f146719k)) {
                    this.f147369o.m133571d();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20824m4
    /* JADX INFO: renamed from: a */
    public void mo131345a(@NonNull C20766k0 c20766k0) {
        if (this.f147369o.m133570c()) {
            C20066Im c20066Im = this.f147369o;
            c20066Im.getClass();
            if (C20069J0.m130579c(c20766k0.m132431n())) {
                StringBuilder sb = new StringBuilder("Event received on service");
                sb.append(": ");
                sb.append(c20766k0.m132424g());
                if (C20069J0.m130581e(c20766k0.m132431n()) && !TextUtils.isEmpty(c20766k0.m132433p())) {
                    sb.append(" with value ");
                    sb.append(c20766k0.m132433p());
                }
                c20066Im.m133566b(sb.toString());
            }
        }
        String strM131878a = this.f147356b.m131878a();
        if (TextUtils.isEmpty(strM131878a) || "-1".equals(strM131878a)) {
            return;
        }
        this.f147362h.m132161a(c20766k0);
    }

    /* JADX INFO: renamed from: a */
    public void m132082a(String str) {
        this.f147357c.m130353i(str).m130433c();
    }

    /* JADX INFO: renamed from: b */
    public void m132083b() {
        this.f147364j.m130014b();
        C20371V3 c20371v3 = this.f147365k;
        C19843A.a aVarM130012a = this.f147364j.m130012a();
        C20003G9 c20003g9 = this.f147357c;
        synchronized (c20371v3) {
            c20003g9.m130339a(aVarM130012a).m130433c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m132084b(C20766k0 c20766k0) {
        this.f147364j.m130013a(c20766k0.m132416b());
        C19843A.a aVarM130012a = this.f147364j.m130012a();
        C20371V3 c20371v3 = this.f147365k;
        C20003G9 c20003g9 = this.f147357c;
        synchronized (c20371v3) {
            if (aVarM130012a.f144784b > c20003g9.m130345e().f144784b) {
                c20003g9.m130339a(aVarM130012a).m130433c();
                if (this.f147369o.m133570c()) {
                    this.f147369o.m133563a("Save new app environment for %s. Value: %s", this.f147356b, aVarM130012a.f144783a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m132085b(@Nullable String str) {
        this.f147357c.m130352h(str).m130433c();
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m132086c() {
        this.f147360f.m130983d();
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C20218P m132087d() {
        return this.f147376v;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C20553c4 m132088e() {
        return this.f147356b;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C20003G9 m132089f() {
        return this.f147357c;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public Context m132090g() {
        return this.f147355a;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public String m132091h() {
        return this.f147357c.m130358m();
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C21017t8 m132092i() {
        return this.f147361g;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C20664g6 m132093j() {
        return this.f147368n;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    protected C20582d5 m132094k() {
        return this.f147363i;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C20379Vb m132095l() {
        return this.f147373s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: m */
    public C20756jh m132096m() {
        return (C20756jh) this.f147367m.m132124b();
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: n */
    public final C20942qe m132097n() {
        return new C20942qe(this.f147355a, this.f147356b.m131878a());
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C19953E9 m132098o() {
        return this.f147359e;
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public String m132099p() {
        return this.f147357c.m130357l();
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public C20066Im m132100q() {
        return this.f147369o;
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public C21040u4 m132101r() {
        return this.f147371q;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public CounterConfiguration.EnumC19767b mo131556s() {
        return CounterConfiguration.EnumC19767b.MANUAL;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public C20053I9 m132102t() {
        return this.f147358d;
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public C21069v6 m132103u() {
        return this.f147366l;
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public C20262Qi m132104v() {
        return this.f147367m.m132126d();
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public C20052I8 m132105w() {
        return this.f147379y;
    }

    /* JADX INFO: renamed from: x */
    public void m132106x() {
        this.f147371q.m133087b();
    }

    /* JADX INFO: renamed from: z */
    public boolean m132107z() {
        C20756jh c20756jhM132096m = m132096m();
        return c20756jhM132096m.m132331S() && c20756jhM132096m.m131981y() && this.f147377w.m131144b(this.f147371q.m133084a(), c20756jhM132096m.m132324L(), "need to check permissions");
    }
}
