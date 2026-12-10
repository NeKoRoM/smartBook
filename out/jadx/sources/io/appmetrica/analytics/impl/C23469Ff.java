package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ff */
/* JADX INFO: loaded from: classes3.dex */
public final class C23469Ff extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static final int f163232e = 0;

    /* JADX INFO: renamed from: f */
    public static final int f163233f = 1;

    /* JADX INFO: renamed from: g */
    public static final int f163234g = 2;

    /* JADX INFO: renamed from: h */
    public static volatile C23469Ff[] f163235h;

    /* JADX INFO: renamed from: a */
    public String f163236a;

    /* JADX INFO: renamed from: b */
    public long f163237b;

    /* JADX INFO: renamed from: c */
    public long f163238c;

    /* JADX INFO: renamed from: d */
    public int f163239d;

    public C23469Ff() {
        m144168a();
    }

    /* JADX INFO: renamed from: a */
    public static C23469Ff m144165a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23469Ff) MessageNano.mergeFrom(new C23469Ff(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23469Ff m144166b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23469Ff().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23469Ff[] m144167b() {
        if (f163235h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163235h == null) {
                        f163235h = new C23469Ff[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163235h;
    }

    /* JADX INFO: renamed from: a */
    public final C23469Ff m144168a() {
        this.f163236a = "";
        this.f163237b = 0L;
        this.f163238c = 0L;
        this.f163239d = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23469Ff mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f163236a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.f163237b = codedInputByteBufferNano.readUInt64();
            } else if (tag == 24) {
                this.f163238c = codedInputByteBufferNano.readUInt64();
            } else if (tag == 32) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f163239d = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f163236a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f163236a);
        }
        long j3 = this.f163237b;
        if (j3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j3);
        }
        long j4 = this.f163238c;
        if (j4 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(3, j4);
        }
        int i3 = this.f163239d;
        return i3 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(4, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f163236a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f163236a);
        }
        long j3 = this.f163237b;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j3);
        }
        long j4 = this.f163238c;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j4);
        }
        int i3 = this.f163239d;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
