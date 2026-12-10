package org.apache.commons.codec.language.p421bm;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;
import org.apache.commons.codec.Resources;

/* JADX INFO: loaded from: classes11.dex */
public class Languages {

    /* JADX INFO: renamed from: b */
    private static final Map f184490b = new EnumMap(NameType.class);

    /* JADX INFO: renamed from: c */
    public static final LanguageSet f184491c;

    /* JADX INFO: renamed from: d */
    public static final LanguageSet f184492d;

    /* JADX INFO: renamed from: a */
    private final Set f184493a;

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class LanguageSet {
        /* JADX INFO: renamed from: a */
        public static LanguageSet m162113a(Set set) {
            return set.isEmpty() ? Languages.f184491c : new SomeLanguages(set);
        }

        /* JADX INFO: renamed from: b */
        public abstract String mo162108b();

        /* JADX INFO: renamed from: c */
        public abstract boolean mo162109c();

        /* JADX INFO: renamed from: d */
        public abstract boolean mo162110d();

        /* JADX INFO: renamed from: e */
        abstract LanguageSet mo162111e(LanguageSet languageSet);

        /* JADX INFO: renamed from: f */
        public abstract LanguageSet mo162112f(LanguageSet languageSet);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class SomeLanguages extends LanguageSet {

        /* JADX INFO: renamed from: a */
        private final Set f184494a;

        private SomeLanguages(Set set) {
            this.f184494a = Collections.unmodifiableSet(set);
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        /* JADX INFO: renamed from: b */
        public String mo162108b() {
            return (String) this.f184494a.iterator().next();
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        /* JADX INFO: renamed from: c */
        public boolean mo162109c() {
            return this.f184494a.isEmpty();
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        /* JADX INFO: renamed from: d */
        public boolean mo162110d() {
            return this.f184494a.size() == 1;
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        /* JADX INFO: renamed from: e */
        public LanguageSet mo162111e(LanguageSet languageSet) {
            if (languageSet == Languages.f184491c) {
                return this;
            }
            if (languageSet == Languages.f184492d) {
                return languageSet;
            }
            HashSet hashSet = new HashSet(this.f184494a);
            Iterator it = ((SomeLanguages) languageSet).f184494a.iterator();
            while (it.hasNext()) {
                hashSet.add((String) it.next());
            }
            return LanguageSet.m162113a(hashSet);
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        /* JADX INFO: renamed from: f */
        public LanguageSet mo162112f(LanguageSet languageSet) {
            if (languageSet == Languages.f184491c) {
                return languageSet;
            }
            if (languageSet == Languages.f184492d) {
                return this;
            }
            SomeLanguages someLanguages = (SomeLanguages) languageSet;
            HashSet hashSet = new HashSet(Math.min(this.f184494a.size(), someLanguages.f184494a.size()));
            for (String str : this.f184494a) {
                if (someLanguages.f184494a.contains(str)) {
                    hashSet.add(str);
                }
            }
            return LanguageSet.m162113a(hashSet);
        }

        public String toString() {
            return "Languages(" + this.f184494a.toString() + ")";
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            f184490b.put(nameType, m162104a(m162106d(nameType)));
        }
        f184491c = new LanguageSet() { // from class: org.apache.commons.codec.language.bm.Languages.1
            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: b */
            public String mo162108b() {
                throw new NoSuchElementException("Can't fetch any language from the empty language set.");
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: c */
            public boolean mo162109c() {
                return true;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: d */
            public boolean mo162110d() {
                return false;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: e */
            public LanguageSet mo162111e(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: f */
            public LanguageSet mo162112f(LanguageSet languageSet) {
                return this;
            }

            public String toString() {
                return "NO_LANGUAGES";
            }
        };
        f184492d = new LanguageSet() { // from class: org.apache.commons.codec.language.bm.Languages.2
            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: b */
            public String mo162108b() {
                throw new NoSuchElementException("Can't fetch any language from the any language set.");
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: c */
            public boolean mo162109c() {
                return false;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: d */
            public boolean mo162110d() {
                return false;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: e */
            public LanguageSet mo162111e(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            /* JADX INFO: renamed from: f */
            public LanguageSet mo162112f(LanguageSet languageSet) {
                return languageSet;
            }

            public String toString() {
                return "ANY_LANGUAGE";
            }
        };
    }

    private Languages(Set set) {
        this.f184493a = set;
    }

    /* JADX INFO: renamed from: a */
    public static Languages m162104a(String str) {
        HashSet hashSet = new HashSet();
        Scanner scanner = new Scanner(Resources.m161973a(str), C16907C.UTF8_NAME);
        while (true) {
            boolean z2 = false;
            while (true) {
                try {
                    if (!scanner.hasNextLine()) {
                        Languages languages = new Languages(Collections.unmodifiableSet(hashSet));
                        scanner.close();
                        return languages;
                    }
                    String strTrim = scanner.nextLine().trim();
                    if (z2) {
                        if (strTrim.endsWith("*/")) {
                            break;
                        }
                    } else if (strTrim.startsWith("/*")) {
                        z2 = true;
                    } else if (strTrim.length() > 0) {
                        hashSet.add(strTrim);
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
        }
    }

    /* JADX INFO: renamed from: b */
    public static Languages m162105b(NameType nameType) {
        return (Languages) f184490b.get(nameType);
    }

    /* JADX INFO: renamed from: d */
    private static String m162106d(NameType nameType) {
        return String.format("org/apache/commons/codec/language/bm/%s_languages.txt", nameType.getName());
    }

    /* JADX INFO: renamed from: c */
    public Set m162107c() {
        return this.f184493a;
    }
}
