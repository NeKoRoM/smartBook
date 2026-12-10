package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class Funnels {

    /* JADX INFO: loaded from: classes14.dex */
    private enum ByteArrayFunnel implements Funnel<byte[]> {
        INSTANCE;

        @Override // com.google.common.hash.Funnel
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81438l(byte[] bArr, PrimitiveSink primitiveSink) {
            primitiveSink.mo81388g(bArr);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.byteArrayFunnel()";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private enum IntegerFunnel implements Funnel<Integer> {
        INSTANCE;

        @Override // com.google.common.hash.Funnel
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81438l(Integer num, PrimitiveSink primitiveSink) {
            primitiveSink.mo81386e(num.intValue());
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.integerFunnel()";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private enum LongFunnel implements Funnel<Long> {
        INSTANCE;

        @Override // com.google.common.hash.Funnel
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81438l(Long l2, PrimitiveSink primitiveSink) {
            primitiveSink.mo81387f(l2.longValue());
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.longFunnel()";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class SequentialFunnel<E> implements Funnel<Iterable<? extends E>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Funnel f87674b;

        @Override // com.google.common.hash.Funnel
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo81438l(Iterable iterable, PrimitiveSink primitiveSink) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                this.f87674b.mo81438l(it.next(), primitiveSink);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof SequentialFunnel) {
                return this.f87674b.equals(((SequentialFunnel) obj).f87674b);
            }
            return false;
        }

        public int hashCode() {
            return SequentialFunnel.class.hashCode() ^ this.f87674b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87674b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 26);
            sb.append("Funnels.sequentialFunnel(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class SinkAsStream extends OutputStream {

        /* JADX INFO: renamed from: b */
        final PrimitiveSink f87675b;

        public String toString() {
            String strValueOf = String.valueOf(this.f87675b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
            sb.append("Funnels.asOutputStream(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }

        @Override // java.io.OutputStream
        public void write(int i3) {
            this.f87675b.mo81385d((byte) i3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f87675b.mo81388g(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i3, int i4) {
            this.f87675b.mo81389i(bArr, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class StringCharsetFunnel implements Funnel<CharSequence>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Charset f87676b;

        private static class SerializedForm implements Serializable {
        }

        @Override // com.google.common.hash.Funnel
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo81438l(CharSequence charSequence, PrimitiveSink primitiveSink) {
            primitiveSink.mo81398j(charSequence, this.f87676b);
        }

        public boolean equals(Object obj) {
            if (obj instanceof StringCharsetFunnel) {
                return this.f87676b.equals(((StringCharsetFunnel) obj).f87676b);
            }
            return false;
        }

        public int hashCode() {
            return StringCharsetFunnel.class.hashCode() ^ this.f87676b.hashCode();
        }

        public String toString() {
            String strName = this.f87676b.name();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 22);
            sb.append("Funnels.stringFunnel(");
            sb.append(strName);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum UnencodedCharsFunnel implements Funnel<CharSequence> {
        INSTANCE;

        @Override // com.google.common.hash.Funnel
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81438l(CharSequence charSequence, PrimitiveSink primitiveSink) {
            primitiveSink.mo81397h(charSequence);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }
    }
}
