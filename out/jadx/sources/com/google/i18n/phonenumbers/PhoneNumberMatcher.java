package com.google.i18n.phonenumbers;

import com.google.i18n.phonenumbers.internal.RegexCache;
import com.json.C14170v8;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
final class PhoneNumberMatcher implements Iterator<PhoneNumberMatch> {

    /* JADX INFO: renamed from: l */
    private static final Pattern f93014l;

    /* JADX INFO: renamed from: q */
    private static final Pattern f93019q;

    /* JADX INFO: renamed from: s */
    private static final Pattern f93021s;

    /* JADX INFO: renamed from: b */
    private final PhoneNumberUtil f93022b;

    /* JADX INFO: renamed from: c */
    private final CharSequence f93023c;

    /* JADX INFO: renamed from: d */
    private final String f93024d;

    /* JADX INFO: renamed from: f */
    private final PhoneNumberUtil.Leniency f93025f;

    /* JADX INFO: renamed from: g */
    private long f93026g;

    /* JADX INFO: renamed from: h */
    private State f93027h = State.NOT_READY;

    /* JADX INFO: renamed from: i */
    private PhoneNumberMatch f93028i = null;

    /* JADX INFO: renamed from: j */
    private int f93029j = 0;

    /* JADX INFO: renamed from: k */
    private final RegexCache f93030k = new RegexCache(32);

    /* JADX INFO: renamed from: m */
    private static final Pattern f93015m = Pattern.compile("\\d{1,5}-+\\d{1,5}\\s{0,4}\\(\\d{1,4}");

    /* JADX INFO: renamed from: n */
    private static final Pattern f93016n = Pattern.compile("(?:(?:[0-3]?\\d/[01]?\\d)|(?:[01]?\\d/[0-3]?\\d))/(?:[12]\\d)?\\d{2}");

    /* JADX INFO: renamed from: o */
    private static final Pattern f93017o = Pattern.compile("[12]\\d{3}[-/]?[01]\\d[-/]?[0-3]\\d +[0-2]\\d$");

    /* JADX INFO: renamed from: p */
    private static final Pattern f93018p = Pattern.compile(":[0-5]\\d");

    /* JADX INFO: renamed from: r */
    private static final Pattern[] f93020r = {Pattern.compile("/+(.*)"), Pattern.compile("(\\([^(]*)"), Pattern.compile("(?:\\p{Z}-|-\\p{Z})\\p{Z}*(.+)"), Pattern.compile("[‒-―－]\\p{Z}*(.+)"), Pattern.compile("\\.+\\p{Z}*([^.]+)"), Pattern.compile("\\p{Z}+(\\P{Z}+)")};

    interface NumberGroupingChecker {
        /* JADX INFO: renamed from: a */
        boolean mo87511a(PhoneNumberUtil phoneNumberUtil, Phonenumber.PhoneNumber phoneNumber, StringBuilder sb, String[] strArr);
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum State {
        NOT_READY,
        READY,
        DONE
    }

    static {
        StringBuilder sb = new StringBuilder("(\\[（［".length() + 3 + ")\\]）］".length());
        sb.append("[^");
        sb.append("(\\[（［");
        sb.append(")\\]）］");
        sb.append(C14170v8.i.f104248e);
        String string = sb.toString();
        String strM87506n = m87506n(0, 3);
        StringBuilder sb2 = new StringBuilder("(\\[（［".length() + 26 + String.valueOf(string).length() + ")\\]）］".length() + String.valueOf(string).length() + "(\\[（［".length() + String.valueOf(string).length() + ")\\]）］".length() + String.valueOf(strM87506n).length() + String.valueOf(string).length());
        sb2.append("(?:[");
        sb2.append("(\\[（［");
        sb2.append("])?(?:");
        sb2.append(string);
        sb2.append("+[");
        sb2.append(")\\]）］");
        sb2.append("])?");
        sb2.append(string);
        sb2.append("+(?:[");
        sb2.append("(\\[（［");
        sb2.append(C14170v8.i.f104248e);
        sb2.append(string);
        sb2.append("+[");
        sb2.append(")\\]）］");
        sb2.append("])");
        sb2.append(strM87506n);
        sb2.append(string);
        sb2.append("*");
        f93019q = Pattern.compile(sb2.toString());
        String strM87506n2 = m87506n(0, 2);
        String strM87506n3 = m87506n(0, 4);
        String strM87506n4 = m87506n(0, 20);
        String strValueOf = String.valueOf(strM87506n3);
        String strConcat = strValueOf.length() != 0 ? "[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]".concat(strValueOf) : new String("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]");
        String strValueOf2 = String.valueOf(m87506n(1, 20));
        String strConcat2 = strValueOf2.length() != 0 ? "\\p{Nd}".concat(strValueOf2) : new String("\\p{Nd}");
        String strConcat3 = "+＋".length() != 0 ? "(\\[（［".concat("+＋") : new String("(\\[（［");
        StringBuilder sb3 = new StringBuilder(String.valueOf(strConcat3).length() + 2);
        sb3.append(C14170v8.i.f104246d);
        sb3.append(strConcat3);
        sb3.append(C14170v8.i.f104248e);
        String string2 = sb3.toString();
        f93021s = Pattern.compile(string2);
        String str = PhoneNumberUtil.f93035A;
        StringBuilder sb4 = new StringBuilder(String.valueOf(string2).length() + 13 + String.valueOf(strConcat).length() + String.valueOf(strM87506n2).length() + String.valueOf(strConcat2).length() + String.valueOf(strConcat).length() + String.valueOf(strConcat2).length() + String.valueOf(strM87506n4).length() + String.valueOf(str).length());
        sb4.append("(?:");
        sb4.append(string2);
        sb4.append(strConcat);
        sb4.append(")");
        sb4.append(strM87506n2);
        sb4.append(strConcat2);
        sb4.append("(?:");
        sb4.append(strConcat);
        sb4.append(strConcat2);
        sb4.append(")");
        sb4.append(strM87506n4);
        sb4.append("(?:");
        sb4.append(str);
        sb4.append(")?");
        f93014l = Pattern.compile(sb4.toString(), 66);
    }

