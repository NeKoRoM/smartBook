package org.apache.commons.codec.language.p421bm;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class PhoneticEngine {

    /* JADX INFO: renamed from: f */
    private static final Map f184500f;

    /* JADX INFO: renamed from: a */
    private final Lang f184501a;

    /* JADX INFO: renamed from: b */
    private final NameType f184502b;

    /* JADX INFO: renamed from: c */
    private final RuleType f184503c;

    /* JADX INFO: renamed from: d */
    private final boolean f184504d;

    /* JADX INFO: renamed from: e */
    private final int f184505e;

    /* JADX INFO: renamed from: org.apache.commons.codec.language.bm.PhoneticEngine$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C254321 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f184506a;

        static {
            int[] iArr = new int[NameType.values().length];
            f184506a = iArr;
            try {
                iArr[NameType.SEPHARDIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f184506a[NameType.ASHKENAZI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f184506a[NameType.GENERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class PhonemeBuilder {

        /* JADX INFO: renamed from: a */
        private final Set f184507a;

        private PhonemeBuilder(Set set) {
            this.f184507a = set;
        }

        /* synthetic */ PhonemeBuilder(Set set, C254321 c254321) {
            this(set);
        }

        private PhonemeBuilder(Rule.Phoneme phoneme) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.f184507a = linkedHashSet;
            linkedHashSet.add(phoneme);
        }

        /* JADX INFO: renamed from: c */
        public static PhonemeBuilder m162118c(Languages.LanguageSet languageSet) {
            return new PhonemeBuilder(new Rule.Phoneme("", languageSet));
        }

        /* JADX INFO: renamed from: a */
        public void m162119a(CharSequence charSequence) {
            Iterator it = this.f184507a.iterator();
            while (it.hasNext()) {
                ((Rule.Phoneme) it.next()).m162149c(charSequence);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m162120b(Rule.PhonemeExpr phonemeExpr, int i3) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
            loop0: for (Rule.Phoneme phoneme : this.f184507a) {
                for (Rule.Phoneme phoneme2 : phonemeExpr.mo162148a()) {
                    Languages.LanguageSet languageSetMo162112f = phoneme.m162150d().mo162112f(phoneme2.m162150d());
                    if (!languageSetMo162112f.mo162109c()) {
                        Rule.Phoneme phoneme3 = new Rule.Phoneme(phoneme, phoneme2, languageSetMo162112f);
                        if (linkedHashSet.size() < i3) {
                            linkedHashSet.add(phoneme3);
                            if (linkedHashSet.size() >= i3) {
                                break loop0;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            this.f184507a.clear();
            this.f184507a.addAll(linkedHashSet);
        }

        /* JADX INFO: renamed from: d */
        public Set m162121d() {
            return this.f184507a;
        }

        /* JADX INFO: renamed from: e */
        public String m162122e() {
            StringBuilder sb = new StringBuilder();
            for (Rule.Phoneme phoneme : this.f184507a) {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append(phoneme.m162151e());
            }
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class RulesApplication {

        /* JADX INFO: renamed from: a */
        private final Map f184508a;

        /* JADX INFO: renamed from: b */
        private final CharSequence f184509b;

        /* JADX INFO: renamed from: c */
        private final PhonemeBuilder f184510c;

        /* JADX INFO: renamed from: d */
        private int f184511d;

        /* JADX INFO: renamed from: e */
        private final int f184512e;

        /* JADX INFO: renamed from: f */
        private boolean f184513f;

        public RulesApplication(Map map, CharSequence charSequence, PhonemeBuilder phonemeBuilder, int i3, int i4) {
            Objects.requireNonNull(map, "finalRules");
            this.f184508a = map;
            this.f184510c = phonemeBuilder;
            this.f184509b = charSequence;
            this.f184511d = i3;
            this.f184512e = i4;
        }

        /* JADX INFO: renamed from: a */
        public int m162123a() {
            return this.f184511d;
        }

        /* JADX INFO: renamed from: b */
        public PhonemeBuilder m162124b() {
            return this.f184510c;
        }

        /* JADX INFO: renamed from: c */
        public RulesApplication m162125c() {
            int i3;
            this.f184513f = false;
            Map map = this.f184508a;
            CharSequence charSequence = this.f184509b;
            int i4 = this.f184511d;
            List<Rule> list = (List) map.get(charSequence.subSequence(i4, i4 + 1));
            if (list != null) {
                i3 = 1;
                for (Rule rule : list) {
                    int length = rule.m162143k().length();
                    if (rule.m162145q(this.f184509b, this.f184511d)) {
                        this.f184510c.m162120b(rule.m162144l(), this.f184512e);
                        this.f184513f = true;
                        i3 = length;
                        break;
                    }
                    i3 = length;
                }
            } else {
                i3 = 1;
            }
            this.f184511d += this.f184513f ? i3 : 1;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public boolean m162126d() {
            return this.f184513f;
        }
    }

    static {
        EnumMap enumMap = new EnumMap(NameType.class);
        f184500f = enumMap;
        enumMap.put(NameType.ASHKENAZI, Collections.unmodifiableSet(new HashSet(Arrays.asList("bar", "ben", "da", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "van", "von"))));
        enumMap.put(NameType.SEPHARDIC, Collections.unmodifiableSet(new HashSet(Arrays.asList(CampaignEx.JSON_KEY_AD_AL, "el", "da", "dal", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
        enumMap.put(NameType.GENERIC, Collections.unmodifiableSet(new HashSet(Arrays.asList("da", "dal", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
    }

    /* JADX INFO: renamed from: a */
    private PhonemeBuilder m162114a(PhonemeBuilder phonemeBuilder, Map map) {
        Objects.requireNonNull(map, "finalRules");
        if (map.isEmpty()) {
            return phonemeBuilder;
        }
        TreeMap treeMap = new TreeMap(Rule.Phoneme.f184538c);
        for (Rule.Phoneme phoneme : phonemeBuilder.m162121d()) {
            PhonemeBuilder phonemeBuilderM162118c = PhonemeBuilder.m162118c(phoneme.m162150d());
            String string = phoneme.m162151e().toString();
            PhonemeBuilder phonemeBuilderM162124b = phonemeBuilderM162118c;
            int iM162123a = 0;
            while (iM162123a < string.length()) {
                RulesApplication rulesApplicationM162125c = new RulesApplication(map, string, phonemeBuilderM162124b, iM162123a, this.f184505e).m162125c();
                boolean zM162126d = rulesApplicationM162125c.m162126d();
                phonemeBuilderM162124b = rulesApplicationM162125c.m162124b();
                if (!zM162126d) {
                    phonemeBuilderM162124b.m162119a(string.subSequence(iM162123a, iM162123a + 1));
                }
                iM162123a = rulesApplicationM162125c.m162123a();
            }
            for (Rule.Phoneme phoneme2 : phonemeBuilderM162124b.m162121d()) {
                if (treeMap.containsKey(phoneme2)) {
                    Rule.Phoneme phonemeM162152f = ((Rule.Phoneme) treeMap.remove(phoneme2)).m162152f(phoneme2.m162150d());
                    treeMap.put(phonemeM162152f, phonemeM162152f);
                } else {
                    treeMap.put(phoneme2, phoneme2);
                }
            }
        }
        return new PhonemeBuilder(treeMap.keySet(), null);
    }

    /* JADX INFO: renamed from: d */
    private static String m162115d(Iterable iterable, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            sb.append((String) it.next());
        }
        while (it.hasNext()) {
            sb.append(str);
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public String m162116b(String str) {
        return m162117c(str, this.f184501a.m162100a(str));
    }

    /* JADX INFO: renamed from: c */
    public String m162117c(String str, Languages.LanguageSet languageSet) {
        String strM162115d;
        Map mapM162136j = Rule.m162136j(this.f184502b, RuleType.RULES, languageSet);
        Map mapM162135i = Rule.m162135i(this.f184502b, this.f184503c, "common");
        Map mapM162136j2 = Rule.m162136j(this.f184502b, this.f184503c, languageSet);
        String strTrim = str.toLowerCase(Locale.ENGLISH).replace('-', ' ').trim();
        if (this.f184502b == NameType.GENERIC) {
            if (strTrim.length() >= 2 && strTrim.substring(0, 2).equals("d'")) {
                String strSubstring = strTrim.substring(2);
                return "(" + m162116b(strSubstring) + ")-(" + m162116b(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D + strSubstring) + ")";
            }
            for (String str2 : (Set) f184500f.get(this.f184502b)) {
                if (strTrim.startsWith(str2 + " ")) {
                    String strSubstring2 = strTrim.substring(str2.length() + 1);
                    return "(" + m162116b(strSubstring2) + ")-(" + m162116b(str2 + strSubstring2) + ")";
                }
            }
        }
        List listAsList = Arrays.asList(strTrim.split("\\s+"));
        ArrayList<String> arrayList = new ArrayList();
        int i3 = C254321.f184506a[this.f184502b.ordinal()];
        if (i3 == 1) {
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = ((String) it.next()).split("'");
                arrayList.add(strArrSplit[strArrSplit.length - 1]);
            }
            arrayList.removeAll((Collection) f184500f.get(this.f184502b));
        } else if (i3 == 2) {
            arrayList.addAll(listAsList);
            arrayList.removeAll((Collection) f184500f.get(this.f184502b));
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("Unreachable case: " + this.f184502b);
            }
            arrayList.addAll(listAsList);
        }
        if (this.f184504d) {
            strM162115d = m162115d(arrayList, " ");
        } else {
            if (arrayList.size() != 1) {
                StringBuilder sb = new StringBuilder();
                for (String str3 : arrayList) {
                    sb.append("-");
                    sb.append(m162116b(str3));
                }
                return sb.substring(1);
            }
            strM162115d = (String) listAsList.iterator().next();
        }
        PhonemeBuilder phonemeBuilderM162118c = PhonemeBuilder.m162118c(languageSet);
        int iM162123a = 0;
        while (iM162123a < strM162115d.length()) {
            RulesApplication rulesApplicationM162125c = new RulesApplication(mapM162136j, strM162115d, phonemeBuilderM162118c, iM162123a, this.f184505e).m162125c();
            iM162123a = rulesApplicationM162125c.m162123a();
            phonemeBuilderM162118c = rulesApplicationM162125c.m162124b();
        }
        return m162114a(m162114a(phonemeBuilderM162118c, mapM162135i), mapM162136j2).m162122e();
    }
}
