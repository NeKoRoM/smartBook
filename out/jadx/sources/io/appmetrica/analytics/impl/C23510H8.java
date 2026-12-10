package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.H8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23510H8 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C23510H8[] f163342b;

    /* JADX INFO: renamed from: a */
    public C23486G8[] f163343a;

    public C23510H8() {
        m144213a();
    }

    /* JADX INFO: renamed from: a */
    public static C23510H8 m144210a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23510H8) MessageNano.mergeFrom(new C23510H8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23510H8 m144211b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23510H8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23510H8[] m144212b() {
        if (f163342b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163342b == null) {
                        f163342b = new C23510H8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163342b;
    }

    /* JADX INFO: renamed from: a */
    public final C23510H8 m144213a() {
        this.f163343a = C23486G8.m144184b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23510H8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C23486G8[] c23486g8Arr = this.f163343a;
                int length = c23486g8Arr == null ? 0 : c23486g8Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23486G8[] c23486g8Arr2 = new C23486G8[i3];
                if (length != 0) {
                    System.arraycopy(c23486g8Arr, 0, c23486g8Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23486G8 c23486g8 = new C23486G8();
                    c23486g8Arr2[length] = c23486g8;
                    codedInputByteBufferNano.readMessage(c23486g8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23486G8 c23486g9 = new C23486G8();
                c23486g8Arr2[length] = c23486g9;
                codedInputByteBufferNano.readMessage(c23486g9);
                this.f163343a = c23486g8Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23486G8[] c23486g8Arr = this.f163343a;
        if (c23486g8Arr != null && c23486g8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23486G8[] c23486g8Arr2 = this.f163343a;
                if (i3 >= c23486g8Arr2.length) {
                    break;
                }
                C23486G8 c23486g8 = c23486g8Arr2[i3];
                if (c23486g8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c23486g8) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23486G8[] c23486g8Arr = this.f163343a;
        if (c23486g8Arr != null && c23486g8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23486G8[] c23486g8Arr2 = this.f163343a;
                if (i3 >= c23486g8Arr2.length) {
                    break;
                }
                C23486G8 c23486g8 = c23486g8Arr2[i3];
                if (c23486g8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c23486g8);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
