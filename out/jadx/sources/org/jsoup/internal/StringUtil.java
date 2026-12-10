package org.jsoup.internal;

import com.unity3d.services.UnityAdsConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import okio.Segment;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes2.dex */
public final class StringUtil {

    /* JADX INFO: renamed from: a */
    static final String[] f186533a = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* JADX INFO: renamed from: b */
    private static final Pattern f186534b = Pattern.compile("^/((\\.{1,2}/)+)");

    /* JADX INFO: renamed from: c */
    private static final Pattern f186535c = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");

    /* JADX INFO: renamed from: d */
    private static final Pattern f186536d = Pattern.compile("[\\x00-\\x1f]*");

    /* JADX INFO: renamed from: e */
    private static final ThreadLocal f186537e = ThreadLocal.withInitial(new Supplier() { // from class: org.jsoup.internal.a
        @Override // java.util.function.Supplier
        public final Object get() {
            return new Stack();
        }
    });

    public static class StringJoiner {

        /* JADX INFO: renamed from: b */
        final String f186539b;

        /* JADX INFO: renamed from: a */
        StringBuilder f186538a = StringUtil.m164116b();

        /* JADX INFO: renamed from: c */
        boolean f186540c = true;

        public StringJoiner(String str) {
            this.f186539b = str;
        }

        /* JADX INFO: renamed from: a */
        public StringJoiner m164132a(Object obj) {
            Validate.m164101i(this.f186538a);
            if (!this.f186540c) {
                this.f186538a.append(this.f186539b);
            }
            this.f186538a.append(obj);
            this.f186540c = false;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public String m164133b() {
            String strM164128n = StringUtil.m164128n(this.f186538a);
            this.f186538a = null;
            return strM164128n;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m164115a(StringBuilder sb, String str, boolean z2) {
        int length = str.length();
        int iCharCount = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (m164119e(iCodePointAt)) {
                if ((!z2 || z3) && !z4) {
                    sb.append(' ');
                    z4 = true;
                }
            } else if (!m164121g(iCodePointAt)) {
                sb.appendCodePoint(iCodePointAt);
                z3 = true;
                z4 = false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m164116b() {
        Stack stack = (Stack) f186537e.get();
        return stack.empty() ? new StringBuilder(Segment.SIZE) : (StringBuilder) stack.pop();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m164117c(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m164118d(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m164119e(int i3) {
        return i3 == 32 || i3 == 9 || i3 == 10 || i3 == 12 || i3 == 13 || i3 == 160;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m164120f(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                if (!m164123i(str.codePointAt(i3))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m164121g(int i3) {
        return i3 == 8203 || i3 == 173;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m164122h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!Character.isDigit(str.codePointAt(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m164123i(int i3) {
        return i3 == 32 || i3 == 9 || i3 == 10 || i3 == 12 || i3 == 13;
    }

    /* JADX INFO: renamed from: j */
    public static String m164124j(Collection collection, String str) {
        return m164125k(collection.iterator(), str);
    }

    /* JADX INFO: renamed from: k */
    public static String m164125k(Iterator it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        StringJoiner stringJoiner = new StringJoiner(str);
        stringJoiner.m164132a(string);
        while (it.hasNext()) {
            stringJoiner.m164132a(it.next());
        }
        return stringJoiner.m164133b();
    }

    /* JADX INFO: renamed from: l */
    public static String m164126l(String str) {
        StringBuilder sbM164116b = m164116b();
        m164115a(sbM164116b, str, false);
        return m164128n(sbM164116b);
    }

    /* JADX INFO: renamed from: m */
    public static String m164127m(int i3, int i4) {
        Validate.m164096d(i3 >= 0, "width must be >= 0");
        Validate.m164095c(i4 >= -1);
        if (i4 != -1) {
            i3 = Math.min(i3, i4);
        }
        String[] strArr = f186533a;
        if (i3 < strArr.length) {
            return strArr[i3];
        }
        char[] cArr = new char[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            cArr[i5] = ' ';
        }
        return String.valueOf(cArr);
    }

    /* JADX INFO: renamed from: n */
    public static String m164128n(StringBuilder sb) {
        Validate.m164101i(sb);
        String string = sb.toString();
        if (sb.length() > 8192) {
            sb = new StringBuilder(Segment.SIZE);
        } else {
            sb.delete(0, sb.length());
        }
        Stack stack = (Stack) f186537e.get();
        stack.push(sb);
        while (stack.size() > 8) {
            stack.pop();
        }
        return string;
    }

    /* JADX INFO: renamed from: o */
    public static String m164129o(String str, String str2) {
        String strM164131q = m164131q(str);
        String strM164131q2 = m164131q(str2);
        try {
            try {
                return m164130p(new URL(strM164131q), strM164131q2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strM164131q2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return f186535c.matcher(strM164131q2).find() ? strM164131q2 : "";
        }
    }

    /* JADX INFO: renamed from: p */
    public static URL m164130p(URL url, String str) {
        String strM164131q = m164131q(str);
        if (strM164131q.startsWith("?")) {
            strM164131q = url.getPath() + strM164131q;
        }
        URL url2 = new URL(url, strM164131q);
        String strReplaceFirst = f186534b.matcher(url2.getFile()).replaceFirst(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (url2.getRef() != null) {
            strReplaceFirst = strReplaceFirst + "#" + url2.getRef();
        }
        return new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), strReplaceFirst);
    }

    /* JADX INFO: renamed from: q */
    private static String m164131q(String str) {
        return f186536d.matcher(str).replaceAll("");
    }
}
