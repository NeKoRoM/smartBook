package org.apache.commons.lang3.text.translate;

import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class CodePointTranslator extends CharSequenceTranslator {
    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    /* JADX INFO: renamed from: b */
    public final int mo163090b(CharSequence charSequence, int i3, Writer writer) {
        return mo163490f(Character.codePointAt(charSequence, i3), writer) ? 1 : 0;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo163490f(int i3, Writer writer);
}
