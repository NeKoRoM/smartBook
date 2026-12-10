package com.applovin.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.applovin.exoplayer2.common.base.MoreObjects;
import java.util.Collection;
import java.util.Locale;

/* JADX INFO: renamed from: com.applovin.impl.uo */
/* JADX INFO: loaded from: classes6.dex */
public class C5176uo implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: A */
    public static final InterfaceC4781o2.a f59712A;

    /* JADX INFO: renamed from: y */
    public static final C5176uo f59713y;

    /* JADX INFO: renamed from: z */
    public static final C5176uo f59714z;

    /* JADX INFO: renamed from: a */
    public final int f59715a;

    /* JADX INFO: renamed from: b */
    public final int f59716b;

    /* JADX INFO: renamed from: c */
    public final int f59717c;

    /* JADX INFO: renamed from: d */
    public final int f59718d;

    /* JADX INFO: renamed from: f */
    public final int f59719f;

    /* JADX INFO: renamed from: g */
    public final int f59720g;

    /* JADX INFO: renamed from: h */
    public final int f59721h;

    /* JADX INFO: renamed from: i */
    public final int f59722i;

    /* JADX INFO: renamed from: j */
    public final int f59723j;

    /* JADX INFO: renamed from: k */
    public final int f59724k;

    /* JADX INFO: renamed from: l */
    public final boolean f59725l;

    /* JADX INFO: renamed from: m */
    public final AbstractC4283db f59726m;

    /* JADX INFO: renamed from: n */
    public final AbstractC4283db f59727n;

    /* JADX INFO: renamed from: o */
    public final int f59728o;

    /* JADX INFO: renamed from: p */
    public final int f59729p;

    /* JADX INFO: renamed from: q */
    public final int f59730q;

    /* JADX INFO: renamed from: r */
    public final AbstractC4283db f59731r;

    /* JADX INFO: renamed from: s */
    public final AbstractC4283db f59732s;

    /* JADX INFO: renamed from: t */
    public final int f59733t;

    /* JADX INFO: renamed from: u */
    public final boolean f59734u;

    /* JADX INFO: renamed from: v */
    public final boolean f59735v;

    /* JADX INFO: renamed from: w */
    public final boolean f59736w;

    /* JADX INFO: renamed from: x */
    public final AbstractC4431hb f59737x;

    /* JADX INFO: renamed from: com.applovin.impl.uo$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private int f59738a;

        /* JADX INFO: renamed from: b */
        private int f59739b;

        /* JADX INFO: renamed from: c */
        private int f59740c;

        /* JADX INFO: renamed from: d */
        private int f59741d;

        /* JADX INFO: renamed from: e */
        private int f59742e;

        /* JADX INFO: renamed from: f */
        private int f59743f;

        /* JADX INFO: renamed from: g */
        private int f59744g;

        /* JADX INFO: renamed from: h */
        private int f59745h;

        /* JADX INFO: renamed from: i */
        private int f59746i;

        /* JADX INFO: renamed from: j */
        private int f59747j;

        /* JADX INFO: renamed from: k */
        private boolean f59748k;

        /* JADX INFO: renamed from: l */
        private AbstractC4283db f59749l;

        /* JADX INFO: renamed from: m */
        private AbstractC4283db f59750m;

        /* JADX INFO: renamed from: n */
        private int f59751n;

        /* JADX INFO: renamed from: o */
        private int f59752o;

        /* JADX INFO: renamed from: p */
        private int f59753p;

        /* JADX INFO: renamed from: q */
        private AbstractC4283db f59754q;

        /* JADX INFO: renamed from: r */
        private AbstractC4283db f59755r;

        /* JADX INFO: renamed from: s */
        private int f59756s;

        /* JADX INFO: renamed from: t */
        private boolean f59757t;

        /* JADX INFO: renamed from: u */
        private boolean f59758u;

        /* JADX INFO: renamed from: v */
        private boolean f59759v;

        /* JADX INFO: renamed from: w */
        private AbstractC4431hb f59760w;

        public a() {
            this.f59738a = Integer.MAX_VALUE;
            this.f59739b = Integer.MAX_VALUE;
            this.f59740c = Integer.MAX_VALUE;
            this.f59741d = Integer.MAX_VALUE;
            this.f59746i = Integer.MAX_VALUE;
            this.f59747j = Integer.MAX_VALUE;
            this.f59748k = true;
            this.f59749l = AbstractC4283db.m47271h();
            this.f59750m = AbstractC4283db.m47271h();
            this.f59751n = 0;
            this.f59752o = Integer.MAX_VALUE;
            this.f59753p = Integer.MAX_VALUE;
            this.f59754q = AbstractC4283db.m47271h();
            this.f59755r = AbstractC4283db.m47271h();
            this.f59756s = 0;
            this.f59757t = false;
            this.f59758u = false;
            this.f59759v = false;
            this.f59760w = AbstractC4431hb.m48473h();
        }

        public a(Context context) {
            this();
            mo49440a(context);
            mo49441a(context, true);
        }

        protected a(Bundle bundle) {
            String strM53027b = C5176uo.m53027b(6);
            C5176uo c5176uo = C5176uo.f59713y;
            this.f59738a = bundle.getInt(strM53027b, c5176uo.f59715a);
            this.f59739b = bundle.getInt(C5176uo.m53027b(7), c5176uo.f59716b);
            this.f59740c = bundle.getInt(C5176uo.m53027b(8), c5176uo.f59717c);
            this.f59741d = bundle.getInt(C5176uo.m53027b(9), c5176uo.f59718d);
            this.f59742e = bundle.getInt(C5176uo.m53027b(10), c5176uo.f59719f);
            this.f59743f = bundle.getInt(C5176uo.m53027b(11), c5176uo.f59720g);
            this.f59744g = bundle.getInt(C5176uo.m53027b(12), c5176uo.f59721h);
            this.f59745h = bundle.getInt(C5176uo.m53027b(13), c5176uo.f59722i);
            this.f59746i = bundle.getInt(C5176uo.m53027b(14), c5176uo.f59723j);
            this.f59747j = bundle.getInt(C5176uo.m53027b(15), c5176uo.f59724k);
            this.f59748k = bundle.getBoolean(C5176uo.m53027b(16), c5176uo.f59725l);
            this.f59749l = AbstractC4283db.m47269c((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C5176uo.m53027b(17)), new String[0]));
            this.f59750m = m53030a((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C5176uo.m53027b(1)), new String[0]));
            this.f59751n = bundle.getInt(C5176uo.m53027b(2), c5176uo.f59728o);
            this.f59752o = bundle.getInt(C5176uo.m53027b(18), c5176uo.f59729p);
            this.f59753p = bundle.getInt(C5176uo.m53027b(19), c5176uo.f59730q);
            this.f59754q = AbstractC4283db.m47269c((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C5176uo.m53027b(20)), new String[0]));
            this.f59755r = m53030a((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C5176uo.m53027b(3)), new String[0]));
            this.f59756s = bundle.getInt(C5176uo.m53027b(4), c5176uo.f59733t);
            this.f59757t = bundle.getBoolean(C5176uo.m53027b(5), c5176uo.f59734u);
            this.f59758u = bundle.getBoolean(C5176uo.m53027b(21), c5176uo.f59735v);
            this.f59759v = bundle.getBoolean(C5176uo.m53027b(22), c5176uo.f59736w);
            this.f59760w = AbstractC4431hb.m48470a((Collection) AbstractC5126tb.m52617a((int[]) MoreObjects.firstNonNull(bundle.getIntArray(C5176uo.m53027b(23)), new int[0])));
        }

        /* JADX INFO: renamed from: a */
        private static AbstractC4283db m53030a(String[] strArr) {
            AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
            for (String str : (String[]) AbstractC4198b1.m46363a(strArr)) {
                aVarM47270f.m47277b(AbstractC5288xp.m53991f((String) AbstractC4198b1.m46363a((Object) str)));
            }
            return aVarM47270f.m47276a();
        }

        /* JADX INFO: renamed from: b */
        private void m53032b(Context context) {
            CaptioningManager captioningManager;
            if ((AbstractC5288xp.f60487a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f59756s = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f59755r = AbstractC4283db.m47260a(AbstractC5288xp.m53936a(locale));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public a mo49439a(int i3, int i4, boolean z2) {
            this.f59746i = i3;
            this.f59747j = i4;
            this.f59748k = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo49440a(Context context) {
            if (AbstractC5288xp.f60487a >= 19) {
                m53032b(context);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo49441a(Context context, boolean z2) {
            Point pointM53978c = AbstractC5288xp.m53978c(context);
            return mo49439a(pointM53978c.x, pointM53978c.y, z2);
        }

        /* JADX INFO: renamed from: a */
        public C5176uo mo49442a() {
            return new C5176uo(this);
        }
    }

    static {
        C5176uo c5176uoMo49442a = new a().mo49442a();
        f59713y = c5176uoMo49442a;
        f59714z = c5176uoMo49442a;
        f59712A = new InterfaceC4781o2.a() { // from class: com.applovin.impl.n70
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return C5176uo.m53025a(bundle);
            }
        };
    }

    protected C5176uo(a aVar) {
        this.f59715a = aVar.f59738a;
        this.f59716b = aVar.f59739b;
        this.f59717c = aVar.f59740c;
        this.f59718d = aVar.f59741d;
        this.f59719f = aVar.f59742e;
        this.f59720g = aVar.f59743f;
        this.f59721h = aVar.f59744g;
        this.f59722i = aVar.f59745h;
        this.f59723j = aVar.f59746i;
        this.f59724k = aVar.f59747j;
        this.f59725l = aVar.f59748k;
        this.f59726m = aVar.f59749l;
        this.f59727n = aVar.f59750m;
        this.f59728o = aVar.f59751n;
        this.f59729p = aVar.f59752o;
        this.f59730q = aVar.f59753p;
        this.f59731r = aVar.f59754q;
        this.f59732s = aVar.f59755r;
        this.f59733t = aVar.f59756s;
        this.f59734u = aVar.f59757t;
        this.f59735v = aVar.f59758u;
        this.f59736w = aVar.f59759v;
        this.f59737x = aVar.f59760w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5176uo m53025a(Bundle bundle) {
        return new a(bundle).mo49442a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m53027b(int i3) {
        return Integer.toString(i3, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C5176uo c5176uo = (C5176uo) obj;
        return this.f59715a == c5176uo.f59715a && this.f59716b == c5176uo.f59716b && this.f59717c == c5176uo.f59717c && this.f59718d == c5176uo.f59718d && this.f59719f == c5176uo.f59719f && this.f59720g == c5176uo.f59720g && this.f59721h == c5176uo.f59721h && this.f59722i == c5176uo.f59722i && this.f59725l == c5176uo.f59725l && this.f59723j == c5176uo.f59723j && this.f59724k == c5176uo.f59724k && this.f59726m.equals(c5176uo.f59726m) && this.f59727n.equals(c5176uo.f59727n) && this.f59728o == c5176uo.f59728o && this.f59729p == c5176uo.f59729p && this.f59730q == c5176uo.f59730q && this.f59731r.equals(c5176uo.f59731r) && this.f59732s.equals(c5176uo.f59732s) && this.f59733t == c5176uo.f59733t && this.f59734u == c5176uo.f59734u && this.f59735v == c5176uo.f59735v && this.f59736w == c5176uo.f59736w && this.f59737x.equals(c5176uo.f59737x);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((this.f59715a + 31) * 31) + this.f59716b) * 31) + this.f59717c) * 31) + this.f59718d) * 31) + this.f59719f) * 31) + this.f59720g) * 31) + this.f59721h) * 31) + this.f59722i) * 31) + (this.f59725l ? 1 : 0)) * 31) + this.f59723j) * 31) + this.f59724k) * 31) + this.f59726m.hashCode()) * 31) + this.f59727n.hashCode()) * 31) + this.f59728o) * 31) + this.f59729p) * 31) + this.f59730q) * 31) + this.f59731r.hashCode()) * 31) + this.f59732s.hashCode()) * 31) + this.f59733t) * 31) + (this.f59734u ? 1 : 0)) * 31) + (this.f59735v ? 1 : 0)) * 31) + (this.f59736w ? 1 : 0)) * 31) + this.f59737x.hashCode();
    }
}
