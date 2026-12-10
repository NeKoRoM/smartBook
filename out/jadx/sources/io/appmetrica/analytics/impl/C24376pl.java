package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24376pl extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24376pl[] f165536c;

    /* JADX INFO: renamed from: a */
    public int f165537a;

    /* JADX INFO: renamed from: b */
    public int f165538b;

    public C24376pl() {
        m145677a();
    }

    /* JADX INFO: renamed from: a */
    public static C24376pl m145674a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24376pl) MessageNano.mergeFrom(new C24376pl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24376pl m145675b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24376pl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24376pl[] m145676b() {
        if (f165536c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165536c == null) {
                        f165536c = new C24376pl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165536c;
    }

    /* JADX INFO: renamed from: a */
    public final C24376pl m145677a() {
        this.f165537a = 86400;
        this.f165538b = 86400;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24376pl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165537a = codedInputByteBufferNano.readInt32();
            } else if (tag == 16) {
                this.f165538b = codedInputByteBufferNano.readInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f165537a;
        if (i3 != 86400) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i3);
        }
        int i4 = this.f165538b;
        return i4 != 86400 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i4) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f165537a;
        if (i3 != 86400) {
            codedOutputByteBufferNano.writeInt32(1, i3);
        }
        int i4 = this.f165538b;
        if (i4 != 86400) {
            codedOutputByteBufferNano.writeInt32(2, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
