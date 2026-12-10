package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ol */
/* JADX INFO: loaded from: classes9.dex */
public final class C24350ol extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24350ol[] f165492b;

    /* JADX INFO: renamed from: a */
    public C24324nl[] f165493a;

    public C24350ol() {
        m145640a();
    }

    /* JADX INFO: renamed from: a */
    public static C24350ol m145637a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24350ol) MessageNano.mergeFrom(new C24350ol(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24350ol m145638b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24350ol().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24350ol[] m145639b() {
        if (f165492b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165492b == null) {
                        f165492b = new C24350ol[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165492b;
    }

    /* JADX INFO: renamed from: a */
    public final C24350ol m145640a() {
        this.f165493a = C24324nl.m145596b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24350ol mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C24324nl[] c24324nlArr = this.f165493a;
                int length = c24324nlArr == null ? 0 : c24324nlArr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24324nl[] c24324nlArr2 = new C24324nl[i3];
                if (length != 0) {
                    System.arraycopy(c24324nlArr, 0, c24324nlArr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24324nl c24324nl = new C24324nl();
                    c24324nlArr2[length] = c24324nl;
                    codedInputByteBufferNano.readMessage(c24324nl);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24324nl c24324nl2 = new C24324nl();
                c24324nlArr2[length] = c24324nl2;
                codedInputByteBufferNano.readMessage(c24324nl2);
                this.f165493a = c24324nlArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24324nl[] c24324nlArr = this.f165493a;
        if (c24324nlArr != null && c24324nlArr.length > 0) {
            int i3 = 0;
            while (true) {
                C24324nl[] c24324nlArr2 = this.f165493a;
                if (i3 >= c24324nlArr2.length) {
                    break;
                }
                C24324nl c24324nl = c24324nlArr2[i3];
                if (c24324nl != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c24324nl) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24324nl[] c24324nlArr = this.f165493a;
        if (c24324nlArr != null && c24324nlArr.length > 0) {
            int i3 = 0;
            while (true) {
                C24324nl[] c24324nlArr2 = this.f165493a;
                if (i3 >= c24324nlArr2.length) {
                    break;
                }
                C24324nl c24324nl = c24324nlArr2[i3];
                if (c24324nl != null) {
                    codedOutputByteBufferNano.writeMessage(1, c24324nl);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
