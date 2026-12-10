package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public class NumericEntityEscaper extends CodePointTranslator {

    /* JADX INFO: renamed from: b */
    private final int f185775b;

    /* JADX INFO: renamed from: c */
    private final int f185776c;

    /* JADX INFO: renamed from: d */
    private final boolean f185777d;

    private NumericEntityEscaper(int i3, int i4, boolean z2) {
        this.f185775b = i3;
        this.f185776c = i4;
        this.f185777d = z2;
    }

    /* JADX INFO: renamed from: g */
    public static NumericEntityEscaper m163504g(int i3, int i4) {
        return new NumericEntityEscaper(i3, i4, true);
    }

    @Override // org.apache.commons.lang3.text.translate.CodePointTranslator
    /* JADX INFO: renamed from: f */
    public boolean mo163490f(int i3, Writer writer) throws IOException {
        if (this.f185777d) {
            if (i3 < this.f185775b || i3 > this.f185776c) {
                return false;
            }
        } else if (i3 >= this.f185775b && i3 <= this.f185776c) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(i3, 10));
        writer.write(59);
        return true;
    }
}
