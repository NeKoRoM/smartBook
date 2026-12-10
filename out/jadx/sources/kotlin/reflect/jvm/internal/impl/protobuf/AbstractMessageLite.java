package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractMessageLite implements MessageLite {

    /* JADX INFO: renamed from: b */
    protected int f178878b = 0;

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class Builder<BuilderType extends Builder> implements MessageLite.Builder {

        /* JADX INFO: loaded from: classes12.dex */
        static final class LimitedInputStream extends FilterInputStream {

            /* JADX INFO: renamed from: b */
            private int f178879b;

            LimitedInputStream(InputStream inputStream, int i3) {
                super(inputStream);
                this.f178879b = i3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f178879b);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f178879b <= 0) {
                    return -1;
                }
                int i3 = super.read();
                if (i3 >= 0) {
                    this.f178879b--;
                }
                return i3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i3, int i4) throws IOException {
                int i5 = this.f178879b;
                if (i5 <= 0) {
                    return -1;
                }
                int i6 = super.read(bArr, i3, Math.min(i4, i5));
                if (i6 >= 0) {
                    this.f178879b -= i6;
                }
                return i6;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j3) throws IOException {
                long jSkip = super.skip(Math.min(j3, this.f178879b));
                if (jSkip >= 0) {
                    this.f178879b = (int) (((long) this.f178879b) - jSkip);
                }
                return jSkip;
            }
        }

        /* JADX INFO: renamed from: d */
        protected static UninitializedMessageException m155717d(MessageLite messageLite) {
            return new UninitializedMessageException(messageLite);
        }

        @Override // 
        /* JADX INFO: renamed from: b */
        public abstract Builder mo154532n();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: c */
        public abstract Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);
    }

    /* JADX INFO: renamed from: b */
    UninitializedMessageException m155715b() {
        return new UninitializedMessageException(this);
    }

    /* JADX INFO: renamed from: c */
    public void m155716c(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamM155813J = CodedOutputStream.m155813J(outputStream, CodedOutputStream.m155835u(CodedOutputStream.m155836v(serializedSize) + serializedSize));
        codedOutputStreamM155813J.m155871o0(serializedSize);
        mo154287a(codedOutputStreamM155813J);
        codedOutputStreamM155813J.m155841I();
    }
}
