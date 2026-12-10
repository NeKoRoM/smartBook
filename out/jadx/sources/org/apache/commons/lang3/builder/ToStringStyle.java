package org.apache.commons.lang3.builder;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringEscapeUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ToStringStyle implements Serializable {

    /* JADX INFO: renamed from: d */
    private boolean f185592d;

    /* JADX INFO: renamed from: j */
    private boolean f185597j;

    /* JADX INFO: renamed from: k */
    private boolean f185598k;

    /* JADX INFO: renamed from: w */
    public static final ToStringStyle f185586w = new DefaultToStringStyle();

    /* JADX INFO: renamed from: x */
    public static final ToStringStyle f185587x = new MultiLineToStringStyle();

    /* JADX INFO: renamed from: y */
    public static final ToStringStyle f185588y = new NoFieldNameToStringStyle();

    /* JADX INFO: renamed from: z */
    public static final ToStringStyle f185589z = new ShortPrefixToStringStyle();

    /* JADX INFO: renamed from: A */
    public static final ToStringStyle f185582A = new SimpleToStringStyle();

    /* JADX INFO: renamed from: B */
    public static final ToStringStyle f185583B = new NoClassNameToStringStyle();

    /* JADX INFO: renamed from: C */
    public static final ToStringStyle f185584C = new JsonToStringStyle();

    /* JADX INFO: renamed from: D */
    private static final ThreadLocal f185585D = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private boolean f185590b = true;

    /* JADX INFO: renamed from: c */
    private boolean f185591c = true;

    /* JADX INFO: renamed from: f */
    private boolean f185593f = true;

    /* JADX INFO: renamed from: g */
    private String f185594g = C14170v8.i.f104246d;

    /* JADX INFO: renamed from: h */
    private String f185595h = C14170v8.i.f104248e;

    /* JADX INFO: renamed from: i */
    private String f185596i = C14170v8.i.f104242b;

    /* JADX INFO: renamed from: l */
    private String f185599l = StringUtils.COMMA;

    /* JADX INFO: renamed from: m */
    private String f185600m = "{";

    /* JADX INFO: renamed from: n */
    private String f185601n = StringUtils.COMMA;

    /* JADX INFO: renamed from: o */
    private boolean f185602o = true;

    /* JADX INFO: renamed from: p */
    private String f185603p = "}";

    /* JADX INFO: renamed from: q */
    private boolean f185604q = true;

    /* JADX INFO: renamed from: r */
    private String f185605r = "<null>";

    /* JADX INFO: renamed from: s */
    private String f185606s = "<size=";

    /* JADX INFO: renamed from: t */
    private String f185607t = ">";

    /* JADX INFO: renamed from: u */
    private String f185608u = "<";

    /* JADX INFO: renamed from: v */
    private String f185609v = ">";

    /* JADX INFO: loaded from: classes6.dex */
    private static final class DefaultToStringStyle extends ToStringStyle {
        DefaultToStringStyle() {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class JsonToStringStyle extends ToStringStyle {
        JsonToStringStyle() {
            m163286y0(false);
            m163229A0(false);
            m163273o0("{");
            m163272n0("}");
            m163270m0(C14170v8.i.f104246d);
            m163267k0(C14170v8.i.f104248e);
            m163278r0(StringUtils.COMMA);
            m163276q0(StringUtils.PROCESS_POSTFIX_DELIMITER);
            m163281t0("null");
            m163285x0("\"<");
            m163284w0(">\"");
            m163283v0("\"<size=");
            m163282u0(">\"");
        }

        /* JADX INFO: renamed from: D0 */
        private void m163288D0(StringBuffer stringBuffer, String str) {
            stringBuffer.append('\"');
            stringBuffer.append(StringEscapeUtils.m163089a(str));
            stringBuffer.append('\"');
        }

        /* JADX INFO: renamed from: E0 */
        private boolean m163289E0(String str) {
            return str.startsWith(m163251W()) && str.endsWith(m163250V());
        }

        /* JADX INFO: renamed from: F0 */
        private boolean m163290F0(String str) {
            return str.startsWith(m163253Y()) && str.endsWith(m163252X());
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: F */
        protected void mo163234F(StringBuffer stringBuffer, String str) {
            if (str == null) {
                throw new UnsupportedOperationException("Field names are mandatory when using JsonToStringStyle");
            }
            super.mo163234F(stringBuffer, "\"" + StringEscapeUtils.m163089a(str) + "\"");
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: a */
        public void mo163254a(StringBuffer stringBuffer, String str, Object obj, Boolean bool) {
            if (str == null) {
                throw new UnsupportedOperationException("Field names are mandatory when using JsonToStringStyle");
            }
            if (!m163257c0(bool)) {
                throw new UnsupportedOperationException("FullDetail must be true when using JsonToStringStyle");
            }
            super.mo163254a(stringBuffer, str, obj, bool);
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: g */
        protected void mo163261g(StringBuffer stringBuffer, String str, char c3) {
            m163288D0(stringBuffer, String.valueOf(c3));
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: o */
        protected void mo162995o(StringBuffer stringBuffer, String str, Object obj) {
            if (obj == null) {
                m163237I(stringBuffer, str);
                return;
            }
            if ((obj instanceof String) || (obj instanceof Character)) {
                m163288D0(stringBuffer, obj.toString());
                return;
            }
            if ((obj instanceof Number) || (obj instanceof Boolean)) {
                stringBuffer.append(obj);
                return;
            }
            String string = obj.toString();
            if (m163290F0(string) || m163289E0(string)) {
                stringBuffer.append(obj);
            } else {
                mo162995o(stringBuffer, str, string);
            }
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: p */
        protected void mo163202p(StringBuffer stringBuffer, String str, Collection collection) {
            if (collection == null || collection.isEmpty()) {
                stringBuffer.append(collection);
                return;
            }
            stringBuffer.append(m163251W());
            Iterator it = collection.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                m163269m(stringBuffer, str, i3, it.next());
                i3++;
            }
            stringBuffer.append(m163250V());
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: q */
        protected void mo163275q(StringBuffer stringBuffer, String str, Map map) {
            if (map == null || map.isEmpty()) {
                stringBuffer.append(map);
                return;
            }
            stringBuffer.append(m163253Y());
            boolean z2 = true;
            for (Map.Entry entry : map.entrySet()) {
                String string = Objects.toString(entry.getKey(), null);
                if (string != null) {
                    if (z2) {
                        z2 = false;
                    } else {
                        m163232D(stringBuffer, string);
                    }
                    mo163234F(stringBuffer, string);
                    Object value = entry.getValue();
                    if (value == null) {
                        m163237I(stringBuffer, string);
                    } else {
                        m163236H(stringBuffer, string, value, true);
                    }
                }
            }
            stringBuffer.append(m163252X());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MultiLineToStringStyle extends ToStringStyle {
        MultiLineToStringStyle() {
            m163273o0(C14170v8.i.f104246d);
            m163278r0(System.lineSeparator() + "  ");
            m163280s0(true);
            m163272n0(System.lineSeparator() + C14170v8.i.f104248e);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class NoClassNameToStringStyle extends ToStringStyle {
        NoClassNameToStringStyle() {
            m163286y0(false);
            m163229A0(false);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class NoFieldNameToStringStyle extends ToStringStyle {
        NoFieldNameToStringStyle() {
            m163287z0(false);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class ShortPrefixToStringStyle extends ToStringStyle {
        ShortPrefixToStringStyle() {
            m163230B0(true);
            m163229A0(false);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SimpleToStringStyle extends ToStringStyle {
        SimpleToStringStyle() {
            m163286y0(false);
            m163229A0(false);
            m163287z0(false);
            m163273o0("");
            m163272n0("");
        }
    }

    protected ToStringStyle() {
    }

    /* JADX INFO: renamed from: C0 */
    static void m163225C0(Object obj) {
        Map mapM163226a0;
        if (obj == null || (mapM163226a0 = m163226a0()) == null) {
            return;
        }
        mapM163226a0.remove(obj);
        if (mapM163226a0.isEmpty()) {
            f185585D.remove();
        }
    }

    /* JADX INFO: renamed from: a0 */
    static Map m163226a0() {
        return (Map) f185585D.get();
    }

    /* JADX INFO: renamed from: d0 */
    static boolean m163227d0(Object obj) {
        Map mapM163226a0 = m163226a0();
        return mapM163226a0 != null && mapM163226a0.containsKey(obj);
    }

    /* JADX INFO: renamed from: g0 */
    static void m163228g0(Object obj) {
        if (obj != null) {
            if (m163226a0() == null) {
                f185585D.set(new WeakHashMap());
            }
            m163226a0().put(obj, null);
        }
    }

    /* JADX INFO: renamed from: A */
    protected void mo163191A(StringBuffer stringBuffer, String str, short[] sArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < sArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163277r(stringBuffer, str, sArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: A0 */
    protected void m163229A0(boolean z2) {
        this.f185593f = z2;
    }

    /* JADX INFO: renamed from: B */
    protected void mo163192B(StringBuffer stringBuffer, String str, boolean[] zArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < zArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163279s(stringBuffer, str, zArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: B0 */
    protected void m163230B0(boolean z2) {
        this.f185592d = z2;
    }

    /* JADX INFO: renamed from: C */
    public void m163231C(StringBuffer stringBuffer, Object obj) {
        if (!this.f185598k) {
            m163263i0(stringBuffer);
        }
        m163256c(stringBuffer);
        m163225C0(obj);
    }

    /* JADX INFO: renamed from: D */
    protected void m163232D(StringBuffer stringBuffer, String str) {
        m163233E(stringBuffer);
    }

    /* JADX INFO: renamed from: E */
    protected void m163233E(StringBuffer stringBuffer) {
        stringBuffer.append(this.f185599l);
    }

    /* JADX INFO: renamed from: F */
    protected void mo163234F(StringBuffer stringBuffer, String str) {
        if (!this.f185590b || str == null) {
            return;
        }
        stringBuffer.append(str);
        stringBuffer.append(this.f185596i);
    }

    /* JADX INFO: renamed from: G */
    protected void m163235G(StringBuffer stringBuffer, Object obj) {
        if (!mo163217e0() || obj == null) {
            return;
        }
        m163228g0(obj);
        stringBuffer.append('@');
        stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    /* JADX INFO: renamed from: H */
    protected void m163236H(StringBuffer stringBuffer, String str, Object obj, boolean z2) {
        if (m163227d0(obj) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof Character)) {
            m163259e(stringBuffer, str, obj);
            return;
        }
        m163228g0(obj);
        try {
            if (obj instanceof Collection) {
                if (z2) {
                    mo163202p(stringBuffer, str, (Collection) obj);
                } else {
                    m163249U(stringBuffer, str, ((Collection) obj).size());
                }
            } else if (obj instanceof Map) {
                if (z2) {
                    mo163275q(stringBuffer, str, (Map) obj);
                } else {
                    m163249U(stringBuffer, str, ((Map) obj).size());
                }
            } else if (obj instanceof long[]) {
                if (z2) {
                    mo163199y(stringBuffer, str, (long[]) obj);
                } else {
                    m163245Q(stringBuffer, str, (long[]) obj);
                }
            } else if (obj instanceof int[]) {
                if (z2) {
                    mo163198x(stringBuffer, str, (int[]) obj);
                } else {
                    m163244P(stringBuffer, str, (int[]) obj);
                }
            } else if (obj instanceof short[]) {
                if (z2) {
                    mo163191A(stringBuffer, str, (short[]) obj);
                } else {
                    m163247S(stringBuffer, str, (short[]) obj);
                }
            } else if (obj instanceof byte[]) {
                if (z2) {
                    mo163194t(stringBuffer, str, (byte[]) obj);
                } else {
                    m163240L(stringBuffer, str, (byte[]) obj);
                }
            } else if (obj instanceof char[]) {
                if (z2) {
                    mo163195u(stringBuffer, str, (char[]) obj);
                } else {
                    m163241M(stringBuffer, str, (char[]) obj);
                }
            } else if (obj instanceof double[]) {
                if (z2) {
                    mo163196v(stringBuffer, str, (double[]) obj);
                } else {
                    m163242N(stringBuffer, str, (double[]) obj);
                }
            } else if (obj instanceof float[]) {
                if (z2) {
                    mo163197w(stringBuffer, str, (float[]) obj);
                } else {
                    m163243O(stringBuffer, str, (float[]) obj);
                }
            } else if (obj instanceof boolean[]) {
                if (z2) {
                    mo163192B(stringBuffer, str, (boolean[]) obj);
                } else {
                    m163248T(stringBuffer, str, (boolean[]) obj);
                }
            } else if (obj.getClass().isArray()) {
                if (z2) {
                    mo163200z(stringBuffer, str, (Object[]) obj);
                } else {
                    m163246R(stringBuffer, str, (Object[]) obj);
                }
            } else if (z2) {
                mo162995o(stringBuffer, str, obj);
            } else {
                m163239K(stringBuffer, str, obj);
            }
        } finally {
            m163225C0(obj);
        }
    }

    /* JADX INFO: renamed from: I */
    protected void m163237I(StringBuffer stringBuffer, String str) {
        stringBuffer.append(this.f185605r);
    }

    /* JADX INFO: renamed from: J */
    public void m163238J(StringBuffer stringBuffer, Object obj) {
        if (obj != null) {
            m163255b(stringBuffer, obj);
            m163235G(stringBuffer, obj);
            m163258d(stringBuffer);
            if (this.f185597j) {
                m163233E(stringBuffer);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    protected void m163239K(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(this.f185608u);
        stringBuffer.append(mo162994b0(obj.getClass()));
        stringBuffer.append(this.f185609v);
    }

    /* JADX INFO: renamed from: L */
    protected void m163240L(StringBuffer stringBuffer, String str, byte[] bArr) {
        m163249U(stringBuffer, str, bArr.length);
    }

    /* JADX INFO: renamed from: M */
    protected void m163241M(StringBuffer stringBuffer, String str, char[] cArr) {
        m163249U(stringBuffer, str, cArr.length);
    }

    /* JADX INFO: renamed from: N */
    protected void m163242N(StringBuffer stringBuffer, String str, double[] dArr) {
        m163249U(stringBuffer, str, dArr.length);
    }

    /* JADX INFO: renamed from: O */
    protected void m163243O(StringBuffer stringBuffer, String str, float[] fArr) {
        m163249U(stringBuffer, str, fArr.length);
    }

    /* JADX INFO: renamed from: P */
    protected void m163244P(StringBuffer stringBuffer, String str, int[] iArr) {
        m163249U(stringBuffer, str, iArr.length);
    }

    /* JADX INFO: renamed from: Q */
    protected void m163245Q(StringBuffer stringBuffer, String str, long[] jArr) {
        m163249U(stringBuffer, str, jArr.length);
    }

    /* JADX INFO: renamed from: R */
    protected void m163246R(StringBuffer stringBuffer, String str, Object[] objArr) {
        m163249U(stringBuffer, str, objArr.length);
    }

    /* JADX INFO: renamed from: S */
    protected void m163247S(StringBuffer stringBuffer, String str, short[] sArr) {
        m163249U(stringBuffer, str, sArr.length);
    }

    /* JADX INFO: renamed from: T */
    protected void m163248T(StringBuffer stringBuffer, String str, boolean[] zArr) {
        m163249U(stringBuffer, str, zArr.length);
    }

    /* JADX INFO: renamed from: U */
    protected void m163249U(StringBuffer stringBuffer, String str, int i3) {
        stringBuffer.append(this.f185606s);
        stringBuffer.append(i3);
        stringBuffer.append(this.f185607t);
    }

    /* JADX INFO: renamed from: V */
    protected String m163250V() {
        return this.f185603p;
    }

    /* JADX INFO: renamed from: W */
    protected String m163251W() {
        return this.f185600m;
    }

    /* JADX INFO: renamed from: X */
    protected String m163252X() {
        return this.f185595h;
    }

    /* JADX INFO: renamed from: Y */
    protected String m163253Y() {
        return this.f185594g;
    }

    /* JADX INFO: renamed from: Z */
    protected String mo163216Z() {
        return this.f185605r;
    }

    /* JADX INFO: renamed from: a */
    public void mo163254a(StringBuffer stringBuffer, String str, Object obj, Boolean bool) {
        mo163234F(stringBuffer, str);
        if (obj == null) {
            m163237I(stringBuffer, str);
        } else {
            m163236H(stringBuffer, str, obj, m163257c0(bool));
        }
        m163232D(stringBuffer, str);
    }

    /* JADX INFO: renamed from: b */
    protected void m163255b(StringBuffer stringBuffer, Object obj) {
        if (!this.f185591c || obj == null) {
            return;
        }
        m163228g0(obj);
        if (this.f185592d) {
            stringBuffer.append(mo162994b0(obj.getClass()));
        } else {
            stringBuffer.append(obj.getClass().getName());
        }
    }

    /* JADX INFO: renamed from: b0 */
    protected String mo162994b0(Class cls) {
        return ClassUtils.m163062d(cls);
    }

    /* JADX INFO: renamed from: c */
    protected void m163256c(StringBuffer stringBuffer) {
        stringBuffer.append(this.f185595h);
    }

    /* JADX INFO: renamed from: c0 */
    protected boolean m163257c0(Boolean bool) {
        return bool == null ? this.f185604q : bool.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    protected void m163258d(StringBuffer stringBuffer) {
        stringBuffer.append(this.f185594g);
    }

    /* JADX INFO: renamed from: e */
    protected void m163259e(StringBuffer stringBuffer, String str, Object obj) {
        ObjectUtils.m163081d(stringBuffer, obj);
    }

    /* JADX INFO: renamed from: e0 */
    protected boolean mo163217e0() {
        return this.f185593f;
    }

    /* JADX INFO: renamed from: f */
    protected void m163260f(StringBuffer stringBuffer, String str, byte b3) {
        stringBuffer.append((int) b3);
    }

    /* JADX INFO: renamed from: f0 */
    protected void mo163193f0(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(this.f185600m);
        int length = Array.getLength(obj);
        for (int i3 = 0; i3 < length; i3++) {
            m163269m(stringBuffer, str, i3, Array.get(obj, i3));
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: g */
    protected void mo163261g(StringBuffer stringBuffer, String str, char c3) {
        stringBuffer.append(c3);
    }

    /* JADX INFO: renamed from: i */
    protected void m163262i(StringBuffer stringBuffer, String str, double d3) {
        stringBuffer.append(d3);
    }

    /* JADX INFO: renamed from: i0 */
    protected void m163263i0(StringBuffer stringBuffer) {
        if (org.apache.commons.lang3.StringUtils.m163093c(stringBuffer, this.f185599l)) {
            stringBuffer.setLength(stringBuffer.length() - this.f185599l.length());
        }
    }

    /* JADX INFO: renamed from: j */
    protected void m163264j(StringBuffer stringBuffer, String str, float f3) {
        stringBuffer.append(f3);
    }

    /* JADX INFO: renamed from: j0 */
    protected void m163265j0(boolean z2) {
        this.f185602o = z2;
    }

    /* JADX INFO: renamed from: k */
    protected void m163266k(StringBuffer stringBuffer, String str, int i3) {
        stringBuffer.append(i3);
    }

    /* JADX INFO: renamed from: k0 */
    protected void m163267k0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185603p = str;
    }

    /* JADX INFO: renamed from: l0 */
    protected void m163268l0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185601n = str;
    }

    /* JADX INFO: renamed from: m */
    protected void m163269m(StringBuffer stringBuffer, String str, int i3, Object obj) {
        if (i3 > 0) {
            stringBuffer.append(this.f185601n);
        }
        if (obj == null) {
            m163237I(stringBuffer, str);
        } else {
            m163236H(stringBuffer, str, obj, this.f185602o);
        }
    }

    /* JADX INFO: renamed from: m0 */
    protected void m163270m0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185600m = str;
    }

    /* JADX INFO: renamed from: n */
    protected void m163271n(StringBuffer stringBuffer, String str, long j3) {
        stringBuffer.append(j3);
    }

    /* JADX INFO: renamed from: n0 */
    protected void m163272n0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185595h = str;
    }

    /* JADX INFO: renamed from: o */
    protected void mo162995o(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(obj);
    }

    /* JADX INFO: renamed from: o0 */
    protected void m163273o0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185594g = str;
    }

    /* JADX INFO: renamed from: p */
    protected void mo163202p(StringBuffer stringBuffer, String str, Collection collection) {
        stringBuffer.append(collection);
    }

    /* JADX INFO: renamed from: p0 */
    protected void m163274p0(boolean z2) {
        this.f185604q = z2;
    }

    /* JADX INFO: renamed from: q */
    protected void mo163275q(StringBuffer stringBuffer, String str, Map map) {
        stringBuffer.append(map);
    }

    /* JADX INFO: renamed from: q0 */
    protected void m163276q0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185596i = str;
    }

    /* JADX INFO: renamed from: r */
    protected void m163277r(StringBuffer stringBuffer, String str, short s2) {
        stringBuffer.append((int) s2);
    }

    /* JADX INFO: renamed from: r0 */
    protected void m163278r0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185599l = str;
    }

    /* JADX INFO: renamed from: s */
    protected void m163279s(StringBuffer stringBuffer, String str, boolean z2) {
        stringBuffer.append(z2);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m163280s0(boolean z2) {
        this.f185597j = z2;
    }

    /* JADX INFO: renamed from: t */
    protected void mo163194t(StringBuffer stringBuffer, String str, byte[] bArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163260f(stringBuffer, str, bArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: t0 */
    protected void m163281t0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185605r = str;
    }

    /* JADX INFO: renamed from: u */
    protected void mo163195u(StringBuffer stringBuffer, String str, char[] cArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < cArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            mo163261g(stringBuffer, str, cArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: u0 */
    protected void m163282u0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185607t = str;
    }

    /* JADX INFO: renamed from: v */
    protected void mo163196v(StringBuffer stringBuffer, String str, double[] dArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < dArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163262i(stringBuffer, str, dArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: v0 */
    protected void m163283v0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185606s = str;
    }

    /* JADX INFO: renamed from: w */
    protected void mo163197w(StringBuffer stringBuffer, String str, float[] fArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < fArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163264j(stringBuffer, str, fArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: w0 */
    protected void m163284w0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185609v = str;
    }

    /* JADX INFO: renamed from: x */
    protected void mo163198x(StringBuffer stringBuffer, String str, int[] iArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163266k(stringBuffer, str, iArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: x0 */
    protected void m163285x0(String str) {
        if (str == null) {
            str = "";
        }
        this.f185608u = str;
    }

    /* JADX INFO: renamed from: y */
    protected void mo163199y(StringBuffer stringBuffer, String str, long[] jArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < jArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(this.f185601n);
            }
            m163271n(stringBuffer, str, jArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: y0 */
    protected void m163286y0(boolean z2) {
        this.f185591c = z2;
    }

    /* JADX INFO: renamed from: z */
    protected void mo163200z(StringBuffer stringBuffer, String str, Object[] objArr) {
        stringBuffer.append(this.f185600m);
        for (int i3 = 0; i3 < objArr.length; i3++) {
            m163269m(stringBuffer, str, i3, objArr[i3]);
        }
        stringBuffer.append(this.f185603p);
    }

    /* JADX INFO: renamed from: z0 */
    protected void m163287z0(boolean z2) {
        this.f185590b = z2;
    }
}
