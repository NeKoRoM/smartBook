package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.O3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23673O3 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static final int f163637c = 0;

    /* JADX INFO: renamed from: d */
    public static final int f163638d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f163639e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f163640f = 3;

    /* JADX INFO: renamed from: g */
    public static volatile C23673O3[] f163641g;

    /* JADX INFO: renamed from: a */
    public C23601L3 f163642a;

    /* JADX INFO: renamed from: b */
    public C23601L3[] f163643b;

    public C23673O3() {
        m144428a();
    }

    /* JADX INFO: renamed from: a */
    public static C23673O3 m144425a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23673O3) MessageNano.mergeFrom(new C23673O3(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23673O3 m144426b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23673O3().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23673O3[] m144427b() {
        if (f163641g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163641g == null) {
                        f163641g = new C23673O3[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163641g;
    }

    /* JADX INFO: renamed from: a */
    public final C23673O3 m144428a() {
        this.f163642a = null;
        this.f163643b = C23601L3.m144315b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23673O3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f163642a == null) {
                    this.f163642a = new C23601L3();
                }
                codedInputByteBufferNano.readMessage(this.f163642a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C23601L3[] c23601l3Arr = this.f163643b;
                int length = c23601l3Arr == null ? 0 : c23601l3Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23601L3[] c23601l3Arr2 = new C23601L3[i3];
                if (length != 0) {
                    System.arraycopy(c23601l3Arr, 0, c23601l3Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23601L3 c23601l3 = new C23601L3();
                    c23601l3Arr2[length] = c23601l3;
                    codedInputByteBufferNano.readMessage(c23601l3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23601L3 c23601l4 = new C23601L3();
                c23601l3Arr2[length] = c23601l4;
                codedInputByteBufferNano.readMessage(c23601l4);
                this.f163643b = c23601l3Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23601L3 c23601l3 = this.f163642a;
        if (c23601l3 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c23601l3);
        }
        C23601L3[] c23601l3Arr = this.f163643b;
        if (c23601l3Arr != null && c23601l3Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23601L3[] c23601l3Arr2 = this.f163643b;
                if (i3 >= c23601l3Arr2.length) {
                    break;
                }
                C23601L3 c23601l4 = c23601l3Arr2[i3];
                if (c23601l4 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c23601l4) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23601L3 c23601l3 = this.f163642a;
        if (c23601l3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c23601l3);
        }
        C23601L3[] c23601l3Arr = this.f163643b;
        if (c23601l3Arr != null && c23601l3Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23601L3[] c23601l3Arr2 = this.f163643b;
                if (i3 >= c23601l3Arr2.length) {
                    break;
                }
                C23601L3 c23601l4 = c23601l3Arr2[i3];
                if (c23601l4 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c23601l4);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
