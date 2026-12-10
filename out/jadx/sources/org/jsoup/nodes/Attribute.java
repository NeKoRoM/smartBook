package org.jsoup.nodes;

import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;

/* JADX INFO: loaded from: classes9.dex */
public class Attribute implements Map.Entry<String, String>, Cloneable {

    /* JADX INFO: renamed from: f */
    private static final String[] f186541f = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", MRAIDCommunicatorUtil.STATES_HIDDEN, "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* JADX INFO: renamed from: g */
    private static final Pattern f186542g = Pattern.compile("[a-zA-Z_:][-a-zA-Z0-9_:.]*");

    /* JADX INFO: renamed from: h */
    private static final Pattern f186543h = Pattern.compile("[^-a-zA-Z0-9_:.]");

    /* JADX INFO: renamed from: i */
    private static final Pattern f186544i = Pattern.compile("[^\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    /* JADX INFO: renamed from: j */
    private static final Pattern f186545j = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]");

    /* JADX INFO: renamed from: b */
    private String f186546b;

    /* JADX INFO: renamed from: c */
    private String f186547c;

    /* JADX INFO: renamed from: d */
    Attributes f186548d;

    public Attribute(String str, String str2) {
        this(str, str2, null);
    }

    public Attribute(String str, String str2, Attributes attributes) {
        Validate.m164101i(str);
        String strTrim = str.trim();
        Validate.m164099g(strTrim);
        this.f186546b = strTrim;
        this.f186547c = str2;
        this.f186548d = attributes;
    }

    /* JADX INFO: renamed from: c */
    public static String m164134c(String str, Document.OutputSettings.Syntax syntax) {
        if (syntax == Document.OutputSettings.Syntax.xml) {
            Pattern pattern = f186542g;
            if (!pattern.matcher(str).matches()) {
                String strReplaceAll = f186543h.matcher(str).replaceAll("");
                if (pattern.matcher(strReplaceAll).matches()) {
                    return strReplaceAll;
                }
                return null;
            }
        }
        if (syntax == Document.OutputSettings.Syntax.html) {
            Pattern pattern2 = f186544i;
            if (!pattern2.matcher(str).matches()) {
                String strReplaceAll2 = f186545j.matcher(str).replaceAll("");
                if (pattern2.matcher(strReplaceAll2).matches()) {
                    return strReplaceAll2;
                }
                return null;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: h */
    protected static void m164135h(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) {
        String strM164134c = m164134c(str, outputSettings.m164222p());
        if (strM164134c == null) {
            return;
        }
        m164136i(strM164134c, str2, appendable, outputSettings);
    }

    /* JADX INFO: renamed from: i */
    static void m164136i(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) {
        appendable.append(str);
        if (m164139p(str, str2, outputSettings)) {
            return;
        }
        appendable.append("=\"");
        Entities.m164307e(appendable, Attributes.m164156n(str2), outputSettings, true, false, false, false);
        appendable.append('\"');
    }

    /* JADX INFO: renamed from: l */
    public static boolean m164137l(String str) {
        return Arrays.binarySearch(f186541f, Normalizer.m164112a(str)) >= 0;
    }

    /* JADX INFO: renamed from: n */
    protected static boolean m164138n(String str) {
        return str.startsWith("data-") && str.length() > 5;
    }

    /* JADX INFO: renamed from: p */
    protected static boolean m164139p(String str, String str2, Document.OutputSettings outputSettings) {
        return outputSettings.m164222p() == Document.OutputSettings.Syntax.html && (str2 == null || ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && m164137l(str)));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Attribute clone() {
        try {
            return (Attribute) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f186546b;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return Attributes.m164156n(this.f186547c);
    }

    /* JADX INFO: renamed from: e */
    public String m164143e() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        try {
            m164144f(sbM164116b, new Document("").m164203s1());
            return StringUtil.m164128n(sbM164116b);
        } catch (IOException e3) {
            throw new SerializationException(e3);
        }
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attribute attribute = (Attribute) obj;
        String str = this.f186546b;
        if (str == null ? attribute.f186546b != null : !str.equals(attribute.f186546b)) {
            return false;
        }
        String str2 = this.f186547c;
        String str3 = attribute.f186547c;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    /* JADX INFO: renamed from: f */
    protected void m164144f(Appendable appendable, Document.OutputSettings outputSettings) {
        m164135h(this.f186546b, this.f186547c, appendable, outputSettings);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.f186546b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f186547c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: m */
    protected boolean m164145m() {
        return m164138n(this.f186546b);
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        int iM164158A;
        String strM164172u = this.f186547c;
        Attributes attributes = this.f186548d;
        if (attributes != null && (iM164158A = attributes.m164158A(this.f186546b)) != -1) {
            strM164172u = this.f186548d.m164172u(this.f186546b);
            this.f186548d.f186551d[iM164158A] = str;
        }
        this.f186547c = str;
        return Attributes.m164156n(strM164172u);
    }

    public String toString() {
        return m164143e();
    }
}
