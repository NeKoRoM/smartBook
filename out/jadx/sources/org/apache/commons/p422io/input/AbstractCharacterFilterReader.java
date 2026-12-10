package org.apache.commons.p422io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractCharacterFilterReader extends FilterReader {

    /* JADX INFO: renamed from: c */
    protected static final IntPredicate f184878c = new IntPredicate() { // from class: org.apache.commons.io.input.b
        @Override // java.util.function.IntPredicate
        public final boolean test(int i3) {
            return AbstractCharacterFilterReader.m162616c(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final IntPredicate f184879b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m162616c(int i3) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m162617b(int i3) {
        return this.f184879b.test(i3);
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i3;
        do {
            i3 = ((FilterReader) this).in.read();
            if (i3 == -1) {
                break;
            }
        } while (m162617b(i3));
        return i3;
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        int i5 = super.read(cArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        int i6 = i3 - 1;
        for (int i7 = i3; i7 < i3 + i5; i7++) {
            if (!m162617b(cArr[i7]) && (i6 = i6 + 1) < i7) {
                cArr[i6] = cArr[i7];
            }
        }
        return (i6 - i3) + 1;
    }
}
