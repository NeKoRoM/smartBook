package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class NumericEntityUnescaper extends CharSequenceTranslator {

    /* JADX INFO: renamed from: b */
    private final EnumSet f185778b;

    /* JADX INFO: loaded from: classes12.dex */
    public enum OPTION {
        semiColonRequired,
        semiColonOptional,
        errorIfNoSemiColon
    }

    public NumericEntityUnescaper(OPTION... optionArr) {
        if (optionArr.length > 0) {
            this.f185778b = EnumSet.copyOf((Collection) Arrays.asList(optionArr));
        } else {
            this.f185778b = EnumSet.copyOf((Collection) Collections.singletonList(OPTION.semiColonRequired));
        }
    }

    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    /* JADX INFO: renamed from: b */
    public int mo163090b(CharSequence charSequence, int i3, Writer writer) throws IOException {
        int i4;
        int length = charSequence.length();
        if (charSequence.charAt(i3) == '&' && i3 < length - 2 && charSequence.charAt(i3 + 1) == '#') {
            int i5 = i3 + 2;
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == 'x' || cCharAt == 'X') {
                i5 = i3 + 3;
                if (i5 == length) {
                    return 0;
                }
                i4 = 1;
            } else {
                i4 = 0;
            }
            int i6 = i5;
            while (i6 < length && ((charSequence.charAt(i6) >= '0' && charSequence.charAt(i6) <= '9') || ((charSequence.charAt(i6) >= 'a' && charSequence.charAt(i6) <= 'f') || (charSequence.charAt(i6) >= 'A' && charSequence.charAt(i6) <= 'F')))) {
                i6++;
            }
            int i7 = (i6 == length || charSequence.charAt(i6) != ';') ? 0 : 1;
            if (i7 == 0) {
                if (m163505f(OPTION.semiColonRequired)) {
                    return 0;
                }
                if (m163505f(OPTION.errorIfNoSemiColon)) {
                    throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                }
            }
            try {
                int i8 = i4 != 0 ? Integer.parseInt(charSequence.subSequence(i5, i6).toString(), 16) : Integer.parseInt(charSequence.subSequence(i5, i6).toString(), 10);
                if (i8 > 65535) {
                    char[] chars = Character.toChars(i8);
                    writer.write(chars[0]);
                    writer.write(chars[1]);
                } else {
                    writer.write(i8);
                }
                return ((i6 + 2) - i5) + i4 + i7;
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m163505f(OPTION option) {
        EnumSet enumSet = this.f185778b;
        return enumSet != null && enumSet.contains(option);
    }
}
