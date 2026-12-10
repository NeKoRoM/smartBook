package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V5 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23842V5 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C23842V5[] f163941d;

    /* JADX INFO: renamed from: a */
    public C24070e6 f163942a;

    /* JADX INFO: renamed from: b */
    public C24070e6[] f163943b;

    /* JADX INFO: renamed from: c */
    public String f163944c;

    public C23842V5() {
        m144658a();
    }

    /* JADX INFO: renamed from: a */
    public static C23842V5 m144655a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23842V5) MessageNano.mergeFrom(new C23842V5(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23842V5 m144656b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23842V5().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23842V5[] m144657b() {
        if (f163941d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163941d == null) {
                        f163941d = new C23842V5[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163941d;
    }

    /* JADX INFO: renamed from: a */
    public final C23842V5 m144658a() {
        this.f163942a = null;
        this.f163943b = C24070e6.m145057b();
        this.f163944c = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23842V5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f163942a == null) {
                    this.f163942a = new C24070e6();
                }
                codedInputByteBufferNano.readMessage(this.f163942a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C24070e6[] c24070e6Arr = this.f163943b;
                int length = c24070e6Arr == null ? 0 : c24070e6Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24070e6[] c24070e6Arr2 = new C24070e6[i3];
                if (length != 0) {
                    System.arraycopy(c24070e6Arr, 0, c24070e6Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24070e6 c24070e6 = new C24070e6();
                    c24070e6Arr2[length] = c24070e6;
                    codedInputByteBufferNano.readMessage(c24070e6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24070e6 c24070e7 = new C24070e6();
                c24070e6Arr2[length] = c24070e7;
                codedInputByteBufferNano.readMessage(c24070e7);
                this.f163943b = c24070e6Arr2;
            } else if (tag == 26) {
                this.f163944c = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24070e6 c24070e6 = this.f163942a;
        if (c24070e6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24070e6);
        }
        C24070e6[] c24070e6Arr = this.f163943b;
        if (c24070e6Arr != null && c24070e6Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24070e6[] c24070e6Arr2 = this.f163943b;
                if (i3 >= c24070e6Arr2.length) {
                    break;
                }
                C24070e6 c24070e7 = c24070e6Arr2[i3];
                if (c24070e7 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c24070e7) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return !this.f163944c.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.f163944c) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24070e6 c24070e6 = this.f163942a;
        if (c24070e6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24070e6);
        }
        C24070e6[] c24070e6Arr = this.f163943b;
        if (c24070e6Arr != null && c24070e6Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24070e6[] c24070e6Arr2 = this.f163943b;
                if (i3 >= c24070e6Arr2.length) {
                    break;
                }
                C24070e6 c24070e7 = c24070e6Arr2[i3];
                if (c24070e7 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c24070e7);
                }
                i3++;
            }
        }
        if (!this.f163944c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f163944c);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
