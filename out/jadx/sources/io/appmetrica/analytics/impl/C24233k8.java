package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24233k8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24233k8[] f165157c;

    /* JADX INFO: renamed from: a */
    public C23965a8 f165158a;

    /* JADX INFO: renamed from: b */
    public C23965a8[] f165159b;

    public C24233k8() {
        m145364a();
    }

    /* JADX INFO: renamed from: a */
    public static C24233k8 m145361a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24233k8) MessageNano.mergeFrom(new C24233k8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24233k8 m145362b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24233k8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24233k8[] m145363b() {
        if (f165157c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165157c == null) {
                        f165157c = new C24233k8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165157c;
    }

    /* JADX INFO: renamed from: a */
    public final C24233k8 m145364a() {
        this.f165158a = null;
        this.f165159b = C23965a8.m144861b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24233k8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f165158a == null) {
                    this.f165158a = new C23965a8();
                }
                codedInputByteBufferNano.readMessage(this.f165158a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C23965a8[] c23965a8Arr = this.f165159b;
                int length = c23965a8Arr == null ? 0 : c23965a8Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23965a8[] c23965a8Arr2 = new C23965a8[i3];
                if (length != 0) {
                    System.arraycopy(c23965a8Arr, 0, c23965a8Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23965a8 c23965a8 = new C23965a8();
                    c23965a8Arr2[length] = c23965a8;
                    codedInputByteBufferNano.readMessage(c23965a8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23965a8 c23965a9 = new C23965a8();
                c23965a8Arr2[length] = c23965a9;
                codedInputByteBufferNano.readMessage(c23965a9);
                this.f165159b = c23965a8Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23965a8 c23965a8 = this.f165158a;
        if (c23965a8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c23965a8);
        }
        C23965a8[] c23965a8Arr = this.f165159b;
        if (c23965a8Arr != null && c23965a8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23965a8[] c23965a8Arr2 = this.f165159b;
                if (i3 >= c23965a8Arr2.length) {
                    break;
                }
                C23965a8 c23965a9 = c23965a8Arr2[i3];
                if (c23965a9 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c23965a9) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23965a8 c23965a8 = this.f165158a;
        if (c23965a8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c23965a8);
        }
        C23965a8[] c23965a8Arr = this.f165159b;
        if (c23965a8Arr != null && c23965a8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C23965a8[] c23965a8Arr2 = this.f165159b;
                if (i3 >= c23965a8Arr2.length) {
                    break;
                }
                C23965a8 c23965a9 = c23965a8Arr2[i3];
                if (c23965a9 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c23965a9);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
