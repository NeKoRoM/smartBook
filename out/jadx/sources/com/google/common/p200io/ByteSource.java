package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Ascii;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ByteSource {

    class AsCharSource extends CharSource {

        /* JADX INFO: renamed from: a */
        final Charset f87804a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ByteSource f87805b;

        @Override // com.google.common.p200io.CharSource
        /* JADX INFO: renamed from: a */
        public Reader mo81527a() {
            return new InputStreamReader(this.f87805b.mo81520a(), this.f87804a);
        }

        public String toString() {
            String string = this.f87805b.toString();
            String strValueOf = String.valueOf(this.f87804a);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 15 + strValueOf.length());
            sb.append(string);
            sb.append(".asCharSource(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class ByteArrayByteSource extends ByteSource {

        /* JADX INFO: renamed from: a */
        final byte[] f87806a;

        /* JADX INFO: renamed from: b */
        final int f87807b;

        /* JADX INFO: renamed from: c */
        final int f87808c;

        ByteArrayByteSource(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        ByteArrayByteSource(byte[] bArr, int i3, int i4) {
            this.f87806a = bArr;
            this.f87807b = i3;
            this.f87808c = i4;
        }

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return new ByteArrayInputStream(this.f87806a, this.f87807b, this.f87808c);
        }

        public String toString() {
            String strM79172h = Ascii.m79172h(BaseEncoding.m81513a().m81517c(this.f87806a, this.f87807b, this.f87808c), 30, "...");
            StringBuilder sb = new StringBuilder(String.valueOf(strM79172h).length() + 17);
            sb.append("ByteSource.wrap(");
            sb.append(strM79172h);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ConcatenatedByteSource extends ByteSource {

        /* JADX INFO: renamed from: a */
        final Iterable f87809a;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return new MultiInputStream(this.f87809a.iterator());
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87809a);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 19);
            sb.append("ByteSource.concat(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    private static final class EmptyByteSource extends ByteArrayByteSource {

        /* JADX INFO: renamed from: d */
        static final EmptyByteSource f87810d = new EmptyByteSource();

        EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private final class SlicedByteSource extends ByteSource {

        /* JADX INFO: renamed from: a */
        final long f87811a;

        /* JADX INFO: renamed from: b */
        final long f87812b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ByteSource f87813c;

        /* JADX INFO: renamed from: b */
        private InputStream m81528b(InputStream inputStream) throws Throwable {
            long j3 = this.f87811a;
            if (j3 > 0) {
                try {
                    if (ByteStreams.m81534f(inputStream, j3) < this.f87811a) {
                        inputStream.close();
                        return new ByteArrayInputStream(new byte[0]);
                    }
                } catch (Throwable th) {
                    Closer closerM81539a = Closer.m81539a();
                    closerM81539a.m81540b(inputStream);
                    try {
                        throw closerM81539a.m81541c(th);
                    } catch (Throwable th2) {
                        closerM81539a.close();
                        throw th2;
                    }
                }
            }
            return ByteStreams.m81529a(inputStream, this.f87812b);
        }

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return m81528b(this.f87813c.mo81520a());
        }

        public String toString() {
            String string = this.f87813c.toString();
            long j3 = this.f87811a;
            long j4 = this.f87812b;
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 50);
            sb.append(string);
            sb.append(".slice(");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(")");
            return sb.toString();
        }
    }

    protected ByteSource() {
    }

    /* JADX INFO: renamed from: a */
    public abstract InputStream mo81520a();
}
