package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ul */
/* JADX INFO: loaded from: classes9.dex */
public final class C24506ul extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24506ul[] f165846c;

    /* JADX INFO: renamed from: a */
    public String f165847a;

    /* JADX INFO: renamed from: b */
    public byte[] f165848b;

    public C24506ul() {
        m145903a();
    }

    /* JADX INFO: renamed from: a */
    public static C24506ul m145900a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24506ul) MessageNano.mergeFrom(new C24506ul(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24506ul m145901b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24506ul().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24506ul[] m145902b() {
        if (f165846c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165846c == null) {
                        f165846c = new C24506ul[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165846c;
    }

    /* JADX INFO: renamed from: a */
    public final C24506ul m145903a() {
        this.f165847a = "";
        this.f165848b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24506ul mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165847a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f165848b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f165847a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f165847a);
        }
        return !Arrays.equals(this.f165848b, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f165848b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f165847a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f165847a);
        }
        if (!Arrays.equals(this.f165848b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f165848b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
