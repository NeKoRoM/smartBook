package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24207j8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24207j8[] f165092c;

    /* JADX INFO: renamed from: a */
    public C24180i8[] f165093a;

    /* JADX INFO: renamed from: b */
    public int f165094b;

    public C24207j8() {
        m145344a();
    }

    /* JADX INFO: renamed from: a */
    public static C24207j8 m145341a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24207j8) MessageNano.mergeFrom(new C24207j8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24207j8 m145342b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24207j8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24207j8[] m145343b() {
        if (f165092c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165092c == null) {
                        f165092c = new C24207j8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165092c;
    }

    /* JADX INFO: renamed from: a */
    public final C24207j8 m145344a() {
        this.f165093a = C24180i8.m145322b();
        this.f165094b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24207j8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C24180i8[] c24180i8Arr = this.f165093a;
                int length = c24180i8Arr == null ? 0 : c24180i8Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24180i8[] c24180i8Arr2 = new C24180i8[i3];
                if (length != 0) {
                    System.arraycopy(c24180i8Arr, 0, c24180i8Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24180i8 c24180i8 = new C24180i8();
                    c24180i8Arr2[length] = c24180i8;
                    codedInputByteBufferNano.readMessage(c24180i8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24180i8 c24180i9 = new C24180i8();
                c24180i8Arr2[length] = c24180i9;
                codedInputByteBufferNano.readMessage(c24180i9);
                this.f165093a = c24180i8Arr2;
            } else if (tag == 16) {
                this.f165094b = codedInputByteBufferNano.readUInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24180i8[] c24180i8Arr = this.f165093a;
        if (c24180i8Arr != null && c24180i8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24180i8[] c24180i8Arr2 = this.f165093a;
                if (i3 >= c24180i8Arr2.length) {
                    break;
                }
                C24180i8 c24180i8 = c24180i8Arr2[i3];
                if (c24180i8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c24180i8) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        int i4 = this.f165094b;
        return i4 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(2, i4) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24180i8[] c24180i8Arr = this.f165093a;
        if (c24180i8Arr != null && c24180i8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24180i8[] c24180i8Arr2 = this.f165093a;
                if (i3 >= c24180i8Arr2.length) {
                    break;
                }
                C24180i8 c24180i8 = c24180i8Arr2[i3];
                if (c24180i8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c24180i8);
                }
                i3++;
            }
        }
        int i4 = this.f165094b;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
