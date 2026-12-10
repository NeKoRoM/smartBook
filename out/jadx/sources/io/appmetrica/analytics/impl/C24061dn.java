package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dn */
/* JADX INFO: loaded from: classes14.dex */
public final class C24061dn extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C24061dn[] f164611e;

    /* JADX INFO: renamed from: a */
    public byte[] f164612a;

    /* JADX INFO: renamed from: b */
    public double f164613b;

    /* JADX INFO: renamed from: c */
    public double f164614c;

    /* JADX INFO: renamed from: d */
    public boolean f164615d;

    public C24061dn() {
        m145048a();
    }

    /* JADX INFO: renamed from: a */
    public static C24061dn m145045a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24061dn) MessageNano.mergeFrom(new C24061dn(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24061dn m145046b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24061dn().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24061dn[] m145047b() {
        if (f164611e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164611e == null) {
                        f164611e = new C24061dn[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164611e;
    }

    /* JADX INFO: renamed from: a */
    public final C24061dn m145048a() {
        this.f164612a = WireFormatNano.EMPTY_BYTES;
        this.f164613b = 0.0d;
        this.f164614c = 0.0d;
        this.f164615d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24061dn mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164612a = codedInputByteBufferNano.readBytes();
            } else if (tag == 17) {
                this.f164613b = codedInputByteBufferNano.readDouble();
            } else if (tag == 25) {
                this.f164614c = codedInputByteBufferNano.readDouble();
            } else if (tag == 32) {
                this.f164615d = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f164612a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164612a);
        }
        if (Double.doubleToLongBits(this.f164613b) != Double.doubleToLongBits(0.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(2, this.f164613b);
        }
        if (Double.doubleToLongBits(this.f164614c) != Double.doubleToLongBits(0.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(3, this.f164614c);
        }
        boolean z2 = this.f164615d;
        return z2 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, z2) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f164612a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164612a);
        }
        if (Double.doubleToLongBits(this.f164613b) != Double.doubleToLongBits(0.0d)) {
            codedOutputByteBufferNano.writeDouble(2, this.f164613b);
        }
        if (Double.doubleToLongBits(this.f164614c) != Double.doubleToLongBits(0.0d)) {
            codedOutputByteBufferNano.writeDouble(3, this.f164614c);
        }
        boolean z2 = this.f164615d;
        if (z2) {
            codedOutputByteBufferNano.writeBool(4, z2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
