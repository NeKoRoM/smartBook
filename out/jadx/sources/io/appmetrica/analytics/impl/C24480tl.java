package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24480tl extends MessageNano {

    /* JADX INFO: renamed from: g */
    public static volatile C24480tl[] f165786g;

    /* JADX INFO: renamed from: a */
    public boolean f165787a;

    /* JADX INFO: renamed from: b */
    public boolean f165788b;

    /* JADX INFO: renamed from: c */
    public boolean f165789c;

    /* JADX INFO: renamed from: d */
    public boolean f165790d;

    /* JADX INFO: renamed from: e */
    public boolean f165791e;

    /* JADX INFO: renamed from: f */
    public int f165792f;

    public C24480tl() {
        m145845a();
    }

    /* JADX INFO: renamed from: a */
    public static C24480tl m145842a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24480tl) MessageNano.mergeFrom(new C24480tl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24480tl m145843b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24480tl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24480tl[] m145844b() {
        if (f165786g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165786g == null) {
                        f165786g = new C24480tl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165786g;
    }

    /* JADX INFO: renamed from: a */
    public final C24480tl m145845a() {
        this.f165787a = false;
        this.f165788b = false;
        this.f165789c = false;
        this.f165790d = false;
        this.f165791e = false;
        this.f165792f = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24480tl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165787a = codedInputByteBufferNano.readBool();
            } else if (tag == 16) {
                this.f165788b = codedInputByteBufferNano.readBool();
            } else if (tag == 24) {
                this.f165789c = codedInputByteBufferNano.readBool();
            } else if (tag == 32) {
                this.f165790d = codedInputByteBufferNano.readBool();
            } else if (tag == 40) {
                this.f165791e = codedInputByteBufferNano.readBool();
            } else if (tag == 48) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == -1 || int32 == 0 || int32 == 1) {
                    this.f165792f = int32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeBoolSize = CodedOutputByteBufferNano.computeBoolSize(4, this.f165790d) + CodedOutputByteBufferNano.computeBoolSize(3, this.f165789c) + CodedOutputByteBufferNano.computeBoolSize(2, this.f165788b) + CodedOutputByteBufferNano.computeBoolSize(1, this.f165787a) + super.computeSerializedSize();
        boolean z2 = this.f165791e;
        if (z2) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeBoolSize(5, z2);
        }
        int i3 = this.f165792f;
        return i3 != -1 ? iComputeBoolSize + CodedOutputByteBufferNano.computeInt32Size(6, i3) : iComputeBoolSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBool(1, this.f165787a);
        codedOutputByteBufferNano.writeBool(2, this.f165788b);
        codedOutputByteBufferNano.writeBool(3, this.f165789c);
        codedOutputByteBufferNano.writeBool(4, this.f165790d);
        boolean z2 = this.f165791e;
        if (z2) {
            codedOutputByteBufferNano.writeBool(5, z2);
        }
        int i3 = this.f165792f;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(6, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
