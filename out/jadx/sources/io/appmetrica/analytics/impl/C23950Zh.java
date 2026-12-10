package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zh */
/* JADX INFO: loaded from: classes9.dex */
public final class C23950Zh extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static final int f164299c = 0;

    /* JADX INFO: renamed from: d */
    public static final int f164300d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f164301e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f164302f = 3;

    /* JADX INFO: renamed from: g */
    public static final int f164303g = 4;

    /* JADX INFO: renamed from: h */
    public static volatile C23950Zh[] f164304h;

    /* JADX INFO: renamed from: a */
    public int f164305a;

    /* JADX INFO: renamed from: b */
    public int f164306b;

    public C23950Zh() {
        m144839a();
    }

    /* JADX INFO: renamed from: a */
    public static C23950Zh m144836a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23950Zh) MessageNano.mergeFrom(new C23950Zh(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23950Zh m144837b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23950Zh().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23950Zh[] m144838b() {
        if (f164304h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164304h == null) {
                        f164304h = new C23950Zh[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164304h;
    }

    /* JADX INFO: renamed from: a */
    public final C23950Zh m144839a() {
        this.f164305a = 0;
        this.f164306b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23950Zh mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164305a = codedInputByteBufferNano.readUInt32();
            } else if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3 || int32 == 4) {
                    this.f164306b = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f164305a;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i3);
        }
        int i4 = this.f164306b;
        return i4 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i4) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f164305a;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i3);
        }
        int i4 = this.f164306b;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
