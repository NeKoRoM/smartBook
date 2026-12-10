package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.AbstractMessageLite;
import androidx.datastore.preferences.protobuf.AbstractMessageLite.Builder;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractMessageLite<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> implements MessageLite {
    protected int memoizedHashCode = 0;

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class Builder<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> implements MessageLite.Builder {

        /* JADX INFO: loaded from: classes12.dex */
        static final class LimitedInputStream extends FilterInputStream {

            /* JADX INFO: renamed from: b */
            private int f36570b;

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f36570b);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f36570b <= 0) {
                    return -1;
                }
                int i3 = super.read();
                if (i3 >= 0) {
                    this.f36570b--;
                }
                return i3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i3, int i4) throws IOException {
                int i5 = this.f36570b;
                if (i5 <= 0) {
                    return -1;
                }
                int i6 = super.read(bArr, i3, Math.min(i4, i5));
                if (i6 >= 0) {
                    this.f36570b -= i6;
                }
                return i6;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j3) throws IOException {
                long jSkip = super.skip(Math.min(j3, this.f36570b));
                if (jSkip >= 0) {
                    this.f36570b = (int) (((long) this.f36570b) - jSkip);
                }
                return jSkip;
            }
        }

        /* JADX INFO: renamed from: b */
        protected static void m29120b(Iterable iterable, List list) {
            Internal.m29747a(iterable);
            if (!(iterable instanceof LazyStringList)) {
                if (iterable instanceof PrimitiveNonBoxingCollection) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    m29121c(iterable, list);
                    return;
                }
            }
            List underlyingElements = ((LazyStringList) iterable).getUnderlyingElements();
            LazyStringList lazyStringList = (LazyStringList) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (lazyStringList.size() - size) + " is null.";
                    for (int size2 = lazyStringList.size() - 1; size2 >= size; size2--) {
                        lazyStringList.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    lazyStringList.mo29799t((ByteString) obj);
                } else {
                    lazyStringList.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private static void m29121c(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        /* JADX INFO: renamed from: h */
        protected static UninitializedMessageException m29122h(MessageLite messageLite) {
            return new UninitializedMessageException(messageLite);
        }

        @Override // 
        /* JADX INFO: renamed from: d */
        public abstract Builder mo29123d();

        /* JADX INFO: renamed from: e */
        protected abstract Builder mo29124e(AbstractMessageLite abstractMessageLite);

        @Override // androidx.datastore.preferences.protobuf.MessageLite.Builder
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Builder mo29126g(MessageLite messageLite) {
            if (getDefaultInstanceForType().getClass().isInstance(messageLite)) {
                return mo29124e((AbstractMessageLite) messageLite);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    protected interface InternalOneOfEnum {
    }

    /* JADX INFO: renamed from: b */
    protected static void m29113b(Iterable iterable, List list) {
        Builder.m29120b(iterable, list);
    }

    /* JADX INFO: renamed from: e */
    private String m29114e(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: c */
    int mo29115c() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: d */
    int m29116d(Schema schema) {
        int iMo29115c = mo29115c();
        if (iMo29115c != -1) {
            return iMo29115c;
        }
        int serializedSize = schema.getSerializedSize(this);
        mo29118h(serializedSize);
        return serializedSize;
    }

    /* JADX INFO: renamed from: f */
    UninitializedMessageException m29117f() {
        return new UninitializedMessageException(this);
    }

    /* JADX INFO: renamed from: h */
    void mo29118h(int i3) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: i */
    public void m29119i(OutputStream outputStream) {
        CodedOutputStream codedOutputStreamM29525n0 = CodedOutputStream.m29525n0(outputStream, CodedOutputStream.m29501Q(getSerializedSize()));
        mo29710a(codedOutputStreamM29525n0);
        codedOutputStreamM29525n0.mo29562k0();
    }

    @Override // androidx.content.preferences.protobuf.MessageLite
    public ByteString toByteString() {
        try {
            ByteString.CodedBuilder codedBuilderM29348v = ByteString.m29348v(getSerializedSize());
            mo29710a(codedBuilderM29348v.m29373b());
            return codedBuilderM29348v.m29372a();
        } catch (IOException e3) {
            throw new RuntimeException(m29114e("ByteString"), e3);
        }
    }
}