    PhoneNumberMatcher(PhoneNumberUtil phoneNumberUtil, String str, String str2, PhoneNumberUtil.Leniency leniency, long j3) {
        if (phoneNumberUtil == null || leniency == null) {
            throw null;
        }
        if (j3 < 0) {
            throw new IllegalArgumentException();
        }
        this.f93022b = phoneNumberUtil;
        this.f93023c = str == null ? "" : str;
        this.f93024d = str2;
        this.f93025f = leniency;
        this.f93026g = j3;
    }

    /* JADX INFO: renamed from: a */
    static boolean m87494a(PhoneNumberUtil phoneNumberUtil, Phonenumber.PhoneNumber phoneNumber, StringBuilder sb, String[] strArr) {
        String[] strArrSplit = PhoneNumberUtil.f93038D.split(sb.toString());
        int length = phoneNumber.m87672o() ? strArrSplit.length - 2 : strArrSplit.length - 1;
        if (strArrSplit.length == 1 || strArrSplit[length].contains(phoneNumberUtil.m87570w(phoneNumber))) {
            return true;
        }
        int length2 = strArr.length - 1;
        while (length2 > 0 && length >= 0) {
            if (!strArrSplit[length].equals(strArr[length2])) {
                return false;
            }
            length2--;
            length--;
        }
        return length >= 0 && strArrSplit[length].endsWith(strArr[0]);
    }

    /* JADX INFO: renamed from: b */
    static boolean m87495b(PhoneNumberUtil phoneNumberUtil, Phonenumber.PhoneNumber phoneNumber, StringBuilder sb, String[] strArr) {
        int length;
        if (phoneNumber.m87665f() != Phonenumber.PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
            String string = Integer.toString(phoneNumber.m87664e());
            length = sb.indexOf(string) + string.length();
        } else {
            length = 0;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            int iIndexOf = sb.indexOf(strArr[i3], length);
            if (iIndexOf < 0) {
                return false;
            }
            length = iIndexOf + strArr[i3].length();
            if (i3 == 0 && length < sb.length() && phoneNumberUtil.m87571x(phoneNumberUtil.m87545A(phoneNumber.m87664e()), true) != null && Character.isDigit(sb.charAt(length))) {
                return sb.substring(length - strArr[i3].length()).startsWith(phoneNumberUtil.m87570w(phoneNumber));
            }
        }
        return sb.substring(length).contains(phoneNumber.m87666g());
    }

