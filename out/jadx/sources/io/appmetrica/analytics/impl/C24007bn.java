package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bn */
/* JADX INFO: loaded from: classes12.dex */
public final class C24007bn extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static final int f164441e = 0;

    /* JADX INFO: renamed from: f */
    public static final int f164442f = 1;

    /* JADX INFO: renamed from: g */
    public static final int f164443g = 2;

    /* JADX INFO: renamed from: h */
    public static final int f164444h = 3;

    /* JADX INFO: renamed from: i */
    public static volatile C24007bn[] f164445i;

    /* JADX INFO: renamed from: a */
    public byte[] f164446a;

    /* JADX INFO: renamed from: b */
    public int f164447b;

    /* JADX INFO: renamed from: c */
    public C24034cn f164448c;

    /* JADX INFO: renamed from: d */
    public C24061dn f164449d;

    public C24007bn() {
        m144957a();
    }

    /* JADX INFO: renamed from: a */
    public static C24007bn m144954a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24007bn) MessageNano.mergeFrom(new C24007bn(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24007bn m144955b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24007bn().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24007bn[] m144956b() {
        if (f164445i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164445i == null) {
                        f164445i = new C24007bn[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164445i;
    }

    /* JADX INFO: renamed from: a */
    public final C24007bn m144957a() {
        this.f164446a = WireFormatNano.EMPTY_BYTES;
        this.f164447b = 0;
        this.f164448c = null;
        this.f164449d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24007bn mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164446a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f164447b = int32;
                }
            } else if (tag == 26) {
                if (this.f164448c == null) {
                    this.f164448c = new C24034cn();
                }
                codedInputByteBufferNano.readMessage(this.f164448c);
            } else if (tag == 34) {
                if (this.f164449d == null) {
                    this.f164449d = new C24061dn();
                }
                codedInputByteBufferNano.readMessage(this.f164449d);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeInt32Size = CodedOutputByteBufferNano.computeInt32Size(2, this.f164447b) + CodedOutputByteBufferNano.computeBytesSize(1, this.f164446a) + super.computeSerializedSize();
        C24034cn c24034cn = this.f164448c;
        if (c24034cn != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c24034cn);
        }
        C24061dn c24061dn = this.f164449d;
        return c24061dn != null ? iComputeInt32Size + CodedOutputByteBufferNano.computeMessageSize(4, c24061dn) : iComputeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBytes(1, this.f164446a);
        codedOutputByteBufferNano.writeInt32(2, this.f164447b);
        C24034cn c24034cn = this.f164448c;
        if (c24034cn != null) {
            codedOutputByteBufferNano.writeMessage(3, c24034cn);
        }
        C24061dn c24061dn = this.f164449d;
        if (c24061dn != null) {
            codedOutputByteBufferNano.writeMessage(4, c24061dn);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
