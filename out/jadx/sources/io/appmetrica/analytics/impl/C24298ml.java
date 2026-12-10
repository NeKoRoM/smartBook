package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ml */
/* JADX INFO: loaded from: classes9.dex */
public final class C24298ml extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24298ml[] f165358b;

    /* JADX INFO: renamed from: a */
    public String f165359a;

    public C24298ml() {
        m145515a();
    }

    /* JADX INFO: renamed from: a */
    public static C24298ml m145512a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24298ml) MessageNano.mergeFrom(new C24298ml(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24298ml m145513b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24298ml().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24298ml[] m145514b() {
        if (f165358b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165358b == null) {
                        f165358b = new C24298ml[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165358b;
    }

    /* JADX INFO: renamed from: a */
    public final C24298ml m145515a() {
        this.f165359a = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24298ml mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165359a = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        return !this.f165359a.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(1, this.f165359a) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f165359a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f165359a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
