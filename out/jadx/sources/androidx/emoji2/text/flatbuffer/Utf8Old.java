package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes7.dex */
public class Utf8Old extends Utf8 {

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f37464b = ThreadLocal.withInitial(new Supplier() { // from class: androidx.emoji2.text.flatbuffer.b
        @Override // java.util.function.Supplier
        public final Object get() {
            return Utf8Old.m30638c();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    static class Cache {

        /* JADX INFO: renamed from: a */
        final CharsetEncoder f37465a;

        /* JADX INFO: renamed from: b */
        final CharsetDecoder f37466b;

        /* JADX INFO: renamed from: c */
        CharSequence f37467c = null;

        /* JADX INFO: renamed from: d */
        ByteBuffer f37468d = null;

        Cache() {
            Charset charset = StandardCharsets.UTF_8;
            this.f37465a = charset.newEncoder();
            this.f37466b = charset.newDecoder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Cache m30638c() {
        return new Cache();
    }
}
