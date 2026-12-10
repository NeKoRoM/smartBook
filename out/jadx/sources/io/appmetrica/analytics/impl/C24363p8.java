package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24363p8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24363p8[] f165521c;

    /* JADX INFO: renamed from: a */
    public C24259l8 f165522a;

    /* JADX INFO: renamed from: b */
    public C24337o8 f165523b;

    public C24363p8() {
        m145666a();
    }

    /* JADX INFO: renamed from: a */
    public static C24363p8 m145663a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24363p8) MessageNano.mergeFrom(new C24363p8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24363p8 m145664b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24363p8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24363p8[] m145665b() {
        if (f165521c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165521c == null) {
                        f165521c = new C24363p8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165521c;
    }

    /* JADX INFO: renamed from: a */
    public final C24363p8 m145666a() {
        this.f165522a = null;
        this.f165523b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24363p8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f165522a == null) {
                    this.f165522a = new C24259l8();
                }
                codedInputByteBufferNano.readMessage(this.f165522a);
            } else if (tag == 18) {
                if (this.f165523b == null) {
                    this.f165523b = new C24337o8();
                }
                codedInputByteBufferNano.readMessage(this.f165523b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24259l8 c24259l8 = this.f165522a;
        if (c24259l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24259l8);
        }
        C24337o8 c24337o8 = this.f165523b;
        return c24337o8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c24337o8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24259l8 c24259l8 = this.f165522a;
        if (c24259l8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24259l8);
        }
        C24337o8 c24337o8 = this.f165523b;
        if (c24337o8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24337o8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
