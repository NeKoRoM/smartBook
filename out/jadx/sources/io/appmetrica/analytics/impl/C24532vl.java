package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24532vl extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24532vl[] f165881c;

    /* JADX INFO: renamed from: a */
    public long f165882a;

    /* JADX INFO: renamed from: b */
    public long f165883b;

    public C24532vl() {
        m145920a();
    }

    /* JADX INFO: renamed from: a */
    public static C24532vl m145917a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24532vl) MessageNano.mergeFrom(new C24532vl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24532vl m145918b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24532vl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24532vl[] m145919b() {
        if (f165881c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165881c == null) {
                        f165881c = new C24532vl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165881c;
    }

    /* JADX INFO: renamed from: a */
    public final C24532vl m145920a() {
        this.f165882a = 86400L;
        this.f165883b = 432000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24532vl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165882a = codedInputByteBufferNano.readInt64();
            } else if (tag == 16) {
                this.f165883b = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt64Size(2, this.f165883b) + CodedOutputByteBufferNano.computeInt64Size(1, this.f165882a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt64(1, this.f165882a);
        codedOutputByteBufferNano.writeInt64(2, this.f165883b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
