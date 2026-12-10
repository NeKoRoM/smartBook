package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24389q8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24389q8[] f165569c;

    /* JADX INFO: renamed from: a */
    public C24259l8 f165570a;

    /* JADX INFO: renamed from: b */
    public C24311n8 f165571b;

    public C24389q8() {
        m145703a();
    }

    /* JADX INFO: renamed from: a */
    public static C24389q8 m145700a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24389q8) MessageNano.mergeFrom(new C24389q8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24389q8 m145701b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24389q8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24389q8[] m145702b() {
        if (f165569c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165569c == null) {
                        f165569c = new C24389q8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165569c;
    }

    /* JADX INFO: renamed from: a */
    public final C24389q8 m145703a() {
        this.f165570a = null;
        this.f165571b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24389q8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f165570a == null) {
                    this.f165570a = new C24259l8();
                }
                codedInputByteBufferNano.readMessage(this.f165570a);
            } else if (tag == 18) {
                if (this.f165571b == null) {
                    this.f165571b = new C24311n8();
                }
                codedInputByteBufferNano.readMessage(this.f165571b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24259l8 c24259l8 = this.f165570a;
        if (c24259l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24259l8);
        }
        C24311n8 c24311n8 = this.f165571b;
        return c24311n8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c24311n8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24259l8 c24259l8 = this.f165570a;
        if (c24259l8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24259l8);
        }
        C24311n8 c24311n8 = this.f165571b;
        if (c24311n8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24311n8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
