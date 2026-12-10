package io.appmetrica.analytics.impl;

import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23941Z8 extends MessageNano {

    /* JADX INFO: renamed from: n */
    public static volatile C23941Z8[] f164278n;

    /* JADX INFO: renamed from: a */
    public String f164279a;

    /* JADX INFO: renamed from: b */
    public String f164280b;

    /* JADX INFO: renamed from: c */
    public String f164281c;

    /* JADX INFO: renamed from: d */
    public int f164282d;

    /* JADX INFO: renamed from: e */
    public String f164283e;

    /* JADX INFO: renamed from: f */
    public String f164284f;

    /* JADX INFO: renamed from: g */
    public boolean f164285g;

    /* JADX INFO: renamed from: h */
    public int f164286h;

    /* JADX INFO: renamed from: i */
    public String f164287i;

    /* JADX INFO: renamed from: j */
    public String f164288j;

    /* JADX INFO: renamed from: k */
    public int f164289k;

    /* JADX INFO: renamed from: l */
    public C23917Y8[] f164290l;

    /* JADX INFO: renamed from: m */
    public String f164291m;

    public C23941Z8() {
        m144830a();
    }

    /* JADX INFO: renamed from: a */
    public static C23941Z8 m144827a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23941Z8) MessageNano.mergeFrom(new C23941Z8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23941Z8 m144828b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23941Z8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23941Z8[] m144829b() {
        if (f164278n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164278n == null) {
                        f164278n = new C23941Z8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164278n;
    }

    /* JADX INFO: renamed from: a */
    public final C23941Z8 m144830a() {
        this.f164279a = "";
        this.f164280b = "";
        this.f164281c = "";
        this.f164282d = 0;
        this.f164283e = "";
        this.f164284f = "";
        this.f164285g = false;
        this.f164286h = 0;
        this.f164287i = "";
        this.f164288j = "";
        this.f164289k = 0;
        this.f164290l = C23917Y8.m144779b();
        this.f164291m = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23941Z8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 10:
                    this.f164279a = codedInputByteBufferNano.readString();
                    break;
                case 18:
                    this.f164280b = codedInputByteBufferNano.readString();
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    this.f164281c = codedInputByteBufferNano.readString();
                    break;
                case 40:
                    this.f164282d = codedInputByteBufferNano.readUInt32();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    this.f164283e = codedInputByteBufferNano.readString();
                    break;
                case 122:
                    this.f164284f = codedInputByteBufferNano.readString();
                    break;
                case 136:
                    this.f164285g = codedInputByteBufferNano.readBool();
                    break;
                case 144:
                    this.f164286h = codedInputByteBufferNano.readUInt32();
                    break;
                case 154:
                    this.f164287i = codedInputByteBufferNano.readString();
                    break;
                case 170:
                    this.f164288j = codedInputByteBufferNano.readString();
                    break;
                case 176:
                    this.f164289k = codedInputByteBufferNano.readUInt32();
                    break;
                case 186:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 186);
                    C23917Y8[] c23917y8Arr = this.f164290l;
                    int length = c23917y8Arr == null ? 0 : c23917y8Arr.length;
                    int i3 = repeatedFieldArrayLength + length;
                    C23917Y8[] c23917y8Arr2 = new C23917Y8[i3];
                    if (length != 0) {
                        System.arraycopy(c23917y8Arr, 0, c23917y8Arr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        C23917Y8 c23917y8 = new C23917Y8();
                        c23917y8Arr2[length] = c23917y8;
                        codedInputByteBufferNano.readMessage(c23917y8);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C23917Y8 c23917y9 = new C23917Y8();
                    c23917y8Arr2[length] = c23917y9;
                    codedInputByteBufferNano.readMessage(c23917y9);
                    this.f164290l = c23917y8Arr2;
                    break;
                case 194:
                    this.f164291m = codedInputByteBufferNano.readString();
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
        if (!this.f164279a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f164279a);
        }
        if (!this.f164280b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f164280b);
        }
        if (!this.f164281c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.f164281c);
        }
        int i3 = this.f164282d;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(5, i3);
        }
        if (!this.f164283e.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(10, this.f164283e);
        }
        if (!this.f164284f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(15, this.f164284f);
        }
        boolean z2 = this.f164285g;
        if (z2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(17, z2);
        }
        int i4 = this.f164286h;
        if (i4 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(18, i4);
        }
        if (!this.f164287i.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.f164287i);
        }
        if (!this.f164288j.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(21, this.f164288j);
        }
        int i5 = this.f164289k;
        if (i5 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(22, i5);
        }
        C23917Y8[] c23917y8Arr = this.f164290l;
        if (c23917y8Arr != null && c23917y8Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C23917Y8[] c23917y8Arr2 = this.f164290l;
                if (i6 >= c23917y8Arr2.length) {
                    break;
                }
                C23917Y8 c23917y8 = c23917y8Arr2[i6];
                if (c23917y8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(23, c23917y8) + iComputeSerializedSize;
                }
                i6++;
            }
        }
        return !this.f164291m.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(24, this.f164291m) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f164279a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f164279a);
        }
        if (!this.f164280b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f164280b);
        }
        if (!this.f164281c.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f164281c);
        }
        int i3 = this.f164282d;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i3);
        }
        if (!this.f164283e.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f164283e);
        }
        if (!this.f164284f.equals("")) {
            codedOutputByteBufferNano.writeString(15, this.f164284f);
        }
        boolean z2 = this.f164285g;
        if (z2) {
            codedOutputByteBufferNano.writeBool(17, z2);
        }
        int i4 = this.f164286h;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(18, i4);
        }
        if (!this.f164287i.equals("")) {
            codedOutputByteBufferNano.writeString(19, this.f164287i);
        }
        if (!this.f164288j.equals("")) {
            codedOutputByteBufferNano.writeString(21, this.f164288j);
        }
        int i5 = this.f164289k;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(22, i5);
        }
        C23917Y8[] c23917y8Arr = this.f164290l;
        if (c23917y8Arr != null && c23917y8Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C23917Y8[] c23917y8Arr2 = this.f164290l;
                if (i6 >= c23917y8Arr2.length) {
                    break;
                }
                C23917Y8 c23917y8 = c23917y8Arr2[i6];
                if (c23917y8 != null) {
                    codedOutputByteBufferNano.writeMessage(23, c23917y8);
                }
                i6++;
            }
        }
        if (!this.f164291m.equals("")) {
            codedOutputByteBufferNano.writeString(24, this.f164291m);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
