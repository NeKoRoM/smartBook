package org.apache.commons.lang3.text.translate;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class JavaUnicodeEscaper extends UnicodeEscaper {
    public JavaUnicodeEscaper(int i3, int i4, boolean z2) {
        super(i3, i4, z2);
    }

    /* JADX INFO: renamed from: h */
    public static JavaUnicodeEscaper m163502h(int i3, int i4) {
        return new JavaUnicodeEscaper(i3, i4, false);
    }

    @Override // org.apache.commons.lang3.text.translate.UnicodeEscaper
    /* JADX INFO: renamed from: g */
    protected String mo163503g(int i3) {
        char[] chars = Character.toChars(i3);
        return "\\u" + CharSequenceTranslator.m163486a(chars[0]) + "\\u" + CharSequenceTranslator.m163486a(chars[1]);
    }
}
