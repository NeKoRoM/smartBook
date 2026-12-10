package org.apache.commons.p422io.charset;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes11.dex */
public final class CharsetEncoders {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CharsetEncoder m162324b() {
        return Charset.defaultCharset().newEncoder();
    }

    /* JADX INFO: renamed from: c */
    public static CharsetEncoder m162325c(CharsetEncoder charsetEncoder) {
        return m162326d(charsetEncoder, new Supplier() { // from class: org.apache.commons.io.charset.b
            @Override // java.util.function.Supplier
            public final Object get() {
                return CharsetEncoders.m162324b();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static CharsetEncoder m162326d(CharsetEncoder charsetEncoder, Supplier supplier) {
        return charsetEncoder != null ? charsetEncoder : (CharsetEncoder) supplier.get();
    }
}
