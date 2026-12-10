package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.N3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23649N3 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C23649N3[] f163598b;

    /* JADX INFO: renamed from: a */
    public C23625M3[] f163599a;

    public C23649N3() {
        m144400a();
    }

    /* JADX INFO: renamed from: a */
    public static C23649N3 m144397a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23649N3) MessageNano.mergeFrom(new C23649N3(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23649N3 m144398b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23649N3().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23649N3[] m144399b() {
        if (f163598b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163598b == null) {
                        f163598b = new C23649N3[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163598b;
    }

    /* JADX INFO: renamed from: a */
    public final C23649N3 m144400a() {
        this.f163599a = C23625M3.m144373b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23649N3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C23625M3[] c23625m3Arr = this.f163599a;
                int length = c23625m3Arr == null ? 0 : c23625m3Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23625M3[] c23625m3Arr2 = new C23625M3[i3];
                if (length != 0) {
                    System.arraycopy(c23625m3Arr, 0, c23625m3Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23625M3 c23625m3 = new C23625M3();
                    c23625m3Arr2[length] = c23625m3;
                    codedInputByteBufferNano.readMessage(c23625m3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23625M3 c23625m4 = new C23625M3();
                c23625m3Arr2[length] = c23625m4;
                codedInputByteBufferNano.readMessage(c23625m4);
                this.f163599a = c23625m3Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23625M3[] c23625m3Arr = this.f163599a;
        if (c23625m3Arr != null && c23625m3Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23625M3[] c23625m3Arr2 = this.f163599a;
                if (i3 >= c23625m3Arr2.length) {
                    break;
                }
                C23625M3 c23625m3 = c23625m3Arr2[i3];
                if (c23625m3 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c23625m3) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23625M3[] c23625m3Arr = this.f163599a;
        if (c23625m3Arr != null && c23625m3Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23625M3[] c23625m3Arr2 = this.f163599a;
                if (i3 >= c23625m3Arr2.length) {
                    break;
                }
                C23625M3 c23625m3 = c23625m3Arr2[i3];
                if (c23625m3 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c23625m3);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
