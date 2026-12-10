package org.apache.commons.lang3.text.translate;

import java.io.Writer;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public class UnicodeUnpairedSurrogateRemover extends CodePointTranslator {
    @Override // org.apache.commons.lang3.text.translate.CodePointTranslator
    /* JADX INFO: renamed from: f */
    public boolean mo163490f(int i3, Writer writer) {
        return i3 >= 55296 && i3 <= 57343;
    }
}
