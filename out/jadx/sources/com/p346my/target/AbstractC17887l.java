package com.p346my.target;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.p346my.target.common.MyTargetManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.l */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17887l {

    /* JADX INFO: renamed from: f */
    public static String f128422f = "ad.mail.ru";

    /* JADX INFO: renamed from: g */
    public static String f128423g = "https://";

    /* JADX INFO: renamed from: a */
    public final a f128424a;

    /* JADX INFO: renamed from: b */
    public final C17853j f128425b;

    /* JADX INFO: renamed from: c */
    public final C18024s5.a f128426c;

    /* JADX INFO: renamed from: d */
    public String f128427d;

    /* JADX INFO: renamed from: e */
    public b f128428e;

    /* JADX INFO: renamed from: com.my.target.l$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC18035t mo116604a();

        /* JADX INFO: renamed from: b */
        AbstractC17968p mo116605b();

        /* JADX INFO: renamed from: c */
        boolean mo116606c();

        /* JADX INFO: renamed from: d */
        AbstractC17951o mo116607d();
    }

    /* JADX INFO: renamed from: com.my.target.l$b */
    /* JADX INFO: loaded from: classes7.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m);
    }

    public AbstractC17887l(a aVar, C17853j c17853j, C18024s5.a aVar2) {
        this.f128424a = aVar;
        this.f128425b = c17853j;
        this.f128426c = aVar2;
    }

    /* JADX INFO: renamed from: a */
    public static void m117187a(C18024s5 c18024s5, int i3, long j3) {
        c18024s5.m117898a(i3, System.currentTimeMillis() - j3);
    }

    /* JADX INFO: renamed from: b */
    public static long m117188b(C18024s5 c18024s5, int i3, long j3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c18024s5.m117902b(i3, jCurrentTimeMillis - j3);
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC17887l m117189a(b bVar) {
        this.f128428e = bVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC17887l mo117190a(final C18024s5 c18024s5, Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (!MyTargetManager.isSdkInitialized()) {
            MyTargetManager.initSdk(applicationContext);
        }
        AbstractC17733c0.m116546a(new Runnable() { // from class: com.my.target.rc
            @Override // java.lang.Runnable
            public final void run() {
                this.f129066b.m117201b(c18024s5, applicationContext);
            }
        });
        return this;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC17985q m117191a(AbstractC17985q abstractC17985q, C17921n c17921n, Context context) {
        AbstractC17968p abstractC17968pMo116605b;
        return (abstractC17985q == null || (abstractC17968pMo116605b = this.f128424a.mo116605b()) == null) ? abstractC17985q : abstractC17968pMo116605b.mo116489a(abstractC17985q, this.f128425b, c17921n, context);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC17985q m117192a(List list, AbstractC17985q abstractC17985q, AbstractC17951o abstractC17951o, C18117y1 c18117y1, C18024s5 c18024s5, C17921n c17921n, Context context) {
        if (list.size() <= 0) {
            return abstractC17985q;
        }
        Iterator it = list.iterator();
        AbstractC17985q abstractC17985q2 = abstractC17985q;
        while (it.hasNext()) {
            abstractC17985q2 = (AbstractC17985q) m117193a((C18018s) it.next(), abstractC17985q2, abstractC17951o, c18117y1, c18024s5, c17921n, context).f129246b;
        }
        return abstractC17985q2;
    }

    /* JADX INFO: renamed from: a */
    public C18051u m117193a(C18018s c18018s, AbstractC17985q abstractC17985q, AbstractC17951o abstractC17951o, C18117y1 c18117y1, C18024s5 c18024s5, C17921n c17921n, Context context) {
        AbstractC17985q abstractC17985qM117192a = abstractC17985q;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17735c2 c17735c2M116485a = c18117y1.m116485a(c18018s.f129083b, null, context);
        m117187a(c18024s5, 1, jCurrentTimeMillis);
        if (!c17735c2M116485a.m116563d()) {
            return new C18051u(c17735c2M116485a, abstractC17985qM117192a);
        }
        C17779ea.m116730a(c18018s.m117805a("serviceRequested"), context);
        int iMo116565a = abstractC17985qM117192a != null ? abstractC17985q.mo116565a() : 0;
        String str = (String) c17735c2M116485a.m116562c();
        if (str != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AbstractC17985q abstractC17985qMo116413a = abstractC17951o.mo116413a(str, c18018s, abstractC17985q, this.f128425b, this.f128426c, c18024s5, null, c17921n, context);
            m117187a(c18024s5, 2, jCurrentTimeMillis2);
            abstractC17985qM117192a = m117192a(c18018s.m117799D(), abstractC17985qMo116413a, abstractC17951o, c18117y1, c18024s5, c17921n, context);
        }
        AbstractC17985q abstractC17985q2 = abstractC17985qM117192a;
        if (iMo116565a == (abstractC17985q2 != null ? abstractC17985q2.mo116565a() : 0)) {
            C17779ea.m116730a(c18018s.m117805a("serviceAnswerEmpty"), context);
            C18018s c18018sM117862w = c18018s.m117862w();
            if (c18018sM117862w != null) {
                abstractC17985q2 = (AbstractC17985q) m117193a(c18018sM117862w, abstractC17985q2, abstractC17951o, c18117y1, c18024s5, c17921n, context).f129246b;
            }
        }
        return new C18051u(c17735c2M116485a, abstractC17985q2);
    }

    /* JADX INFO: renamed from: a */
    public C18051u mo116603a(C18018s c18018s, C18117y1 c18117y1, Map map, Context context) {
        C17735c2 c17735c2M116486b = c18117y1.m116486b(c18018s.f129083b, c18018s.f129082a, map, context);
        if (c17735c2M116486b.m116563d()) {
            return new C18051u(c17735c2M116486b, (String) c17735c2M116486b.m116562c());
        }
        this.f128427d = c17735c2M116486b.m116560a();
        return new C18051u(c17735c2M116486b, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m117194a(C17735c2 c17735c2, b bVar) {
        C17904m c17904m;
        if (c17735c2 == null) {
            c17904m = C17904m.f128492c;
        } else {
            int iM116561b = c17735c2.m116561b();
            String str = iM116561b + " – " + c17735c2.m116560a();
            if (iM116561b == 403) {
                c17904m = C17904m.f128495f;
            } else if (iM116561b == 404) {
                c17904m = C17904m.f128496g;
            } else if (iM116561b == 408) {
                c17904m = C17904m.f128494e;
            } else if (iM116561b != 500) {
                if (iM116561b != 504) {
                    bVar.mo116471a(null, iM116561b == 200 ? C17904m.f128499j : C17904m.m117284a(1000, str));
                    return;
                }
                c17904m = C17904m.f128494e;
            } else {
                c17904m = C17904m.f128497h;
            }
        }
        bVar.mo116471a(null, c17904m);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117195a(AbstractC17985q abstractC17985q, C17904m c17904m) {
        b bVar = this.f128428e;
        if (bVar != null) {
            bVar.mo116471a(abstractC17985q, c17904m);
            this.f128428e = null;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m117198a(final AbstractC17985q abstractC17985q, final C17904m c17904m, C18024s5 c18024s5, Context context) {
        c18024s5.m117903b(context);
        if (this.f128428e == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            AbstractC17733c0.m116553e(new Runnable() { // from class: com.my.target.qc
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128989b.m117195a(abstractC17985q, c17904m);
                }
            });
        } else {
            this.f128428e.mo116471a(abstractC17985q, c17904m);
            this.f128428e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo117197a(final C18024s5 c18024s5, final Context context, final b bVar) {
        AbstractC17738c5.m116592c(context);
        if (!C18117y1.m118287a(context)) {
            bVar.mo116471a(null, C17904m.f128493d);
            return;
        }
        final C17702a8 c17702a8M116432a = C17702a8.m116432a(context);
        final ArrayList arrayList = new ArrayList();
        String strM116447f = c17702a8M116432a.m116447f();
        if (!TextUtils.isEmpty(strM116447f)) {
            Collections.addAll(arrayList, strM116447f.split(StringUtils.COMMA));
        }
        arrayList.add(f128422f);
        final AbstractC18035t abstractC18035tMo116604a = this.f128424a.mo116604a();
        abstractC18035tMo116604a.mo117943a((String) arrayList.get(0), this.f128425b, c18024s5, context, new AbstractC18035t.b() { // from class: com.my.target.pc
            @Override // com.p346my.target.AbstractC18035t.b
            /* JADX INFO: renamed from: a */
            public final void mo117611a(C18018s c18018s, String str) {
                this.f128826a.m117199a(c18024s5, arrayList, abstractC18035tMo116604a, c17702a8M116432a, context, bVar, c18018s, str);
            }
        });
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m117199a(C18018s c18018s, String str, C18024s5 c18024s5, List list, AbstractC18035t abstractC18035t, C17702a8 c17702a8, Context context, b bVar) {
        long j3;
        String str2;
        if (c18018s == null) {
            bVar.mo116471a(null, C17904m.f128504o);
            return;
        }
        C18117y1 c18117y1M118286a = C18117y1.m118286a();
        c18024s5.m117901b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        int size = list.size() - 1;
        int i3 = 0;
        C17735c2 c17735c2 = null;
        while (true) {
            if (i3 <= size) {
                String str3 = (String) list.get(i3);
                StringBuilder sb2 = new StringBuilder();
                C17735c2 c17735c3 = c17735c2;
                sb2.append(f128423g);
                sb2.append(str3);
                sb2.append("/mobile/");
                j3 = jCurrentTimeMillis;
                C18051u c18051uMo116603a = mo116603a(abstractC18035t.m117942a(sb2.toString(), this.f128425b, c18018s.f129082a), c18117y1M118286a, map, context);
                C17735c2 c17735c4 = (C17735c2) c18051uMo116603a.f129245a;
                c17735c2 = c17735c4 != null ? c17735c4 : c17735c3;
                String str4 = (String) c18051uMo116603a.f129246b;
                if (AbstractC17951o.m117487a(str4)) {
                    str2 = str4;
                    break;
                } else if (i3 != size) {
                    if (sb.length() != 0) {
                        sb.append(StringUtils.COMMA);
                    }
                    sb.append(str3);
                    map.put("X-Failed-Hosts", sb.toString());
                    i3++;
                    jCurrentTimeMillis = j3;
                }
            } else {
                j3 = jCurrentTimeMillis;
            }
            str2 = null;
            break;
        }
        if (str2 == null) {
            m117194a(c17735c2, bVar);
            return;
        }
        long jM117188b = m117188b(c18024s5, 1, j3);
        List arrayList = new ArrayList();
        AbstractC17951o abstractC17951oMo116607d = this.f128424a.mo116607d();
        C17921n c17921nM117356b = C17921n.m117356b();
        AbstractC17985q abstractC17985qMo116413a = abstractC17951oMo116607d.mo116413a(str2, c18018s, null, this.f128425b, this.f128426c, c18024s5, arrayList, c17921nM117356b, context);
        m117188b(c18024s5, 2, jM117188b);
        c17702a8.m116448f(arrayList.isEmpty() ? null : TextUtils.join(StringUtils.COMMA, arrayList));
        if (this.f128424a.mo116606c()) {
            abstractC17985qMo116413a = m117192a(c18018s.m117799D(), abstractC17985qMo116413a, abstractC17951oMo116607d, c18117y1M118286a, c18024s5, c17921nM117356b, context);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AbstractC17985q abstractC17985qM117191a = m117191a(abstractC17985qMo116413a, c17921nM117356b, context);
        m117188b(c18024s5, 3, jCurrentTimeMillis2);
        bVar.mo116471a(abstractC17985qM117191a, c17921nM117356b.m117357a());
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m117201b(final C18024s5 c18024s5, final Context context) {
        mo117197a(c18024s5, context, new b() { // from class: com.my.target.oc
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128767a.m117198a(c18024s5, context, abstractC17985q, c17904m);
            }
        });
    }
}
