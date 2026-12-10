package com.fasterxml.jackson.core.p195io;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public class ContentReference implements Serializable {

    /* JADX INFO: renamed from: g */
    protected static final ContentReference f69629g = new ContentReference(false, null);

    /* JADX INFO: renamed from: b */
    protected final transient Object f69630b;

    /* JADX INFO: renamed from: c */
    protected final int f69631c;

    /* JADX INFO: renamed from: d */
    protected final int f69632d;

    /* JADX INFO: renamed from: f */
    protected final boolean f69633f;

    protected ContentReference(boolean z2, Object obj) {
        this(z2, obj, -1, -1);
    }

    protected ContentReference(boolean z2, Object obj, int i3, int i4) {
        this.f69633f = z2;
        this.f69630b = obj;
        this.f69631c = i3;
        this.f69632d = i4;
    }

    /* JADX INFO: renamed from: j */
    public static ContentReference m62236j(boolean z2, Object obj) {
        return new ContentReference(z2, obj);
    }

    /* JADX INFO: renamed from: q */
    public static ContentReference m62237q(Object obj) {
        return m62238r(false, obj);
    }

    /* JADX INFO: renamed from: r */
    public static ContentReference m62238r(boolean z2, Object obj) {
        return obj instanceof ContentReference ? (ContentReference) obj : new ContentReference(z2, obj);
    }

    /* JADX INFO: renamed from: s */
    public static ContentReference m62239s() {
        return f69629g;
    }

    /* JADX INFO: renamed from: a */
    protected int m62240a(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (!Character.isISOControl(cCharAt) || !m62241b(sb, cCharAt)) {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return str.length();
    }

    /* JADX INFO: renamed from: b */
    protected boolean m62241b(StringBuilder sb, int i3) {
        if (i3 == 13 || i3 == 10) {
            return false;
        }
        sb.append('\\');
        sb.append('u');
        sb.append(CharTypes.m62233l((i3 >> 12) & 15));
        sb.append(CharTypes.m62233l((i3 >> 8) & 15));
        sb.append(CharTypes.m62233l((i3 >> 4) & 15));
        sb.append(CharTypes.m62233l(i3 & 15));
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected String m62242c(CharSequence charSequence, int[] iArr, int i3) {
        m62245f(iArr, charSequence.length());
        int i4 = iArr[0];
        return charSequence.subSequence(i4, Math.min(iArr[1], i3) + i4).toString();
    }

    /* JADX INFO: renamed from: d */
    protected String m62243d(byte[] bArr, int[] iArr, int i3) {
        m62245f(iArr, bArr.length);
        return new String(bArr, iArr[0], Math.min(iArr[1], i3), Charset.forName(C16907C.UTF8_NAME));
    }

    /* JADX INFO: renamed from: e */
    protected String m62244e(char[] cArr, int[] iArr, int i3) {
        m62245f(iArr, cArr.length);
        return new String(cArr, iArr[0], Math.min(iArr[1], i3));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ContentReference)) {
            return false;
        }
        ContentReference contentReference = (ContentReference) obj;
        if (this.f69631c != contentReference.f69631c || this.f69632d != contentReference.f69632d) {
            return false;
        }
        Object obj2 = contentReference.f69630b;
        Object obj3 = this.f69630b;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        if ((obj3 instanceof File) || (obj3 instanceof URL) || (obj3 instanceof URI)) {
            return obj3.equals(obj2);
        }
        return obj3 == obj2;
    }

    /* JADX INFO: renamed from: f */
    protected void m62245f(int[] iArr, int i3) {
        int i4 = iArr[0];
        if (i4 < 0) {
            i4 = 0;
        } else if (i4 >= i3) {
            i4 = i3;
        }
        iArr[0] = i4;
        int i5 = iArr[1];
        int i6 = i3 - i4;
        if (i5 < 0 || i5 > i6) {
            iArr[1] = i6;
        }
    }

    /* JADX INFO: renamed from: g */
    public StringBuilder m62246g(StringBuilder sb) {
        String strM62243d;
        Object objM62250n = m62250n();
        if (objM62250n == null) {
            sb.append("UNKNOWN");
            return sb;
        }
        Class<?> cls = objM62250n instanceof Class ? (Class) objM62250n : objM62250n.getClass();
        String name = cls.getName();
        if (name.startsWith("java.")) {
            name = cls.getSimpleName();
        } else if (objM62250n instanceof byte[]) {
            name = "byte[]";
        } else if (objM62250n instanceof char[]) {
            name = "char[]";
        }
        sb.append('(');
        sb.append(name);
        sb.append(')');
        if (m62251o()) {
            int iM62252p = m62252p();
            int[] iArr = {m62249m(), m62248k()};
            String str = " chars";
            if (objM62250n instanceof CharSequence) {
                strM62243d = m62242c((CharSequence) objM62250n, iArr, iM62252p);
            } else if (objM62250n instanceof char[]) {
                strM62243d = m62244e((char[]) objM62250n, iArr, iM62252p);
            } else if (objM62250n instanceof byte[]) {
                strM62243d = m62243d((byte[]) objM62250n, iArr, iM62252p);
                str = " bytes";
            } else {
                strM62243d = null;
            }
            if (strM62243d != null) {
                m62240a(sb, strM62243d);
                if (iArr[1] > iM62252p) {
                    sb.append("[truncated ");
                    sb.append(iArr[1] - iM62252p);
                    sb.append(str);
                    sb.append(']');
                }
            }
        } else if (objM62250n instanceof byte[]) {
            int iM62248k = m62248k();
            if (iM62248k < 0) {
                iM62248k = ((byte[]) objM62250n).length;
            }
            sb.append('[');
            sb.append(iM62248k);
            sb.append(" bytes]");
        }
        return sb;
    }

    public int hashCode() {
        return Objects.hashCode(this.f69630b);
    }

    /* JADX INFO: renamed from: i */
    public String m62247i() {
        return m62246g(new StringBuilder(200)).toString();
    }

    /* JADX INFO: renamed from: k */
    public int m62248k() {
        return this.f69632d;
    }

    /* JADX INFO: renamed from: m */
    public int m62249m() {
        return this.f69631c;
    }

    /* JADX INFO: renamed from: n */
    public Object m62250n() {
        return this.f69630b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m62251o() {
        return this.f69633f;
    }

    /* JADX INFO: renamed from: p */
    protected int m62252p() {
        return UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
    }
}
