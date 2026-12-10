package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public abstract class CharSequenceTranslator {

    /* JADX INFO: renamed from: a */
    static final char[] f185760a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static String m163486a(int i3) {
        return Integer.toHexString(i3).toUpperCase(Locale.ENGLISH);
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo163090b(CharSequence charSequence, int i3, Writer writer);

    /* JADX INFO: renamed from: c */
    public final String m163487c(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(charSequence.length() * 2);
            m163488d(charSequence, stringWriter);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m163488d(CharSequence charSequence, Writer writer) throws IOException {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (charSequence == null) {
            return;
        }
        int length = charSequence.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iMo163090b = mo163090b(charSequence, iCharCount, writer);
            if (iMo163090b == 0) {
                char cCharAt = charSequence.charAt(iCharCount);
                writer.write(cCharAt);
                int i3 = iCharCount + 1;
                if (Character.isHighSurrogate(cCharAt) && i3 < length) {
                    char cCharAt2 = charSequence.charAt(i3);
                    if (Character.isLowSurrogate(cCharAt2)) {
                        writer.write(cCharAt2);
                        iCharCount += 2;
                    }
                }
                iCharCount = i3;
            } else {
                for (int i4 = 0; i4 < iMo163090b; i4++) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final CharSequenceTranslator m163489e(CharSequenceTranslator... charSequenceTranslatorArr) {
        CharSequenceTranslator[] charSequenceTranslatorArr2 = new CharSequenceTranslator[charSequenceTranslatorArr.length + 1];
        charSequenceTranslatorArr2[0] = this;
        System.arraycopy(charSequenceTranslatorArr, 0, charSequenceTranslatorArr2, 1, charSequenceTranslatorArr.length);
        return new AggregateTranslator(charSequenceTranslatorArr2);
    }
}
