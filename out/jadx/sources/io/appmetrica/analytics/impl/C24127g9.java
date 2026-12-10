package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24127g9 extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C24127g9[] f164868e;

    /* JADX INFO: renamed from: a */
    public long f164869a;

    /* JADX INFO: renamed from: b */
    public int f164870b;

    /* JADX INFO: renamed from: c */
    public long f164871c;

    /* JADX INFO: renamed from: d */
    public boolean f164872d;

    public C24127g9() {
        m145200a();
    }

    /* JADX INFO: renamed from: a */
    public static C24127g9 m145197a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24127g9) MessageNano.mergeFrom(new C24127g9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24127g9 m145198b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24127g9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24127g9[] m145199b() {
        if (f164868e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164868e == null) {
                        f164868e = new C24127g9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164868e;
    }

    /* JADX INFO: renamed from: a */
    public final C24127g9 m145200a() {
        this.f164869a = 0L;
        this.f164870b = 0;
        this.f164871c = 0L;
        this.f164872d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24127g9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164869a = codedInputByteBufferNano.readUInt64();
            } else if (tag == 16) {
                this.f164870b = codedInputByteBufferNano.readSInt32();
            } else if (tag == 24) {
                this.f164871c = codedInputByteBufferNano.readInt64();
            } else if (tag == 32) {
                this.f164872d = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSInt32Size = CodedOutputByteBufferNano.computeSInt32Size(2, this.f164870b) + CodedOutputByteBufferNano.computeUInt64Size(1, this.f164869a) + super.computeSerializedSize();
        long j3 = this.f164871c;
        if (j3 != 0) {
            iComputeSInt32Size += CodedOutputByteBufferNano.computeInt64Size(3, j3);
        }
        boolean z2 = this.f164872d;
        return z2 ? iComputeSInt32Size + CodedOutputByteBufferNano.computeBoolSize(4, z2) : iComputeSInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.f164869a);
        codedOutputByteBufferNano.writeSInt32(2, this.f164870b);
        long j3 = this.f164871c;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeInt64(3, j3);
        }
        boolean z2 = this.f164872d;
        if (z2) {
            codedOutputByteBufferNano.writeBool(4, z2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
