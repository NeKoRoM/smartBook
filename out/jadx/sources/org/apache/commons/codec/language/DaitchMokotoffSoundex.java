package org.apache.commons.codec.language;

import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.Resources;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes7.dex */
public class DaitchMokotoffSoundex implements StringEncoder {

    /* JADX INFO: renamed from: b */
    private static final Map f184435b;

    /* JADX INFO: renamed from: c */
    private static final Map f184436c;

    /* JADX INFO: renamed from: a */
    private final boolean f184437a;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Branch {

        /* JADX INFO: renamed from: a */
        private final StringBuilder f184438a;

        /* JADX INFO: renamed from: b */
        private String f184439b;

        /* JADX INFO: renamed from: c */
        private String f184440c;

        private Branch() {
            this.f184438a = new StringBuilder();
            this.f184440c = null;
            this.f184439b = null;
        }

        /* JADX INFO: renamed from: a */
        public Branch m162025a() {
            Branch branch = new Branch();
            branch.f184438a.append(toString());
            branch.f184440c = this.f184440c;
            return branch;
        }

        /* JADX INFO: renamed from: b */
        public void m162026b() {
            while (this.f184438a.length() < 6) {
                this.f184438a.append('0');
                this.f184439b = null;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m162027c(String str, boolean z2) {
            String str2 = this.f184440c;
            if ((str2 == null || !str2.endsWith(str) || z2) && this.f184438a.length() < 6) {
                this.f184438a.append(str);
                if (this.f184438a.length() > 6) {
                    StringBuilder sb = this.f184438a;
                    sb.delete(6, sb.length());
                }
                this.f184439b = null;
            }
            this.f184440c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Branch) {
                return toString().equals(((Branch) obj).toString());
            }
            return false;
        }

        public int hashCode() {
            return toString().hashCode();
        }

        public String toString() {
            if (this.f184439b == null) {
                this.f184439b = this.f184438a.toString();
            }
            return this.f184439b;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Rule {

        /* JADX INFO: renamed from: a */
        private final String f184441a;

        /* JADX INFO: renamed from: b */
        private final String[] f184442b;

        /* JADX INFO: renamed from: c */
        private final String[] f184443c;

        /* JADX INFO: renamed from: d */
        private final String[] f184444d;

        protected Rule(String str, String str2, String str3, String str4) {
            this.f184441a = str;
            this.f184442b = str2.split("\\|");
            this.f184443c = str3.split("\\|");
            this.f184444d = str4.split("\\|");
        }

        /* JADX INFO: renamed from: d */
        private boolean m162029d(char c3) {
            return c3 == 'a' || c3 == 'e' || c3 == 'i' || c3 == 'o' || c3 == 'u';
        }

        /* JADX INFO: renamed from: b */
        public int m162030b() {
            return this.f184441a.length();
        }

        /* JADX INFO: renamed from: c */
        public String[] m162031c(String str, boolean z2) {
            if (z2) {
                return this.f184442b;
            }
            int iM162030b = m162030b();
            return iM162030b < str.length() ? m162029d(str.charAt(iM162030b)) : false ? this.f184443c : this.f184444d;
        }

        /* JADX INFO: renamed from: e */
        public boolean m162032e(String str) {
            return str.startsWith(this.f184441a);
        }

        public String toString() {
            return String.format("%s=(%s,%s,%s)", this.f184441a, Arrays.asList(this.f184442b), Arrays.asList(this.f184443c), Arrays.asList(this.f184444d));
        }
    }

    static {
        HashMap map = new HashMap();
        f184435b = map;
        HashMap map2 = new HashMap();
        f184436c = map2;
        Scanner scanner = new Scanner(Resources.m161973a("org/apache/commons/codec/language/dmrules.txt"), C16907C.UTF8_NAME);
        try {
            m162021d(scanner, "org/apache/commons/codec/language/dmrules.txt", map, map2);
            scanner.close();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Collections.sort((List) ((Map.Entry) it.next()).getValue(), new Comparator<Rule>() { // from class: org.apache.commons.codec.language.DaitchMokotoffSoundex.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(Rule rule, Rule rule2) {
                        return rule2.m162030b() - rule.m162030b();
                    }
                });
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    scanner.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private String m162020c(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c3 : str.toCharArray()) {
            if (!Character.isWhitespace(c3)) {
                char lowerCase = Character.toLowerCase(c3);
                if (this.f184437a) {
                    Map map = f184436c;
                    if (map.containsKey(Character.valueOf(lowerCase))) {
                        lowerCase = ((Character) map.get(Character.valueOf(lowerCase))).charValue();
                    }
                }
                sb.append(lowerCase);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private static void m162021d(Scanner scanner, String str, Map map, Map map2) {
        int i3 = 0;
        while (true) {
            boolean z2 = false;
            while (scanner.hasNextLine()) {
                i3++;
                String strNextLine = scanner.nextLine();
                if (z2) {
                    if (strNextLine.endsWith("*/")) {
                    }
                } else if (strNextLine.startsWith("/*")) {
                    z2 = true;
                } else {
                    int iIndexOf = strNextLine.indexOf("//");
                    String strTrim = (iIndexOf >= 0 ? strNextLine.substring(0, iIndexOf) : strNextLine).trim();
                    if (strTrim.length() == 0) {
                        continue;
                    } else if (strTrim.contains(C14170v8.i.f104242b)) {
                        String[] strArrSplit = strTrim.split(C14170v8.i.f104242b);
                        if (strArrSplit.length != 2) {
                            throw new IllegalArgumentException("Malformed folding statement split into " + strArrSplit.length + " parts: " + strNextLine + " in " + str);
                        }
                        String str2 = strArrSplit[0];
                        String str3 = strArrSplit[1];
                        if (str2.length() != 1 || str3.length() != 1) {
                            throw new IllegalArgumentException("Malformed folding statement - patterns are not single characters: " + strNextLine + " in " + str);
                        }
                        map2.put(Character.valueOf(str2.charAt(0)), Character.valueOf(str3.charAt(0)));
                    } else {
                        String[] strArrSplit2 = strTrim.split("\\s+");
                        if (strArrSplit2.length != 4) {
                            throw new IllegalArgumentException("Malformed rule statement split into " + strArrSplit2.length + " parts: " + strNextLine + " in " + str);
                        }
                        try {
                            Rule rule = new Rule(m162023f(strArrSplit2[0]), m162023f(strArrSplit2[1]), m162023f(strArrSplit2[2]), m162023f(strArrSplit2[3]));
                            char cCharAt = rule.f184441a.charAt(0);
                            List arrayList = (List) map.get(Character.valueOf(cCharAt));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                map.put(Character.valueOf(cCharAt), arrayList);
                            }
                            arrayList.add(rule);
                        } catch (IllegalArgumentException e3) {
                            throw new IllegalStateException("Problem parsing line '" + i3 + "' in " + str, e3);
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX INFO: renamed from: e */
    private String[] m162022e(String str, boolean z2) {
        String str2;
        int i3;
        String str3;
        if (str == null) {
            return null;
        }
        String strM162020c = m162020c(str);
        LinkedHashSet<Branch> linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new Branch());
        int iM162030b = 0;
        char c3 = 0;
        while (iM162030b < strM162020c.length()) {
            char cCharAt = strM162020c.charAt(iM162030b);
            if (Character.isWhitespace(cCharAt)) {
                str2 = strM162020c;
                i3 = 1;
            } else {
                String strSubstring = strM162020c.substring(iM162030b);
                List list = (List) f184435b.get(Character.valueOf(cCharAt));
                if (list == null) {
                    str2 = strM162020c;
                    i3 = 1;
                } else {
                    List arrayList = z2 ? new ArrayList() : Collections.emptyList();
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str2 = strM162020c;
                            i3 = 1;
                            break;
                        }
                        Rule rule = (Rule) it.next();
                        if (rule.m162032e(strSubstring)) {
                            if (z2) {
                                arrayList.clear();
                            }
                            String[] strArrM162031c = rule.m162031c(strSubstring, c3 == 0);
                            boolean z3 = strArrM162031c.length > 1 && z2;
                            for (Branch branch : linkedHashSet) {
                                int length = strArrM162031c.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length) {
                                        str3 = strM162020c;
                                        break;
                                    }
                                    String str4 = strArrM162031c[i4];
                                    Branch branchM162025a = z3 ? branch.m162025a() : branch;
                                    str3 = strM162020c;
                                    branchM162025a.m162027c(str4, (c3 == 'm' && cCharAt == 'n') || (c3 == 'n' && cCharAt == 'm'));
                                    if (!z2) {
                                        break;
                                    }
                                    arrayList.add(branchM162025a);
                                    i4++;
                                    strM162020c = str3;
                                }
                                strM162020c = str3;
                            }
                            str2 = strM162020c;
                            if (z2) {
                                linkedHashSet.clear();
                                linkedHashSet.addAll(arrayList);
                            }
                            i3 = 1;
                            iM162030b += rule.m162030b() - 1;
                            break;
                        }
                    }
                    c3 = cCharAt;
                }
            }
            iM162030b += i3;
            strM162020c = str2;
        }
        String[] strArr = new String[linkedHashSet.size()];
        int i5 = 0;
        for (Branch branch2 : linkedHashSet) {
            branch2.m162026b();
            strArr[i5] = branch2.toString();
            i5++;
        }
        return strArr;
    }

    /* JADX INFO: renamed from: f */
    private static String m162023f(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1);
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("Parameter supplied to DaitchMokotoffSoundex encode is not of type java.lang.String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) {
        if (str == null) {
            return null;
        }
        return m162022e(str, false)[0];
    }
}
