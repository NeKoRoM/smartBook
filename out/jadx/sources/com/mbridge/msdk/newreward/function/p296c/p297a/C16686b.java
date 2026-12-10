package com.mbridge.msdk.newreward.function.p296c.p297a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16699d;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16700e;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16704i;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16709n;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C16686b {

    /* JADX INFO: renamed from: A */
    private String f124491A;

    /* JADX INFO: renamed from: B */
    private int f124492B;

    /* JADX INFO: renamed from: C */
    private int f124493C;

    /* JADX INFO: renamed from: D */
    private List<CampaignEx> f124494D;

    /* JADX INFO: renamed from: E */
    private int f124495E;

    /* JADX INFO: renamed from: G */
    private long f124497G;

    /* JADX INFO: renamed from: H */
    private Map<String, Object> f124498H;

    /* JADX INFO: renamed from: I */
    private String f124499I;

    /* JADX INFO: renamed from: a */
    private int f124503a;

    /* JADX INFO: renamed from: b */
    private String f124504b;

    /* JADX INFO: renamed from: c */
    private String f124505c;

    /* JADX INFO: renamed from: d */
    private String f124506d;

    /* JADX INFO: renamed from: e */
    private String f124507e;

    /* JADX INFO: renamed from: f */
    private String f124508f;

    /* JADX INFO: renamed from: g */
    private String f124509g;

    /* JADX INFO: renamed from: h */
    private boolean f124510h;

    /* JADX INFO: renamed from: j */
    private int f124512j;

    /* JADX INFO: renamed from: k */
    private String f124513k;

    /* JADX INFO: renamed from: l */
    private String f124514l;

    /* JADX INFO: renamed from: m */
    private String f124515m;

    /* JADX INFO: renamed from: n */
    private String f124516n;

    /* JADX INFO: renamed from: o */
    private int f124517o;

    /* JADX INFO: renamed from: p */
    private long f124518p;

    /* JADX INFO: renamed from: q */
    private long f124519q;

    /* JADX INFO: renamed from: r */
    private long f124520r;

    /* JADX INFO: renamed from: s */
    private double f124521s;

    /* JADX INFO: renamed from: t */
    private int f124522t;

    /* JADX INFO: renamed from: u */
    private List<C16685a> f124523u;

    /* JADX INFO: renamed from: v */
    private JSONObject f124524v;

    /* JADX INFO: renamed from: w */
    private AbstractC16699d<?> f124525w;

    /* JADX INFO: renamed from: z */
    private Context f124528z;

    /* JADX INFO: renamed from: i */
    private long f124511i = 30000;

    /* JADX INFO: renamed from: x */
    private int f124526x = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;

    /* JADX INFO: renamed from: y */
    private int f124527y = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;

    /* JADX INFO: renamed from: F */
    private int f124496F = 0;

    /* JADX INFO: renamed from: J */
    private boolean f124500J = false;

    /* JADX INFO: renamed from: K */
    private int f124501K = 0;

    /* JADX INFO: renamed from: L */
    private int f124502L = 0;

    public C16686b(int i3, String str, String str2, String str3) {
        this.f124503a = i3;
        this.f124504b = str;
        this.f124505c = str2;
        this.f124506d = str3;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m113852A() {
        return this.f124518p > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: B */
    public final String m113853B() {
        return this.f124491A;
    }

    /* JADX INFO: renamed from: C */
    public final int m113854C() {
        return this.f124493C;
    }

    /* JADX INFO: renamed from: D */
    public final int m113855D() {
        return this.f124492B;
    }

    /* JADX INFO: renamed from: E */
    public final List<CampaignEx> m113856E() {
        return this.f124494D;
    }

    /* JADX INFO: renamed from: F */
    public final int m113857F() {
        int i3 = this.f124495E;
        if (i3 <= 0) {
            return 1;
        }
        return i3;
    }

    /* JADX INFO: renamed from: G */
    public final int m113858G() {
        return this.f124496F;
    }

    /* JADX INFO: renamed from: H */
    public final Map<String, Object> m113859H() {
        if (this.f124498H == null) {
            this.f124498H = new HashMap();
        }
        return this.f124498H;
    }

    /* JADX INFO: renamed from: I */
    public final long m113860I() {
        return this.f124497G;
    }

    /* JADX INFO: renamed from: J */
    public final String m113861J() {
        return this.f124499I;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m113862K() {
        return this.f124500J;
    }

    /* JADX INFO: renamed from: a */
    public final int m113863a() {
        return this.f124501K;
    }

    /* JADX INFO: renamed from: a */
    public final void m113864a(double d3) {
        this.f124521s = d3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113865a(int i3) {
        this.f124501K = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113866a(long j3) {
        this.f124511i = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113867a(String str) {
        this.f124507e = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m113868a(List<C16685a> list) {
        this.f124523u = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m113869a(JSONObject jSONObject) {
        this.f124524v = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m113870a(boolean z2) {
        this.f124510h = z2;
    }

    /* JADX INFO: renamed from: b */
    public final int m113871b() {
        return this.f124502L;
    }

    /* JADX INFO: renamed from: b */
    public final void m113872b(int i3) {
        this.f124502L = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m113873b(long j3) {
        this.f124518p = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m113874b(String str) {
        this.f124508f = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m113875b(List<CampaignEx> list) {
        this.f124494D = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m113876b(boolean z2) {
        this.f124500J = z2;
    }

    /* JADX INFO: renamed from: c */
    public final int m113877c() {
        return this.f124503a;
    }

    /* JADX INFO: renamed from: c */
    public final void m113878c(int i3) {
        this.f124512j = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m113879c(long j3) {
        this.f124519q = j3;
    }

    /* JADX INFO: renamed from: c */
    public final void m113880c(String str) {
        this.f124509g = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m113881d() {
        return this.f124505c;
    }

    /* JADX INFO: renamed from: d */
    public final void m113882d(int i3) {
        this.f124517o = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m113883d(long j3) {
        this.f124520r = j3;
    }

    /* JADX INFO: renamed from: d */
    public final void m113884d(String str) {
        this.f124513k = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m113885e() {
        return this.f124506d;
    }

    /* JADX INFO: renamed from: e */
    public final void m113886e(int i3) {
        this.f124522t = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m113887e(long j3) {
        this.f124497G = j3;
    }

    /* JADX INFO: renamed from: e */
    public final void m113888e(String str) {
        this.f124514l = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m113889f() {
        return this.f124507e;
    }

    /* JADX INFO: renamed from: f */
    public final void m113890f(int i3) {
        this.f124526x = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m113891f(String str) {
        this.f124515m = str;
    }

    /* JADX INFO: renamed from: g */
    public final String m113892g() {
        return this.f124508f;
    }

    /* JADX INFO: renamed from: g */
    public final void m113893g(int i3) {
        this.f124527y = i3;
    }

    /* JADX INFO: renamed from: g */
    public final void m113894g(String str) {
        this.f124516n = str;
    }

    /* JADX INFO: renamed from: h */
    public final String m113895h() {
        return this.f124509g;
    }

    /* JADX INFO: renamed from: h */
    public final void m113896h(int i3) {
        this.f124493C = i3;
    }

    /* JADX INFO: renamed from: h */
    public final void m113897h(String str) {
        this.f124491A = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m113898i(int i3) {
        this.f124492B = i3;
    }

    /* JADX INFO: renamed from: i */
    public final void m113899i(String str) {
        this.f124499I = str;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m113900i() {
        return this.f124510h;
    }

    /* JADX INFO: renamed from: j */
    public final int m113901j() {
        return this.f124512j;
    }

    /* JADX INFO: renamed from: j */
    public final void m113902j(int i3) {
        this.f124495E = i3;
    }

    /* JADX INFO: renamed from: k */
    public final String m113903k() {
        return this.f124513k;
    }

    /* JADX INFO: renamed from: k */
    public final void m113904k(int i3) {
        this.f124496F = i3;
    }

    /* JADX INFO: renamed from: l */
    public final String m113905l() {
        return this.f124514l;
    }

    /* JADX INFO: renamed from: m */
    public final String m113906m() {
        return this.f124515m;
    }

    /* JADX INFO: renamed from: n */
    public final String m113907n() {
        return this.f124516n;
    }

    /* JADX INFO: renamed from: o */
    public final int m113908o() {
        return this.f124517o;
    }

    /* JADX INFO: renamed from: p */
    public final long m113909p() {
        return this.f124518p;
    }

    /* JADX INFO: renamed from: q */
    public final long m113910q() {
        return this.f124519q;
    }

    /* JADX INFO: renamed from: r */
    public final long m113911r() {
        return this.f124520r;
    }

    /* JADX INFO: renamed from: s */
    public final double m113912s() {
        return this.f124521s;
    }

    /* JADX INFO: renamed from: t */
    public final int m113913t() {
        return this.f124522t;
    }

    /* JADX INFO: renamed from: u */
    public final List<C16685a> m113914u() {
        return this.f124523u;
    }

    /* JADX INFO: renamed from: v */
    public final JSONObject m113915v() {
        return this.f124524v;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC16699d<?> m113916w() {
        AbstractC16699d<?> abstractC16699d = this.f124525w;
        if (abstractC16699d != null) {
            return abstractC16699d;
        }
        String str = this.f124491A;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f124525w == null) {
            if (C16787c.m114221b(str)) {
                this.f124525w = new C16700e(this, null);
            } else {
                this.f124525w = new C16704i(this, null);
            }
        }
        return this.f124525w;
    }

    /* JADX INFO: renamed from: x */
    public final Context m113917x() {
        return this.f124528z;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m113918y() {
        List<C16685a> list;
        AbstractC16699d<?> abstractC16699d = this.f124525w;
        if ((abstractC16699d != null && !abstractC16699d.mo113961d()) || (list = this.f124523u) == null || list.isEmpty()) {
            return false;
        }
        int size = this.f124523u.size();
        Iterator<C16685a> it = this.f124523u.iterator();
        int i3 = 0;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            C16685a next = it.next();
            C16709n c16709nM113843d = next.m113843d();
            boolean z3 = c16709nM113843d == null || c16709nM113843d.mo113961d();
            AbstractC16699d<?> abstractC16699dM113845f = next.m113845f();
            boolean z4 = abstractC16699dM113845f == null || abstractC16699dM113845f.mo113961d();
            AbstractC16699d<?> abstractC16699dM113841c = next.m113841c();
            if (abstractC16699dM113841c != null && !abstractC16699dM113841c.mo113961d()) {
                z2 = false;
            }
            if (z3 && z4 && z2) {
                i3++;
            }
        }
        return i3 == size;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX INFO: renamed from: z */
    public final boolean m113919z() {
        List<C16685a> list;
        boolean z2;
        boolean z3;
        boolean zM113852A = m113852A();
        boolean zM113918y = m113918y();
        AbstractC16699d<?> abstractC16699d = this.f124525w;
        if (!(abstractC16699d == null || abstractC16699d.mo113961d()) || (list = this.f124523u) == null || list.isEmpty()) {
            z2 = false;
        } else {
            int size = this.f124523u.size();
            int i3 = 0;
            for (C16685a c16685a : this.f124523u) {
                C16709n c16709nM113843d = c16685a.m113843d();
                boolean z4 = c16709nM113843d == null || c16709nM113843d.mo113962e();
                AbstractC16699d<?> abstractC16699dM113845f = c16685a.m113845f();
                boolean z5 = abstractC16699dM113845f == null || abstractC16699dM113845f.mo113962e();
                AbstractC16699d<?> abstractC16699dM113841c = c16685a.m113841c();
                boolean z6 = abstractC16699dM113841c == null || abstractC16699dM113841c.mo113962e();
                if (z4 && z5 && z6) {
                    i3++;
                }
            }
            if (i3 == size) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        List<C16685a> list2 = this.f124523u;
        if (list2 == null || list2.isEmpty()) {
            z3 = false;
        } else {
            int size2 = this.f124523u.size();
            Iterator<C16685a> it = this.f124523u.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                if (!it.next().m113851l()) {
                    i4++;
                }
            }
            if (i4 == size2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return zM113852A && zM113918y && z2 && z3;
    }
}
