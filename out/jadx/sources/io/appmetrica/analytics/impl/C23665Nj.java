package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Nj */
/* JADX INFO: loaded from: classes9.dex */
public final class C23665Nj extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C23665Nj[] f163626b;

    /* JADX INFO: renamed from: a */
    public C23689Oj[] f163627a;

    public C23665Nj() {
        m144421a();
    }

    /* JADX INFO: renamed from: a */
    public static C23665Nj m144418a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23665Nj) MessageNano.mergeFrom(new C23665Nj(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23665Nj m144419b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23665Nj().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23665Nj[] m144420b() {
        if (f163626b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163626b == null) {
                        f163626b = new C23665Nj[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163626b;
    }

    /* JADX INFO: renamed from: a */
    public final C23665Nj m144421a() {
        this.f163627a = C23689Oj.m144451b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23665Nj mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C23689Oj[] c23689OjArr = this.f163627a;
                int length = c23689OjArr == null ? 0 : c23689OjArr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23689Oj[] c23689OjArr2 = new C23689Oj[i3];
                if (length != 0) {
                    System.arraycopy(c23689OjArr, 0, c23689OjArr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23689Oj c23689Oj = new C23689Oj();
                    c23689OjArr2[length] = c23689Oj;
                    codedInputByteBufferNano.readMessage(c23689Oj);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23689Oj c23689Oj2 = new C23689Oj();
                c23689OjArr2[length] = c23689Oj2;
                codedInputByteBufferNano.readMessage(c23689Oj2);
                this.f163627a = c23689OjArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23689Oj[] c23689OjArr = this.f163627a;
        if (c23689OjArr != null && c23689OjArr.length > 0) {
            int i3 = 0;
            while (true) {
                C23689Oj[] c23689OjArr2 = this.f163627a;
                if (i3 >= c23689OjArr2.length) {
                    break;
                }
                C23689Oj c23689Oj = c23689OjArr2[i3];
                if (c23689Oj != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c23689Oj) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23689Oj[] c23689OjArr = this.f163627a;
        if (c23689OjArr != null && c23689OjArr.length > 0) {
            int i3 = 0;
            while (true) {
                C23689Oj[] c23689OjArr2 = this.f163627a;
                if (i3 >= c23689OjArr2.length) {
                    break;
                }
                C23689Oj c23689Oj = c23689OjArr2[i3];
                if (c23689Oj != null) {
                    codedOutputByteBufferNano.writeMessage(1, c23689Oj);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
