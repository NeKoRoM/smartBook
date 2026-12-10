package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.X1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23886X1 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23886X1[] f164095c;

    /* JADX INFO: renamed from: a */
    public String f164096a;

    /* JADX INFO: renamed from: b */
    public boolean f164097b;

    public C23886X1() {
        m144709a();
    }

    /* JADX INFO: renamed from: a */
    public static C23886X1 m144706a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23886X1) MessageNano.mergeFrom(new C23886X1(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23886X1 m144707b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23886X1().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23886X1[] m144708b() {
        if (f164095c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164095c == null) {
                        f164095c = new C23886X1[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164095c;
    }

    /* JADX INFO: renamed from: a */
    public final C23886X1 m144709a() {
        this.f164096a = "";
        this.f164097b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23886X1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164096a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.f164097b = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeBoolSize(2, this.f164097b) + CodedOutputByteBufferNano.computeStringSize(1, this.f164096a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f164096a);
        codedOutputByteBufferNano.writeBool(2, this.f164097b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
