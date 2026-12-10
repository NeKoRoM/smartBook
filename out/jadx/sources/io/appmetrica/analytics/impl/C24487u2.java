package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u2 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24487u2 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static final int f165804c = 1;

    /* JADX INFO: renamed from: d */
    public static final int f165805d = 2;

    /* JADX INFO: renamed from: e */
    public static final int f165806e = 3;

    /* JADX INFO: renamed from: f */
    public static volatile C24487u2[] f165807f;

    /* JADX INFO: renamed from: a */
    public C24461t2[] f165808a;

    /* JADX INFO: renamed from: b */
    public boolean f165809b;

    public C24487u2() {
        m145866a();
    }

    /* JADX INFO: renamed from: a */
    public static C24487u2 m145863a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24487u2) MessageNano.mergeFrom(new C24487u2(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24487u2 m145864b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24487u2().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24487u2[] m145865b() {
        if (f165807f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165807f == null) {
                        f165807f = new C24487u2[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165807f;
    }

    /* JADX INFO: renamed from: a */
    public final C24487u2 m145866a() {
        this.f165808a = C24461t2.m145826b();
        this.f165809b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24487u2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C24461t2[] c24461t2Arr = this.f165808a;
                int length = c24461t2Arr == null ? 0 : c24461t2Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24461t2[] c24461t2Arr2 = new C24461t2[i3];
                if (length != 0) {
                    System.arraycopy(c24461t2Arr, 0, c24461t2Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24461t2 c24461t2 = new C24461t2();
                    c24461t2Arr2[length] = c24461t2;
                    codedInputByteBufferNano.readMessage(c24461t2);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24461t2 c24461t3 = new C24461t2();
                c24461t2Arr2[length] = c24461t3;
                codedInputByteBufferNano.readMessage(c24461t3);
                this.f165808a = c24461t2Arr2;
            } else if (tag == 16) {
                this.f165809b = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24461t2[] c24461t2Arr = this.f165808a;
        if (c24461t2Arr != null && c24461t2Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24461t2[] c24461t2Arr2 = this.f165808a;
                if (i3 >= c24461t2Arr2.length) {
                    break;
                }
                C24461t2 c24461t2 = c24461t2Arr2[i3];
                if (c24461t2 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c24461t2) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return CodedOutputByteBufferNano.computeBoolSize(2, this.f165809b) + iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24461t2[] c24461t2Arr = this.f165808a;
        if (c24461t2Arr != null && c24461t2Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24461t2[] c24461t2Arr2 = this.f165808a;
                if (i3 >= c24461t2Arr2.length) {
                    break;
                }
                C24461t2 c24461t2 = c24461t2Arr2[i3];
                if (c24461t2 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c24461t2);
                }
                i3++;
            }
        }
        codedOutputByteBufferNano.writeBool(2, this.f165809b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
