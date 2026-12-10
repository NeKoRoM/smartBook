package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nl */
/* JADX INFO: loaded from: classes3.dex */
public final class C24324nl extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24324nl[] f165436c;

    /* JADX INFO: renamed from: a */
    public String f165437a;

    /* JADX INFO: renamed from: b */
    public C24298ml f165438b;

    public C24324nl() {
        m145597a();
    }

    /* JADX INFO: renamed from: a */
    public static C24324nl m145594a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24324nl) MessageNano.mergeFrom(new C24324nl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24324nl m145595b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24324nl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24324nl[] m145596b() {
        if (f165436c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165436c == null) {
                        f165436c = new C24324nl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165436c;
    }

    /* JADX INFO: renamed from: a */
    public final C24324nl m145597a() {
        this.f165437a = "";
        this.f165438b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24324nl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165437a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                if (this.f165438b == null) {
                    this.f165438b = new C24298ml();
                }
                codedInputByteBufferNano.readMessage(this.f165438b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f165437a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f165437a);
        }
        C24298ml c24298ml = this.f165438b;
        return c24298ml != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c24298ml) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f165437a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f165437a);
        }
        C24298ml c24298ml = this.f165438b;
        if (c24298ml != null) {
            codedOutputByteBufferNano.writeMessage(2, c24298ml);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
