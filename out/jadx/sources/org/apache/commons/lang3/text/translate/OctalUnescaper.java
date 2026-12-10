package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class OctalUnescaper extends CharSequenceTranslator {
    /* JADX INFO: renamed from: f */
    private boolean m163506f(char c3) {
        return c3 >= '0' && c3 <= '7';
    }

    /* JADX INFO: renamed from: g */
    private boolean m163507g(char c3) {
        return c3 >= '0' && c3 <= '3';
    }

    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    /* JADX INFO: renamed from: b */
    public int mo163090b(CharSequence charSequence, int i3, Writer writer) throws IOException {
        int length = (charSequence.length() - i3) - 1;
        StringBuilder sb = new StringBuilder();
        if (charSequence.charAt(i3) != '\\' || length <= 0) {
            return 0;
        }
        int i4 = i3 + 1;
        if (!m163506f(charSequence.charAt(i4))) {
            return 0;
        }
        int i5 = i3 + 2;
        int i6 = i3 + 3;
        sb.append(charSequence.charAt(i4));
        if (length > 1 && m163506f(charSequence.charAt(i5))) {
            sb.append(charSequence.charAt(i5));
            if (length > 2 && m163507g(charSequence.charAt(i4)) && m163506f(charSequence.charAt(i6))) {
                sb.append(charSequence.charAt(i6));
            }
        }
        writer.write(Integer.parseInt(sb.toString(), 8));
        return sb.length() + 1;
    }
}
