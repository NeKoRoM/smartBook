package io.appmetrica.analytics.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o7 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24336o7 extends MessageNano {

    /* JADX INFO: renamed from: k */
    public static volatile C24336o7[] f165451k;

    /* JADX INFO: renamed from: a */
    public int f165452a;

    /* JADX INFO: renamed from: b */
    public double f165453b;

    /* JADX INFO: renamed from: c */
    public double f165454c;

    /* JADX INFO: renamed from: d */
    public int f165455d;

    /* JADX INFO: renamed from: e */
    public int f165456e;

    /* JADX INFO: renamed from: f */
    public int f165457f;

    /* JADX INFO: renamed from: g */
    public int f165458g;

    /* JADX INFO: renamed from: h */
    public long f165459h;

    /* JADX INFO: renamed from: i */
    public String f165460i;

    /* JADX INFO: renamed from: j */
    public String f165461j;

    public C24336o7() {
        m145606a();
    }

    /* JADX INFO: renamed from: a */
    public static C24336o7 m145603a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24336o7) MessageNano.mergeFrom(new C24336o7(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24336o7 m145604b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24336o7().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24336o7[] m145605b() {
        if (f165451k == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165451k == null) {
                        f165451k = new C24336o7[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165451k;
    }

    /* JADX INFO: renamed from: a */
    public final C24336o7 m145606a() {
        this.f165452a = -1;
        this.f165453b = -1.0d;
        this.f165454c = -1.0d;
        this.f165455d = -1;
        this.f165456e = -1;
        this.f165457f = -1;
        this.f165458g = -1;
        this.f165459h = -1L;
        this.f165460i = "";
        this.f165461j = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24336o7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 8:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == -1 || int32 == 0 || int32 == 1) {
                        this.f165452a = int32;
                    }
                    break;
                case 17:
                    this.f165453b = codedInputByteBufferNano.readDouble();
                    break;
                case 25:
                    this.f165454c = codedInputByteBufferNano.readDouble();
                    break;
                case 32:
                    this.f165455d = codedInputByteBufferNano.readInt32();
                    break;
                case 40:
                    this.f165456e = codedInputByteBufferNano.readInt32();
                    break;
                case 48:
                    this.f165457f = codedInputByteBufferNano.readInt32();
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    this.f165458g = codedInputByteBufferNano.readInt32();
                    break;
                case 64:
                    this.f165459h = codedInputByteBufferNano.readInt64();
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    this.f165460i = codedInputByteBufferNano.readString();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    this.f165461j = codedInputByteBufferNano.readString();
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f165452a;
        if (i3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i3);
        }
        if (Double.doubleToLongBits(this.f165453b) != Double.doubleToLongBits(-1.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(2, this.f165453b);
        }
        if (Double.doubleToLongBits(this.f165454c) != Double.doubleToLongBits(-1.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(3, this.f165454c);
        }
        int i4 = this.f165455d;
        if (i4 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
        }
        int i5 = this.f165456e;
        if (i5 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i5);
        }
        int i6 = this.f165457f;
        if (i6 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
        }
        int i7 = this.f165458g;
        if (i7 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i7);
        }
        long j3 = this.f165459h;
        if (j3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j3);
        }
        if (!this.f165460i.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(9, this.f165460i);
        }
        return !this.f165461j.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(10, this.f165461j) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f165452a;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(1, i3);
        }
        if (Double.doubleToLongBits(this.f165453b) != Double.doubleToLongBits(-1.0d)) {
            codedOutputByteBufferNano.writeDouble(2, this.f165453b);
        }
        if (Double.doubleToLongBits(this.f165454c) != Double.doubleToLongBits(-1.0d)) {
            codedOutputByteBufferNano.writeDouble(3, this.f165454c);
        }
        int i4 = this.f165455d;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i4);
        }
        int i5 = this.f165456e;
        if (i5 != -1) {
            codedOutputByteBufferNano.writeInt32(5, i5);
        }
        int i6 = this.f165457f;
        if (i6 != -1) {
            codedOutputByteBufferNano.writeInt32(6, i6);
        }
        int i7 = this.f165458g;
        if (i7 != -1) {
            codedOutputByteBufferNano.writeInt32(7, i7);
        }
        long j3 = this.f165459h;
        if (j3 != -1) {
            codedOutputByteBufferNano.writeInt64(8, j3);
        }
        if (!this.f165460i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f165460i);
        }
        if (!this.f165461j.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f165461j);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
