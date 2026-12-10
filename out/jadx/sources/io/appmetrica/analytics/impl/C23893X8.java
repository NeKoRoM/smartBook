package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.X8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23893X8 extends MessageNano {

    /* JADX INFO: renamed from: j */
    public static final int f164112j = 0;

    /* JADX INFO: renamed from: k */
    public static final int f164113k = 1;

    /* JADX INFO: renamed from: l */
    public static final int f164114l = 2;

    /* JADX INFO: renamed from: m */
    public static volatile C23893X8[] f164115m;

    /* JADX INFO: renamed from: a */
    public double f164116a;

    /* JADX INFO: renamed from: b */
    public double f164117b;

    /* JADX INFO: renamed from: c */
    public long f164118c;

    /* JADX INFO: renamed from: d */
    public int f164119d;

    /* JADX INFO: renamed from: e */
    public int f164120e;

    /* JADX INFO: renamed from: f */
    public int f164121f;

    /* JADX INFO: renamed from: g */
    public int f164122g;

    /* JADX INFO: renamed from: h */
    public int f164123h;

    /* JADX INFO: renamed from: i */
    public String f164124i;

    public C23893X8() {
        m144723a();
    }

    /* JADX INFO: renamed from: a */
    public static C23893X8 m144720a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23893X8) MessageNano.mergeFrom(new C23893X8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23893X8 m144721b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23893X8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23893X8[] m144722b() {
        if (f164115m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164115m == null) {
                        f164115m = new C23893X8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164115m;
    }

    /* JADX INFO: renamed from: a */
    public final C23893X8 m144723a() {
        this.f164116a = 0.0d;
        this.f164117b = 0.0d;
        this.f164118c = 0L;
        this.f164119d = 0;
        this.f164120e = 0;
        this.f164121f = 0;
        this.f164122g = 0;
        this.f164123h = 0;
        this.f164124i = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23893X8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 9) {
                this.f164116a = codedInputByteBufferNano.readDouble();
            } else if (tag == 17) {
                this.f164117b = codedInputByteBufferNano.readDouble();
            } else if (tag == 24) {
                this.f164118c = codedInputByteBufferNano.readUInt64();
            } else if (tag == 32) {
                this.f164119d = codedInputByteBufferNano.readUInt32();
            } else if (tag == 40) {
                this.f164120e = codedInputByteBufferNano.readUInt32();
            } else if (tag == 48) {
                this.f164121f = codedInputByteBufferNano.readUInt32();
            } else if (tag == 56) {
                this.f164122g = codedInputByteBufferNano.readInt32();
            } else if (tag == 64) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f164123h = int32;
                }
            } else if (tag == 74) {
                this.f164124i = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeDoubleSize = CodedOutputByteBufferNano.computeDoubleSize(2, this.f164117b) + CodedOutputByteBufferNano.computeDoubleSize(1, this.f164116a) + super.computeSerializedSize();
        long j3 = this.f164118c;
        if (j3 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt64Size(3, j3);
        }
        int i3 = this.f164119d;
        if (i3 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(4, i3);
        }
        int i4 = this.f164120e;
        if (i4 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(5, i4);
        }
        int i5 = this.f164121f;
        if (i5 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(6, i5);
        }
        int i6 = this.f164122g;
        if (i6 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeInt32Size(7, i6);
        }
        int i7 = this.f164123h;
        if (i7 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeInt32Size(8, i7);
        }
        return !this.f164124i.equals("") ? iComputeDoubleSize + CodedOutputByteBufferNano.computeStringSize(9, this.f164124i) : iComputeDoubleSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeDouble(1, this.f164116a);
        codedOutputByteBufferNano.writeDouble(2, this.f164117b);
        long j3 = this.f164118c;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j3);
        }
        int i3 = this.f164119d;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(4, i3);
        }
        int i4 = this.f164120e;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i4);
        }
        int i5 = this.f164121f;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(6, i5);
        }
        int i6 = this.f164122g;
        if (i6 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i6);
        }
        int i7 = this.f164123h;
        if (i7 != 0) {
            codedOutputByteBufferNano.writeInt32(8, i7);
        }
        if (!this.f164124i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f164124i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
