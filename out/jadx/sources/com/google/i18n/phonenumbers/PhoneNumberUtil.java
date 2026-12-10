package com.google.i18n.phonenumbers;

import com.google.i18n.phonenumbers.internal.MatcherApi;
import com.google.i18n.phonenumbers.internal.RegexBasedMatcher;
import com.google.i18n.phonenumbers.internal.RegexCache;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class PhoneNumberUtil {

    /* JADX INFO: renamed from: A */
    static final String f93035A;

    /* JADX INFO: renamed from: B */
    private static final Pattern f93036B;

    /* JADX INFO: renamed from: C */
    private static final Pattern f93037C;

    /* JADX INFO: renamed from: D */
    static final Pattern f93038D;

    /* JADX INFO: renamed from: E */
    private static final Pattern f93039E;

    /* JADX INFO: renamed from: F */
    private static final Pattern f93040F;

    /* JADX INFO: renamed from: G */
    private static PhoneNumberUtil f93041G;

    /* JADX INFO: renamed from: h */
    private static final Logger f93042h = Logger.getLogger(PhoneNumberUtil.class.getName());

    /* JADX INFO: renamed from: i */
    private static final Map f93043i;

    /* JADX INFO: renamed from: j */
    private static final Set f93044j;

    /* JADX INFO: renamed from: k */
    private static final Set f93045k;

    /* JADX INFO: renamed from: l */
    private static final Map f93046l;

    /* JADX INFO: renamed from: m */
    private static final Map f93047m;

    /* JADX INFO: renamed from: n */
    private static final Map f93048n;

    /* JADX INFO: renamed from: o */
    private static final Map f93049o;

    /* JADX INFO: renamed from: p */
    private static final Pattern f93050p;

    /* JADX INFO: renamed from: q */
    private static final String f93051q;

    /* JADX INFO: renamed from: r */
    static final Pattern f93052r;

    /* JADX INFO: renamed from: s */
    private static final Pattern f93053s;

    /* JADX INFO: renamed from: t */
    private static final Pattern f93054t;

    /* JADX INFO: renamed from: u */
    private static final Pattern f93055u;

    /* JADX INFO: renamed from: v */
    static final Pattern f93056v;

    /* JADX INFO: renamed from: w */
    static final Pattern f93057w;

    /* JADX INFO: renamed from: x */
    private static final Pattern f93058x;

    /* JADX INFO: renamed from: y */
    private static final String f93059y;

    /* JADX INFO: renamed from: z */
    private static final String f93060z;

    /* JADX INFO: renamed from: a */
    private final MetadataSource f93061a;

    /* JADX INFO: renamed from: b */
    private final Map f93062b;

    /* JADX INFO: renamed from: c */
    private final MatcherApi f93063c = RegexBasedMatcher.m87686b();

    /* JADX INFO: renamed from: d */
    private final Set f93064d = new HashSet(35);

    /* JADX INFO: renamed from: e */
    private final RegexCache f93065e = new RegexCache(100);

    /* JADX INFO: renamed from: f */
    private final Set f93066f = new HashSet(320);

    /* JADX INFO: renamed from: g */
    private final Set f93067g = new HashSet();

    /* JADX INFO: renamed from: com.google.i18n.phonenumbers.PhoneNumberUtil$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C123721 implements Iterable<PhoneNumberMatch> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CharSequence f93068b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f93069c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Leniency f93070d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ long f93071f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ PhoneNumberUtil f93072g;

        @Override // java.lang.Iterable
        public Iterator<PhoneNumberMatch> iterator() {
            return new PhoneNumberMatcher(this.f93072g, this.f93068b, this.f93069c, this.f93070d, this.f93071f);
        }
    }

    /* JADX INFO: renamed from: com.google.i18n.phonenumbers.PhoneNumberUtil$2 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C123732 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93073a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f93074b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f93075c;

        static {
            int[] iArr = new int[PhoneNumberType.values().length];
            f93075c = iArr;
            try {
                iArr[PhoneNumberType.PREMIUM_RATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93075c[PhoneNumberType.TOLL_FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93075c[PhoneNumberType.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93075c[PhoneNumberType.FIXED_LINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93075c[PhoneNumberType.FIXED_LINE_OR_MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93075c[PhoneNumberType.SHARED_COST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93075c[PhoneNumberType.VOIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93075c[PhoneNumberType.PERSONAL_NUMBER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93075c[PhoneNumberType.PAGER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93075c[PhoneNumberType.UAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93075c[PhoneNumberType.VOICEMAIL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr2 = new int[PhoneNumberFormat.values().length];
            f93074b = iArr2;
            try {
                iArr2[PhoneNumberFormat.E164.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93074b[PhoneNumberFormat.INTERNATIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93074b[PhoneNumberFormat.RFC3966.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93074b[PhoneNumberFormat.NATIONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr3 = new int[Phonenumber.PhoneNumber.CountryCodeSource.values().length];
            f93073a = iArr3;
            try {
                iArr3[Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93073a[Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_IDD.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f93073a[Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f93073a[Phonenumber.PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum Leniency {
        POSSIBLE { // from class: com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency.1
            @Override // com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency
            /* JADX INFO: renamed from: a */
            boolean mo87573a(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                return phoneNumberUtil.m87550I(phoneNumber);
            }
        },
        VALID { // from class: com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency.2
            @Override // com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency
            /* JADX INFO: renamed from: a */
            boolean mo87573a(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                if (phoneNumberUtil.m87553L(phoneNumber) && PhoneNumberMatcher.m87497e(phoneNumber, charSequence.toString(), phoneNumberUtil)) {
                    return PhoneNumberMatcher.m87505m(phoneNumber, phoneNumberUtil);
                }
                return false;
            }
        },
        STRICT_GROUPING { // from class: com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency.3
            @Override // com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency
            /* JADX INFO: renamed from: a */
            boolean mo87573a(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                String string = charSequence.toString();
                if (phoneNumberUtil.m87553L(phoneNumber) && PhoneNumberMatcher.m87497e(phoneNumber, string, phoneNumberUtil) && !PhoneNumberMatcher.m87496d(phoneNumber, string) && PhoneNumberMatcher.m87505m(phoneNumber, phoneNumberUtil)) {
                    return phoneNumberMatcher.m87509c(phoneNumber, charSequence, phoneNumberUtil, new PhoneNumberMatcher.NumberGroupingChecker(this) { // from class: com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency.3.1
                        @Override // com.google.i18n.phonenumbers.PhoneNumberMatcher.NumberGroupingChecker
                        /* JADX INFO: renamed from: a */
                        public boolean mo87511a(PhoneNumberUtil phoneNumberUtil2, Phonenumber.PhoneNumber phoneNumber2, StringBuilder sb, String[] strArr) {
                            return PhoneNumberMatcher.m87495b(phoneNumberUtil2, phoneNumber2, sb, strArr);
                        }
                    });
                }
                return false;
            }
        },
        EXACT_GROUPING { // from class: com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency.4
            @Override // com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency
            /* JADX INFO: renamed from: a */
            boolean mo87573a(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                String string = charSequence.toString();
                if (phoneNumberUtil.m87553L(phoneNumber) && PhoneNumberMatcher.m87497e(phoneNumber, string, phoneNumberUtil) && !PhoneNumberMatcher.m87496d(phoneNumber, string) && PhoneNumberMatcher.m87505m(phoneNumber, phoneNumberUtil)) {
                    return phoneNumberMatcher.m87509c(phoneNumber, charSequence, phoneNumberUtil, new PhoneNumberMatcher.NumberGroupingChecker(this) { // from class: com.google.i18n.phonenumbers.PhoneNumberUtil.Leniency.4.1
                        @Override // com.google.i18n.phonenumbers.PhoneNumberMatcher.NumberGroupingChecker
                        /* JADX INFO: renamed from: a */
                        public boolean mo87511a(PhoneNumberUtil phoneNumberUtil2, Phonenumber.PhoneNumber phoneNumber2, StringBuilder sb, String[] strArr) {
                            return PhoneNumberMatcher.m87494a(phoneNumberUtil2, phoneNumber2, sb, strArr);
                        }
                    });
                }
                return false;
            }
        };

        /* synthetic */ Leniency(C123721 c123721) {
            this();
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo87573a(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum MatchType {
        NOT_A_NUMBER,
        NO_MATCH,
        SHORT_NSN_MATCH,
        NSN_MATCH,
        EXACT_MATCH
    }

    /* JADX INFO: loaded from: classes11.dex */
    public enum PhoneNumberFormat {
        E164,
        INTERNATIONAL,
        NATIONAL,
        RFC3966
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum PhoneNumberType {
        FIXED_LINE,
        MOBILE,
        FIXED_LINE_OR_MOBILE,
        TOLL_FREE,
        PREMIUM_RATE,
        SHARED_COST,
        VOIP,
        PERSONAL_NUMBER,
        PAGER,
        UAN,
        VOICEMAIL,
        UNKNOWN
    }

    public enum ValidationResult {
        IS_POSSIBLE,
        IS_POSSIBLE_LOCAL_ONLY,
        INVALID_COUNTRY_CODE,
        TOO_SHORT,
        INVALID_LENGTH,
        TOO_LONG
    }

    static {
        HashMap map = new HashMap();
        map.put(54, "9");
        f93043i = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        hashSet.add(86);
        f93044j = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(52);
        hashSet2.add(54);
        hashSet2.add(55);
        hashSet2.add(62);
        hashSet2.addAll(hashSet);
        f93045k = Collections.unmodifiableSet(hashSet2);
        HashMap map2 = new HashMap();
        map2.put('0', '0');
        map2.put('1', '1');
        map2.put('2', '2');
        map2.put('3', '3');
        map2.put('4', '4');
        map2.put('5', '5');
        map2.put('6', '6');
        map2.put('7', '7');
        map2.put('8', '8');
        map2.put('9', '9');
        HashMap map3 = new HashMap(40);
        map3.put('A', '2');
        map3.put('B', '2');
        map3.put('C', '2');
        map3.put('D', '3');
        map3.put('E', '3');
        map3.put('F', '3');
        map3.put('G', '4');
        map3.put('H', '4');
        map3.put('I', '4');
        map3.put('J', '5');
        map3.put('K', '5');
        map3.put('L', '5');
        map3.put('M', '6');
        map3.put('N', '6');
        map3.put('O', '6');
        map3.put('P', '7');
        map3.put('Q', '7');
        map3.put('R', '7');
        map3.put('S', '7');
        map3.put('T', '8');
        map3.put('U', '8');
        map3.put('V', '8');
        map3.put('W', '9');
        map3.put('X', '9');
        map3.put('Y', '9');
        map3.put('Z', '9');
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map3);
        f93047m = mapUnmodifiableMap;
        HashMap map4 = new HashMap(100);
        map4.putAll(mapUnmodifiableMap);
        map4.putAll(map2);
        f93048n = Collections.unmodifiableMap(map4);
        HashMap map5 = new HashMap();
        map5.putAll(map2);
        map5.put('+', '+');
        map5.put('*', '*');
        map5.put('#', '#');
        f93046l = Collections.unmodifiableMap(map5);
        HashMap map6 = new HashMap();
        for (Character ch : mapUnmodifiableMap.keySet()) {
            map6.put(Character.valueOf(Character.toLowerCase(ch.charValue())), ch);
            map6.put(ch, ch);
        }
        map6.putAll(map2);
        map6.put('-', '-');
        map6.put((char) 65293, '-');
        map6.put((char) 8208, '-');
        map6.put((char) 8209, '-');
        map6.put((char) 8210, '-');
        map6.put((char) 8211, '-');
        map6.put((char) 8212, '-');
        map6.put((char) 8213, '-');
        map6.put((char) 8722, '-');
        map6.put('/', '/');
        map6.put((char) 65295, '/');
        map6.put(' ', ' ');
        map6.put((char) 12288, ' ');
        map6.put((char) 8288, ' ');
        map6.put('.', '.');
        map6.put((char) 65294, '.');
        f93049o = Collections.unmodifiableMap(map6);
        f93050p = Pattern.compile("[\\d]+(?:[~⁓∼～][\\d]+)?");
        Map map7 = f93047m;
        String strValueOf = String.valueOf(Arrays.toString(map7.keySet().toArray()).replaceAll("[, \\[\\]]", ""));
        String strValueOf2 = String.valueOf(Arrays.toString(map7.keySet().toArray()).toLowerCase().replaceAll("[, \\[\\]]", ""));
        String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        f93051q = strConcat;
        f93052r = Pattern.compile("[+＋]+");
        f93053s = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]+");
        f93054t = Pattern.compile("(\\p{Nd})");
        f93055u = Pattern.compile("[+＋\\p{Nd}]");
        f93056v = Pattern.compile("[\\\\/] *x");
        f93057w = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$");
        f93058x = Pattern.compile("(?:.*?[A-Za-z]){3}.*");
        StringBuilder sb = new StringBuilder(String.valueOf(strConcat).length() + 108);
        sb.append("\\p{Nd}{2}|[+＋]*+(?:[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*]*\\p{Nd}){3,}[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*");
        sb.append(strConcat);
        sb.append("\\p{Nd}");
        sb.append("]*");
        String string = sb.toString();
        f93059y = string;
        String strM87527e = m87527e("xｘ#＃~～".length() != 0 ? ",;".concat("xｘ#＃~～") : new String(",;"));
        f93060z = strM87527e;
        f93035A = m87527e("xｘ#＃~～");
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM87527e).length() + 5);
        sb2.append("(?:");
        sb2.append(strM87527e);
        sb2.append(")$");
        f93036B = Pattern.compile(sb2.toString(), 66);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 5 + String.valueOf(strM87527e).length());
        sb3.append(string);
        sb3.append("(?:");
        sb3.append(strM87527e);
        sb3.append(")?");
        f93037C = Pattern.compile(sb3.toString(), 66);
        f93038D = Pattern.compile("(\\D+)");
        f93039E = Pattern.compile("(\\$\\d)");
        f93040F = Pattern.compile("\\(?\\$1\\)?");
        f93041G = null;
    }

    PhoneNumberUtil(MetadataSource metadataSource, Map map) {
        this.f93061a = metadataSource;
        this.f93062b = map;
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() == 1 && "001".equals(list.get(0))) {
                this.f93067g.add(entry.getKey());
            } else {
                this.f93066f.addAll(list);
            }
        }
        if (this.f93066f.remove("001")) {
            f93042h.log(Level.WARNING, "invalid metadata (country calling code was mapped to the non-geo entity as well as specific region(s))");
        }
        this.f93064d.addAll((Collection) map.get(1));
    }

    /* JADX INFO: renamed from: C */
    private String m87512C(Phonenumber.PhoneNumber phoneNumber, List list) {
        String strM87570w = m87570w(phoneNumber);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Phonemetadata.PhoneMetadata phoneMetadataM87569u = m87569u(str);
            if (phoneMetadataM87569u.m87587A()) {
                if (this.f93065e.m87688a(phoneMetadataM87569u.m87626i()).matcher(strM87570w).lookingAt()) {
                    return str;
                }
            } else if (m87544z(strM87570w, phoneMetadataM87569u) != PhoneNumberType.UNKNOWN) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    private boolean m87513D(int i3) {
        return this.f93062b.containsKey(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: E */
    private boolean m87514E(Phonenumber.PhoneNumber phoneNumber, Phonenumber.PhoneNumber phoneNumber2) {
        String strValueOf = String.valueOf(phoneNumber.m87667i());
        String strValueOf2 = String.valueOf(phoneNumber2.m87667i());
        return strValueOf.endsWith(strValueOf2) || strValueOf2.endsWith(strValueOf);
    }

    /* JADX INFO: renamed from: N */
    private boolean m87515N(String str) {
        return str != null && this.f93066f.contains(str);
    }

    /* JADX INFO: renamed from: O */
    static boolean m87516O(CharSequence charSequence) {
        if (charSequence.length() < 2) {
            return false;
        }
        return f93037C.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: P */
    private void m87517P(Phonenumber.PhoneNumber phoneNumber, Phonemetadata.PhoneMetadata phoneMetadata, PhoneNumberFormat phoneNumberFormat, StringBuilder sb) {
        if (!phoneNumber.m87672o() || phoneNumber.m87666g().length() <= 0) {
            return;
        }
        if (phoneNumberFormat == PhoneNumberFormat.RFC3966) {
            sb.append(";ext=");
            sb.append(phoneNumber.m87666g());
        } else if (phoneMetadata.m87588B()) {
            sb.append(phoneMetadata.m87637s());
            sb.append(phoneNumber.m87666g());
        } else {
            sb.append(" ext. ");
            sb.append(phoneNumber.m87666g());
        }
    }

    /* JADX INFO: renamed from: U */
    static StringBuilder m87518U(StringBuilder sb) {
        if (f93058x.matcher(sb).matches()) {
            sb.replace(0, sb.length(), m87521X(sb, f93048n, true));
        } else {
            sb.replace(0, sb.length(), m87520W(sb));
        }
        return sb;
    }

    /* JADX INFO: renamed from: V */
    static StringBuilder m87519V(CharSequence charSequence, boolean z2) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            char cCharAt = charSequence.charAt(i3);
            int iDigit = Character.digit(cCharAt, 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            } else if (z2) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: W */
    public static String m87520W(CharSequence charSequence) {
        return m87519V(charSequence, false).toString();
    }

    /* JADX INFO: renamed from: X */
    private static String m87521X(CharSequence charSequence, Map map, boolean z2) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            char cCharAt = charSequence.charAt(i3);
            Character ch = (Character) map.get(Character.valueOf(Character.toUpperCase(cCharAt)));
            if (ch != null) {
                sb.append(ch);
            } else if (!z2) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m87522a(String str, StringBuilder sb) {
        int iIndexOf = str.indexOf(";phone-context=");
        if (iIndexOf >= 0) {
            int i3 = iIndexOf + 15;
            if (i3 < str.length() - 1 && str.charAt(i3) == '+') {
                int iIndexOf2 = str.indexOf(59, i3);
                if (iIndexOf2 > 0) {
                    sb.append(str.substring(i3, iIndexOf2));
                } else {
                    sb.append(str.substring(i3));
                }
            }
            int iIndexOf3 = str.indexOf("tel:");
            sb.append(str.substring(iIndexOf3 >= 0 ? iIndexOf3 + 4 : 0, iIndexOf));
        } else {
            sb.append(m87536j(str));
        }
        int iIndexOf4 = sb.indexOf(";isub=");
        if (iIndexOf4 > 0) {
            sb.delete(iIndexOf4, sb.length());
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m87523b(CharSequence charSequence, String str) {
        if (m87515N(str)) {
            return true;
        }
        return (charSequence == null || charSequence.length() == 0 || !f93052r.matcher(charSequence).lookingAt()) ? false : true;
    }

    /* JADX INFO: renamed from: c0 */
    private void m87524c0(CharSequence charSequence, String str, boolean z2, boolean z3, Phonenumber.PhoneNumber phoneNumber) throws NumberParseException {
        int iM87555Q;
        if (charSequence == null) {
            throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The phone number supplied was null.");
        }
        if (charSequence.length() > 250) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_LONG, "The string supplied was too long to parse.");
        }
        StringBuilder sb = new StringBuilder();
        String string = charSequence.toString();
        m87522a(string, sb);
        if (!m87516O(sb)) {
            throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The string supplied did not seem to be a phone number.");
        }
        if (z3 && !m87523b(sb, str)) {
            throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Missing or invalid default region.");
        }
        if (z2) {
            phoneNumber.m87659B(string);
        }
        String strM87556R = m87556R(sb);
        if (strM87556R.length() > 0) {
            phoneNumber.m87680w(strM87556R);
        }
        Phonemetadata.PhoneMetadata phoneMetadataM87569u = m87569u(str);
        StringBuilder sb2 = new StringBuilder();
        try {
            iM87555Q = m87555Q(sb, phoneMetadataM87569u, sb2, z2, phoneNumber);
        } catch (NumberParseException e3) {
            Matcher matcher = f93052r.matcher(sb);
            if (e3.m87491a() != NumberParseException.ErrorType.INVALID_COUNTRY_CODE || !matcher.lookingAt()) {
                throw new NumberParseException(e3.m87491a(), e3.getMessage());
            }
            iM87555Q = m87555Q(sb.substring(matcher.end()), phoneMetadataM87569u, sb2, z2, phoneNumber);
            if (iM87555Q == 0) {
                throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Could not interpret numbers after plus-sign.");
            }
        }
        if (iM87555Q != 0) {
            String strM87545A = m87545A(iM87555Q);
            if (!strM87545A.equals(str)) {
                phoneMetadataM87569u = m87543v(iM87555Q, strM87545A);
            }
        } else {
            sb2.append((CharSequence) m87518U(sb));
            if (str != null) {
                phoneNumber.m87678u(phoneMetadataM87569u.m87612a());
            } else if (z2) {
                phoneNumber.m87660a();
            }
        }
        if (sb2.length() < 2) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
        }
        if (phoneMetadataM87569u != null) {
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder(sb2);
            m87558T(sb4, phoneMetadataM87569u, sb3);
            ValidationResult validationResultM87534h0 = m87534h0(sb4, phoneMetadataM87569u);
            if (validationResultM87534h0 != ValidationResult.TOO_SHORT && validationResultM87534h0 != ValidationResult.IS_POSSIBLE_LOCAL_ONLY && validationResultM87534h0 != ValidationResult.INVALID_LENGTH) {
                if (z2 && sb3.length() > 0) {
                    phoneNumber.m87658A(sb3.toString());
                }
                sb2 = sb4;
            }
        }
        int length = sb2.length();
        if (length < 2) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
        }
        if (length > 17) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_LONG, "The string supplied is too long to be a phone number.");
        }
        m87532g0(sb2, phoneNumber);
        phoneNumber.m87682y(Long.parseLong(sb2.toString()));
    }

    /* JADX INFO: renamed from: d */
    private static Phonenumber.PhoneNumber m87525d(Phonenumber.PhoneNumber phoneNumber) {
        Phonenumber.PhoneNumber phoneNumber2 = new Phonenumber.PhoneNumber();
        phoneNumber2.m87678u(phoneNumber.m87664e());
        phoneNumber2.m87682y(phoneNumber.m87667i());
        if (phoneNumber.m87666g().length() > 0) {
            phoneNumber2.m87680w(phoneNumber.m87666g());
        }
        if (phoneNumber.m87677t()) {
            phoneNumber2.m87681x(true);
            phoneNumber2.m87683z(phoneNumber.m87668j());
        }
        return phoneNumber2;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m87526d0(Pattern pattern, StringBuilder sb) {
        Matcher matcher = pattern.matcher(sb);
        if (!matcher.lookingAt()) {
            return false;
        }
        int iEnd = matcher.end();
        Matcher matcher2 = f93054t.matcher(sb.substring(iEnd));
        if (matcher2.find() && m87520W(matcher2.group(1)).equals("0")) {
            return false;
        }
        sb.delete(0, iEnd);
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static String m87527e(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
        sb.append(";ext=(\\p{Nd}{1,7})|[  \\t,]*(?:e?xt(?:ensi(?:ó?|ó))?n?|ｅ?ｘｔｎ?|доб|[");
        sb.append(str);
        sb.append("]|int|anexo|ｉｎｔ)[:\\.．]?[  \\t,-]*");
        sb.append("(\\p{Nd}{1,7})");
        sb.append("#?|[- ]+(");
        sb.append("\\p{Nd}");
        sb.append("{1,5})#");
        return sb.toString();
    }

    /* JADX INFO: renamed from: e0 */
    private void m87528e0(int i3, PhoneNumberFormat phoneNumberFormat, StringBuilder sb) {
        int i4 = C123732.f93074b[phoneNumberFormat.ordinal()];
        if (i4 == 1) {
            sb.insert(0, i3).insert(0, '+');
        } else if (i4 == 2) {
            sb.insert(0, " ").insert(0, i3).insert(0, '+');
        } else {
            if (i4 != 3) {
                return;
            }
            sb.insert(0, "-").insert(0, i3).insert(0, '+').insert(0, "tel:");
        }
    }

    /* JADX INFO: renamed from: f */
    public static PhoneNumberUtil m87529f(MetadataLoader metadataLoader) {
        if (metadataLoader != null) {
            return m87531g(new MultiFileMetadataSourceImpl(metadataLoader));
        }
        throw new IllegalArgumentException("metadataLoader could not be null.");
    }

    /* JADX INFO: renamed from: f0 */
    static synchronized void m87530f0(PhoneNumberUtil phoneNumberUtil) {
        f93041G = phoneNumberUtil;
    }

    /* JADX INFO: renamed from: g */
    private static PhoneNumberUtil m87531g(MetadataSource metadataSource) {
        if (metadataSource != null) {
            return new PhoneNumberUtil(metadataSource, CountryCodeToRegionCodeMap.m87477a());
        }
        throw new IllegalArgumentException("metadataSource could not be null.");
    }

    /* JADX INFO: renamed from: g0 */
    static void m87532g0(CharSequence charSequence, Phonenumber.PhoneNumber phoneNumber) {
        if (charSequence.length() <= 1 || charSequence.charAt(0) != '0') {
            return;
        }
        phoneNumber.m87681x(true);
        int i3 = 1;
        while (i3 < charSequence.length() - 1 && charSequence.charAt(i3) == '0') {
            i3++;
        }
        if (i3 != 1) {
            phoneNumber.m87683z(i3);
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m87533h(Phonemetadata.PhoneNumberDesc phoneNumberDesc) {
        return (phoneNumberDesc.m87652c() == 1 && phoneNumberDesc.m87651b(0) == -1) ? false : true;
    }

    /* JADX INFO: renamed from: h0 */
    private ValidationResult m87534h0(CharSequence charSequence, Phonemetadata.PhoneMetadata phoneMetadata) {
        return m87535i0(charSequence, phoneMetadata, PhoneNumberType.UNKNOWN);
    }

    /* JADX INFO: renamed from: i0 */
    private ValidationResult m87535i0(CharSequence charSequence, Phonemetadata.PhoneMetadata phoneMetadata, PhoneNumberType phoneNumberType) {
        Phonemetadata.PhoneNumberDesc phoneNumberDescM87572y = m87572y(phoneMetadata, phoneNumberType);
        List listM87653d = phoneNumberDescM87572y.m87653d().isEmpty() ? phoneMetadata.m87616c().m87653d() : phoneNumberDescM87572y.m87653d();
        List listM87655f = phoneNumberDescM87572y.m87655f();
        if (phoneNumberType == PhoneNumberType.FIXED_LINE_OR_MOBILE) {
            if (!m87533h(m87572y(phoneMetadata, PhoneNumberType.FIXED_LINE))) {
                return m87535i0(charSequence, phoneMetadata, PhoneNumberType.MOBILE);
            }
            Phonemetadata.PhoneNumberDesc phoneNumberDescM87572y2 = m87572y(phoneMetadata, PhoneNumberType.MOBILE);
            if (m87533h(phoneNumberDescM87572y2)) {
                ArrayList arrayList = new ArrayList(listM87653d);
                arrayList.addAll(phoneNumberDescM87572y2.m87652c() == 0 ? phoneMetadata.m87616c().m87653d() : phoneNumberDescM87572y2.m87653d());
                Collections.sort(arrayList);
                if (listM87655f.isEmpty()) {
                    listM87655f = phoneNumberDescM87572y2.m87655f();
                } else {
                    ArrayList arrayList2 = new ArrayList(listM87655f);
                    arrayList2.addAll(phoneNumberDescM87572y2.m87655f());
                    Collections.sort(arrayList2);
                    listM87655f = arrayList2;
                }
                listM87653d = arrayList;
            }
        }
        if (((Integer) listM87653d.get(0)).intValue() == -1) {
            return ValidationResult.INVALID_LENGTH;
        }
        int length = charSequence.length();
        if (listM87655f.contains(Integer.valueOf(length))) {
            return ValidationResult.IS_POSSIBLE_LOCAL_ONLY;
        }
        int iIntValue = ((Integer) listM87653d.get(0)).intValue();
        if (iIntValue == length) {
            return ValidationResult.IS_POSSIBLE;
        }
        if (iIntValue > length) {
            return ValidationResult.TOO_SHORT;
        }
        if (((Integer) listM87653d.get(listM87653d.size() - 1)).intValue() < length) {
            return ValidationResult.TOO_LONG;
        }
        return listM87653d.subList(1, listM87653d.size()).contains(Integer.valueOf(length)) ? ValidationResult.IS_POSSIBLE : ValidationResult.INVALID_LENGTH;
    }

    /* JADX INFO: renamed from: j */
    static CharSequence m87536j(CharSequence charSequence) {
        Matcher matcher = f93055u.matcher(charSequence);
        if (!matcher.find()) {
            return "";
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(matcher.start(), charSequence.length());
        Matcher matcher2 = f93057w.matcher(charSequenceSubSequence);
        if (matcher2.find()) {
            charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher2.start());
        }
        Matcher matcher3 = f93056v.matcher(charSequenceSubSequence);
        return matcher3.find() ? charSequenceSubSequence.subSequence(0, matcher3.start()) : charSequenceSubSequence;
    }

    /* JADX INFO: renamed from: m */
    private String m87537m(String str, Phonemetadata.PhoneMetadata phoneMetadata, PhoneNumberFormat phoneNumberFormat) {
        return m87538n(str, phoneMetadata, phoneNumberFormat, null);
    }

    /* JADX INFO: renamed from: n */
    private String m87538n(String str, Phonemetadata.PhoneMetadata phoneMetadata, PhoneNumberFormat phoneNumberFormat, CharSequence charSequence) {
        Phonemetadata.NumberFormat numberFormatM87563c = m87563c((phoneMetadata.m87624g().size() == 0 || phoneNumberFormat == PhoneNumberFormat.NATIONAL) ? phoneMetadata.m87634p() : phoneMetadata.m87624g(), str);
        return numberFormatM87563c == null ? str : m87539p(str, numberFormatM87563c, phoneNumberFormat, charSequence);
    }

    /* JADX INFO: renamed from: p */
    private String m87539p(String str, Phonemetadata.NumberFormat numberFormat, PhoneNumberFormat phoneNumberFormat, CharSequence charSequence) {
        String strReplaceAll;
        String format = numberFormat.getFormat();
        Matcher matcher = this.f93065e.m87688a(numberFormat.m87579f()).matcher(str);
        PhoneNumberFormat phoneNumberFormat2 = PhoneNumberFormat.NATIONAL;
        if (phoneNumberFormat != phoneNumberFormat2 || charSequence == null || charSequence.length() <= 0 || numberFormat.m87574a().length() <= 0) {
            String strM87577d = numberFormat.m87577d();
            strReplaceAll = (phoneNumberFormat != phoneNumberFormat2 || strM87577d == null || strM87577d.length() <= 0) ? matcher.replaceAll(format) : matcher.replaceAll(f93039E.matcher(format).replaceFirst(strM87577d));
        } else {
            strReplaceAll = matcher.replaceAll(f93039E.matcher(format).replaceFirst(numberFormat.m87574a().replace("$CC", charSequence)));
        }
        if (phoneNumberFormat != PhoneNumberFormat.RFC3966) {
            return strReplaceAll;
        }
        Matcher matcher2 = f93053s.matcher(strReplaceAll);
        if (matcher2.lookingAt()) {
            strReplaceAll = matcher2.replaceFirst("");
        }
        return matcher2.reset(strReplaceAll).replaceAll("-");
    }

    /* JADX INFO: renamed from: q */
    static boolean m87540q(String str) {
        return str.length() == 0 || f93040F.matcher(str).matches();
    }

    /* JADX INFO: renamed from: r */
    private int m87541r(String str) {
        Phonemetadata.PhoneMetadata phoneMetadataM87569u = m87569u(str);
        if (phoneMetadataM87569u != null) {
            return phoneMetadataM87569u.m87612a();
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid region code: ".concat(strValueOf) : new String("Invalid region code: "));
    }

    /* JADX INFO: renamed from: s */
    public static synchronized PhoneNumberUtil m87542s() {
        try {
            if (f93041G == null) {
                m87530f0(m87529f(MetadataManager.f92991a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f93041G;
    }

    /* JADX INFO: renamed from: v */
    private Phonemetadata.PhoneMetadata m87543v(int i3, String str) {
        return "001".equals(str) ? m87568t(i3) : m87569u(str);
    }

    /* JADX INFO: renamed from: z */
    private PhoneNumberType m87544z(String str, Phonemetadata.PhoneMetadata phoneMetadata) {
        if (!m87549H(str, phoneMetadata.m87616c())) {
            return PhoneNumberType.UNKNOWN;
        }
        if (m87549H(str, phoneMetadata.m87638t())) {
            return PhoneNumberType.PREMIUM_RATE;
        }
        if (m87549H(str, phoneMetadata.m87641w())) {
            return PhoneNumberType.TOLL_FREE;
        }
        if (m87549H(str, phoneMetadata.m87640v())) {
            return PhoneNumberType.SHARED_COST;
        }
        if (m87549H(str, phoneMetadata.m87644z())) {
            return PhoneNumberType.VOIP;
        }
        if (m87549H(str, phoneMetadata.m87636r())) {
            return PhoneNumberType.PERSONAL_NUMBER;
        }
        if (m87549H(str, phoneMetadata.m87635q())) {
            return PhoneNumberType.PAGER;
        }
        if (m87549H(str, phoneMetadata.m87642x())) {
            return PhoneNumberType.UAN;
        }
        if (m87549H(str, phoneMetadata.m87643y())) {
            return PhoneNumberType.VOICEMAIL;
        }
        if (!m87549H(str, phoneMetadata.m87614b())) {
            return (phoneMetadata.m87639u() || !m87549H(str, phoneMetadata.m87628j())) ? PhoneNumberType.UNKNOWN : PhoneNumberType.MOBILE;
        }
        if (!phoneMetadata.m87639u() && !m87549H(str, phoneMetadata.m87628j())) {
            return PhoneNumberType.FIXED_LINE;
        }
        return PhoneNumberType.FIXED_LINE_OR_MOBILE;
    }

    /* JADX INFO: renamed from: A */
    public String m87545A(int i3) {
        List list = (List) this.f93062b.get(Integer.valueOf(i3));
        return list == null ? "ZZ" : (String) list.get(0);
    }

    /* JADX INFO: renamed from: B */
    public String m87546B(Phonenumber.PhoneNumber phoneNumber) {
        int iM87664e = phoneNumber.m87664e();
        List list = (List) this.f93062b.get(Integer.valueOf(iM87664e));
        if (list != null) {
            return list.size() == 1 ? (String) list.get(0) : m87512C(phoneNumber, list);
        }
        Logger logger = f93042h;
        Level level = Level.INFO;
        StringBuilder sb = new StringBuilder(42);
        sb.append("Missing/invalid country_code (");
        sb.append(iM87664e);
        sb.append(")");
        logger.log(level, sb.toString());
        return null;
    }

    /* JADX INFO: renamed from: F */
    public MatchType m87547F(Phonenumber.PhoneNumber phoneNumber, Phonenumber.PhoneNumber phoneNumber2) {
        Phonenumber.PhoneNumber phoneNumberM87525d = m87525d(phoneNumber);
        Phonenumber.PhoneNumber phoneNumberM87525d2 = m87525d(phoneNumber2);
        if (phoneNumberM87525d.m87672o() && phoneNumberM87525d2.m87672o() && !phoneNumberM87525d.m87666g().equals(phoneNumberM87525d2.m87666g())) {
            return MatchType.NO_MATCH;
        }
        int iM87664e = phoneNumberM87525d.m87664e();
        int iM87664e2 = phoneNumberM87525d2.m87664e();
        if (iM87664e != 0 && iM87664e2 != 0) {
            if (phoneNumberM87525d.m87663d(phoneNumberM87525d2)) {
                return MatchType.EXACT_MATCH;
            }
            return (iM87664e == iM87664e2 && m87514E(phoneNumberM87525d, phoneNumberM87525d2)) ? MatchType.SHORT_NSN_MATCH : MatchType.NO_MATCH;
        }
        phoneNumberM87525d.m87678u(iM87664e2);
        if (phoneNumberM87525d.m87663d(phoneNumberM87525d2)) {
            return MatchType.NSN_MATCH;
        }
        return m87514E(phoneNumberM87525d, phoneNumberM87525d2) ? MatchType.SHORT_NSN_MATCH : MatchType.NO_MATCH;
    }

    /* JADX INFO: renamed from: G */
    public MatchType m87548G(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence) {
        try {
            return m87547F(phoneNumber, m87559Y(charSequence, "ZZ"));
        } catch (NumberParseException e3) {
            if (e3.m87491a() == NumberParseException.ErrorType.INVALID_COUNTRY_CODE) {
                String strM87545A = m87545A(phoneNumber.m87664e());
                try {
                    if (!strM87545A.equals("ZZ")) {
                        MatchType matchTypeM87547F = m87547F(phoneNumber, m87559Y(charSequence, strM87545A));
                        return matchTypeM87547F == MatchType.EXACT_MATCH ? MatchType.NSN_MATCH : matchTypeM87547F;
                    }
                    Phonenumber.PhoneNumber phoneNumber2 = new Phonenumber.PhoneNumber();
                    m87524c0(charSequence, null, false, false, phoneNumber2);
                    return m87547F(phoneNumber, phoneNumber2);
                } catch (NumberParseException unused) {
                    return MatchType.NOT_A_NUMBER;
                }
            }
            return MatchType.NOT_A_NUMBER;
        }
    }

    /* JADX INFO: renamed from: H */
    boolean m87549H(String str, Phonemetadata.PhoneNumberDesc phoneNumberDesc) {
        int length = str.length();
        List listM87653d = phoneNumberDesc.m87653d();
        if (listM87653d.size() <= 0 || listM87653d.contains(Integer.valueOf(length))) {
            return this.f93063c.mo87685a(str, phoneNumberDesc, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public boolean m87550I(Phonenumber.PhoneNumber phoneNumber) {
        ValidationResult validationResultM87552K = m87552K(phoneNumber);
        return validationResultM87552K == ValidationResult.IS_POSSIBLE || validationResultM87552K == ValidationResult.IS_POSSIBLE_LOCAL_ONLY;
    }

    /* JADX INFO: renamed from: J */
    public ValidationResult m87551J(Phonenumber.PhoneNumber phoneNumber, PhoneNumberType phoneNumberType) {
        String strM87570w = m87570w(phoneNumber);
        int iM87664e = phoneNumber.m87664e();
        return !m87513D(iM87664e) ? ValidationResult.INVALID_COUNTRY_CODE : m87535i0(strM87570w, m87543v(iM87664e, m87545A(iM87664e)), phoneNumberType);
    }

    /* JADX INFO: renamed from: K */
    public ValidationResult m87552K(Phonenumber.PhoneNumber phoneNumber) {
        return m87551J(phoneNumber, PhoneNumberType.UNKNOWN);
    }

    /* JADX INFO: renamed from: L */
    public boolean m87553L(Phonenumber.PhoneNumber phoneNumber) {
        return m87554M(phoneNumber, m87546B(phoneNumber));
    }

    /* JADX INFO: renamed from: M */
    public boolean m87554M(Phonenumber.PhoneNumber phoneNumber, String str) {
        int iM87664e = phoneNumber.m87664e();
        Phonemetadata.PhoneMetadata phoneMetadataM87543v = m87543v(iM87664e, str);
        if (phoneMetadataM87543v != null) {
            return ("001".equals(str) || iM87664e == m87541r(str)) && m87544z(m87570w(phoneNumber), phoneMetadataM87543v) != PhoneNumberType.UNKNOWN;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    int m87555Q(CharSequence charSequence, Phonemetadata.PhoneMetadata phoneMetadata, StringBuilder sb, boolean z2, Phonenumber.PhoneNumber phoneNumber) throws NumberParseException {
        if (charSequence.length() == 0) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder(charSequence);
        Phonenumber.PhoneNumber.CountryCodeSource countryCodeSourceM87557S = m87557S(sb2, phoneMetadata != null ? phoneMetadata.m87620e() : "NonMatch");
        if (z2) {
            phoneNumber.m87679v(countryCodeSourceM87557S);
        }
        if (countryCodeSourceM87557S != Phonenumber.PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
            if (sb2.length() <= 2) {
                throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_AFTER_IDD, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
            }
            int iM87564i = m87564i(sb2, sb);
            if (iM87564i == 0) {
                throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Country calling code supplied was not recognised.");
            }
            phoneNumber.m87678u(iM87564i);
            return iM87564i;
        }
        if (phoneMetadata != null) {
            int iM87612a = phoneMetadata.m87612a();
            String strValueOf = String.valueOf(iM87612a);
            String string = sb2.toString();
            if (string.startsWith(strValueOf)) {
                StringBuilder sb3 = new StringBuilder(string.substring(strValueOf.length()));
                Phonemetadata.PhoneNumberDesc phoneNumberDescM87616c = phoneMetadata.m87616c();
                m87558T(sb3, phoneMetadata, null);
                if ((!this.f93063c.mo87685a(sb2, phoneNumberDescM87616c, false) && this.f93063c.mo87685a(sb3, phoneNumberDescM87616c, false)) || m87534h0(sb2, phoneMetadata) == ValidationResult.TOO_LONG) {
                    sb.append((CharSequence) sb3);
                    if (z2) {
                        phoneNumber.m87679v(Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN);
                    }
                    phoneNumber.m87678u(iM87612a);
                    return iM87612a;
                }
            }
        }
        phoneNumber.m87678u(0);
        return 0;
    }

    /* JADX INFO: renamed from: R */
    String m87556R(StringBuilder sb) {
        Matcher matcher = f93036B.matcher(sb);
        if (!matcher.find() || !m87516O(sb.substring(0, matcher.start()))) {
            return "";
        }
        int iGroupCount = matcher.groupCount();
        for (int i3 = 1; i3 <= iGroupCount; i3++) {
            if (matcher.group(i3) != null) {
                String strGroup = matcher.group(i3);
                sb.delete(matcher.start(), sb.length());
                return strGroup;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: S */
    Phonenumber.PhoneNumber.CountryCodeSource m87557S(StringBuilder sb, String str) {
        if (sb.length() == 0) {
            return Phonenumber.PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY;
        }
        Matcher matcher = f93052r.matcher(sb);
        if (matcher.lookingAt()) {
            sb.delete(0, matcher.end());
            m87518U(sb);
            return Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN;
        }
        Pattern patternM87688a = this.f93065e.m87688a(str);
        m87518U(sb);
        return m87526d0(patternM87688a, sb) ? Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_IDD : Phonenumber.PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY;
    }

    /* JADX INFO: renamed from: T */
    boolean m87558T(StringBuilder sb, Phonemetadata.PhoneMetadata phoneMetadata, StringBuilder sb2) {
        int length = sb.length();
        String strM87631m = phoneMetadata.m87631m();
        if (length != 0 && strM87631m.length() != 0) {
            Matcher matcher = this.f93065e.m87688a(strM87631m).matcher(sb);
            if (matcher.lookingAt()) {
                Phonemetadata.PhoneNumberDesc phoneNumberDescM87616c = phoneMetadata.m87616c();
                boolean zMo87685a = this.f93063c.mo87685a(sb, phoneNumberDescM87616c, false);
                int iGroupCount = matcher.groupCount();
                String strM87632n = phoneMetadata.m87632n();
                if (strM87632n == null || strM87632n.length() == 0 || matcher.group(iGroupCount) == null) {
                    if (zMo87685a && !this.f93063c.mo87685a(sb.substring(matcher.end()), phoneNumberDescM87616c, false)) {
                        return false;
                    }
                    if (sb2 != null && iGroupCount > 0 && matcher.group(iGroupCount) != null) {
                        sb2.append(matcher.group(1));
                    }
                    sb.delete(0, matcher.end());
                    return true;
                }
                StringBuilder sb3 = new StringBuilder(sb);
                sb3.replace(0, length, matcher.replaceFirst(strM87632n));
                if (zMo87685a && !this.f93063c.mo87685a(sb3.toString(), phoneNumberDescM87616c, false)) {
                    return false;
                }
                if (sb2 != null && iGroupCount > 1) {
                    sb2.append(matcher.group(1));
                }
                sb.replace(0, sb.length(), sb3.toString());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public Phonenumber.PhoneNumber m87559Y(CharSequence charSequence, String str) throws NumberParseException {
        Phonenumber.PhoneNumber phoneNumber = new Phonenumber.PhoneNumber();
        m87560Z(charSequence, str, phoneNumber);
        return phoneNumber;
    }

    /* JADX INFO: renamed from: Z */
    public void m87560Z(CharSequence charSequence, String str, Phonenumber.PhoneNumber phoneNumber) throws NumberParseException {
        m87524c0(charSequence, str, false, true, phoneNumber);
    }

    /* JADX INFO: renamed from: a0 */
    public Phonenumber.PhoneNumber m87561a0(CharSequence charSequence, String str) throws NumberParseException {
        Phonenumber.PhoneNumber phoneNumber = new Phonenumber.PhoneNumber();
        m87562b0(charSequence, str, phoneNumber);
        return phoneNumber;
    }

    /* JADX INFO: renamed from: b0 */
    public void m87562b0(CharSequence charSequence, String str, Phonenumber.PhoneNumber phoneNumber) throws NumberParseException {
        m87524c0(charSequence, str, true, true, phoneNumber);
    }

    /* JADX INFO: renamed from: c */
    Phonemetadata.NumberFormat m87563c(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Phonemetadata.NumberFormat numberFormat = (Phonemetadata.NumberFormat) it.next();
            int iM87576c = numberFormat.m87576c();
            if (iM87576c == 0 || this.f93065e.m87688a(numberFormat.m87575b(iM87576c - 1)).matcher(str).lookingAt()) {
                if (this.f93065e.m87688a(numberFormat.m87579f()).matcher(str).matches()) {
                    return numberFormat;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    int m87564i(StringBuilder sb, StringBuilder sb2) {
        if (sb.length() != 0 && sb.charAt(0) != '0') {
            int length = sb.length();
            for (int i3 = 1; i3 <= 3 && i3 <= length; i3++) {
                int i4 = Integer.parseInt(sb.substring(0, i3));
                if (this.f93062b.containsKey(Integer.valueOf(i4))) {
                    sb2.append(sb.substring(i3));
                    return i4;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public String m87565k(Phonenumber.PhoneNumber phoneNumber, PhoneNumberFormat phoneNumberFormat) {
        if (phoneNumber.m87667i() == 0 && phoneNumber.m87676s()) {
            String strM87670m = phoneNumber.m87670m();
            if (strM87670m.length() > 0) {
                return strM87670m;
            }
        }
        StringBuilder sb = new StringBuilder(20);
        m87566l(phoneNumber, phoneNumberFormat, sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public void m87566l(Phonenumber.PhoneNumber phoneNumber, PhoneNumberFormat phoneNumberFormat, StringBuilder sb) {
        sb.setLength(0);
        int iM87664e = phoneNumber.m87664e();
        String strM87570w = m87570w(phoneNumber);
        PhoneNumberFormat phoneNumberFormat2 = PhoneNumberFormat.E164;
        if (phoneNumberFormat == phoneNumberFormat2) {
            sb.append(strM87570w);
            m87528e0(iM87664e, phoneNumberFormat2, sb);
        } else {
            if (!m87513D(iM87664e)) {
                sb.append(strM87570w);
                return;
            }
            Phonemetadata.PhoneMetadata phoneMetadataM87543v = m87543v(iM87664e, m87545A(iM87664e));
            sb.append(m87537m(strM87570w, phoneMetadataM87543v, phoneNumberFormat));
            m87517P(phoneNumber, phoneMetadataM87543v, phoneNumberFormat, sb);
            m87528e0(iM87664e, phoneNumberFormat, sb);
        }
    }

    /* JADX INFO: renamed from: o */
    String m87567o(String str, Phonemetadata.NumberFormat numberFormat, PhoneNumberFormat phoneNumberFormat) {
        return m87539p(str, numberFormat, phoneNumberFormat, null);
    }

    /* JADX INFO: renamed from: t */
    Phonemetadata.PhoneMetadata m87568t(int i3) {
        if (this.f93062b.containsKey(Integer.valueOf(i3))) {
            return this.f93061a.mo87489b(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    Phonemetadata.PhoneMetadata m87569u(String str) {
        if (m87515N(str)) {
            return this.f93061a.mo87488a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public String m87570w(Phonenumber.PhoneNumber phoneNumber) {
        StringBuilder sb = new StringBuilder();
        if (phoneNumber.m87677t() && phoneNumber.m87668j() > 0) {
            char[] cArr = new char[phoneNumber.m87668j()];
            Arrays.fill(cArr, '0');
            sb.append(new String(cArr));
        }
        sb.append(phoneNumber.m87667i());
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public String m87571x(String str, boolean z2) {
        Phonemetadata.PhoneMetadata phoneMetadataM87569u = m87569u(str);
        if (phoneMetadataM87569u != null) {
            String strM87630k = phoneMetadataM87569u.m87630k();
            if (strM87630k.length() == 0) {
                return null;
            }
            return z2 ? strM87630k.replace("~", "") : strM87630k;
        }
        Logger logger = f93042h;
        Level level = Level.WARNING;
        if (str == null) {
            str = "null";
        }
        StringBuilder sb = new StringBuilder(str.length() + 43);
        sb.append("Invalid or missing region code (");
        sb.append(str);
        sb.append(") provided.");
        logger.log(level, sb.toString());
        return null;
    }

    /* JADX INFO: renamed from: y */
    Phonemetadata.PhoneNumberDesc m87572y(Phonemetadata.PhoneMetadata phoneMetadata, PhoneNumberType phoneNumberType) {
        switch (C123732.f93075c[phoneNumberType.ordinal()]) {
            case 1:
                return phoneMetadata.m87638t();
            case 2:
                return phoneMetadata.m87641w();
            case 3:
                return phoneMetadata.m87628j();
            case 4:
            case 5:
                return phoneMetadata.m87614b();
            case 6:
                return phoneMetadata.m87640v();
            case 7:
                return phoneMetadata.m87644z();
            case 8:
                return phoneMetadata.m87636r();
            case 9:
                return phoneMetadata.m87635q();
            case 10:
                return phoneMetadata.m87642x();
            case 11:
                return phoneMetadata.m87643y();
            default:
                return phoneMetadata.m87616c();
        }
    }
}