    /* JADX INFO: renamed from: d */
    static boolean m87496d(Phonenumber.PhoneNumber phoneNumber, String str) {
        int iIndexOf;
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 < 0 || (iIndexOf = str.indexOf(47, iIndexOf2 + 1)) < 0) {
            return false;
        }
        if ((phoneNumber.m87665f() == Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN || phoneNumber.m87665f() == Phonenumber.PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN) && PhoneNumberUtil.m87520W(str.substring(0, iIndexOf2)).equals(Integer.toString(phoneNumber.m87664e()))) {
            return str.substring(iIndexOf + 1).contains(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    static boolean m87497e(Phonenumber.PhoneNumber phoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
        int i3 = 0;
        while (i3 < str.length() - 1) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == 'x' || cCharAt == 'X') {
                int i4 = i3 + 1;
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == 'x' || cCharAt2 == 'X') {
                    if (phoneNumberUtil.m87548G(phoneNumber, str.substring(i4)) != PhoneNumberUtil.MatchType.NSN_MATCH) {
                        return false;
                    }
                    i3 = i4;
                } else if (!PhoneNumberUtil.m87520W(str.substring(i3)).equals(phoneNumber.m87666g())) {
                    return false;
                }
            }
            i3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private PhoneNumberMatch m87498f(CharSequence charSequence, int i3) {
        for (Pattern pattern : f93020r) {
            Matcher matcher = pattern.matcher(charSequence);
            boolean z2 = true;
            while (matcher.find() && this.f93026g > 0) {
                if (z2) {
                    PhoneNumberMatch phoneNumberMatchM87507p = m87507p(m87508q(PhoneNumberUtil.f93057w, charSequence.subSequence(0, matcher.start())), i3);
                    if (phoneNumberMatchM87507p != null) {
                        return phoneNumberMatchM87507p;
                    }
                    this.f93026g--;
                    z2 = false;
                }
                PhoneNumberMatch phoneNumberMatchM87507p2 = m87507p(m87508q(PhoneNumberUtil.f93057w, matcher.group(1)), matcher.start(1) + i3);
                if (phoneNumberMatchM87507p2 != null) {
                    return phoneNumberMatchM87507p2;
                }
                this.f93026g--;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private PhoneNumberMatch m87499g(CharSequence charSequence, int i3) {
        if (f93016n.matcher(charSequence).find()) {
            return null;
        }
        if (f93017o.matcher(charSequence).find()) {
            if (f93018p.matcher(this.f93023c.toString().substring(charSequence.length() + i3)).lookingAt()) {
                return null;
            }
        }
        PhoneNumberMatch phoneNumberMatchM87507p = m87507p(charSequence, i3);
        return phoneNumberMatchM87507p != null ? phoneNumberMatchM87507p : m87498f(charSequence, i3);
    }

    /* JADX INFO: renamed from: h */
    private PhoneNumberMatch m87500h(int i3) {
        Matcher matcher = f93014l.matcher(this.f93023c);
        while (this.f93026g > 0 && matcher.find(i3)) {
            int iStart = matcher.start();
            CharSequence charSequenceM87508q = m87508q(PhoneNumberUtil.f93056v, this.f93023c.subSequence(iStart, matcher.end()));
            PhoneNumberMatch phoneNumberMatchM87499g = m87499g(charSequenceM87508q, iStart);
            if (phoneNumberMatchM87499g != null) {
                return phoneNumberMatchM87499g;
            }
            i3 = iStart + charSequenceM87508q.length();
            this.f93026g--;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static String[] m87501i(PhoneNumberUtil phoneNumberUtil, Phonenumber.PhoneNumber phoneNumber) {
        String strM87565k = phoneNumberUtil.m87565k(phoneNumber, PhoneNumberUtil.PhoneNumberFormat.RFC3966);
        int iIndexOf = strM87565k.indexOf(59);
        if (iIndexOf < 0) {
            iIndexOf = strM87565k.length();
        }
        return strM87565k.substring(strM87565k.indexOf(45) + 1, iIndexOf).split("-");
    }

    /* JADX INFO: renamed from: j */
    private static String[] m87502j(PhoneNumberUtil phoneNumberUtil, Phonenumber.PhoneNumber phoneNumber, Phonemetadata.NumberFormat numberFormat) {
        return phoneNumberUtil.m87567o(phoneNumberUtil.m87570w(phoneNumber), numberFormat, PhoneNumberUtil.PhoneNumberFormat.RFC3966).split("-");
    }

    /* JADX INFO: renamed from: k */
    private static boolean m87503k(char c3) {
        return c3 == '%' || Character.getType(c3) == 26;
    }

    /* JADX INFO: renamed from: l */
    static boolean m87504l(char c3) {
        if (!Character.isLetter(c3) && Character.getType(c3) != 6) {
            return false;
        }
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c3);
        return unicodeBlockOf.equals(Character.UnicodeBlock.BASIC_LATIN) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_1_SUPPLEMENT) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_EXTENDED_A) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_EXTENDED_ADDITIONAL) || unicodeBlockOf.equals(Character.UnicodeBlock.LATIN_EXTENDED_B) || unicodeBlockOf.equals(Character.UnicodeBlock.COMBINING_DIACRITICAL_MARKS);
    }

    /* JADX INFO: renamed from: m */
    static boolean m87505m(Phonenumber.PhoneNumber phoneNumber, PhoneNumberUtil phoneNumberUtil) {
        Phonemetadata.PhoneMetadata phoneMetadataM87569u;
        if (phoneNumber.m87665f() != Phonenumber.PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY || (phoneMetadataM87569u = phoneNumberUtil.m87569u(phoneNumberUtil.m87545A(phoneNumber.m87664e()))) == null) {
            return true;
        }
        Phonemetadata.NumberFormat numberFormatM87563c = phoneNumberUtil.m87563c(phoneMetadataM87569u.m87634p(), phoneNumberUtil.m87570w(phoneNumber));
        if (numberFormatM87563c == null || numberFormatM87563c.m87577d().length() <= 0 || numberFormatM87563c.m87578e() || PhoneNumberUtil.m87540q(numberFormatM87563c.m87577d())) {
            return true;
        }
        return phoneNumberUtil.m87558T(new StringBuilder(PhoneNumberUtil.m87520W(phoneNumber.m87670m())), phoneMetadataM87569u, null);
    }

    /* JADX INFO: renamed from: n */
    private static String m87506n(int i3, int i4) {
        if (i3 < 0 || i4 <= 0 || i4 < i3) {
            throw new IllegalArgumentException();
        }
        StringBuilder sb = new StringBuilder(25);
        sb.append("{");
        sb.append(i3);
        sb.append(StringUtils.COMMA);
        sb.append(i4);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    private PhoneNumberMatch m87507p(CharSequence charSequence, int i3) {
        try {
            if (f93019q.matcher(charSequence).matches() && !f93015m.matcher(charSequence).find()) {
                if (this.f93025f.compareTo(PhoneNumberUtil.Leniency.VALID) >= 0) {
                    if (i3 > 0 && !f93021s.matcher(charSequence).lookingAt()) {
                        char cCharAt = this.f93023c.charAt(i3 - 1);
                        if (m87503k(cCharAt) || m87504l(cCharAt)) {
                            return null;
                        }
                    }
                    int length = charSequence.length() + i3;
                    if (length < this.f93023c.length()) {
                        char cCharAt2 = this.f93023c.charAt(length);
                        if (m87503k(cCharAt2) || m87504l(cCharAt2)) {
                            return null;
                        }
                    }
                }
                Phonenumber.PhoneNumber phoneNumberM87561a0 = this.f93022b.m87561a0(charSequence, this.f93024d);
                if (this.f93025f.mo87573a(phoneNumberM87561a0, charSequence, this.f93022b, this)) {
                    phoneNumberM87561a0.m87660a();
                    phoneNumberM87561a0.m87662c();
                    phoneNumberM87561a0.m87661b();
                    return new PhoneNumberMatch(i3, charSequence.toString(), phoneNumberM87561a0);
                }
            }
        } catch (NumberParseException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    private static CharSequence m87508q(Pattern pattern, CharSequence charSequence) {
        Matcher matcher = pattern.matcher(charSequence);
        return matcher.find() ? charSequence.subSequence(0, matcher.start()) : charSequence;
    }

    /* JADX INFO: renamed from: c */
    boolean m87509c(Phonenumber.PhoneNumber phoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, NumberGroupingChecker numberGroupingChecker) {
        StringBuilder sbM87519V = PhoneNumberUtil.m87519V(charSequence, true);
        if (numberGroupingChecker.mo87511a(phoneNumberUtil, phoneNumber, sbM87519V, m87501i(phoneNumberUtil, phoneNumber))) {
            return true;
        }
        Phonemetadata.PhoneMetadata phoneMetadataM87480b = MetadataManager.m87480b(phoneNumber.m87664e());
        String strM87570w = phoneNumberUtil.m87570w(phoneNumber);
        if (phoneMetadataM87480b != null) {
            for (Phonemetadata.NumberFormat numberFormat : phoneMetadataM87480b.m87634p()) {
                if (numberFormat.m87576c() <= 0 || this.f93030k.m87688a(numberFormat.m87575b(0)).matcher(strM87570w).lookingAt()) {
                    if (numberGroupingChecker.mo87511a(phoneNumberUtil, phoneNumber, sbM87519V, m87502j(phoneNumberUtil, phoneNumber, numberFormat))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f93027h == State.NOT_READY) {
            PhoneNumberMatch phoneNumberMatchM87500h = m87500h(this.f93029j);
            this.f93028i = phoneNumberMatchM87500h;
            if (phoneNumberMatchM87500h == null) {
                this.f93027h = State.DONE;
            } else {
                this.f93029j = phoneNumberMatchM87500h.m87492a();
                this.f93027h = State.READY;
            }
        }
        return this.f93027h == State.READY;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public PhoneNumberMatch next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        PhoneNumberMatch phoneNumberMatch = this.f93028i;
        this.f93028i = null;
        this.f93027h = State.NOT_READY;
        return phoneNumberMatch;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
