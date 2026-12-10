package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a6 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23963a6 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C23963a6[] f164340b;

    /* JADX INFO: renamed from: a */
    public String f164341a;

    public C23963a6() {
        m144855a();
    }

    /* JADX INFO: renamed from: a */
    public static C23963a6 m144852a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23963a6) MessageNano.mergeFrom(new C23963a6(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23963a6 m144853b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23963a6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23963a6[] m144854b() {
        if (f164340b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164340b == null) {
                        f164340b = new C23963a6[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164340b;
    }

    /* JADX INFO: renamed from: a */
    public final C23963a6 m144855a() {
        this.f164341a = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23963a6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164341a = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeStringSize(1, this.f164341a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f164341a);
        super.writeTo(codedOutputByteBufferNano);
    }
}
