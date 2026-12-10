package org.apache.commons.codec.language.p421bm;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.commons.codec.Resources;

/* JADX INFO: loaded from: classes9.dex */
public class Lang {

    /* JADX INFO: renamed from: c */
    private static final Map f184484c = new EnumMap(NameType.class);

    /* JADX INFO: renamed from: a */
    private final Languages f184485a;

    /* JADX INFO: renamed from: b */
    private final List f184486b;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class LangRule {

        /* JADX INFO: renamed from: a */
        private final boolean f184487a;

        /* JADX INFO: renamed from: b */
        private final Set f184488b;

        /* JADX INFO: renamed from: c */
        private final Pattern f184489c;

        private LangRule(Pattern pattern, Set set, boolean z2) {
            this.f184489c = pattern;
            this.f184488b = set;
            this.f184487a = z2;
        }

        /* JADX INFO: renamed from: c */
        public boolean m162103c(String str) {
            return this.f184489c.matcher(str).find();
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            f184484c.put(nameType, m162099b(String.format("org/apache/commons/codec/language/bm/%s_lang.txt", nameType.getName()), Languages.m162105b(nameType)));
        }
    }

    private Lang(List list, Languages languages) {
        this.f184486b = Collections.unmodifiableList(list);
        this.f184485a = languages;
    }

    /* JADX INFO: renamed from: b */
    public static Lang m162099b(String str, Languages languages) {
        ArrayList arrayList = new ArrayList();
        Scanner scanner = new Scanner(Resources.m161973a(str), C16907C.UTF8_NAME);
        while (true) {
            boolean z2 = false;
            while (true) {
                try {
                    if (!scanner.hasNextLine()) {
                        scanner.close();
                        return new Lang(arrayList, languages);
                    }
                    String strNextLine = scanner.nextLine();
                    if (z2) {
                        if (strNextLine.endsWith("*/")) {
                            break;
                        }
                    } else if (strNextLine.startsWith("/*")) {
                        z2 = true;
                    } else {
                        int iIndexOf = strNextLine.indexOf("//");
                        String strTrim = (iIndexOf >= 0 ? strNextLine.substring(0, iIndexOf) : strNextLine).trim();
                        if (strTrim.length() != 0) {
                            String[] strArrSplit = strTrim.split("\\s+");
                            if (strArrSplit.length != 3) {
                                throw new IllegalArgumentException("Malformed line '" + strNextLine + "' in language resource '" + str + "'");
                            }
                            arrayList.add(new LangRule(Pattern.compile(strArrSplit[0]), new HashSet(Arrays.asList(strArrSplit[1].split("\\+"))), strArrSplit[2].equals(C13781a.f101796g)));
                        }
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

    /* JADX INFO: renamed from: a */
    public Languages.LanguageSet m162100a(String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        HashSet hashSet = new HashSet(this.f184485a.m162107c());
        for (LangRule langRule : this.f184486b) {
            if (langRule.m162103c(lowerCase)) {
                if (langRule.f184487a) {
                    hashSet.retainAll(langRule.f184488b);
                } else {
                    hashSet.removeAll(langRule.f184488b);
                }
            }
        }
        Languages.LanguageSet languageSetM162113a = Languages.LanguageSet.m162113a(hashSet);
        return languageSetM162113a.equals(Languages.f184491c) ? Languages.f184492d : languageSetM162113a;
    }
}
