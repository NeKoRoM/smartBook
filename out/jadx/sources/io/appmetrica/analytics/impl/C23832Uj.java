package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Uj */
/* JADX INFO: loaded from: classes5.dex */
public final class C23832Uj {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f163922a;

    /* JADX INFO: renamed from: b */
    public final C23808Tj f163923b;

    /* JADX INFO: renamed from: c */
    public final C24096f5 f163924c;

    /* JADX INFO: renamed from: d */
    public final C23559J9 f163925d;

    /* JADX INFO: renamed from: e */
    public final AbstractC24117g f163926e;

    /* JADX INFO: renamed from: f */
    public final AbstractC24117g f163927f;

    /* JADX INFO: renamed from: g */
    public C23497Gj f163928g;

    /* JADX INFO: renamed from: h */
    public int f163929h = 0;

    public C23832Uj(C24123g5 c24123g5, C23808Tj c23808Tj, C24096f5 c24096f5, C24074ea c24074ea, C23480G2 c23480g2, C23559J9 c23559j9) {
        this.f163922a = c24123g5;
        this.f163924c = c24096f5;
        this.f163926e = c24074ea;
        this.f163927f = c23480g2;
        this.f163923b = c23808Tj;
        this.f163925d = c23559j9;
    }

    /* JADX INFO: renamed from: a */
    public static C23880Wj m144639a(C23497Gj c23497Gj, long j3) {
        C23880Wj c23880Wj = new C23880Wj();
        c23880Wj.f164086a = c23497Gj.f163289d;
        long andIncrement = c23497Gj.f163291f.getAndIncrement();
        C23904Xj c23904Xj = c23497Gj.f163287b;
        c23904Xj.m144737a(C23904Xj.f164154g, Long.valueOf(c23497Gj.f163291f.get()));
        c23904Xj.m144739b();
        c23880Wj.f164087b = andIncrement;
        C23904Xj c23904Xj2 = c23497Gj.f163287b;
        long j4 = j3 - c23497Gj.f163290e;
        c23497Gj.f163295j = j4;
        c23904Xj2.m144737a(C23904Xj.f164152e, Long.valueOf(j4));
        c23880Wj.f164088c = TimeUnit.MILLISECONDS.toSeconds(c23497Gj.f163295j);
        c23880Wj.f164089d = c23497Gj.f163288c.f163464a;
        return c23880Wj;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m144640a() {
        C23497Gj c23497Gj;
        c23497Gj = this.f163928g;
        return c23497Gj == null ? RealConnection.IDLE_CONNECTION_HEALTHY_NS : c23497Gj.f163289d - 1;
    }

    /* JADX INFO: renamed from: a */
    public final C23497Gj m144641a(C23794T5 c23794t5) {
        this.f163922a.f164850n.info("Start foreground session", new Object[0]);
        long j3 = c23794t5.f163866i;
        AbstractC24117g abstractC24117g = this.f163926e;
        C23521Hj c23521Hj = new C23521Hj(j3, c23794t5.f163867j);
        abstractC24117g.getClass();
        C23497Gj c23497GjM145150a = abstractC24117g.m145150a(c23521Hj);
        this.f163929h = 3;
        this.f163922a.f164853q.m145614b();
        C24096f5 c24096f5 = this.f163924c;
        c24096f5.f164767a.f164851o.m145325a(C23794T5.m144586a(c23794t5, this.f163925d), m144639a(c23497GjM145150a, j3));
        return c23497GjM145150a;
    }

    /* JADX INFO: renamed from: a */
    public final void m144642a(C23497Gj c23497Gj, C23794T5 c23794t5) {
        if (c23497Gj.f163292g && c23497Gj.f163289d > 0) {
            C24096f5 c24096f5 = this.f163924c;
            C23794T5 c23794t5M144587a = C23794T5.m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_ALIVE);
            C23880Wj c23880Wj = new C23880Wj();
            c23880Wj.f164086a = c23497Gj.f163289d;
            c23880Wj.f164089d = c23497Gj.f163288c.f163464a;
            long andIncrement = c23497Gj.f163291f.getAndIncrement();
            C23904Xj c23904Xj = c23497Gj.f163287b;
            c23904Xj.m144737a(C23904Xj.f164154g, Long.valueOf(c23497Gj.f163291f.get()));
            c23904Xj.m144739b();
            c23880Wj.f164087b = andIncrement;
            c23880Wj.f164088c = TimeUnit.MILLISECONDS.toSeconds(Math.max(c23497Gj.f163294i - c23497Gj.f163290e, c23497Gj.f163295j));
            c24096f5.f164767a.f164851o.m145325a(c23794t5M144587a, c23880Wj);
            if (c23497Gj.f163292g) {
                c23497Gj.f163292g = false;
                C23904Xj c23904Xj2 = c23497Gj.f163287b;
                c23904Xj2.m144737a(C23904Xj.f164156i, Boolean.FALSE);
                c23904Xj2.m144739b();
            }
        }
        PublicLogger publicLogger = this.f163922a.f164850n;
        int iOrdinal = c23497Gj.f163288c.f163464a.ordinal();
        if (iOrdinal == 0) {
            publicLogger.info("Finish foreground session", new Object[0]);
        } else if (iOrdinal == 1) {
            publicLogger.info("Finish background session", new Object[0]);
        }
        synchronized (c23497Gj) {
            C23904Xj c23904Xj3 = c23497Gj.f163287b;
            c23904Xj3.getClass();
            c23904Xj3.f164159c = new C23968ab();
            c23904Xj3.m144739b();
            c23497Gj.f163293h = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C23497Gj m144643b(C23794T5 c23794t5) {
        try {
            if (this.f163929h == 0) {
                C23497Gj c23497GjM145153b = this.f163926e.m145153b();
                if (c23497GjM145153b != null) {
                    if (c23497GjM145153b.m144203a(c23794t5.f163866i)) {
                        this.f163928g = c23497GjM145153b;
                        this.f163929h = 3;
                    } else {
                        m144642a(c23497GjM145153b, c23794t5);
                    }
                }
                C23497Gj c23497GjM145153b2 = this.f163927f.m145153b();
                if (c23497GjM145153b2 != null) {
                    if (c23497GjM145153b2.m144203a(c23794t5.f163866i)) {
                        this.f163928g = c23497GjM145153b2;
                        this.f163929h = 2;
                    } else {
                        m144642a(c23497GjM145153b2, c23794t5);
                    }
                }
                this.f163928g = null;
                this.f163929h = 1;
            }
            if (this.f163929h != 1) {
                C23497Gj c23497Gj = this.f163928g;
                if (c23497Gj != null) {
                    if (!c23497Gj.m144203a(c23794t5.f163866i)) {
                        m144642a(c23497Gj, c23794t5);
                    }
                }
                this.f163929h = 1;
                this.f163928g = null;
            }
            int iM144245a = AbstractC23533I7.m144245a(this.f163929h);
            if (iM144245a == 1) {
                C23497Gj c23497Gj2 = this.f163928g;
                long j3 = c23794t5.f163866i;
                c23497Gj2.f163294i = j3;
                C23904Xj c23904Xj = c23497Gj2.f163287b;
                c23904Xj.m144737a(C23904Xj.f164151d, Long.valueOf(j3));
                c23904Xj.m144739b();
                return this.f163928g;
            }
            if (iM144245a == 2) {
                return this.f163928g;
            }
            this.f163922a.f164850n.info("Start background session", new Object[0]);
            this.f163929h = 2;
            long j4 = c23794t5.f163866i;
            AbstractC24117g abstractC24117g = this.f163927f;
            C23521Hj c23521Hj = new C23521Hj(j4, c23794t5.f163867j);
            abstractC24117g.getClass();
            C23497Gj c23497GjM145150a = abstractC24117g.m145150a(c23521Hj);
            if (this.f163922a.f164858v.m145859c()) {
                C24096f5 c24096f5 = this.f163924c;
                c24096f5.f164767a.f164851o.m145325a(C23794T5.m144586a(c23794t5, this.f163925d), m144639a(c23497GjM145150a, c23794t5.f163866i));
            } else {
                int i3 = c23794t5.f163861d;
                EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
                if (i3 == 6145) {
                    C24096f5 c24096f6 = this.f163924c;
                    c24096f6.f164767a.f164851o.m145325a(c23794t5, m144639a(c23497GjM145150a, j4));
                    C24096f5 c24096f7 = this.f163924c;
                    c24096f7.f164767a.f164851o.m145325a(C23794T5.m144586a(c23794t5, this.f163925d), m144639a(c23497GjM145150a, j4));
                }
            }
            this.f163928g = c23497GjM145150a;
            return c23497GjM145150a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m144644c(C23794T5 c23794t5) {
        try {
            if (this.f163929h == 0) {
                C23497Gj c23497GjM145153b = this.f163926e.m145153b();
                if (c23497GjM145153b != null) {
                    if (c23497GjM145153b.m144203a(c23794t5.f163866i)) {
                        this.f163928g = c23497GjM145153b;
                        this.f163929h = 3;
                    } else {
                        m144642a(c23497GjM145153b, c23794t5);
                    }
                }
                C23497Gj c23497GjM145153b2 = this.f163927f.m145153b();
                if (c23497GjM145153b2 != null) {
                    if (c23497GjM145153b2.m144203a(c23794t5.f163866i)) {
                        this.f163928g = c23497GjM145153b2;
                        this.f163929h = 2;
                    } else {
                        m144642a(c23497GjM145153b2, c23794t5);
                    }
                }
                this.f163928g = null;
                this.f163929h = 1;
            }
            int iM144245a = AbstractC23533I7.m144245a(this.f163929h);
            if (iM144245a == 0) {
                this.f163928g = m144641a(c23794t5);
            } else if (iM144245a == 1) {
                m144642a(this.f163928g, c23794t5);
                this.f163928g = m144641a(c23794t5);
            } else if (iM144245a == 2) {
                C23497Gj c23497Gj = this.f163928g;
                if (c23497Gj != null) {
                    if (c23497Gj.m144203a(c23794t5.f163866i)) {
                        C23497Gj c23497Gj2 = this.f163928g;
                        long j3 = c23794t5.f163866i;
                        c23497Gj2.f163294i = j3;
                        C23904Xj c23904Xj = c23497Gj2.f163287b;
                        c23904Xj.m144737a(C23904Xj.f164151d, Long.valueOf(j3));
                        c23904Xj.m144739b();
                    } else {
                        m144642a(c23497Gj, c23794t5);
                    }
                }
                this.f163928g = m144641a(c23794t5);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
