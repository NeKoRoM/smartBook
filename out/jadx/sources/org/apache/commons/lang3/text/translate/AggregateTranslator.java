package org.apache.commons.lang3.text.translate;

import java.io.Writer;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class AggregateTranslator extends CharSequenceTranslator {

    /* JADX INFO: renamed from: b */
    private final CharSequenceTranslator[] f185759b;

    public AggregateTranslator(CharSequenceTranslator... charSequenceTranslatorArr) {
        this.f185759b = (CharSequenceTranslator[]) ArrayUtils.m163022d(charSequenceTranslatorArr);
    }

    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    /* JADX INFO: renamed from: b */
    public int mo163090b(CharSequence charSequence, int i3, Writer writer) {
        for (CharSequenceTranslator charSequenceTranslator : this.f185759b) {
            int iMo163090b = charSequenceTranslator.mo163090b(charSequence, i3, writer);
            if (iMo163090b != 0) {
                return iMo163090b;
            }
        }
        return 0;
    }
}
