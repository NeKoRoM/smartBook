package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class UnicodeEscaper extends CodePointTranslator {

    /* JADX INFO: renamed from: b */
    private final int f185783b;

    /* JADX INFO: renamed from: c */
    private final int f185784c;

    /* JADX INFO: renamed from: d */
    private final boolean f185785d;

    protected UnicodeEscaper(int i3, int i4, boolean z2) {
        this.f185783b = i3;
        this.f185784c = i4;
        this.f185785d = z2;
    }

    @Override // org.apache.commons.lang3.text.translate.CodePointTranslator
    /* JADX INFO: renamed from: f */
    public boolean mo163490f(int i3, Writer writer) throws IOException {
        if (this.f185785d) {
            if (i3 < this.f185783b || i3 > this.f185784c) {
                return false;
            }
        } else if (i3 >= this.f185783b && i3 <= this.f185784c) {
            return false;
        }
        if (i3 > 65535) {
            writer.write(mo163503g(i3));
            return true;
        }
        writer.write("\\u");
        char[] cArr = CharSequenceTranslator.f185760a;
        writer.write(cArr[(i3 >> 12) & 15]);
        writer.write(cArr[(i3 >> 8) & 15]);
        writer.write(cArr[(i3 >> 4) & 15]);
        writer.write(cArr[i3 & 15]);
        return true;
    }

    /* JADX INFO: renamed from: g */
    protected String mo163503g(int i3) {
        return "\\u" + CharSequenceTranslator.m163486a(i3);
    }
}
