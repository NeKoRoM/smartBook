package org.apache.commons.codec.language.p421bm;

import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;
import org.apache.commons.codec.Resources;

/* JADX INFO: loaded from: classes4.dex */
public class Rule {

    /* JADX INFO: renamed from: e */
    public static final RPattern f184514e = new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.1
        @Override // org.apache.commons.codec.language.bm.Rule.RPattern
        /* JADX INFO: renamed from: a */
        public boolean mo162146a(CharSequence charSequence) {
            return true;
        }
    };

    /* JADX INFO: renamed from: f */
    private static final Map f184515f = new EnumMap(NameType.class);

    /* JADX INFO: renamed from: a */
    private final RPattern f184516a;

    /* JADX INFO: renamed from: b */
    private final String f184517b;

    /* JADX INFO: renamed from: c */
    private final PhonemeExpr f184518c;

    /* JADX INFO: renamed from: d */
    private final RPattern f184519d;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Phoneme implements PhonemeExpr {

        /* JADX INFO: renamed from: c */
        public static final Comparator f184538c = new Comparator<Phoneme>() { // from class: org.apache.commons.codec.language.bm.Rule.Phoneme.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Phoneme phoneme, Phoneme phoneme2) {
                for (int i3 = 0; i3 < phoneme.f184539a.length(); i3++) {
                    if (i3 >= phoneme2.f184539a.length()) {
                        return 1;
                    }
                    int iCharAt = phoneme.f184539a.charAt(i3) - phoneme2.f184539a.charAt(i3);
                    if (iCharAt != 0) {
                        return iCharAt;
                    }
                }
                return phoneme.f184539a.length() < phoneme2.f184539a.length() ? -1 : 0;
            }
        };

        /* JADX INFO: renamed from: a */
        private final StringBuilder f184539a;

        /* JADX INFO: renamed from: b */
        private final Languages.LanguageSet f184540b;

        public Phoneme(CharSequence charSequence, Languages.LanguageSet languageSet) {
            this.f184539a = new StringBuilder(charSequence);
            this.f184540b = languageSet;
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2, Languages.LanguageSet languageSet) {
            this(phoneme.f184539a, languageSet);
            this.f184539a.append((CharSequence) phoneme2.f184539a);
        }

        @Override // org.apache.commons.codec.language.bm.Rule.PhonemeExpr
        /* JADX INFO: renamed from: a */
        public Iterable mo162148a() {
            return Collections.singleton(this);
        }

        /* JADX INFO: renamed from: c */
        public Phoneme m162149c(CharSequence charSequence) {
            this.f184539a.append(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Languages.LanguageSet m162150d() {
            return this.f184540b;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m162151e() {
            return this.f184539a;
        }

        /* JADX INFO: renamed from: f */
        public Phoneme m162152f(Languages.LanguageSet languageSet) {
            return new Phoneme(this.f184539a.toString(), this.f184540b.mo162111e(languageSet));
        }

        public String toString() {
            return this.f184539a.toString() + C14170v8.i.f104246d + this.f184540b + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface PhonemeExpr {
        /* JADX INFO: renamed from: a */
        Iterable mo162148a();
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class PhonemeList implements PhonemeExpr {

        /* JADX INFO: renamed from: a */
        private final List f184541a;

        public PhonemeList(List list) {
            this.f184541a = list;
        }

        @Override // org.apache.commons.codec.language.bm.Rule.PhonemeExpr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo162148a() {
            return this.f184541a;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface RPattern {
        /* JADX INFO: renamed from: a */
        boolean mo162146a(CharSequence charSequence);
    }

    static {
        for (NameType nameType : NameType.values()) {
            EnumMap enumMap = new EnumMap(RuleType.class);
            for (RuleType ruleType : RuleType.values()) {
                HashMap map = new HashMap();
                for (String str : Languages.m162105b(nameType).m162107c()) {
                    try {
                        Scanner scannerM162133g = m162133g(nameType, ruleType, str);
                        try {
                            map.put(str, m162139o(scannerM162133g, m162131e(nameType, ruleType, str)));
                            if (scannerM162133g != null) {
                                scannerM162133g.close();
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                if (scannerM162133g != null) {
                                    try {
                                        scannerM162133g.close();
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        }
                    } catch (IllegalStateException e3) {
                        throw new IllegalStateException("Problem processing " + m162131e(nameType, ruleType, str), e3);
                    }
                }
                if (!ruleType.equals(RuleType.RULES)) {
                    Scanner scannerM162133g2 = m162133g(nameType, ruleType, "common");
                    try {
                        map.put("common", m162139o(scannerM162133g2, m162131e(nameType, ruleType, "common")));
                        if (scannerM162133g2 != null) {
                            scannerM162133g2.close();
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            if (scannerM162133g2 != null) {
                                try {
                                    scannerM162133g2.close();
                                } catch (Throwable th6) {
                                    th4.addSuppressed(th6);
                                }
                            }
                            throw th5;
                        }
                    }
                }
                enumMap.put(ruleType, Collections.unmodifiableMap(map));
            }
            f184515f.put(nameType, Collections.unmodifiableMap(enumMap));
        }
    }

    public Rule(String str, String str2, String str3, PhonemeExpr phonemeExpr) {
        this.f184517b = str;
        this.f184516a = m162140p(str2 + "$");
        this.f184519d = m162140p("^" + str3);
        this.f184518c = phonemeExpr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m162130d(CharSequence charSequence, char c3) {
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (charSequence.charAt(i3) == c3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static String m162131e(NameType nameType, RuleType ruleType, String str) {
        return String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.getName(), ruleType.getName(), str);
    }

    /* JADX INFO: renamed from: f */
    private static Scanner m162132f(String str) {
        return new Scanner(Resources.m161973a(String.format("org/apache/commons/codec/language/bm/%s.txt", str)), C16907C.UTF8_NAME);
    }

    /* JADX INFO: renamed from: g */
    private static Scanner m162133g(NameType nameType, RuleType ruleType, String str) {
        return new Scanner(Resources.m161973a(m162131e(nameType, ruleType, str)), C16907C.UTF8_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static boolean m162134h(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        int length = charSequence.length() - 1;
        for (int length2 = charSequence2.length() - 1; length2 >= 0; length2--) {
            if (charSequence.charAt(length) != charSequence2.charAt(length2)) {
                return false;
            }
            length--;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static Map m162135i(NameType nameType, RuleType ruleType, String str) {
        Map map = (Map) ((Map) ((Map) f184515f.get(nameType)).get(ruleType)).get(str);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException(String.format("No rules found for %s, %s, %s.", nameType.getName(), ruleType.getName(), str));
    }

    /* JADX INFO: renamed from: j */
    public static Map m162136j(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        return languageSet.mo162110d() ? m162135i(nameType, ruleType, languageSet.mo162108b()) : m162135i(nameType, ruleType, "any");
    }

    /* JADX INFO: renamed from: m */
    private static Phoneme m162137m(String str) {
        int iIndexOf = str.indexOf(C14170v8.i.f104246d);
        if (iIndexOf < 0) {
            return new Phoneme(str, Languages.f184492d);
        }
        if (str.endsWith(C14170v8.i.f104248e)) {
            return new Phoneme(str.substring(0, iIndexOf), Languages.LanguageSet.m162113a(new HashSet(Arrays.asList(str.substring(iIndexOf + 1, str.length() - 1).split("[+]")))));
        }
        throw new IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
    }

    /* JADX INFO: renamed from: n */
    private static PhonemeExpr m162138n(String str) {
        if (!str.startsWith("(")) {
            return m162137m(str);
        }
        if (!str.endsWith(")")) {
            throw new IllegalArgumentException("Phoneme starts with '(' so must end with ')'");
        }
        ArrayList arrayList = new ArrayList();
        String strSubstring = str.substring(1, str.length() - 1);
        for (String str2 : strSubstring.split("[|]")) {
            arrayList.add(m162137m(str2));
        }
        if (strSubstring.startsWith("|") || strSubstring.endsWith("|")) {
            arrayList.add(new Phoneme("", Languages.f184492d));
        }
        return new PhonemeList(arrayList);
    }

    /* JADX INFO: renamed from: o */
    private static Map m162139o(Scanner scanner, String str) {
        HashMap map = new HashMap();
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        while (scanner.hasNextLine()) {
            i4++;
            String strNextLine = scanner.nextLine();
            if (z2) {
                if (strNextLine.endsWith("*/")) {
                    z2 = false;
                }
                i3 = 0;
            } else {
                if (strNextLine.startsWith("/*")) {
                    z2 = true;
                } else {
                    int iIndexOf = strNextLine.indexOf("//");
                    String strTrim = (iIndexOf >= 0 ? strNextLine.substring(i3, iIndexOf) : strNextLine).trim();
                    if (strTrim.length() != 0) {
                        if (strTrim.startsWith("#include")) {
                            String strTrim2 = strTrim.substring(8).trim();
                            if (strTrim2.contains(" ")) {
                                throw new IllegalArgumentException("Malformed import statement '" + strNextLine + "' in " + str);
                            }
                            Scanner scannerM162132f = m162132f(strTrim2);
                            try {
                                map.putAll(m162139o(scannerM162132f, str + "->" + strTrim2));
                                if (scannerM162132f != null) {
                                    scannerM162132f.close();
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    if (scannerM162132f == null) {
                                        throw th2;
                                    }
                                    try {
                                        scannerM162132f.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                        } else {
                            String[] strArrSplit = strTrim.split("\\s+");
                            if (strArrSplit.length != 4) {
                                throw new IllegalArgumentException("Malformed rule statement split into " + strArrSplit.length + " parts: " + strNextLine + " in " + str);
                            }
                            try {
                                String strM162142s = m162142s(strArrSplit[i3]);
                                String strM162142s2 = m162142s(strArrSplit[1]);
                                String strM162142s3 = m162142s(strArrSplit[2]);
                                try {
                                    Rule rule = new Rule(strM162142s, strM162142s2, strM162142s3, m162138n(m162142s(strArrSplit[3])), i4, str, strM162142s, strM162142s2, strM162142s3) { // from class: org.apache.commons.codec.language.bm.Rule.2

                                        /* JADX INFO: renamed from: g */
                                        private final int f184522g;

                                        /* JADX INFO: renamed from: h */
                                        private final String f184523h;

                                        /* JADX INFO: renamed from: i */
                                        final /* synthetic */ int f184524i;

                                        /* JADX INFO: renamed from: j */
                                        final /* synthetic */ String f184525j;

                                        /* JADX INFO: renamed from: k */
                                        final /* synthetic */ String f184526k;

                                        /* JADX INFO: renamed from: l */
                                        final /* synthetic */ String f184527l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ String f184528m;

                                        {
                                            this.f184524i = i4;
                                            this.f184525j = str;
                                            this.f184526k = strM162142s;
                                            this.f184527l = strM162142s2;
                                            this.f184528m = strM162142s3;
                                            this.f184522g = i4;
                                            this.f184523h = str;
                                        }

                                        public String toString() {
                                            return "Rule{line=" + this.f184522g + ", loc='" + this.f184523h + "', pat='" + this.f184526k + "', lcon='" + this.f184527l + "', rcon='" + this.f184528m + "'}";
                                        }
                                    };
                                    String strSubstring = rule.f184517b.substring(0, 1);
                                    List arrayList = (List) map.get(strSubstring);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map.put(strSubstring, arrayList);
                                    }
                                    arrayList.add(rule);
                                } catch (IllegalArgumentException e3) {
                                    e = e3;
                                    throw new IllegalStateException("Problem parsing line '" + i4 + "' in " + str, e);
                                }
                            } catch (IllegalArgumentException e4) {
                                e = e4;
                            }
                        }
                    }
                }
                i3 = 0;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: p */
    private static RPattern m162140p(String str) {
        boolean zStartsWith = str.startsWith("^");
        boolean zEndsWith = str.endsWith("$");
        int length = str.length();
        if (zEndsWith) {
            length--;
        }
        final String strSubstring = str.substring(zStartsWith ? 1 : 0, length);
        if (strSubstring.contains(C14170v8.i.f104246d)) {
            boolean zStartsWith2 = strSubstring.startsWith(C14170v8.i.f104246d);
            boolean zEndsWith2 = strSubstring.endsWith(C14170v8.i.f104248e);
            if (zStartsWith2 && zEndsWith2) {
                final String strSubstring2 = strSubstring.substring(1, strSubstring.length() - 1);
                if (!strSubstring2.contains(C14170v8.i.f104246d)) {
                    boolean zStartsWith3 = strSubstring2.startsWith("^");
                    if (zStartsWith3) {
                        strSubstring2 = strSubstring2.substring(1);
                    }
                    final boolean z2 = !zStartsWith3;
                    if (zStartsWith && zEndsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.7
                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            /* JADX INFO: renamed from: a */
                            public boolean mo162146a(CharSequence charSequence) {
                                return charSequence.length() == 1 && Rule.m162130d(strSubstring2, charSequence.charAt(0)) == z2;
                            }
                        };
                    }
                    if (zStartsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.8
                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            /* JADX INFO: renamed from: a */
                            public boolean mo162146a(CharSequence charSequence) {
                                return charSequence.length() > 0 && Rule.m162130d(strSubstring2, charSequence.charAt(0)) == z2;
                            }
                        };
                    }
                    if (zEndsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.9
                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            /* JADX INFO: renamed from: a */
                            public boolean mo162146a(CharSequence charSequence) {
                                return charSequence.length() > 0 && Rule.m162130d(strSubstring2, charSequence.charAt(charSequence.length() - 1)) == z2;
                            }
                        };
                    }
                }
            }
        } else {
            if (zStartsWith && zEndsWith) {
                return strSubstring.length() == 0 ? new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.3
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    /* JADX INFO: renamed from: a */
                    public boolean mo162146a(CharSequence charSequence) {
                        return charSequence.length() == 0;
                    }
                } : new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.4
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    /* JADX INFO: renamed from: a */
                    public boolean mo162146a(CharSequence charSequence) {
                        return charSequence.equals(strSubstring);
                    }
                };
            }
            if ((zStartsWith || zEndsWith) && strSubstring.length() == 0) {
                return f184514e;
            }
            if (zStartsWith) {
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.5
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    /* JADX INFO: renamed from: a */
                    public boolean mo162146a(CharSequence charSequence) {
                        return Rule.m162141r(charSequence, strSubstring);
                    }
                };
            }
            if (zEndsWith) {
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.6
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    /* JADX INFO: renamed from: a */
                    public boolean mo162146a(CharSequence charSequence) {
                        return Rule.m162134h(charSequence, strSubstring);
                    }
                };
            }
        }
        return new RPattern(str) { // from class: org.apache.commons.codec.language.bm.Rule.10

            /* JADX INFO: renamed from: a */
            Pattern f184520a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f184521b;

            {
                this.f184521b = str;
                this.f184520a = Pattern.compile(str);
            }

            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
            /* JADX INFO: renamed from: a */
            public boolean mo162146a(CharSequence charSequence) {
                return this.f184520a.matcher(charSequence).find();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static boolean m162141r(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i3 = 0; i3 < charSequence2.length(); i3++) {
            if (charSequence.charAt(i3) != charSequence2.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private static String m162142s(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1);
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    /* JADX INFO: renamed from: k */
    public String m162143k() {
        return this.f184517b;
    }

    /* JADX INFO: renamed from: l */
    public PhonemeExpr m162144l() {
        return this.f184518c;
    }

    /* JADX INFO: renamed from: q */
    public boolean m162145q(CharSequence charSequence, int i3) {
        if (i3 < 0) {
            throw new IndexOutOfBoundsException("Can not match pattern at negative indexes");
        }
        int length = this.f184517b.length() + i3;
        if (length <= charSequence.length() && charSequence.subSequence(i3, length).equals(this.f184517b) && this.f184519d.mo162146a(charSequence.subSequence(length, charSequence.length()))) {
            return this.f184516a.mo162146a(charSequence.subSequence(0, i3));
        }
        return false;
    }
}
