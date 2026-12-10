package org.apache.commons.lang3.text;

import java.text.Format;
import java.text.MessageFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class ExtendedMessageFormat extends MessageFormat {

    /* JADX INFO: renamed from: b */
    private String f185720b;

    /* JADX INFO: renamed from: c */
    private final Map f185721c;

    /* JADX INFO: renamed from: a */
    private StringBuilder m163424a(String str, ParsePosition parsePosition, StringBuilder sb) {
        if (sb != null) {
            sb.append('\'');
        }
        m163429f(parsePosition);
        int index = parsePosition.getIndex();
        char[] charArray = str.toCharArray();
        for (int index2 = parsePosition.getIndex(); index2 < str.length(); index2++) {
            if (charArray[parsePosition.getIndex()] == '\'') {
                m163429f(parsePosition);
                if (sb == null) {
                    return null;
                }
                sb.append(charArray, index, parsePosition.getIndex() - index);
                return sb;
            }
            m163429f(parsePosition);
        }
        throw new IllegalArgumentException("Unterminated quoted string at position " + index);
    }

    /* JADX INFO: renamed from: b */
    private boolean m163425b(Collection collection) {
        if (collection != null && !collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private Format m163426c(String str) {
        String strTrim;
        if (this.f185721c != null) {
            int iIndexOf = str.indexOf(44);
            if (iIndexOf > 0) {
                String strTrim2 = str.substring(0, iIndexOf).trim();
                strTrim = str.substring(iIndexOf + 1).trim();
                str = strTrim2;
            } else {
                strTrim = null;
            }
            FormatFactory formatFactory = (FormatFactory) this.f185721c.get(str);
            if (formatFactory != null) {
                return formatFactory.m163433a(str, strTrim, getLocale());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m163427d(String str, ParsePosition parsePosition) {
        m163424a(str, parsePosition, null);
    }

    /* JADX INFO: renamed from: e */
    private String m163428e(String str, ArrayList arrayList) {
        if (!m163425b(arrayList)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() * 2);
        int i3 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        int i4 = -1;
        while (parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (cCharAt == '\'') {
                m163424a(str, parsePosition, sb);
            } else if (cCharAt != '{') {
                if (cCharAt == '}') {
                    i3--;
                }
                sb.append(cCharAt);
                m163429f(parsePosition);
            } else {
                i3++;
                sb.append('{');
                sb.append(m163431m(str, m163429f(parsePosition)));
                if (i3 == 1) {
                    i4++;
                    String str2 = (String) arrayList.get(i4);
                    if (str2 != null) {
                        sb.append(',');
                        sb.append(str2);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    private ParsePosition m163429f(ParsePosition parsePosition) {
        parsePosition.setIndex(parsePosition.getIndex() + 1);
        return parsePosition;
    }

    /* JADX INFO: renamed from: i */
    private String m163430i(String str, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        m163432n(str, parsePosition);
        int index2 = parsePosition.getIndex();
        int i3 = 1;
        while (parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (cCharAt == '\'') {
                m163427d(str, parsePosition);
            } else if (cCharAt == '{') {
                i3++;
            } else if (cCharAt == '}' && (i3 = i3 - 1) == 0) {
                return str.substring(index2, parsePosition.getIndex());
            }
            m163429f(parsePosition);
        }
        throw new IllegalArgumentException("Unterminated format element at position " + index);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[PHI: r2
      0x003d: PHI (r2v5 char) = (r2v4 char), (r2v9 char), (r2v9 char) binds: [B:7:0x002a, B:9:0x0037, B:10:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: m */
    private int m163431m(String str, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        m163432n(str, parsePosition);
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        while (!z2 && parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (Character.isWhitespace(cCharAt)) {
                m163432n(str, parsePosition);
                cCharAt = str.charAt(parsePosition.getIndex());
                if (cCharAt == ',' || cCharAt == '}') {
                    if ((cCharAt != ',' || cCharAt == '}') && sb.length() > 0) {
                    }
                    boolean z3 = !Character.isDigit(cCharAt);
                    sb.append(cCharAt);
                    z2 = z3;
                } else {
                    z2 = true;
                }
            } else {
                return cCharAt != ',' ? Integer.parseInt(sb.toString()) : Integer.parseInt(sb.toString());
                boolean z4 = !Character.isDigit(cCharAt);
                sb.append(cCharAt);
                z2 = z4;
            }
            m163429f(parsePosition);
        }
        if (!z2) {
            throw new IllegalArgumentException("Unterminated format element at position " + index);
        }
        throw new IllegalArgumentException("Invalid format argument index at position " + index + ": " + str.substring(index, parsePosition.getIndex()));
    }

    /* JADX INFO: renamed from: n */
    private void m163432n(String str, ParsePosition parsePosition) {
        char[] charArray = str.toCharArray();
        do {
            int iM163460c = StrMatcher.m163456f().m163460c(charArray, parsePosition.getIndex());
            parsePosition.setIndex(parsePosition.getIndex() + iM163460c);
            if (iM163460c <= 0) {
                return;
            }
        } while (parsePosition.getIndex() < str.length());
    }

    @Override // java.text.MessageFormat
    public final void applyPattern(String str) {
        String strM163430i;
        Format formatM163426c;
        if (this.f185721c == null) {
            super.applyPattern(str);
            this.f185720b = super.toPattern();
            return;
        }
        ArrayList<Format> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder(str.length());
        int i3 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        char[] charArray = str.toCharArray();
        int i4 = 0;
        while (parsePosition.getIndex() < str.length()) {
            char c3 = charArray[parsePosition.getIndex()];
            if (c3 != '\'') {
                if (c3 == '{') {
                    i4++;
                    m163432n(str, parsePosition);
                    int index = parsePosition.getIndex();
                    int iM163431m = m163431m(str, m163429f(parsePosition));
                    sb.append('{');
                    sb.append(iM163431m);
                    m163432n(str, parsePosition);
                    if (charArray[parsePosition.getIndex()] == ',') {
                        strM163430i = m163430i(str, m163429f(parsePosition));
                        formatM163426c = m163426c(strM163430i);
                        if (formatM163426c == null) {
                            sb.append(',');
                            sb.append(strM163430i);
                        }
                    } else {
                        strM163430i = null;
                        formatM163426c = null;
                    }
                    arrayList.add(formatM163426c);
                    arrayList2.add(formatM163426c != null ? strM163430i : null);
                    Validate.m163117e(arrayList.size() == i4);
                    Validate.m163117e(arrayList2.size() == i4);
                    if (charArray[parsePosition.getIndex()] != '}') {
                        throw new IllegalArgumentException("Unreadable format element at position " + index);
                    }
                }
                sb.append(charArray[parsePosition.getIndex()]);
                m163429f(parsePosition);
            } else {
                m163424a(str, parsePosition, sb);
            }
        }
        super.applyPattern(sb.toString());
        this.f185720b = m163428e(super.toPattern(), arrayList2);
        if (m163425b(arrayList)) {
            Format[] formats = getFormats();
            for (Format format : arrayList) {
                if (format != null) {
                    formats[i3] = format;
                }
                i3++;
            }
            super.setFormats(formats);
        }
    }

    @Override // java.text.MessageFormat
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !super.equals(obj) || ObjectUtils.m163082e(getClass(), obj.getClass())) {
            return false;
        }
        ExtendedMessageFormat extendedMessageFormat = (ExtendedMessageFormat) obj;
        if (ObjectUtils.m163082e(this.f185720b, extendedMessageFormat.f185720b)) {
            return false;
        }
        return !ObjectUtils.m163082e(this.f185721c, extendedMessageFormat.f185721c);
    }

    @Override // java.text.MessageFormat
    public int hashCode() {
        return (((super.hashCode() * 31) + Objects.hashCode(this.f185721c)) * 31) + Objects.hashCode(this.f185720b);
    }

    @Override // java.text.MessageFormat
    public void setFormat(int i3, Format format) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatByArgumentIndex(int i3, Format format) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormats(Format[] formatArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatsByArgumentIndex(Format[] formatArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public String toPattern() {
        return this.f185720b;
    }
}
