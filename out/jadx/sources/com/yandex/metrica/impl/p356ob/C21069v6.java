package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v6 */
/* JADX INFO: loaded from: classes12.dex */
public class C21069v6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20635f4 f148936a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21042u6 f148937b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final a f148938c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20094K0 f148939d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20880o6<C20934q6> f148940e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20880o6<C20934q6> f148941f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private C20907p6 f148942g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private b f148943h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v6$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo132108a(@NonNull C20766k0 c20766k0, @NonNull C21096w6 c21096w6);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v6$b */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        EMPTY,
        BACKGROUND,
        FOREGROUND
    }

    public C21069v6(@NonNull C20635f4 c20635f4, @NonNull C21042u6 c21042u6, @NonNull a aVar) {
        this(c20635f4, c21042u6, aVar, new C20853n6(c20635f4, c21042u6), new C20826m6(c20635f4, c21042u6), new C20094K0(c20635f4.m132090g()));
    }

    @VisibleForTesting
    public C21069v6(@NonNull C20635f4 c20635f4, @NonNull C21042u6 c21042u6, @NonNull a aVar, @NonNull InterfaceC20880o6<C20934q6> interfaceC20880o6, @NonNull InterfaceC20880o6<C20934q6> interfaceC20880o7, @NonNull C20094K0 c20094k0) {
        this.f148943h = null;
        this.f148936a = c20635f4;
        this.f148938c = aVar;
        this.f148940e = interfaceC20880o6;
        this.f148941f = interfaceC20880o7;
        this.f148937b = c21042u6;
        this.f148939d = c20094k0;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20907p6 m133143a(@NonNull C20766k0 c20766k0) {
        long jM132422e = c20766k0.m132422e();
        C20907p6 c20907p6M132565a = ((AbstractC20799l6) this.f148940e).m132565a(new C20934q6(jM132422e, c20766k0.m132423f()));
        this.f148943h = b.FOREGROUND;
        this.f148936a.m132095l().m131479c();
        this.f148938c.mo132108a(C20766k0.m132398a(c20766k0, this.f148939d), m133144a(c20907p6M132565a, jM132422e));
        return c20907p6M132565a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C21096w6 m133144a(@NonNull C20907p6 c20907p6, long j3) {
        return new C21096w6().m133321c(c20907p6.m132757c()).m133316a(c20907p6.m132760e()).m133319b(c20907p6.m132753a(j3)).m133317a(c20907p6.m132761f());
    }

    /* JADX INFO: renamed from: a */
    private boolean m133145a(@Nullable C20907p6 c20907p6, @NonNull C20766k0 c20766k0) {
        if (c20907p6 == null) {
            return false;
        }
        if (c20907p6.m132756b(c20766k0.m132422e())) {
            return true;
        }
        m133146b(c20907p6, c20766k0);
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m133146b(@NonNull C20907p6 c20907p6, @Nullable C20766k0 c20766k0) {
        if (c20907p6.m132762h()) {
            this.f148938c.mo132108a(C20766k0.m132396a(c20766k0), new C21096w6().m133321c(c20907p6.m132757c()).m133317a(c20907p6.m132761f()).m133316a(c20907p6.m132760e()).m133319b(c20907p6.m132755b()));
            c20907p6.m132754a(false);
        }
        c20907p6.m132763i();
    }

    /* JADX INFO: renamed from: e */
    private void m133147e(@NonNull C20766k0 c20766k0) {
        if (this.f148943h == null) {
            C20907p6 c20907p6M132567b = ((AbstractC20799l6) this.f148940e).m132567b();
            if (m133145a(c20907p6M132567b, c20766k0)) {
                this.f148942g = c20907p6M132567b;
                this.f148943h = b.FOREGROUND;
                return;
            }
            C20907p6 c20907p6M132567b2 = ((AbstractC20799l6) this.f148941f).m132567b();
            if (m133145a(c20907p6M132567b2, c20766k0)) {
                this.f148942g = c20907p6M132567b2;
                this.f148943h = b.BACKGROUND;
            } else {
                this.f148942g = null;
                this.f148943h = b.EMPTY;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m133148a() {
        C20907p6 c20907p6;
        c20907p6 = this.f148942g;
        return c20907p6 == null ? RealConnection.IDLE_CONNECTION_HEALTHY_NS : c20907p6.m132757c() - 1;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C21096w6 m133149b(@NonNull C20766k0 c20766k0) {
        return m133144a(m133150c(c20766k0), c20766k0.m132422e());
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public synchronized C20907p6 m133150c(@NonNull C20766k0 c20766k0) {
        try {
            m133147e(c20766k0);
            b bVar = this.f148943h;
            b bVar2 = b.EMPTY;
            if (bVar != bVar2 && !m133145a(this.f148942g, c20766k0)) {
                this.f148943h = bVar2;
                this.f148942g = null;
            }
            int iOrdinal = this.f148943h.ordinal();
            if (iOrdinal == 1) {
                this.f148942g.m132758c(c20766k0.m132422e());
                return this.f148942g;
            }
            if (iOrdinal == 2) {
                return this.f148942g;
            }
            this.f148943h = b.BACKGROUND;
            long jM132422e = c20766k0.m132422e();
            C20907p6 c20907p6M132565a = ((AbstractC20799l6) this.f148941f).m132565a(new C20934q6(jM132422e, c20766k0.m132423f()));
            if (this.f148936a.m132105w().m130476m()) {
                this.f148938c.mo132108a(C20766k0.m132398a(c20766k0, this.f148939d), m133144a(c20907p6M132565a, c20766k0.m132422e()));
            } else if (c20766k0.m132431n() == EnumC20767k1.EVENT_TYPE_FIRST_ACTIVATION.m132437b()) {
                this.f148938c.mo132108a(c20766k0, m133144a(c20907p6M132565a, jM132422e));
                this.f148938c.mo132108a(C20766k0.m132398a(c20766k0, this.f148939d), m133144a(c20907p6M132565a, jM132422e));
            }
            this.f148942g = c20907p6M132565a;
            return c20907p6M132565a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m133151d(@NonNull C20766k0 c20766k0) {
        try {
            m133147e(c20766k0);
            int iOrdinal = this.f148943h.ordinal();
            if (iOrdinal == 0) {
                this.f148942g = m133143a(c20766k0);
            } else if (iOrdinal == 1) {
                m133146b(this.f148942g, c20766k0);
                this.f148942g = m133143a(c20766k0);
            } else if (iOrdinal == 2) {
                if (m133145a(this.f148942g, c20766k0)) {
                    this.f148942g.m132758c(c20766k0.m132422e());
                } else {
                    this.f148942g = m133143a(c20766k0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C21096w6 m133152f(@NonNull C20766k0 c20766k0) {
        C20907p6 c20907p6M132567b;
        if (this.f148943h == null) {
            c20907p6M132567b = ((AbstractC20799l6) this.f148940e).m132567b();
            if (c20907p6M132567b == null ? false : c20907p6M132567b.m132756b(c20766k0.m132422e())) {
                c20907p6M132567b = ((AbstractC20799l6) this.f148941f).m132567b();
                if (c20907p6M132567b != null ? c20907p6M132567b.m132756b(c20766k0.m132422e()) : false) {
                    c20907p6M132567b = null;
                }
            }
        } else {
            c20907p6M132567b = this.f148942g;
        }
        if (c20907p6M132567b != null) {
            return new C21096w6().m133321c(c20907p6M132567b.m132757c()).m133316a(c20907p6M132567b.m132760e()).m133319b(c20907p6M132567b.m132759d()).m133317a(c20907p6M132567b.m132761f());
        }
        long jM132423f = c20766k0.m132423f();
        long jM133096a = this.f148937b.m133096a();
        C21017t8 c21017t8M132092i = this.f148936a.m132092i();
        EnumC21177z6 enumC21177z6 = EnumC21177z6.BACKGROUND;
        c21017t8M132092i.m133028a(jM133096a, enumC21177z6, jM132423f);
        return new C21096w6().m133321c(jM133096a).m133317a(enumC21177z6).m133316a(0L).m133319b(0L);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m133153g(@NonNull C20766k0 c20766k0) {
        try {
            m133150c(c20766k0).m132754a(false);
            b bVar = this.f148943h;
            b bVar2 = b.EMPTY;
            if (bVar != bVar2) {
                m133146b(this.f148942g, c20766k0);
            }
            this.f148943h = bVar2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
