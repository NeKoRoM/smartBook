package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class LookupTranslator extends CharSequenceTranslator {

    /* JADX INFO: renamed from: b */
    private final HashMap f185771b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashSet f185772c = new HashSet();

    /* JADX INFO: renamed from: d */
    private final int f185773d;

    /* JADX INFO: renamed from: e */
    private final int f185774e;

    public LookupTranslator(CharSequence[]... charSequenceArr) {
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        if (charSequenceArr != null) {
            int i5 = 0;
            for (CharSequence[] charSequenceArr2 : charSequenceArr) {
                this.f185771b.put(charSequenceArr2[0].toString(), charSequenceArr2[1].toString());
                this.f185772c.add(Character.valueOf(charSequenceArr2[0].charAt(0)));
                int length = charSequenceArr2[0].length();
                i3 = length < i3 ? length : i3;
                if (length > i5) {
                    i5 = length;
                }
            }
            i4 = i5;
        }
        this.f185773d = i3;
        this.f185774e = i4;
    }

    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    /* JADX INFO: renamed from: b */
    public int mo163090b(CharSequence charSequence, int i3, Writer writer) throws IOException {
        if (!this.f185772c.contains(Character.valueOf(charSequence.charAt(i3)))) {
            return 0;
        }
        int length = this.f185774e;
        if (i3 + length > charSequence.length()) {
            length = charSequence.length() - i3;
        }
        while (length >= this.f185773d) {
            String str = (String) this.f185771b.get(charSequence.subSequence(i3, i3 + length).toString());
            if (str != null) {
                writer.write(str);
                return length;
            }
            length--;
        }
        return 0;
    }
}
