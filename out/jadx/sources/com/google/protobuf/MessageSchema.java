package com.google.protobuf;

import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class MessageSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: r */
    private static final int[] f93891r = new int[0];

    /* JADX INFO: renamed from: s */
    private static final Unsafe f93892s = UnsafeUtil.m88727I();

    /* JADX INFO: renamed from: a */
    private final int[] f93893a;

    /* JADX INFO: renamed from: b */
    private final Object[] f93894b;

    /* JADX INFO: renamed from: c */
    private final int f93895c;

    /* JADX INFO: renamed from: d */
    private final int f93896d;

    /* JADX INFO: renamed from: e */
    private final MessageLite f93897e;

    /* JADX INFO: renamed from: f */
    private final boolean f93898f;

    /* JADX INFO: renamed from: g */
    private final boolean f93899g;

    /* JADX INFO: renamed from: h */
    private final ProtoSyntax f93900h;

    /* JADX INFO: renamed from: i */
    private final boolean f93901i;

    /* JADX INFO: renamed from: j */
    private final int[] f93902j;

    /* JADX INFO: renamed from: k */
    private final int f93903k;

    /* JADX INFO: renamed from: l */
    private final int f93904l;

    /* JADX INFO: renamed from: m */
    private final NewInstanceSchema f93905m;

    /* JADX INFO: renamed from: n */
    private final ListFieldSchema f93906n;

    /* JADX INFO: renamed from: o */
    private final UnknownFieldSchema f93907o;

    /* JADX INFO: renamed from: p */
    private final ExtensionSchema f93908p;

    /* JADX INFO: renamed from: q */
    private final MapFieldSchema f93909q;

    /* JADX INFO: renamed from: com.google.protobuf.MessageSchema$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C124381 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93910a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93910a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93910a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93910a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93910a[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93910a[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93910a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93910a[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93910a[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93910a[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93910a[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93910a[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93910a[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93910a[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93910a[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93910a[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93910a[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93910a[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i3, int i4, MessageLite messageLite, ProtoSyntax protoSyntax, boolean z2, int[] iArr2, int i5, int i6, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        this.f93893a = iArr;
        this.f93894b = objArr;
        this.f93895c = i3;
        this.f93896d = i4;
        this.f93899g = messageLite instanceof GeneratedMessageLite;
        this.f93900h = protoSyntax;
        this.f93898f = extensionSchema != null && extensionSchema.mo88320e(messageLite);
        this.f93901i = z2;
        this.f93902j = iArr2;
        this.f93903k = i5;
        this.f93904l = i6;
        this.f93905m = newInstanceSchema;
        this.f93906n = listFieldSchema;
        this.f93907o = unknownFieldSchema;
        this.f93908p = extensionSchema;
        this.f93897e = messageLite;
        this.f93909q = mapFieldSchema;
    }

    /* JADX INFO: renamed from: A */
    private static boolean m88467A(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    private boolean m88468B(Object obj, Object obj2, int i3) {
        long jM88494c0 = m88494c0(i3) & 1048575;
        return UnsafeUtil.m88722D(obj, jM88494c0) == UnsafeUtil.m88722D(obj2, jM88494c0);
    }

    /* JADX INFO: renamed from: C */
    private boolean m88469C(Object obj, int i3, int i4) {
        return UnsafeUtil.m88722D(obj, (long) (m88494c0(i4) & 1048575)) == i3;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m88470D(int i3) {
        return (i3 & DriveFile.MODE_READ_ONLY) != 0;
    }

    /* JADX INFO: renamed from: E */
    private static long m88471E(Object obj, long j3) {
        return UnsafeUtil.m88724F(obj, j3);
    }

    /* JADX WARN: Code duplicated, block: B:170:0x064b A[Catch: all -> 0x0671, TRY_LEAVE, TryCatch #0 {all -> 0x0671, blocks: (B:168:0x0645, B:170:0x064b, B:182:0x0675, B:183:0x067a), top: B:204:0x0645 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0658 A[LOOP:2: B:173:0x0654->B:175:0x0658, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x066d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0673 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0675 A[Catch: all -> 0x0671, TRY_ENTER, TryCatch #0 {all -> 0x0671, blocks: (B:168:0x0645, B:170:0x064b, B:182:0x0675, B:183:0x067a), top: B:204:0x0645 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0687 A[LOOP:3: B:186:0x0683->B:188:0x0687, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x069c  */
    /* JADX WARN: Code duplicated, block: B:198:0x06b1 A[LOOP:4: B:196:0x06ad->B:198:0x06b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:227:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: F */
    private void m88472F(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        Object obj2;
        UnknownFieldSchema unknownFieldSchema2;
        int i3;
        Object objM88509k;
        Object obj3;
        ExtensionRegistryLite extensionRegistryLite2;
        int i4;
        Object objM88509k2;
        int i5;
        Object objM88509k3;
        Object obj4;
        UnknownFieldSchema unknownFieldSchema3 = unknownFieldSchema;
        Object obj5 = obj;
        ExtensionRegistryLite extensionRegistryLite3 = extensionRegistryLite;
        Object objMo88684f = null;
        FieldSet fieldSet = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iM88492a0 = m88492a0(fieldNumber);
                if (iM88492a0 >= 0) {
                    obj2 = obj5;
                    try {
                        int iM88520p0 = m88520p0(iM88492a0);
                        try {
                            switch (m88518o0(iM88520p0)) {
                                case 0:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88739U(obj2, m88483Q(iM88520p0), reader.readDouble());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 1:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88740V(obj2, m88483Q(iM88520p0), reader.readFloat());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 2:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88742X(obj2, m88483Q(iM88520p0), reader.readInt64());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 3:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88742X(obj2, m88483Q(iM88520p0), reader.readUInt64());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 4:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88741W(obj2, m88483Q(iM88520p0), reader.readInt32());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 5:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88742X(obj2, m88483Q(iM88520p0), reader.readFixed64());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 6:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88741W(obj2, m88483Q(iM88520p0), reader.readFixed32());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 7:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88732N(obj2, m88483Q(iM88520p0), reader.readBool());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 8:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m88500f0(obj2, iM88520p0, reader);
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 9:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    MessageLite messageLite = (MessageLite) m88477K(obj2, iM88492a0);
                                    reader.mo88061c(messageLite, m88519p(iM88492a0), extensionRegistryLite2);
                                    m88514m0(obj2, iM88492a0, messageLite);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 10:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), reader.readBytes());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 11:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88741W(obj2, m88483Q(iM88520p0), reader.readUInt32());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 12:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    int i6 = reader.readEnum();
                                    Internal.EnumVerifier enumVerifierM88515n = m88515n(iM88492a0);
                                    if (enumVerifierM88515n == null || enumVerifierM88515n.isInRange(i6)) {
                                        UnsafeUtil.m88741W(obj2, m88483Q(iM88520p0), i6);
                                        m88506i0(obj2, iM88492a0);
                                        objMo88684f = obj4;
                                    } else {
                                        objMo88684f = SchemaUtil.m88593J(obj2, fieldNumber, i6, obj4, unknownFieldSchema2);
                                    }
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 13:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88741W(obj2, m88483Q(iM88520p0), reader.readSFixed32());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 14:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88742X(obj2, m88483Q(iM88520p0), reader.readSFixed64());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 15:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88741W(obj2, m88483Q(iM88520p0), reader.readSInt32());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 16:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    UnsafeUtil.m88742X(obj2, m88483Q(iM88520p0), reader.readSInt64());
                                    m88506i0(obj2, iM88492a0);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 17:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    MessageLite messageLite2 = (MessageLite) m88477K(obj2, iM88492a0);
                                    reader.mo88060b(messageLite2, m88519p(iM88492a0), extensionRegistryLite2);
                                    m88514m0(obj2, iM88492a0, messageLite2);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 18:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readDoubleList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 19:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readFloatList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 20:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readInt64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 21:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readUInt64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 22:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readInt32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 23:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readFixed64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 24:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readFixed32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 25:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readBoolList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 26:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m88502g0(obj2, iM88520p0, reader);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 27:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    m88498e0(obj, iM88520p0, reader, m88519p(iM88492a0), extensionRegistryLite);
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readBytesList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 29:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readUInt32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 30:
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    List listMo88439e = this.f93906n.mo88439e(obj2, m88483Q(iM88520p0));
                                    reader.readEnumList(listMo88439e);
                                    objMo88684f = SchemaUtil.m88584A(obj, fieldNumber, listMo88439e, m88515n(iM88492a0), objMo88684f, unknownFieldSchema);
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSFixed32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 32:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSFixed64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 33:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSInt32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSInt64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case C24020c9.f164483J /* 35 */:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readDoubleList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 36:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readFloatList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 37:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readInt64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case C24020c9.f164484K /* 38 */:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readUInt64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readInt32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 40:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readFixed64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 41:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readFixed32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 42:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readBoolList(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 43:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readUInt32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 44:
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    List listMo88439e2 = this.f93906n.mo88439e(obj2, m88483Q(iM88520p0));
                                    reader.readEnumList(listMo88439e2);
                                    objMo88684f = SchemaUtil.m88584A(obj, fieldNumber, listMo88439e2, m88515n(iM88492a0), objMo88684f, unknownFieldSchema);
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 45:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSFixed32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 46:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSFixed64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 47:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSInt32List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 48:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    reader.readSInt64List(this.f93906n.mo88439e(obj2, m88483Q(iM88520p0)));
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 49:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    try {
                                        m88496d0(obj, m88483Q(iM88520p0), reader, m88519p(iM88492a0), extensionRegistryLite);
                                        objMo88684f = obj4;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                        objMo88684f = obj4;
                                        try {
                                            if (!unknownFieldSchema2.mo88694q(reader)) {
                                                if (objMo88684f == null) {
                                                    objMo88684f = unknownFieldSchema2.mo88684f(obj2);
                                                }
                                                if (!unknownFieldSchema2.m88690m(objMo88684f, reader, 0)) {
                                                    objM88509k2 = objMo88684f;
                                                    for (i4 = this.f93903k; i4 < this.f93904l; i4++) {
                                                        objM88509k2 = m88509k(obj, this.f93902j[i4], objM88509k2, unknownFieldSchema, obj);
                                                    }
                                                    if (objM88509k2 != null) {
                                                        unknownFieldSchema2.mo88692o(obj2, objM88509k2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.skipField()) {
                                                objM88509k3 = objMo88684f;
                                                for (i5 = this.f93903k; i5 < this.f93904l; i5++) {
                                                    objM88509k3 = m88509k(obj, this.f93902j[i5], objM88509k3, unknownFieldSchema, obj);
                                                }
                                                if (objM88509k3 != null) {
                                                    unknownFieldSchema2.mo88692o(obj2, objM88509k3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objMo88684f = obj4;
                                        objM88509k = objMo88684f;
                                        for (i3 = this.f93903k; i3 < this.f93904l; i3++) {
                                            objM88509k = m88509k(obj, this.f93902j[i3], objM88509k, unknownFieldSchema, obj);
                                        }
                                        if (objM88509k != null) {
                                            unknownFieldSchema2.mo88692o(obj2, objM88509k);
                                        }
                                        throw th;
                                    }
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 50:
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    try {
                                        m88473G(obj, iM88492a0, m88517o(iM88492a0), extensionRegistryLite, reader);
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo88684f = obj4;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo88684f = obj4;
                                        if (!unknownFieldSchema2.mo88694q(reader)) {
                                            if (objMo88684f == null) {
                                                objMo88684f = unknownFieldSchema2.mo88684f(obj2);
                                            }
                                            if (!unknownFieldSchema2.m88690m(objMo88684f, reader, 0)) {
                                                objM88509k2 = objMo88684f;
                                                while (i4 < this.f93904l) {
                                                    objM88509k2 = m88509k(obj, this.f93902j[i4], objM88509k2, unknownFieldSchema, obj);
                                                }
                                                if (objM88509k2 != null) {
                                                    unknownFieldSchema2.mo88692o(obj2, objM88509k2);
                                                    return;
                                                }
                                                return;
                                            }
                                        } else if (!reader.skipField()) {
                                            objM88509k3 = objMo88684f;
                                            while (i5 < this.f93904l) {
                                                objM88509k3 = m88509k(obj, this.f93902j[i5], objM88509k3, unknownFieldSchema, obj);
                                            }
                                            if (objM88509k3 != null) {
                                                unknownFieldSchema2.mo88692o(obj2, objM88509k3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        objMo88684f = obj4;
                                        objM88509k = objMo88684f;
                                        while (i3 < this.f93904l) {
                                            objM88509k = m88509k(obj, this.f93902j[i3], objM88509k, unknownFieldSchema, obj);
                                        }
                                        if (objM88509k != null) {
                                            unknownFieldSchema2.mo88692o(obj2, objM88509k);
                                        }
                                        throw th;
                                    }
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Double.valueOf(reader.readDouble()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.SET_USER_ID /* 52 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Float.valueOf(reader.readFloat()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Long.valueOf(reader.readInt64()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Long.valueOf(reader.readUInt64()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Integer.valueOf(reader.readInt32()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Long.valueOf(reader.readFixed64()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Integer.valueOf(reader.readFixed32()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 58:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Boolean.valueOf(reader.readBool()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 59:
                                    m88500f0(obj2, iM88520p0, reader);
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case C13864o6.f102389f /* 60 */:
                                    MessageLite messageLite3 = (MessageLite) m88478L(obj2, fieldNumber, iM88492a0);
                                    reader.mo88061c(messageLite3, m88519p(iM88492a0), extensionRegistryLite3);
                                    m88516n0(obj2, fieldNumber, iM88492a0, messageLite3);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 61:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), reader.readBytes());
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Integer.valueOf(reader.readUInt32()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 63:
                                    int i7 = reader.readEnum();
                                    Internal.EnumVerifier enumVerifierM88515n2 = m88515n(iM88492a0);
                                    if (enumVerifierM88515n2 != null && !enumVerifierM88515n2.isInRange(i7)) {
                                        objMo88684f = SchemaUtil.m88593J(obj2, fieldNumber, i7, objMo88684f, unknownFieldSchema3);
                                        extensionRegistryLite2 = extensionRegistryLite3;
                                        unknownFieldSchema2 = unknownFieldSchema3;
                                        extensionRegistryLite3 = extensionRegistryLite2;
                                        unknownFieldSchema3 = unknownFieldSchema2;
                                        obj5 = obj2;
                                    }
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Integer.valueOf(i7));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 64:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Integer.valueOf(reader.readSFixed32()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Long.valueOf(reader.readSFixed64()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 66:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Integer.valueOf(reader.readSInt32()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 67:
                                    UnsafeUtil.m88743Y(obj2, m88483Q(iM88520p0), Long.valueOf(reader.readSInt64()));
                                    m88508j0(obj2, fieldNumber, iM88492a0);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                case 68:
                                    MessageLite messageLite4 = (MessageLite) m88478L(obj2, fieldNumber, iM88492a0);
                                    reader.mo88060b(messageLite4, m88519p(iM88492a0), extensionRegistryLite3);
                                    m88516n0(obj2, fieldNumber, iM88492a0, messageLite4);
                                    obj4 = objMo88684f;
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    objMo88684f = obj4;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                                default:
                                    if (objMo88684f == null) {
                                        try {
                                            objMo88684f = unknownFieldSchema3.mo88684f(obj2);
                                            break;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                            extensionRegistryLite2 = extensionRegistryLite3;
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            if (!unknownFieldSchema2.mo88694q(reader)) {
                                                if (objMo88684f == null) {
                                                    objMo88684f = unknownFieldSchema2.mo88684f(obj2);
                                                }
                                                if (!unknownFieldSchema2.m88690m(objMo88684f, reader, 0)) {
                                                    objM88509k2 = objMo88684f;
                                                    while (i4 < this.f93904l) {
                                                        objM88509k2 = m88509k(obj, this.f93902j[i4], objM88509k2, unknownFieldSchema, obj);
                                                    }
                                                    if (objM88509k2 != null) {
                                                        unknownFieldSchema2.mo88692o(obj2, objM88509k2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else if (!reader.skipField()) {
                                                objM88509k3 = objMo88684f;
                                                while (i5 < this.f93904l) {
                                                    objM88509k3 = m88509k(obj, this.f93902j[i5], objM88509k3, unknownFieldSchema, obj);
                                                }
                                                if (objM88509k3 != null) {
                                                    unknownFieldSchema2.mo88692o(obj2, objM88509k3);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            unknownFieldSchema2 = unknownFieldSchema3;
                                            objM88509k = objMo88684f;
                                            while (i3 < this.f93904l) {
                                                objM88509k = m88509k(obj, this.f93902j[i3], objM88509k, unknownFieldSchema, obj);
                                            }
                                            if (objM88509k != null) {
                                                unknownFieldSchema2.mo88692o(obj2, objM88509k);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!unknownFieldSchema3.m88690m(objMo88684f, reader, 0)) {
                                        Object objM88509k4 = objMo88684f;
                                        for (int i8 = this.f93903k; i8 < this.f93904l; i8++) {
                                            objM88509k4 = m88509k(obj, this.f93902j[i8], objM88509k4, unknownFieldSchema, obj);
                                        }
                                        if (objM88509k4 != null) {
                                            unknownFieldSchema3.mo88692o(obj2, objM88509k4);
                                            return;
                                        }
                                        return;
                                    }
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                    unknownFieldSchema2 = unknownFieldSchema3;
                                    extensionRegistryLite3 = extensionRegistryLite2;
                                    unknownFieldSchema3 = unknownFieldSchema2;
                                    obj5 = obj2;
                                    break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        Object objM88509k5 = objMo88684f;
                        for (int i9 = this.f93903k; i9 < this.f93904l; i9++) {
                            objM88509k5 = m88509k(obj, this.f93902j[i9], objM88509k5, unknownFieldSchema, obj);
                        }
                        if (objM88509k5 != null) {
                            unknownFieldSchema3.mo88692o(obj5, objM88509k5);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objMo88317b = !this.f93898f ? null : extensionSchema.mo88317b(extensionRegistryLite3, this.f93897e, fieldNumber);
                        if (objMo88317b != null) {
                            FieldSet fieldSetMo88319d = fieldSet == null ? extensionSchema.mo88319d(obj) : fieldSet;
                            obj3 = obj5;
                            try {
                                objMo88684f = extensionSchema.mo88322g(obj, reader, objMo88317b, extensionRegistryLite, fieldSetMo88319d, objMo88684f, unknownFieldSchema);
                                fieldSet = fieldSetMo88319d;
                            } catch (Throwable th6) {
                                th = th6;
                                obj2 = obj3;
                                unknownFieldSchema2 = unknownFieldSchema3;
                                objM88509k = objMo88684f;
                                while (i3 < this.f93904l) {
                                    objM88509k = m88509k(obj, this.f93902j[i3], objM88509k, unknownFieldSchema, obj);
                                }
                                if (objM88509k != null) {
                                    unknownFieldSchema2.mo88692o(obj2, objM88509k);
                                }
                                throw th;
                            }
                        } else {
                            obj3 = obj5;
                            if (!unknownFieldSchema3.mo88694q(reader)) {
                                if (objMo88684f == null) {
                                    objMo88684f = unknownFieldSchema3.mo88684f(obj3);
                                }
                                if (!unknownFieldSchema3.m88690m(objMo88684f, reader, 0)) {
                                }
                            } else if (!reader.skipField()) {
                            }
                        }
                        obj5 = obj3;
                    } catch (Throwable th7) {
                        th = th7;
                        obj2 = obj5;
                        unknownFieldSchema2 = unknownFieldSchema3;
                        objM88509k = objMo88684f;
                        while (i3 < this.f93904l) {
                            objM88509k = m88509k(obj, this.f93902j[i3], objM88509k, unknownFieldSchema, obj);
                        }
                        if (objM88509k != null) {
                            unknownFieldSchema2.mo88692o(obj2, objM88509k);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
            objM88509k = objMo88684f;
            while (i3 < this.f93904l) {
                objM88509k = m88509k(obj, this.f93902j[i3], objM88509k, unknownFieldSchema, obj);
            }
            if (objM88509k != null) {
                unknownFieldSchema2.mo88692o(obj2, objM88509k);
            }
            throw th;
        }
        int i10 = this.f93903k;
        Object objM88509k6 = objMo88684f;
        while (i10 < this.f93904l) {
            objM88509k6 = m88509k(obj, this.f93902j[i10], objM88509k6, unknownFieldSchema, obj);
            i10++;
            obj3 = obj3;
        }
        Object obj6 = obj3;
        if (objM88509k6 != null) {
            unknownFieldSchema3.mo88692o(obj6, objM88509k6);
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m88473G(Object obj, int i3, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jM88483Q = m88483Q(m88520p0(i3));
        Object objM88726H = UnsafeUtil.m88726H(obj, jM88483Q);
        if (objM88726H == null) {
            objM88726H = this.f93909q.newMapField(obj2);
            UnsafeUtil.m88743Y(obj, jM88483Q, objM88726H);
        } else if (this.f93909q.isImmutable(objM88726H)) {
            Object objNewMapField = this.f93909q.newMapField(obj2);
            this.f93909q.mergeFrom(objNewMapField, objM88726H);
            UnsafeUtil.m88743Y(obj, jM88483Q, objNewMapField);
            objM88726H = objNewMapField;
        }
        reader.mo88059a(this.f93909q.forMutableMapData(objM88726H), this.f93909q.forMapMetadata(obj2), extensionRegistryLite);
    }

    /* JADX INFO: renamed from: H */
    private void m88474H(Object obj, Object obj2, int i3) {
        if (m88529u(obj2, i3)) {
            long jM88483Q = m88483Q(m88520p0(i3));
            Unsafe unsafe = f93892s;
            Object object = unsafe.getObject(obj2, jM88483Q);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m88482P(i3) + " is present but null: " + obj2);
            }
            Schema schemaM88519p = m88519p(i3);
            if (!m88529u(obj, i3)) {
                if (m88467A(object)) {
                    Object objNewInstance = schemaM88519p.newInstance();
                    schemaM88519p.mergeFrom(objNewInstance, object);
                    unsafe.putObject(obj, jM88483Q, objNewInstance);
                } else {
                    unsafe.putObject(obj, jM88483Q, object);
                }
                m88506i0(obj, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM88483Q);
            if (!m88467A(object2)) {
                Object objNewInstance2 = schemaM88519p.newInstance();
                schemaM88519p.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(obj, jM88483Q, objNewInstance2);
                object2 = objNewInstance2;
            }
            schemaM88519p.mergeFrom(object2, object);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m88475I(Object obj, Object obj2, int i3) {
        int iM88482P = m88482P(i3);
        if (m88469C(obj2, iM88482P, i3)) {
            long jM88483Q = m88483Q(m88520p0(i3));
            Unsafe unsafe = f93892s;
            Object object = unsafe.getObject(obj2, jM88483Q);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m88482P(i3) + " is present but null: " + obj2);
            }
            Schema schemaM88519p = m88519p(i3);
            if (!m88469C(obj, iM88482P, i3)) {
                if (m88467A(object)) {
                    Object objNewInstance = schemaM88519p.newInstance();
                    schemaM88519p.mergeFrom(objNewInstance, object);
                    unsafe.putObject(obj, jM88483Q, objNewInstance);
                } else {
                    unsafe.putObject(obj, jM88483Q, object);
                }
                m88508j0(obj, iM88482P, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM88483Q);
            if (!m88467A(object2)) {
                Object objNewInstance2 = schemaM88519p.newInstance();
                schemaM88519p.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(obj, jM88483Q, objNewInstance2);
                object2 = objNewInstance2;
            }
            schemaM88519p.mergeFrom(object2, object);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m88476J(Object obj, Object obj2, int i3) {
        int iM88520p0 = m88520p0(i3);
        long jM88483Q = m88483Q(iM88520p0);
        int iM88482P = m88482P(i3);
        switch (m88518o0(iM88520p0)) {
            case 0:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88739U(obj, jM88483Q, UnsafeUtil.m88720B(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 1:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88740V(obj, jM88483Q, UnsafeUtil.m88721C(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 2:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88742X(obj, jM88483Q, UnsafeUtil.m88724F(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 3:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88742X(obj, jM88483Q, UnsafeUtil.m88724F(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 4:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88741W(obj, jM88483Q, UnsafeUtil.m88722D(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 5:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88742X(obj, jM88483Q, UnsafeUtil.m88724F(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 6:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88741W(obj, jM88483Q, UnsafeUtil.m88722D(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 7:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88732N(obj, jM88483Q, UnsafeUtil.m88766u(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 8:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88743Y(obj, jM88483Q, UnsafeUtil.m88726H(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 9:
                m88474H(obj, obj2, i3);
                break;
            case 10:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88743Y(obj, jM88483Q, UnsafeUtil.m88726H(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 11:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88741W(obj, jM88483Q, UnsafeUtil.m88722D(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 12:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88741W(obj, jM88483Q, UnsafeUtil.m88722D(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 13:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88741W(obj, jM88483Q, UnsafeUtil.m88722D(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 14:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88742X(obj, jM88483Q, UnsafeUtil.m88724F(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 15:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88741W(obj, jM88483Q, UnsafeUtil.m88722D(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 16:
                if (m88529u(obj2, i3)) {
                    UnsafeUtil.m88742X(obj, jM88483Q, UnsafeUtil.m88724F(obj2, jM88483Q));
                    m88506i0(obj, i3);
                }
                break;
            case 17:
                m88474H(obj, obj2, i3);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f93906n.mo88438d(obj, obj2, jM88483Q);
                break;
            case 50:
                SchemaUtil.m88589F(this.f93909q, obj, obj2, jM88483Q);
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
                if (m88469C(obj2, iM88482P, i3)) {
                    UnsafeUtil.m88743Y(obj, jM88483Q, UnsafeUtil.m88726H(obj2, jM88483Q));
                    m88508j0(obj, iM88482P, i3);
                }
                break;
            case C13864o6.f102389f /* 60 */:
                m88475I(obj, obj2, i3);
                break;
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m88469C(obj2, iM88482P, i3)) {
                    UnsafeUtil.m88743Y(obj, jM88483Q, UnsafeUtil.m88726H(obj2, jM88483Q));
                    m88508j0(obj, iM88482P, i3);
                }
                break;
            case 68:
                m88475I(obj, obj2, i3);
                break;
        }
    }

    /* JADX INFO: renamed from: K */
    private Object m88477K(Object obj, int i3) {
        Schema schemaM88519p = m88519p(i3);
        long jM88483Q = m88483Q(m88520p0(i3));
        if (!m88529u(obj, i3)) {
            return schemaM88519p.newInstance();
        }
        Object object = f93892s.getObject(obj, jM88483Q);
        if (m88467A(object)) {
            return object;
        }
        Object objNewInstance = schemaM88519p.newInstance();
        if (object != null) {
            schemaM88519p.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX INFO: renamed from: L */
    private Object m88478L(Object obj, int i3, int i4) {
        Schema schemaM88519p = m88519p(i4);
        if (!m88469C(obj, i3, i4)) {
            return schemaM88519p.newInstance();
        }
        Object object = f93892s.getObject(obj, m88483Q(m88520p0(i4)));
        if (m88467A(object)) {
            return object;
        }
        Object objNewInstance = schemaM88519p.newInstance();
        if (object != null) {
            schemaM88519p.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX INFO: renamed from: M */
    static MessageSchema m88479M(Class cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? m88481O((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : m88480N((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: N */
    static MessageSchema m88480N(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int iM88345p;
        int iM88345p2;
        FieldInfo[] fieldInfoArrM88671b = structuralMessageInfo.m88671b();
        if (fieldInfoArrM88671b.length == 0) {
            iM88345p = 0;
            iM88345p2 = 0;
        } else {
            iM88345p = fieldInfoArrM88671b[0].m88345p();
            iM88345p2 = fieldInfoArrM88671b[fieldInfoArrM88671b.length - 1].m88345p();
        }
        int length = fieldInfoArrM88671b.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i3 = 0;
        int i4 = 0;
        for (FieldInfo fieldInfo : fieldInfoArrM88671b) {
            if (fieldInfo.m88351v() == FieldType.MAP) {
                i3++;
            } else if (fieldInfo.m88351v().m88389id() >= 18 && fieldInfo.m88351v().m88389id() <= 49) {
                i4++;
            }
        }
        int[] iArr2 = i3 > 0 ? new int[i3] : null;
        int[] iArr3 = i4 > 0 ? new int[i4] : null;
        int[] iArrM88670a = structuralMessageInfo.m88670a();
        if (iArrM88670a == null) {
            iArrM88670a = f93891r;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < fieldInfoArrM88671b.length) {
            FieldInfo fieldInfo2 = fieldInfoArrM88671b[i5];
            int iM88345p3 = fieldInfo2.m88345p();
            m88512l0(fieldInfo2, iArr, i6, objArr);
            if (i7 < iArrM88670a.length && iArrM88670a[i7] == iM88345p3) {
                iArrM88670a[i7] = i6;
                i7++;
            }
            if (fieldInfo2.m88351v() == FieldType.MAP) {
                iArr2[i8] = i6;
                i8++;
            } else {
                if (fieldInfo2.m88351v().m88389id() >= 18 && fieldInfo2.m88351v().m88389id() <= 49) {
                    iArr3[i9] = (int) UnsafeUtil.m88731M(fieldInfo2.m88344n());
                    i9++;
                }
                i5++;
                i6 += 3;
            }
            i5++;
            i6 += 3;
        }
        if (iArr2 == null) {
            iArr2 = f93891r;
        }
        if (iArr3 == null) {
            iArr3 = f93891r;
        }
        int[] iArr4 = new int[iArrM88670a.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM88670a, 0, iArr4, 0, iArrM88670a.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM88670a.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM88670a.length + iArr2.length, iArr3.length);
        return new MessageSchema(iArr, objArr, iM88345p, iM88345p2, structuralMessageInfo.getDefaultInstance(), structuralMessageInfo.getSyntax(), true, iArr4, iArrM88670a.length, iArrM88670a.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0248  */
    /* JADX WARN: Code duplicated, block: B:123:0x024d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0263  */
    /* JADX WARN: Code duplicated, block: B:127:0x0266  */
    /* JADX INFO: renamed from: O */
    static MessageSchema m88481O(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        int i9;
        char cCharAt;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        char cCharAt8;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int i21;
        int i22;
        int iObjectFieldOffset2;
        java.lang.reflect.Field fieldM88504h0;
        int i23;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        java.lang.reflect.Field fieldM88504h1;
        int i27;
        Object obj2;
        java.lang.reflect.Field fieldM88504h2;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        String strM88564b = rawMessageInfo.m88564b();
        int length = strM88564b.length();
        char c3 = 55296;
        if (strM88564b.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i3 = i32 + 1;
                if (strM88564b.charAt(i32) < 55296) {
                    break;
                }
                i32 = i3;
            }
        } else {
            i3 = 1;
        }
        int i33 = i3 + 1;
        int iCharAt3 = strM88564b.charAt(i3);
        if (iCharAt3 >= 55296) {
            int i34 = iCharAt3 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = strM88564b.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt3 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt3 == 0) {
            iArr = f93891r;
            i5 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i7 = 0;
            i8 = 0;
            i4 = 0;
            i6 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt4 = strM88564b.charAt(i33);
            if (iCharAt4 >= 55296) {
                int i37 = iCharAt4 & 8191;
                int i38 = 13;
                while (true) {
                    i16 = i36 + 1;
                    cCharAt8 = strM88564b.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i16;
                }
                iCharAt4 = i37 | (cCharAt8 << i38);
                i36 = i16;
            }
            int i39 = i36 + 1;
            int iCharAt5 = strM88564b.charAt(i36);
            if (iCharAt5 >= 55296) {
                int i40 = iCharAt5 & 8191;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    cCharAt7 = strM88564b.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                iCharAt5 = i40 | (cCharAt7 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            int iCharAt6 = strM88564b.charAt(i39);
            if (iCharAt6 >= 55296) {
                int i43 = iCharAt6 & 8191;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    cCharAt6 = strM88564b.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                iCharAt6 = i43 | (cCharAt6 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            int iCharAt7 = strM88564b.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    cCharAt5 = strM88564b.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                iCharAt7 = i46 | (cCharAt5 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            iCharAt = strM88564b.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    cCharAt4 = strM88564b.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            iCharAt2 = strM88564b.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    cCharAt3 = strM88564b.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                iCharAt2 = i52 | (cCharAt3 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strM88564b.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    cCharAt2 = strM88564b.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strM88564b.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    cCharAt = strM88564b.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i9;
            }
            i4 = (iCharAt4 * 2) + iCharAt5;
            i5 = iCharAt4;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i6 = iCharAt9;
            i33 = i57;
            i7 = iCharAt6;
            i8 = iCharAt7;
        }
        Unsafe unsafe = f93892s;
        Object[] objArrM88563a = rawMessageInfo.m88563a();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i60 = i6 + iCharAt2;
        int i61 = i6;
        int i62 = i60;
        int i63 = 0;
        int i64 = 0;
        while (i33 < length) {
            int i65 = i33 + 1;
            int iCharAt10 = strM88564b.charAt(i33);
            if (iCharAt10 >= c3) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i30 = i67 + 1;
                    cCharAt12 = strM88564b.charAt(i67);
                    if (cCharAt12 < c3) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i30;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i17 = i30;
            } else {
                i17 = i65;
            }
            int i69 = i17 + 1;
            int iCharAt11 = strM88564b.charAt(i17);
            if (iCharAt11 >= c3) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i29 = i71 + 1;
                    cCharAt11 = strM88564b.charAt(i71);
                    if (cCharAt11 < c3) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i29;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i18 = i29;
            } else {
                i18 = i69;
            }
            int i73 = iCharAt11 & 255;
            int i74 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int i75 = i63;
            if (i73 >= 51) {
                int i76 = i18 + 1;
                int iCharAt12 = strM88564b.charAt(i18);
                char c4 = 55296;
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = 13;
                    while (true) {
                        i28 = i76 + 1;
                        cCharAt10 = strM88564b.charAt(i76);
                        if (cCharAt10 < c4) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i78;
                        i78 += 13;
                        i76 = i28;
                        c4 = 55296;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i78);
                    i76 = i28;
                }
                int i79 = i73 - 51;
                int i80 = i76;
                if (i79 == 9 || i79 == 17) {
                    i25 = i4 + 1;
                    objArr[((i64 / 3) * 2) + 1] = objArrM88563a[i4];
                } else {
                    if (i79 == 12 && (rawMessageInfo.getSyntax().equals(ProtoSyntax.PROTO2) || (iCharAt11 & C13781a.f101803n) != 0)) {
                        i25 = i4 + 1;
                        objArr[((i64 / 3) * 2) + 1] = objArrM88563a[i4];
                    }
                    i26 = iCharAt12 * 2;
                    obj = objArrM88563a[i26];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldM88504h1 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldM88504h1 = m88504h0(cls, (String) obj);
                        objArrM88563a[i26] = fieldM88504h1;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM88504h1);
                    i27 = i26 + 1;
                    obj2 = objArrM88563a[i27];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldM88504h2 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldM88504h2 = m88504h0(cls, (String) obj2);
                        objArrM88563a[i27] = fieldM88504h2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM88504h2);
                    i20 = i8;
                    i19 = i4;
                    i21 = i80;
                    strM88564b = strM88564b;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i22 = 0;
                }
                i4 = i25;
                i26 = iCharAt12 * 2;
                obj = objArrM88563a[i26];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldM88504h1 = (java.lang.reflect.Field) obj;
                } else {
                    fieldM88504h1 = m88504h0(cls, (String) obj);
                    objArrM88563a[i26] = fieldM88504h1;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM88504h1);
                i27 = i26 + 1;
                obj2 = objArrM88563a[i27];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldM88504h2 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldM88504h2 = m88504h0(cls, (String) obj2);
                    objArrM88563a[i27] = fieldM88504h2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM88504h2);
                i20 = i8;
                i19 = i4;
                i21 = i80;
                strM88564b = strM88564b;
                iObjectFieldOffset = iObjectFieldOffset4;
                i22 = 0;
            } else {
                i19 = i4 + 1;
                java.lang.reflect.Field fieldM88504h3 = m88504h0(cls, (String) objArrM88563a[i4]);
                if (i73 == 9 || i73 == 17) {
                    i20 = i8;
                    objArr[((i64 / 3) * 2) + 1] = fieldM88504h3.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i20 = i8;
                        i24 = i4 + 2;
                        objArr[((i64 / 3) * 2) + 1] = objArrM88563a[i19];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i20 = i8;
                        if (rawMessageInfo.getSyntax() == ProtoSyntax.PROTO2 || (iCharAt11 & C13781a.f101803n) != 0) {
                            i24 = i4 + 2;
                            objArr[((i64 / 3) * 2) + 1] = objArrM88563a[i19];
                        }
                    } else {
                        if (i73 == 50) {
                            int i81 = i61 + 1;
                            iArr[i61] = i64;
                            int i82 = (i64 / 3) * 2;
                            int i83 = i4 + 2;
                            objArr[i82] = objArrM88563a[i19];
                            if ((iCharAt11 & C13781a.f101803n) != 0) {
                                i19 = i4 + 3;
                                objArr[i82 + 1] = objArrM88563a[i83];
                                i61 = i81;
                            } else {
                                i61 = i81;
                                i19 = i83;
                            }
                        }
                        i20 = i8;
                    }
                    i19 = i24;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM88504h3);
                if ((iCharAt11 & 4096) == 0 || i73 > 17) {
                    iObjectFieldOffset = 1048575;
                    i21 = i18;
                    i22 = 0;
                } else {
                    i21 = i18 + 1;
                    int iCharAt13 = strM88564b.charAt(i18);
                    if (iCharAt13 >= 55296) {
                        int i84 = iCharAt13 & 8191;
                        int i85 = 13;
                        while (true) {
                            i23 = i21 + 1;
                            cCharAt9 = strM88564b.charAt(i21);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i84 |= (cCharAt9 & 8191) << i85;
                            i85 += 13;
                            i21 = i23;
                        }
                        iCharAt13 = i84 | (cCharAt9 << i85);
                        i21 = i23;
                    }
                    int i86 = (i5 * 2) + (iCharAt13 / 32);
                    Object obj3 = objArrM88563a[i86];
                    if (obj3 instanceof java.lang.reflect.Field) {
                        fieldM88504h0 = (java.lang.reflect.Field) obj3;
                    } else {
                        fieldM88504h0 = m88504h0(cls, (String) obj3);
                        objArrM88563a[i86] = fieldM88504h0;
                    }
                    i22 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM88504h0);
                }
                if (i73 >= 18 && i73 <= 49) {
                    iArr[i62] = iObjectFieldOffset5;
                    i62++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset5;
            }
            int i87 = i64 + 1;
            iArr2[i64] = iCharAt10;
            int i88 = i64 + 2;
            int i89 = i5;
            iArr2[i87] = iObjectFieldOffset2 | (i73 << 20) | ((iCharAt11 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | ((iCharAt11 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | ((iCharAt11 & C13781a.f101803n) != 0 ? Integer.MIN_VALUE : 0);
            i64 += 3;
            iArr2[i88] = iObjectFieldOffset | (i22 << 20);
            i33 = i21;
            strM88564b = strM88564b;
            i4 = i19;
            length = i74;
            i8 = i20;
            i63 = i75;
            i5 = i89;
            i7 = i7;
            c3 = 55296;
        }
        return new MessageSchema(iArr2, objArr, i7, i8, rawMessageInfo.getDefaultInstance(), rawMessageInfo.getSyntax(), false, iArr, i6, i60, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: P */
    private int m88482P(int i3) {
        return this.f93893a[i3];
    }

    /* JADX INFO: renamed from: Q */
    private static long m88483Q(int i3) {
        return i3 & 1048575;
    }

    /* JADX INFO: renamed from: R */
    private static boolean m88484R(Object obj, long j3) {
        return ((Boolean) UnsafeUtil.m88726H(obj, j3)).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    private static double m88485S(Object obj, long j3) {
        return ((Double) UnsafeUtil.m88726H(obj, j3)).doubleValue();
    }

    /* JADX INFO: renamed from: T */
    private static float m88486T(Object obj, long j3) {
        return ((Float) UnsafeUtil.m88726H(obj, j3)).floatValue();
    }

    /* JADX INFO: renamed from: U */
    private static int m88487U(Object obj, long j3) {
        return ((Integer) UnsafeUtil.m88726H(obj, j3)).intValue();
    }

    /* JADX INFO: renamed from: V */
    private static long m88488V(Object obj, long j3) {
        return ((Long) UnsafeUtil.m88726H(obj, j3)).longValue();
    }

    /* JADX INFO: renamed from: W */
    private int m88489W(Object obj, byte[] bArr, int i3, int i4, int i5, long j3, ArrayDecoders.Registers registers) {
        Unsafe unsafe = f93892s;
        Object objM88517o = m88517o(i5);
        Object object = unsafe.getObject(obj, j3);
        if (this.f93909q.isImmutable(object)) {
            Object objNewMapField = this.f93909q.newMapField(objM88517o);
            this.f93909q.mergeFrom(objNewMapField, object);
            unsafe.putObject(obj, j3, objNewMapField);
            object = objNewMapField;
        }
        return m88501g(bArr, i3, i4, this.f93909q.forMapMetadata(objM88517o), this.f93909q.forMutableMapData(object), registers);
    }

    /* JADX INFO: renamed from: Y */
    private int m88490Y(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        Unsafe unsafe = f93892s;
        long j4 = this.f93893a[i10 + 2] & 1048575;
        switch (i9) {
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Double.valueOf(ArrayDecoders.m88017e(bArr, i3)));
                int i11 = i3 + 8;
                unsafe.putInt(obj, j4, i6);
                return i11;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Float.valueOf(ArrayDecoders.m88025m(bArr, i3)));
                int i12 = i3 + 4;
                unsafe.putInt(obj, j4, i6);
                return i12;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                if (i7 != 0) {
                    return i3;
                }
                int iM88008M = ArrayDecoders.m88008M(bArr, i3, registers);
                unsafe.putObject(obj, j3, Long.valueOf(registers.f93651b));
                unsafe.putInt(obj, j4, i6);
                return iM88008M;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                if (i7 != 0) {
                    return i3;
                }
                int iM88005J = ArrayDecoders.m88005J(bArr, i3, registers);
                unsafe.putObject(obj, j3, Integer.valueOf(registers.f93650a));
                unsafe.putInt(obj, j4, i6);
                return iM88005J;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Long.valueOf(ArrayDecoders.m88023k(bArr, i3)));
                int i13 = i3 + 8;
                unsafe.putInt(obj, j4, i6);
                return i13;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 64:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Integer.valueOf(ArrayDecoders.m88021i(bArr, i3)));
                int i14 = i3 + 4;
                unsafe.putInt(obj, j4, i6);
                return i14;
            case 58:
                if (i7 != 0) {
                    return i3;
                }
                int iM88008M2 = ArrayDecoders.m88008M(bArr, i3, registers);
                unsafe.putObject(obj, j3, Boolean.valueOf(registers.f93651b != 0));
                unsafe.putInt(obj, j4, i6);
                return iM88008M2;
            case 59:
                if (i7 != 2) {
                    return i3;
                }
                int iM88005J2 = ArrayDecoders.m88005J(bArr, i3, registers);
                int i15 = registers.f93650a;
                if (i15 == 0) {
                    unsafe.putObject(obj, j3, "");
                } else {
                    if ((i8 & DriveFile.MODE_WRITE_ONLY) != 0 && !Utf8.m88817u(bArr, iM88005J2, iM88005J2 + i15)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j3, new String(bArr, iM88005J2, i15, Internal.UTF_8));
                    iM88005J2 += i15;
                }
                unsafe.putInt(obj, j4, i6);
                return iM88005J2;
            case C13864o6.f102389f /* 60 */:
                if (i7 != 2) {
                    return i3;
                }
                Object objM88478L = m88478L(obj, i6, i10);
                int iM88011P = ArrayDecoders.m88011P(objM88478L, m88519p(i10), bArr, i3, i4, registers);
                m88516n0(obj, i6, i10, objM88478L);
                return iM88011P;
            case 61:
                if (i7 != 2) {
                    return i3;
                }
                int iM88015c = ArrayDecoders.m88015c(bArr, i3, registers);
                unsafe.putObject(obj, j3, registers.f93652c);
                unsafe.putInt(obj, j4, i6);
                return iM88015c;
            case 63:
                if (i7 != 0) {
                    return i3;
                }
                int iM88005J3 = ArrayDecoders.m88005J(bArr, i3, registers);
                int i16 = registers.f93650a;
                Internal.EnumVerifier enumVerifierM88515n = m88515n(i10);
                if (enumVerifierM88515n == null || enumVerifierM88515n.isInRange(i16)) {
                    unsafe.putObject(obj, j3, Integer.valueOf(i16));
                    unsafe.putInt(obj, j4, i6);
                } else {
                    m88521q(obj).storeField(i5, Long.valueOf(i16));
                }
                return iM88005J3;
            case 66:
                if (i7 != 0) {
                    return i3;
                }
                int iM88005J4 = ArrayDecoders.m88005J(bArr, i3, registers);
                unsafe.putObject(obj, j3, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.f93650a)));
                unsafe.putInt(obj, j4, i6);
                return iM88005J4;
            case 67:
                if (i7 != 0) {
                    return i3;
                }
                int iM88008M3 = ArrayDecoders.m88008M(bArr, i3, registers);
                unsafe.putObject(obj, j3, Long.valueOf(CodedInputStream.decodeZigZag64(registers.f93651b)));
                unsafe.putInt(obj, j4, i6);
                return iM88008M3;
            case 68:
                if (i7 != 3) {
                    return i3;
                }
                Object objM88478L2 = m88478L(obj, i6, i10);
                int iM88010O = ArrayDecoders.m88010O(objM88478L2, m88519p(i10), bArr, i3, i4, (i5 & (-8)) | 4, registers);
                m88516n0(obj, i6, i10, objM88478L2);
                return iM88010O;
            default:
                return i3;
        }
    }

    /* JADX INFO: renamed from: Z */
    private int m88491Z(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, long j3, int i9, long j4, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iM88006K;
        Unsafe unsafe = f93892s;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(obj, j4);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j4, protobufListMutableCopyWithCapacity2);
        }
        switch (i9) {
            case 18:
            case C24020c9.f164483J /* 35 */:
                if (i7 == 2) {
                    return ArrayDecoders.m88032t(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 1 ? ArrayDecoders.m88018f(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 19:
            case 36:
                if (i7 == 2) {
                    return ArrayDecoders.m88035w(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 5 ? ArrayDecoders.m88026n(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 20:
            case 21:
            case 37:
            case C24020c9.f164484K /* 38 */:
                if (i7 == 2) {
                    return ArrayDecoders.m87996A(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.m88009N(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 22:
            case 29:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 43:
                if (i7 == 2) {
                    return ArrayDecoders.m88038z(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.m88006K(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i7 == 2) {
                    return ArrayDecoders.m88034v(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 1 ? ArrayDecoders.m88024l(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 24:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 41:
            case 45:
                if (i7 == 2) {
                    return ArrayDecoders.m88033u(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 5 ? ArrayDecoders.m88022j(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 25:
            case 42:
                if (i7 == 2) {
                    return ArrayDecoders.m88031s(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.m88014b(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 26:
                if (i7 == 2) {
                    return (j3 & 536870912) == 0 ? ArrayDecoders.m88000E(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : ArrayDecoders.m88001F(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers);
                }
                return i3;
            case 27:
                return i7 == 2 ? ArrayDecoders.m88030r(m88519p(i8), i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return i7 == 2 ? ArrayDecoders.m88016d(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 30:
            case 44:
                if (i7 == 2) {
                    iM88006K = ArrayDecoders.m88038z(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                } else {
                    if (i7 != 0) {
                        return i3;
                    }
                    iM88006K = ArrayDecoders.m88006K(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers);
                }
                SchemaUtil.m88584A(obj, i6, protobufListMutableCopyWithCapacity2, m88515n(i8), null, this.f93907o);
                return iM88006K;
            case 33:
            case 47:
                if (i7 == 2) {
                    return ArrayDecoders.m88036x(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.m87997B(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 48:
                if (i7 == 2) {
                    return ArrayDecoders.m88037y(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.m87998C(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 49:
                return i7 == 3 ? ArrayDecoders.m88028p(m88519p(i8), i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            default:
                return i3;
        }
    }

    /* JADX INFO: renamed from: a0 */
    private int m88492a0(int i3) {
        if (i3 < this.f93895c || i3 > this.f93896d) {
            return -1;
        }
        return m88510k0(i3, 0);
    }

    /* JADX INFO: renamed from: b0 */
    private int m88493b0(int i3, int i4) {
        if (i3 < this.f93895c || i3 > this.f93896d) {
            return -1;
        }
        return m88510k0(i3, i4);
    }

    /* JADX INFO: renamed from: c0 */
    private int m88494c0(int i3) {
        return this.f93893a[i3 + 2];
    }

    /* JADX INFO: renamed from: d */
    private boolean m88495d(Object obj, Object obj2, int i3) {
        return m88529u(obj, i3) == m88529u(obj2, i3);
    }

    /* JADX INFO: renamed from: d0 */
    private void m88496d0(Object obj, long j3, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo88062d(this.f93906n.mo88439e(obj, j3), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m88497e(Object obj, long j3) {
        return UnsafeUtil.m88766u(obj, j3);
    }

    /* JADX INFO: renamed from: e0 */
    private void m88498e0(Object obj, int i3, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo88063e(this.f93906n.mo88439e(obj, m88483Q(i3)), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: f */
    private static void m88499f(Object obj) {
        if (m88467A(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: f0 */
    private void m88500f0(Object obj, int i3, Reader reader) {
        if (m88527t(i3)) {
            UnsafeUtil.m88743Y(obj, m88483Q(i3), reader.readStringRequireUtf8());
        } else if (this.f93899g) {
            UnsafeUtil.m88743Y(obj, m88483Q(i3), reader.readString());
        } else {
            UnsafeUtil.m88743Y(obj, m88483Q(i3), reader.readBytes());
        }
    }

    /* JADX INFO: renamed from: g */
    private int m88501g(byte[] bArr, int i3, int i4, MapEntryLite.Metadata metadata, Map map, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iM88004I;
        int iM88005J = ArrayDecoders.m88005J(bArr, i3, registers);
        int i5 = registers.f93650a;
        if (i5 < 0 || i5 > i4 - iM88005J) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i6 = iM88005J + i5;
        Object obj = metadata.f93885b;
        Object obj2 = metadata.f93887d;
        while (iM88005J < i6) {
            int i7 = iM88005J + 1;
            int i8 = bArr[iM88005J];
            if (i8 < 0) {
                iM88004I = ArrayDecoders.m88004I(i8, bArr, i7, registers);
                i8 = registers.f93650a;
            } else {
                iM88004I = i7;
            }
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i9 != 1) {
                if (i9 == 2 && i10 == metadata.f93886c.getWireType()) {
                    iM88005J = m88503h(bArr, iM88004I, i4, metadata.f93886c, metadata.f93887d.getClass(), registers);
                    obj2 = registers.f93652c;
                } else {
                    iM88005J = ArrayDecoders.m88012Q(i8, bArr, iM88004I, i4, registers);
                }
            } else if (i10 == metadata.f93884a.getWireType()) {
                iM88005J = m88503h(bArr, iM88004I, i4, metadata.f93884a, null, registers);
                obj = registers.f93652c;
            } else {
                iM88005J = ArrayDecoders.m88012Q(i8, bArr, iM88004I, i4, registers);
            }
        }
        if (iM88005J != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i6;
    }

    /* JADX INFO: renamed from: g0 */
    private void m88502g0(Object obj, int i3, Reader reader) {
        if (m88527t(i3)) {
            reader.readStringListRequireUtf8(this.f93906n.mo88439e(obj, m88483Q(i3)));
        } else {
            reader.readStringList(this.f93906n.mo88439e(obj, m88483Q(i3)));
        }
    }

    /* JADX INFO: renamed from: h */
    private int m88503h(byte[] bArr, int i3, int i4, WireFormat.FieldType fieldType, Class cls, ArrayDecoders.Registers registers) {
        switch (C124381.f93910a[fieldType.ordinal()]) {
            case 1:
                int iM88008M = ArrayDecoders.m88008M(bArr, i3, registers);
                registers.f93652c = Boolean.valueOf(registers.f93651b != 0);
                return iM88008M;
            case 2:
                return ArrayDecoders.m88015c(bArr, i3, registers);
            case 3:
                registers.f93652c = Double.valueOf(ArrayDecoders.m88017e(bArr, i3));
                return i3 + 8;
            case 4:
            case 5:
                registers.f93652c = Integer.valueOf(ArrayDecoders.m88021i(bArr, i3));
                return i3 + 4;
            case 6:
            case 7:
                registers.f93652c = Long.valueOf(ArrayDecoders.m88023k(bArr, i3));
                return i3 + 8;
            case 8:
                registers.f93652c = Float.valueOf(ArrayDecoders.m88025m(bArr, i3));
                return i3 + 4;
            case 9:
            case 10:
            case 11:
                int iM88005J = ArrayDecoders.m88005J(bArr, i3, registers);
                registers.f93652c = Integer.valueOf(registers.f93650a);
                return iM88005J;
            case 12:
            case 13:
                int iM88008M2 = ArrayDecoders.m88008M(bArr, i3, registers);
                registers.f93652c = Long.valueOf(registers.f93651b);
                return iM88008M2;
            case 14:
                return ArrayDecoders.m88029q(Protobuf.m88553a().m88555c(cls), bArr, i3, i4, registers);
            case 15:
                int iM88005J2 = ArrayDecoders.m88005J(bArr, i3, registers);
                registers.f93652c = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.f93650a));
                return iM88005J2;
            case 16:
                int iM88008M3 = ArrayDecoders.m88008M(bArr, i3, registers);
                registers.f93652c = Long.valueOf(CodedInputStream.decodeZigZag64(registers.f93651b));
                return iM88008M3;
            case 17:
                return ArrayDecoders.m88002G(bArr, i3, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: h0 */
    private static java.lang.reflect.Field m88504h0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: i */
    private static double m88505i(Object obj, long j3) {
        return UnsafeUtil.m88720B(obj, j3);
    }

    /* JADX INFO: renamed from: i0 */
    private void m88506i0(Object obj, int i3) {
        int iM88494c0 = m88494c0(i3);
        long j3 = 1048575 & iM88494c0;
        if (j3 == 1048575) {
            return;
        }
        UnsafeUtil.m88741W(obj, j3, (1 << (iM88494c0 >>> 20)) | UnsafeUtil.m88722D(obj, j3));
    }

    /* JADX INFO: renamed from: j */
    private boolean m88507j(Object obj, Object obj2, int i3) {
        int iM88520p0 = m88520p0(i3);
        long jM88483Q = m88483Q(iM88520p0);
        switch (m88518o0(iM88520p0)) {
            case 0:
                return m88495d(obj, obj2, i3) && Double.doubleToLongBits(UnsafeUtil.m88720B(obj, jM88483Q)) == Double.doubleToLongBits(UnsafeUtil.m88720B(obj2, jM88483Q));
            case 1:
                return m88495d(obj, obj2, i3) && Float.floatToIntBits(UnsafeUtil.m88721C(obj, jM88483Q)) == Float.floatToIntBits(UnsafeUtil.m88721C(obj2, jM88483Q));
            case 2:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88724F(obj, jM88483Q) == UnsafeUtil.m88724F(obj2, jM88483Q);
            case 3:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88724F(obj, jM88483Q) == UnsafeUtil.m88724F(obj2, jM88483Q);
            case 4:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88722D(obj, jM88483Q) == UnsafeUtil.m88722D(obj2, jM88483Q);
            case 5:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88724F(obj, jM88483Q) == UnsafeUtil.m88724F(obj2, jM88483Q);
            case 6:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88722D(obj, jM88483Q) == UnsafeUtil.m88722D(obj2, jM88483Q);
            case 7:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88766u(obj, jM88483Q) == UnsafeUtil.m88766u(obj2, jM88483Q);
            case 8:
                return m88495d(obj, obj2, i3) && SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            case 9:
                return m88495d(obj, obj2, i3) && SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            case 10:
                return m88495d(obj, obj2, i3) && SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            case 11:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88722D(obj, jM88483Q) == UnsafeUtil.m88722D(obj2, jM88483Q);
            case 12:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88722D(obj, jM88483Q) == UnsafeUtil.m88722D(obj2, jM88483Q);
            case 13:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88722D(obj, jM88483Q) == UnsafeUtil.m88722D(obj2, jM88483Q);
            case 14:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88724F(obj, jM88483Q) == UnsafeUtil.m88724F(obj2, jM88483Q);
            case 15:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88722D(obj, jM88483Q) == UnsafeUtil.m88722D(obj2, jM88483Q);
            case 16:
                return m88495d(obj, obj2, i3) && UnsafeUtil.m88724F(obj, jM88483Q) == UnsafeUtil.m88724F(obj2, jM88483Q);
            case 17:
                return m88495d(obj, obj2, i3) && SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            case 50:
                return SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 68:
                return m88468B(obj, obj2, i3) && SchemaUtil.m88592I(UnsafeUtil.m88726H(obj, jM88483Q), UnsafeUtil.m88726H(obj2, jM88483Q));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m88508j0(Object obj, int i3, int i4) {
        UnsafeUtil.m88741W(obj, m88494c0(i4) & 1048575, i3);
    }

    /* JADX INFO: renamed from: k */
    private Object m88509k(Object obj, int i3, Object obj2, UnknownFieldSchema unknownFieldSchema, Object obj3) {
        Internal.EnumVerifier enumVerifierM88515n;
        int iM88482P = m88482P(i3);
        Object objM88726H = UnsafeUtil.m88726H(obj, m88483Q(m88520p0(i3)));
        return (objM88726H == null || (enumVerifierM88515n = m88515n(i3)) == null) ? obj2 : m88511l(i3, iM88482P, this.f93909q.forMutableMapData(objM88726H), enumVerifierM88515n, obj2, unknownFieldSchema, obj3);
    }

    /* JADX INFO: renamed from: k0 */
    private int m88510k0(int i3, int i4) {
        int length = (this.f93893a.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int iM88482P = m88482P(i6);
            if (i3 == iM88482P) {
                return i6;
            }
            if (i3 < iM88482P) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private Object m88511l(int i3, int i4, Map map, Internal.EnumVerifier enumVerifier, Object obj, UnknownFieldSchema unknownFieldSchema, Object obj2) {
        MapEntryLite.Metadata metadataForMapMetadata = this.f93909q.forMapMetadata(m88517o(i3));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!enumVerifier.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = unknownFieldSchema.mo88684f(obj2);
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadataForMapMetadata, entry.getKey(), entry.getValue()));
                try {
                    MapEntryLite.writeTo(codedBuilderNewCodedBuilder.m88222b(), metadataForMapMetadata, entry.getKey(), entry.getValue());
                    unknownFieldSchema.mo88682d(obj, i4, codedBuilderNewCodedBuilder.m88221a());
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l0 */
    private static void m88512l0(FieldInfo fieldInfo, int[] iArr, int i3, Object[] objArr) {
        int iM88731M;
        int iM88389id;
        long jM88731M;
        int iM88731M2;
        int iNumberOfTrailingZeros;
        int i4;
        Class clsM88347r;
        int i5;
        OneofInfo oneofInfoM88348s = fieldInfo.m88348s();
        if (oneofInfoM88348s == null) {
            FieldType fieldTypeM88351v = fieldInfo.m88351v();
            iM88731M = (int) UnsafeUtil.m88731M(fieldInfo.m88344n());
            iM88389id = fieldTypeM88351v.m88389id();
            if (fieldTypeM88351v.isList() || fieldTypeM88351v.isMap()) {
                if (fieldInfo.m88342l() == null) {
                    iM88731M2 = 0;
                } else {
                    jM88731M = UnsafeUtil.m88731M(fieldInfo.m88342l());
                }
                iNumberOfTrailingZeros = 0;
            } else {
                java.lang.reflect.Field fieldM88349t = fieldInfo.m88349t();
                iM88731M2 = fieldM88349t == null ? 1048575 : (int) UnsafeUtil.m88731M(fieldM88349t);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.m88350u());
            }
            iArr[i3] = fieldInfo.m88345p();
            int i6 = i3 + 1;
            if (fieldInfo.m88352w()) {
                i4 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i4 = 0;
            }
            iArr[i6] = (fieldInfo.m88353y() ? DriveFile.MODE_READ_ONLY : 0) | i4 | (iM88389id << 20) | iM88731M;
            iArr[i3 + 2] = iM88731M2 | (iNumberOfTrailingZeros << 20);
            clsM88347r = fieldInfo.m88347r();
            if (fieldInfo.m88346q() != null) {
                if (clsM88347r != null) {
                    objArr[((i3 / 3) * 2) + 1] = clsM88347r;
                    return;
                } else {
                    if (fieldInfo.m88343m() != null) {
                        objArr[((i3 / 3) * 2) + 1] = fieldInfo.m88343m();
                        return;
                    }
                    return;
                }
            }
            i5 = (i3 / 3) * 2;
            objArr[i5] = fieldInfo.m88346q();
            if (clsM88347r != null) {
                objArr[i5 + 1] = clsM88347r;
            } else if (fieldInfo.m88343m() != null) {
                objArr[i5 + 1] = fieldInfo.m88343m();
            }
        }
        iM88389id = fieldInfo.m88351v().m88389id() + 51;
        iM88731M = (int) UnsafeUtil.m88731M(oneofInfoM88348s.m88552b());
        jM88731M = UnsafeUtil.m88731M(oneofInfoM88348s.m88551a());
        iM88731M2 = (int) jM88731M;
        iNumberOfTrailingZeros = 0;
        iArr[i3] = fieldInfo.m88345p();
        int i7 = i3 + 1;
        if (fieldInfo.m88352w()) {
            i4 = DriveFile.MODE_WRITE_ONLY;
        } else {
            i4 = 0;
        }
        iArr[i7] = (fieldInfo.m88353y() ? DriveFile.MODE_READ_ONLY : 0) | i4 | (iM88389id << 20) | iM88731M;
        iArr[i3 + 2] = iM88731M2 | (iNumberOfTrailingZeros << 20);
        clsM88347r = fieldInfo.m88347r();
        if (fieldInfo.m88346q() != null) {
            if (clsM88347r != null) {
                objArr[((i3 / 3) * 2) + 1] = clsM88347r;
                return;
            } else {
                if (fieldInfo.m88343m() != null) {
                    objArr[((i3 / 3) * 2) + 1] = fieldInfo.m88343m();
                    return;
                }
                return;
            }
        }
        i5 = (i3 / 3) * 2;
        objArr[i5] = fieldInfo.m88346q();
        if (clsM88347r != null) {
            objArr[i5 + 1] = clsM88347r;
        } else if (fieldInfo.m88343m() != null) {
            objArr[i5 + 1] = fieldInfo.m88343m();
        }
    }

    /* JADX INFO: renamed from: m */
    private static float m88513m(Object obj, long j3) {
        return UnsafeUtil.m88721C(obj, j3);
    }

    /* JADX INFO: renamed from: m0 */
    private void m88514m0(Object obj, int i3, Object obj2) {
        f93892s.putObject(obj, m88483Q(m88520p0(i3)), obj2);
        m88506i0(obj, i3);
    }

    /* JADX INFO: renamed from: n */
    private Internal.EnumVerifier m88515n(int i3) {
        return (Internal.EnumVerifier) this.f93894b[((i3 / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: n0 */
    private void m88516n0(Object obj, int i3, int i4, Object obj2) {
        f93892s.putObject(obj, m88483Q(m88520p0(i4)), obj2);
        m88508j0(obj, i3, i4);
    }

    /* JADX INFO: renamed from: o */
    private Object m88517o(int i3) {
        return this.f93894b[(i3 / 3) * 2];
    }

    /* JADX INFO: renamed from: o0 */
    private static int m88518o0(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: p */
    private Schema m88519p(int i3) {
        int i4 = (i3 / 3) * 2;
        Schema schema = (Schema) this.f93894b[i4];
        if (schema != null) {
            return schema;
        }
        Schema schemaM88555c = Protobuf.m88553a().m88555c((Class) this.f93894b[i4 + 1]);
        this.f93894b[i4] = schemaM88555c;
        return schemaM88555c;
    }

    /* JADX INFO: renamed from: p0 */
    private int m88520p0(int i3) {
        return this.f93893a[i3 + 1];
    }

    /* JADX INFO: renamed from: q */
    static UnknownFieldSetLite m88521q(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: q0 */
    private void m88522q0(Object obj, Writer writer) {
        Map.Entry entry;
        Iterator it;
        int i3;
        Map.Entry entry2;
        int i4;
        int i5;
        Map.Entry entry3;
        if (this.f93898f) {
            FieldSet fieldSetMo88318c = this.f93908p.mo88318c(obj);
            if (fieldSetMo88318c.m88383r()) {
                entry = null;
                it = null;
            } else {
                Iterator itM88386x = fieldSetMo88318c.m88386x();
                entry = (Map.Entry) itM88386x.next();
                it = itM88386x;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = this.f93893a.length;
        Unsafe unsafe = f93892s;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i9 < length) {
            int iM88520p0 = m88520p0(i9);
            int iM88482P = m88482P(i9);
            int iM88518o0 = m88518o0(iM88520p0);
            if (iM88518o0 <= 17) {
                int i10 = this.f93893a[i9 + 2];
                int i11 = i10 & i6;
                if (i11 != i7) {
                    i8 = i11 == i6 ? 0 : unsafe.getInt(obj, i11);
                    i7 = i11;
                } else {
                    entry = entry;
                }
                int i12 = 1 << (i10 >>> 20);
                i3 = i7;
                i4 = i12;
                entry2 = entry;
            } else {
                i3 = i7;
                entry2 = entry;
                i4 = 0;
            }
            int i13 = i8;
            while (entry2 != null && this.f93908p.mo88316a(entry2) <= iM88482P) {
                this.f93908p.mo88325j(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jM88483Q = m88483Q(iM88520p0);
            switch (iM88518o0) {
                case 0:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeDouble(iM88482P, m88505i(obj, jM88483Q));
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 1:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeFloat(iM88482P, m88513m(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 2:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeInt64(iM88482P, unsafe.getLong(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 3:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeUInt64(iM88482P, unsafe.getLong(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 4:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeInt32(iM88482P, unsafe.getInt(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 5:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeFixed64(iM88482P, unsafe.getLong(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 6:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeFixed32(iM88482P, unsafe.getInt(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 7:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeBool(iM88482P, m88497e(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 8:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        m88528t0(iM88482P, unsafe.getObject(obj, jM88483Q), writer);
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 9:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.mo88132e(iM88482P, unsafe.getObject(obj, jM88483Q), m88519p(i9));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 10:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeBytes(iM88482P, (ByteString) unsafe.getObject(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 11:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeUInt32(iM88482P, unsafe.getInt(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 12:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeEnum(iM88482P, unsafe.getInt(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 13:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeSFixed32(iM88482P, unsafe.getInt(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 14:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeSFixed64(iM88482P, unsafe.getLong(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 15:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeSInt32(iM88482P, unsafe.getInt(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 16:
                    i5 = length;
                    entry3 = entry2;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.writeSInt64(iM88482P, unsafe.getLong(obj, jM88483Q));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 17:
                    entry3 = entry2;
                    i5 = length;
                    if (m88531v(obj, i9, i3, i13, i4)) {
                        writer.mo88131c(iM88482P, unsafe.getObject(obj, jM88483Q), m88519p(i9));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = i3;
                    entry = entry3;
                    i8 = i13;
                    length = i5;
                    i6 = 1048575;
                    break;
                case 18:
                    SchemaUtil.m88598O(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 19:
                    SchemaUtil.m88602S(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 20:
                    SchemaUtil.m88605V(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 21:
                    SchemaUtil.m88617d0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 22:
                    SchemaUtil.m88604U(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 23:
                    SchemaUtil.m88601R(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 24:
                    SchemaUtil.m88600Q(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 25:
                    SchemaUtil.m88596M(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 26:
                    SchemaUtil.m88613b0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer);
                    break;
                case 27:
                    SchemaUtil.m88606W(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, m88519p(i9));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.m88597N(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer);
                    break;
                case 29:
                    SchemaUtil.m88615c0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 30:
                    SchemaUtil.m88599P(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.m88607X(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 32:
                    SchemaUtil.m88608Y(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case 33:
                    SchemaUtil.m88609Z(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.m88611a0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.m88598O(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 36:
                    SchemaUtil.m88602S(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 37:
                    SchemaUtil.m88605V(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.m88617d0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.m88604U(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 40:
                    SchemaUtil.m88601R(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 41:
                    SchemaUtil.m88600Q(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 42:
                    SchemaUtil.m88596M(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 43:
                    SchemaUtil.m88615c0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 44:
                    SchemaUtil.m88599P(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 45:
                    SchemaUtil.m88607X(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 46:
                    SchemaUtil.m88608Y(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 47:
                    SchemaUtil.m88609Z(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 48:
                    SchemaUtil.m88611a0(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, true);
                    break;
                case 49:
                    SchemaUtil.m88603T(m88482P(i9), (List) unsafe.getObject(obj, jM88483Q), writer, m88519p(i9));
                    break;
                case 50:
                    m88526s0(writer, iM88482P, unsafe.getObject(obj, jM88483Q), i9);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeDouble(iM88482P, m88485S(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeFloat(iM88482P, m88486T(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeInt64(iM88482P, m88488V(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeUInt64(iM88482P, m88488V(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeInt32(iM88482P, m88487U(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeFixed64(iM88482P, m88488V(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeFixed32(iM88482P, m88487U(obj, jM88483Q));
                    }
                    break;
                case 58:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeBool(iM88482P, m88484R(obj, jM88483Q));
                    }
                    break;
                case 59:
                    if (m88469C(obj, iM88482P, i9)) {
                        m88528t0(iM88482P, unsafe.getObject(obj, jM88483Q), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.mo88132e(iM88482P, unsafe.getObject(obj, jM88483Q), m88519p(i9));
                    }
                    break;
                case 61:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeBytes(iM88482P, (ByteString) unsafe.getObject(obj, jM88483Q));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeUInt32(iM88482P, m88487U(obj, jM88483Q));
                    }
                    break;
                case 63:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeEnum(iM88482P, m88487U(obj, jM88483Q));
                    }
                    break;
                case 64:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeSFixed32(iM88482P, m88487U(obj, jM88483Q));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeSFixed64(iM88482P, m88488V(obj, jM88483Q));
                    }
                    break;
                case 66:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeSInt32(iM88482P, m88487U(obj, jM88483Q));
                    }
                    break;
                case 67:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.writeSInt64(iM88482P, m88488V(obj, jM88483Q));
                    }
                    break;
                case 68:
                    if (m88469C(obj, iM88482P, i9)) {
                        writer.mo88131c(iM88482P, unsafe.getObject(obj, jM88483Q), m88519p(i9));
                    }
                    break;
            }
            i5 = length;
            entry3 = entry2;
            i9 += 3;
            i7 = i3;
            entry = entry3;
            i8 = i13;
            length = i5;
            i6 = 1048575;
        }
        while (entry != null) {
            this.f93908p.mo88325j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        m88530u0(this.f93907o, obj, writer);
    }

    /* JADX INFO: renamed from: r */
    private int m88523r(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.mo88686h(unknownFieldSchema.mo88685g(obj));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: r0 */
    private void m88524r0(Object obj, Writer writer) {
        Iterator itM88376h;
        Map.Entry entry;
        m88530u0(this.f93907o, obj, writer);
        if (this.f93898f) {
            FieldSet fieldSetMo88318c = this.f93908p.mo88318c(obj);
            if (fieldSetMo88318c.m88383r()) {
                itM88376h = null;
                entry = null;
            } else {
                itM88376h = fieldSetMo88318c.m88376h();
                entry = (Map.Entry) itM88376h.next();
            }
        } else {
            itM88376h = null;
            entry = null;
        }
        for (int length = this.f93893a.length - 3; length >= 0; length -= 3) {
            int iM88520p0 = m88520p0(length);
            int iM88482P = m88482P(length);
            while (entry != null && this.f93908p.mo88316a(entry) > iM88482P) {
                this.f93908p.mo88325j(writer, entry);
                entry = itM88376h.hasNext() ? (Map.Entry) itM88376h.next() : null;
            }
            switch (m88518o0(iM88520p0)) {
                case 0:
                    if (m88529u(obj, length)) {
                        writer.writeDouble(iM88482P, m88505i(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 1:
                    if (m88529u(obj, length)) {
                        writer.writeFloat(iM88482P, m88513m(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 2:
                    if (m88529u(obj, length)) {
                        writer.writeInt64(iM88482P, m88471E(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 3:
                    if (m88529u(obj, length)) {
                        writer.writeUInt64(iM88482P, m88471E(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 4:
                    if (m88529u(obj, length)) {
                        writer.writeInt32(iM88482P, m88525s(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 5:
                    if (m88529u(obj, length)) {
                        writer.writeFixed64(iM88482P, m88471E(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 6:
                    if (m88529u(obj, length)) {
                        writer.writeFixed32(iM88482P, m88525s(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 7:
                    if (m88529u(obj, length)) {
                        writer.writeBool(iM88482P, m88497e(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 8:
                    if (m88529u(obj, length)) {
                        m88528t0(iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer);
                    }
                    break;
                case 9:
                    if (m88529u(obj, length)) {
                        writer.mo88132e(iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), m88519p(length));
                    }
                    break;
                case 10:
                    if (m88529u(obj, length)) {
                        writer.writeBytes(iM88482P, (ByteString) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 11:
                    if (m88529u(obj, length)) {
                        writer.writeUInt32(iM88482P, m88525s(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 12:
                    if (m88529u(obj, length)) {
                        writer.writeEnum(iM88482P, m88525s(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 13:
                    if (m88529u(obj, length)) {
                        writer.writeSFixed32(iM88482P, m88525s(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 14:
                    if (m88529u(obj, length)) {
                        writer.writeSFixed64(iM88482P, m88471E(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 15:
                    if (m88529u(obj, length)) {
                        writer.writeSInt32(iM88482P, m88525s(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 16:
                    if (m88529u(obj, length)) {
                        writer.writeSInt64(iM88482P, m88471E(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 17:
                    if (m88529u(obj, length)) {
                        writer.mo88131c(iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), m88519p(length));
                    }
                    break;
                case 18:
                    SchemaUtil.m88598O(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m88602S(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m88605V(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m88617d0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m88604U(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m88601R(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m88600Q(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m88596M(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m88613b0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer);
                    break;
                case 27:
                    SchemaUtil.m88606W(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, m88519p(length));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.m88597N(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer);
                    break;
                case 29:
                    SchemaUtil.m88615c0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m88599P(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.m88607X(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m88608Y(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m88609Z(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.m88611a0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.m88598O(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m88602S(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m88605V(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.m88617d0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.m88604U(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m88601R(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m88600Q(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m88596M(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m88615c0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m88599P(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m88607X(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m88608Y(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m88609Z(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m88611a0(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, true);
                    break;
                case 49:
                    SchemaUtil.m88603T(m88482P(length), (List) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer, m88519p(length));
                    break;
                case 50:
                    m88526s0(writer, iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), length);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeDouble(iM88482P, m88485S(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeFloat(iM88482P, m88486T(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeInt64(iM88482P, m88488V(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeUInt64(iM88482P, m88488V(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeInt32(iM88482P, m88487U(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeFixed64(iM88482P, m88488V(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeFixed32(iM88482P, m88487U(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 58:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeBool(iM88482P, m88484R(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 59:
                    if (m88469C(obj, iM88482P, length)) {
                        m88528t0(iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.mo88132e(iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), m88519p(length));
                    }
                    break;
                case 61:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeBytes(iM88482P, (ByteString) UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeUInt32(iM88482P, m88487U(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 63:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeEnum(iM88482P, m88487U(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 64:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeSFixed32(iM88482P, m88487U(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeSFixed64(iM88482P, m88488V(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 66:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeSInt32(iM88482P, m88487U(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 67:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.writeSInt64(iM88482P, m88488V(obj, m88483Q(iM88520p0)));
                    }
                    break;
                case 68:
                    if (m88469C(obj, iM88482P, length)) {
                        writer.mo88131c(iM88482P, UnsafeUtil.m88726H(obj, m88483Q(iM88520p0)), m88519p(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f93908p.mo88325j(writer, entry);
            entry = itM88376h.hasNext() ? (Map.Entry) itM88376h.next() : null;
        }
    }

    /* JADX INFO: renamed from: s */
    private static int m88525s(Object obj, long j3) {
        return UnsafeUtil.m88722D(obj, j3);
    }

    /* JADX INFO: renamed from: s0 */
    private void m88526s0(Writer writer, int i3, Object obj, int i4) {
        if (obj != null) {
            writer.mo88097a(i3, this.f93909q.forMapMetadata(m88517o(i4)), this.f93909q.forMapData(obj));
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m88527t(int i3) {
        return (i3 & DriveFile.MODE_WRITE_ONLY) != 0;
    }

    /* JADX INFO: renamed from: t0 */
    private void m88528t0(int i3, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i3, (String) obj);
        } else {
            writer.writeBytes(i3, (ByteString) obj);
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m88529u(Object obj, int i3) {
        int iM88494c0 = m88494c0(i3);
        long j3 = 1048575 & iM88494c0;
        if (j3 != 1048575) {
            return (UnsafeUtil.m88722D(obj, j3) & (1 << (iM88494c0 >>> 20))) != 0;
        }
        int iM88520p0 = m88520p0(i3);
        long jM88483Q = m88483Q(iM88520p0);
        switch (m88518o0(iM88520p0)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.m88720B(obj, jM88483Q)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.m88721C(obj, jM88483Q)) != 0;
            case 2:
                return UnsafeUtil.m88724F(obj, jM88483Q) != 0;
            case 3:
                return UnsafeUtil.m88724F(obj, jM88483Q) != 0;
            case 4:
                return UnsafeUtil.m88722D(obj, jM88483Q) != 0;
            case 5:
                return UnsafeUtil.m88724F(obj, jM88483Q) != 0;
            case 6:
                return UnsafeUtil.m88722D(obj, jM88483Q) != 0;
            case 7:
                return UnsafeUtil.m88766u(obj, jM88483Q);
            case 8:
                Object objM88726H = UnsafeUtil.m88726H(obj, jM88483Q);
                if (objM88726H instanceof String) {
                    return !((String) objM88726H).isEmpty();
                }
                if (objM88726H instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objM88726H);
                }
                throw new IllegalArgumentException();
            case 9:
                return UnsafeUtil.m88726H(obj, jM88483Q) != null;
            case 10:
                return !ByteString.EMPTY.equals(UnsafeUtil.m88726H(obj, jM88483Q));
            case 11:
                return UnsafeUtil.m88722D(obj, jM88483Q) != 0;
            case 12:
                return UnsafeUtil.m88722D(obj, jM88483Q) != 0;
            case 13:
                return UnsafeUtil.m88722D(obj, jM88483Q) != 0;
            case 14:
                return UnsafeUtil.m88724F(obj, jM88483Q) != 0;
            case 15:
                return UnsafeUtil.m88722D(obj, jM88483Q) != 0;
            case 16:
                return UnsafeUtil.m88724F(obj, jM88483Q) != 0;
            case 17:
                return UnsafeUtil.m88726H(obj, jM88483Q) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m88530u0(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.mo88697t(unknownFieldSchema.mo88685g(obj), writer);
    }

    /* JADX INFO: renamed from: v */
    private boolean m88531v(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return m88529u(obj, i3);
        }
        return (i5 & i6) != 0;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m88532w(Object obj, int i3, Schema schema) {
        return schema.isInitialized(UnsafeUtil.m88726H(obj, m88483Q(i3)));
    }

    /* JADX INFO: renamed from: x */
    private static boolean m88533x(int i3) {
        return (i3 & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: y */
    private boolean m88534y(Object obj, int i3, int i4) {
        List list = (List) UnsafeUtil.m88726H(obj, m88483Q(i3));
        if (list.isEmpty()) {
            return true;
        }
        Schema schemaM88519p = m88519p(i4);
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!schemaM88519p.isInitialized(list.get(i5))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    private boolean m88535z(Object obj, int i3, int i4) {
        Map mapForMapData = this.f93909q.forMapData(UnsafeUtil.m88726H(obj, m88483Q(i3)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.f93909q.forMapMetadata(m88517o(i4)).f93886c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        Schema schemaM88555c = null;
        for (Object obj2 : mapForMapData.values()) {
            if (schemaM88555c == null) {
                schemaM88555c = Protobuf.m88553a().m88555c(obj2.getClass());
            }
            if (!schemaM88555c.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0098. Please report as an issue. */
    /* JADX INFO: renamed from: X */
    int m88536X(Object obj, byte[] bArr, int i3, int i4, int i5, ArrayDecoders.Registers registers) {
        Unsafe unsafe;
        MessageSchema<T> messageSchema;
        int i6;
        int i7;
        int i8;
        int i9;
        Object obj2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        byte[] bArr2;
        int i17;
        int i18;
        byte[] bArr3;
        int iM88008M;
        int i19;
        int i20;
        MessageSchema<T> messageSchema2 = this;
        Object obj3 = obj;
        byte[] bArr4 = bArr;
        i4 = i4;
        i5 = i5;
        ArrayDecoders.Registers registers2 = registers;
        m88499f(obj);
        Unsafe unsafe2 = f93892s;
        int iM88003H = i3;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        while (true) {
            if (iM88003H < i4) {
                int i26 = iM88003H + 1;
                byte b3 = bArr4[iM88003H];
                if (b3 < 0) {
                    int iM88004I = ArrayDecoders.m88004I(b3, bArr4, i26, registers2);
                    i10 = registers2.f93650a;
                    i26 = iM88004I;
                } else {
                    i10 = b3;
                }
                int i27 = i10 >>> 3;
                int i28 = i10 & 7;
                int iM88493b0 = i27 > i21 ? messageSchema2.m88493b0(i27, i22 / 3) : messageSchema2.m88492a0(i27);
                if (iM88493b0 == -1) {
                    i11 = i27;
                    i12 = i26;
                    i7 = i10;
                    i13 = i24;
                    i14 = i25;
                    unsafe = unsafe2;
                    i5 = i5;
                    i15 = 0;
                } else {
                    int i29 = messageSchema2.f93893a[iM88493b0 + 1];
                    int iM88518o0 = m88518o0(i29);
                    long jM88483Q = m88483Q(i29);
                    int i30 = i10;
                    if (iM88518o0 <= 17) {
                        int i31 = messageSchema2.f93893a[iM88493b0 + 2];
                        int i32 = 1 << (i31 >>> 20);
                        int i33 = 1048575;
                        int i34 = i31 & 1048575;
                        if (i34 != i25) {
                            if (i25 != 1048575) {
                                unsafe2.putInt(obj3, i25, i24);
                                i33 = 1048575;
                            }
                            i14 = i34;
                            i16 = i34 == i33 ? 0 : unsafe2.getInt(obj3, i34);
                        } else {
                            i16 = i24;
                            i14 = i25;
                        }
                        switch (iM88518o0) {
                            case 0:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 1) {
                                    UnsafeUtil.m88739U(obj3, jM88483Q, ArrayDecoders.m88017e(bArr2, i26));
                                    iM88003H = i26 + 8;
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 5) {
                                    UnsafeUtil.m88740V(obj3, jM88483Q, ArrayDecoders.m88025m(bArr2, i26));
                                    iM88003H = i26 + 4;
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 0) {
                                    iM88008M = ArrayDecoders.m88008M(bArr3, i26, registers2);
                                    unsafe2.putLong(obj, jM88483Q, registers2.f93651b);
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr3;
                                    iM88003H = iM88008M;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 0) {
                                    iM88003H = ArrayDecoders.m88005J(bArr2, i26, registers2);
                                    unsafe2.putInt(obj3, jM88483Q, registers2.f93650a);
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 1) {
                                    unsafe2.putLong(obj, jM88483Q, ArrayDecoders.m88023k(bArr2, i26));
                                    iM88003H = i26 + 8;
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, jM88483Q, ArrayDecoders.m88021i(bArr2, i26));
                                    iM88003H = i26 + 4;
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 0) {
                                    iM88003H = ArrayDecoders.m88008M(bArr2, i26, registers2);
                                    UnsafeUtil.m88732N(obj3, jM88483Q, registers2.f93651b != 0);
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 2) {
                                    iM88003H = m88527t(i29) ? ArrayDecoders.m88002G(bArr2, i26, registers2) : ArrayDecoders.m87999D(bArr2, i26, registers2);
                                    unsafe2.putObject(obj3, jM88483Q, registers2.f93652c);
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 2) {
                                    Object objM88477K = messageSchema2.m88477K(obj3, i17);
                                    iM88003H = ArrayDecoders.m88011P(objM88477K, messageSchema2.m88519p(i17), bArr, i26, i4, registers);
                                    messageSchema2.m88514m0(obj3, i17, objM88477K);
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 2) {
                                    iM88003H = ArrayDecoders.m88015c(bArr2, i26, registers2);
                                    unsafe2.putObject(obj3, jM88483Q, registers2.f93652c);
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 12:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 0) {
                                    iM88003H = ArrayDecoders.m88005J(bArr2, i26, registers2);
                                    int i35 = registers2.f93650a;
                                    Internal.EnumVerifier enumVerifierM88515n = messageSchema2.m88515n(i17);
                                    if (!m88533x(i29) || enumVerifierM88515n == null || enumVerifierM88515n.isInRange(i35)) {
                                        unsafe2.putInt(obj3, jM88483Q, i35);
                                        i24 = i16 | i32;
                                        i22 = i17;
                                        bArr4 = bArr2;
                                        i23 = i18;
                                        i25 = i14;
                                        i21 = i11;
                                    } else {
                                        m88521q(obj).storeField(i18, Long.valueOf(i35));
                                        i5 = i5;
                                        i22 = i17;
                                        i24 = i16;
                                        i23 = i18;
                                        i25 = i14;
                                        i21 = i11;
                                        bArr4 = bArr2;
                                    }
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                if (i28 == 0) {
                                    iM88003H = ArrayDecoders.m88005J(bArr2, i26, registers2);
                                    unsafe2.putInt(obj3, jM88483Q, CodedInputStream.decodeZigZag32(registers2.f93650a));
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr2;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 16:
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                bArr3 = bArr;
                                if (i28 == 0) {
                                    iM88008M = ArrayDecoders.m88008M(bArr3, i26, registers2);
                                    unsafe2.putLong(obj, jM88483Q, CodedInputStream.decodeZigZag64(registers2.f93651b));
                                    i24 = i16 | i32;
                                    i22 = i17;
                                    bArr4 = bArr3;
                                    iM88003H = iM88008M;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    Object objM88477K2 = messageSchema2.m88477K(obj3, iM88493b0);
                                    i11 = i27;
                                    i18 = i30;
                                    iM88003H = ArrayDecoders.m88010O(objM88477K2, messageSchema2.m88519p(iM88493b0), bArr, i26, i4, (i27 << 3) | 4, registers);
                                    messageSchema2.m88514m0(obj3, iM88493b0, objM88477K2);
                                    i24 = i16 | i32;
                                    bArr4 = bArr;
                                    i22 = iM88493b0;
                                    i23 = i18;
                                    i25 = i14;
                                    i21 = i11;
                                } else {
                                    i11 = i27;
                                    i18 = i30;
                                    i17 = iM88493b0;
                                    i5 = i5;
                                    i12 = i26;
                                    i15 = i17;
                                    unsafe = unsafe2;
                                    i13 = i16;
                                    i7 = i18;
                                }
                                break;
                            default:
                                i11 = i27;
                                i17 = iM88493b0;
                                i18 = i30;
                                i5 = i5;
                                i12 = i26;
                                i15 = i17;
                                unsafe = unsafe2;
                                i13 = i16;
                                i7 = i18;
                                break;
                        }
                    } else {
                        i11 = i27;
                        int i36 = i25;
                        i13 = i24;
                        if (iM88518o0 != 27) {
                            i14 = i36;
                            if (iM88518o0 <= 49) {
                                int i37 = i26;
                                unsafe = unsafe2;
                                i15 = iM88493b0;
                                i20 = i30;
                                iM88003H = m88491Z(obj, bArr, i26, i4, i30, i11, i28, iM88493b0, i29, iM88518o0, jM88483Q, registers);
                                if (iM88003H != i37) {
                                    messageSchema2 = this;
                                    obj3 = obj;
                                    bArr4 = bArr;
                                    i5 = i5;
                                    registers2 = registers;
                                    i23 = i20;
                                    i24 = i13;
                                    i22 = i15;
                                    i25 = i14;
                                    i21 = i11;
                                    unsafe2 = unsafe;
                                } else {
                                    i12 = iM88003H;
                                    i7 = i20;
                                }
                            } else {
                                i19 = i26;
                                unsafe = unsafe2;
                                i15 = iM88493b0;
                                i20 = i30;
                                if (iM88518o0 != 50) {
                                    iM88003H = m88490Y(obj, bArr, i19, i4, i20, i11, i28, i29, iM88518o0, jM88483Q, i15, registers);
                                    if (iM88003H != i19) {
                                        messageSchema2 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i5 = i5;
                                        registers2 = registers;
                                        i23 = i20;
                                        i24 = i13;
                                        i22 = i15;
                                        i25 = i14;
                                        i21 = i11;
                                        unsafe2 = unsafe;
                                    } else {
                                        i12 = iM88003H;
                                        i7 = i20;
                                    }
                                } else if (i28 == 2) {
                                    iM88003H = m88489W(obj, bArr, i19, i4, i15, jM88483Q, registers);
                                    if (iM88003H != i19) {
                                        messageSchema2 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i5 = i5;
                                        registers2 = registers;
                                        i23 = i20;
                                        i24 = i13;
                                        i22 = i15;
                                        i25 = i14;
                                        i21 = i11;
                                        unsafe2 = unsafe;
                                    } else {
                                        i12 = iM88003H;
                                        i7 = i20;
                                    }
                                }
                            }
                        } else if (i28 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(obj3, jM88483Q);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj3, jM88483Q, protobufListMutableCopyWithCapacity2);
                            }
                            iM88003H = ArrayDecoders.m88030r(messageSchema2.m88519p(iM88493b0), i30, bArr, i26, i4, protobufListMutableCopyWithCapacity2, registers);
                            i5 = i5;
                            i22 = iM88493b0;
                            i23 = i30;
                            i24 = i13;
                            i25 = i36;
                            i21 = i11;
                            bArr4 = bArr;
                        } else {
                            i14 = i36;
                            i19 = i26;
                            unsafe = unsafe2;
                            i15 = iM88493b0;
                            i20 = i30;
                        }
                        i12 = i19;
                        i7 = i20;
                    }
                }
                if (i7 != i5 || i5 == 0) {
                    iM88003H = (!this.f93898f || registers.f93653d == ExtensionRegistryLite.getEmptyRegistry()) ? ArrayDecoders.m88003H(i7, bArr, i12, i4, m88521q(obj), registers) : ArrayDecoders.m88020h(i7, bArr, i12, i4, obj, this.f93897e, this.f93907o, registers);
                    obj3 = obj;
                    bArr4 = bArr;
                    i23 = i7;
                    messageSchema2 = this;
                    registers2 = registers;
                    i24 = i13;
                    i22 = i15;
                    i25 = i14;
                    i21 = i11;
                    unsafe2 = unsafe;
                    i5 = i5;
                } else {
                    i9 = 1048575;
                    messageSchema = this;
                    i6 = i12;
                    i24 = i13;
                    i8 = i14;
                }
            } else {
                int i38 = i25;
                unsafe = unsafe2;
                i5 = i5;
                messageSchema = messageSchema2;
                i6 = iM88003H;
                i7 = i23;
                i8 = i38;
                i9 = 1048575;
            }
        }
        if (i8 != i9) {
            obj2 = obj;
            unsafe.putInt(obj2, i8, i24);
        } else {
            obj2 = obj;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i39 = messageSchema.f93903k; i39 < messageSchema.f93904l; i39++) {
            unknownFieldSetLite = (UnknownFieldSetLite) m88509k(obj, messageSchema.f93902j[i39], unknownFieldSetLite, messageSchema.f93907o, obj);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.f93907o.mo88692o(obj2, unknownFieldSetLite);
        }
        if (i5 == 0) {
            if (i6 != i4) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i6 > i4 || i7 != i5) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i6;
    }

    @Override // com.google.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo88537a(Object obj, Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            m88524r0(obj, writer);
        } else {
            m88522q0(obj, writer);
        }
    }

    @Override // com.google.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo88538b(Object obj, byte[] bArr, int i3, int i4, ArrayDecoders.Registers registers) {
        m88536X(obj, bArr, i3, i4, 0, registers);
    }

    @Override // com.google.protobuf.Schema
    /* JADX INFO: renamed from: c */
    public void mo88539c(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        extensionRegistryLite.getClass();
        m88499f(obj);
        m88472F(this.f93907o, this.f93908p, obj, reader, extensionRegistryLite);
    }

    @Override // com.google.protobuf.Schema
    public boolean equals(Object obj, Object obj2) {
        int length = this.f93893a.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            if (!m88507j(obj, obj2, i3)) {
                return false;
            }
        }
        if (!this.f93907o.mo88685g(obj).equals(this.f93907o.mo88685g(obj2))) {
            return false;
        }
        if (this.f93898f) {
            return this.f93908p.mo88318c(obj).equals(this.f93908p.mo88318c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[PHI: r12
      0x007b: PHI (r12v4 int) = 
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v7 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v8 int)
      (r12v1 int)
     binds: [B:21:0x0062, B:224:0x0565, B:221:0x054f, B:215:0x0527, B:212:0x0508, B:209:0x04eb, B:206:0x04d0, B:203:0x04b5, B:200:0x049d, B:197:0x0487, B:194:0x046d, B:191:0x0452, B:188:0x0431, B:165:0x0330, B:159:0x0312, B:153:0x02f4, B:147:0x02d6, B:141:0x02b8, B:135:0x029a, B:129:0x027c, B:123:0x025e, B:117:0x0240, B:111:0x0223, B:105:0x0206, B:99:0x01e9, B:93:0x01cc, B:86:0x01ac, B:81:0x0178, B:78:0x016c, B:75:0x015c, B:72:0x014c, B:69:0x013c, B:66:0x0130, B:63:0x0124, B:60:0x0118, B:54:0x00fa, B:51:0x00e7, B:48:0x00d6, B:45:0x00c7, B:42:0x00b8, B:40:0x00b2, B:38:0x00ab, B:35:0x00a0, B:32:0x0091, B:29:0x0082, B:26:0x007a, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.protobuf.Schema
    public int getSerializedSize(Object obj) {
        int i3;
        int i4;
        int i5;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSFixed32Size;
        int iM88622i;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = f93892s;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.f93893a.length) {
            int iM88520p0 = m88520p0(i9);
            int iM88518o0 = m88518o0(iM88520p0);
            int iM88482P = m88482P(i9);
            int i11 = this.f93893a[i9 + 2];
            int i12 = i11 & i6;
            if (iM88518o0 <= 17) {
                if (i12 != i7) {
                    i8 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i7 = i12;
                }
                i3 = i7;
                i4 = i8;
                i5 = 1 << (i11 >>> 20);
            } else {
                i3 = i7;
                i4 = i8;
                i5 = 0;
            }
            long jM88483Q = m88483Q(iM88520p0);
            if (iM88518o0 < FieldType.DOUBLE_LIST_PACKED.m88389id() || iM88518o0 > FieldType.SINT64_LIST_PACKED.m88389id()) {
                i12 = 0;
            }
            switch (iM88518o0) {
                case 0:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iM88482P, 0.0d);
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iM88482P, 0.0f);
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iM88482P, unsafe.getLong(obj, jM88483Q));
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iM88482P, unsafe.getLong(obj, jM88483Q));
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iM88482P, unsafe.getInt(obj, jM88483Q));
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iM88482P, 0L);
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iM88482P, 0);
                        i10 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iM88482P, true);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        Object object = unsafe.getObject(obj, jM88483Q);
                        iComputeBoolSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iM88482P, (ByteString) object) : CodedOutputStream.computeStringSize(iM88482P, (String) object);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 9:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = SchemaUtil.m88628o(iM88482P, unsafe.getObject(obj, jM88483Q), m88519p(i9));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iM88482P, (ByteString) unsafe.getObject(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iM88482P, unsafe.getInt(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iM88482P, unsafe.getInt(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iM88482P, 0);
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iM88482P, 0L);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iM88482P, unsafe.getInt(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iM88482P, unsafe.getLong(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if (m88531v(obj, i9, i3, i4, i5)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iM88482P, (MessageLite) unsafe.getObject(obj, jM88483Q), m88519p(i9));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = SchemaUtil.m88621h(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 19:
                    iComputeBoolSize = SchemaUtil.m88619f(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 20:
                    iComputeBoolSize = SchemaUtil.m88626m(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 21:
                    iComputeBoolSize = SchemaUtil.m88637x(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 22:
                    iComputeBoolSize = SchemaUtil.m88624k(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 23:
                    iComputeBoolSize = SchemaUtil.m88621h(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 24:
                    iComputeBoolSize = SchemaUtil.m88619f(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 25:
                    iComputeBoolSize = SchemaUtil.m88610a(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 26:
                    iComputeBoolSize = SchemaUtil.m88634u(iM88482P, (List) unsafe.getObject(obj, jM88483Q));
                    i10 += iComputeBoolSize;
                    break;
                case 27:
                    iComputeBoolSize = SchemaUtil.m88629p(iM88482P, (List) unsafe.getObject(obj, jM88483Q), m88519p(i9));
                    i10 += iComputeBoolSize;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iComputeBoolSize = SchemaUtil.m88614c(iM88482P, (List) unsafe.getObject(obj, jM88483Q));
                    i10 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = SchemaUtil.m88635v(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 30:
                    iComputeBoolSize = SchemaUtil.m88616d(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iComputeBoolSize = SchemaUtil.m88619f(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 32:
                    iComputeBoolSize = SchemaUtil.m88621h(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case 33:
                    iComputeBoolSize = SchemaUtil.m88630q(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iComputeBoolSize = SchemaUtil.m88632s(iM88482P, (List) unsafe.getObject(obj, jM88483Q), false);
                    i10 += iComputeBoolSize;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iM88622i = SchemaUtil.m88622i((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 36:
                    iM88622i = SchemaUtil.m88620g((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 37:
                    iM88622i = SchemaUtil.m88627n((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iM88622i = SchemaUtil.m88638y((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iM88622i = SchemaUtil.m88625l((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 40:
                    iM88622i = SchemaUtil.m88622i((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 41:
                    iM88622i = SchemaUtil.m88620g((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 42:
                    iM88622i = SchemaUtil.m88612b((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 43:
                    iM88622i = SchemaUtil.m88636w((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 44:
                    iM88622i = SchemaUtil.m88618e((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 45:
                    iM88622i = SchemaUtil.m88620g((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 46:
                    iM88622i = SchemaUtil.m88622i((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 47:
                    iM88622i = SchemaUtil.m88631r((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 48:
                    iM88622i = SchemaUtil.m88633t((List) unsafe.getObject(obj, jM88483Q));
                    if (iM88622i > 0) {
                        if (this.f93901i) {
                            unsafe.putInt(obj, i12, iM88622i);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iM88482P);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iM88622i);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iM88622i;
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 49:
                    iComputeBoolSize = SchemaUtil.m88623j(iM88482P, (List) unsafe.getObject(obj, jM88483Q), m88519p(i9));
                    i10 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = this.f93909q.getSerializedSize(iM88482P, unsafe.getObject(obj, jM88483Q), m88517o(i9));
                    i10 += iComputeBoolSize;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(iM88482P, 0.0d);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(iM88482P, 0.0f);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(iM88482P, m88488V(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(iM88482P, m88488V(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(iM88482P, m88487U(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(iM88482P, 0L);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(iM88482P, 0);
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iM88482P, true);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (m88469C(obj, iM88482P, i9)) {
                        Object object2 = unsafe.getObject(obj, jM88483Q);
                        iComputeBoolSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iM88482P, (ByteString) object2) : CodedOutputStream.computeStringSize(iM88482P, (String) object2);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = SchemaUtil.m88628o(iM88482P, unsafe.getObject(obj, jM88483Q), m88519p(i9));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iM88482P, (ByteString) unsafe.getObject(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iM88482P, m88487U(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iM88482P, m88487U(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iM88482P, 0);
                        i10 += iComputeSFixed32Size;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iM88482P, 0L);
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iM88482P, m88487U(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iM88482P, m88488V(obj, jM88483Q));
                        i10 += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (m88469C(obj, iM88482P, i9)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iM88482P, (MessageLite) unsafe.getObject(obj, jM88483Q), m88519p(i9));
                        i10 += iComputeBoolSize;
                    }
                    break;
                default:
                    break;
            }
            i9 += 3;
            i7 = i3;
            i8 = i4;
            i6 = 1048575;
        }
        int iM88523r = i10 + m88523r(this.f93907o, obj);
        return this.f93898f ? iM88523r + this.f93908p.mo88318c(obj).m88381o() : iM88523r;
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(Object obj) {
        int i3;
        int iHashLong;
        int length = this.f93893a.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iM88520p0 = m88520p0(i5);
            int iM88482P = m88482P(i5);
            long jM88483Q = m88483Q(iM88520p0);
            int iHashCode = 37;
            switch (m88518o0(iM88520p0)) {
                case 0:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.m88720B(obj, jM88483Q)));
                    i4 = i3 + iHashLong;
                    break;
                case 1:
                    i3 = i4 * 53;
                    iHashLong = Float.floatToIntBits(UnsafeUtil.m88721C(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 2:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.m88724F(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 3:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.m88724F(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88722D(obj, jM88483Q);
                    i4 = i3 + iHashLong;
                    break;
                case 5:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.m88724F(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88722D(obj, jM88483Q);
                    i4 = i3 + iHashLong;
                    break;
                case 7:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashBoolean(UnsafeUtil.m88766u(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 8:
                    i3 = i4 * 53;
                    iHashLong = ((String) UnsafeUtil.m88726H(obj, jM88483Q)).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 9:
                    Object objM88726H = UnsafeUtil.m88726H(obj, jM88483Q);
                    if (objM88726H != null) {
                        iHashCode = objM88726H.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88726H(obj, jM88483Q).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88722D(obj, jM88483Q);
                    i4 = i3 + iHashLong;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88722D(obj, jM88483Q);
                    i4 = i3 + iHashLong;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88722D(obj, jM88483Q);
                    i4 = i3 + iHashLong;
                    break;
                case 14:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.m88724F(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88722D(obj, jM88483Q);
                    i4 = i3 + iHashLong;
                    break;
                case 16:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.m88724F(obj, jM88483Q));
                    i4 = i3 + iHashLong;
                    break;
                case 17:
                    Object objM88726H2 = UnsafeUtil.m88726H(obj, jM88483Q);
                    if (objM88726H2 != null) {
                        iHashCode = objM88726H2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case C24020c9.f164483J /* 35 */:
                case 36:
                case 37:
                case C24020c9.f164484K /* 38 */:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88726H(obj, jM88483Q).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 50:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.m88726H(obj, jM88483Q).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(m88485S(obj, jM88483Q)));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Float.floatToIntBits(m88486T(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(m88488V(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(m88488V(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = m88487U(obj, jM88483Q);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(m88488V(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = m88487U(obj, jM88483Q);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 58:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashBoolean(m88484R(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 59:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = ((String) UnsafeUtil.m88726H(obj, jM88483Q)).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = UnsafeUtil.m88726H(obj, jM88483Q).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 61:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = UnsafeUtil.m88726H(obj, jM88483Q).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = m88487U(obj, jM88483Q);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 63:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = m88487U(obj, jM88483Q);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 64:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = m88487U(obj, jM88483Q);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(m88488V(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 66:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = m88487U(obj, jM88483Q);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 67:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(m88488V(obj, jM88483Q));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 68:
                    if (m88469C(obj, iM88482P, i5)) {
                        i3 = i4 * 53;
                        iHashLong = UnsafeUtil.m88726H(obj, jM88483Q).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + this.f93907o.mo88685g(obj).hashCode();
        return this.f93898f ? (iHashCode2 * 53) + this.f93908p.mo88318c(obj).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[SYNTHETIC] */
    @Override // com.google.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        int i3;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.f93903k) {
            int i8 = this.f93902j[i7];
            int iM88482P = m88482P(i8);
            int iM88520p0 = m88520p0(i8);
            int i9 = this.f93893a[i8 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i5) {
                if (i10 != 1048575) {
                    i6 = f93892s.getInt(obj, i10);
                }
                i4 = i6;
                i3 = i10;
            } else {
                i3 = i5;
                i4 = i6;
            }
            if (m88470D(iM88520p0) && !m88531v(obj, i8, i3, i4, i11)) {
                return false;
            }
            int iM88518o0 = m88518o0(iM88520p0);
            if (iM88518o0 == 9 || iM88518o0 == 17) {
                if (m88531v(obj, i8, i3, i4, i11) && !m88532w(obj, iM88520p0, m88519p(i8))) {
                    return false;
                }
            } else if (iM88518o0 == 27) {
                if (!m88534y(obj, iM88520p0, i8)) {
                    return false;
                }
            } else if (iM88518o0 == 60 || iM88518o0 == 68) {
                if (m88469C(obj, iM88482P, i8) && !m88532w(obj, iM88520p0, m88519p(i8))) {
                    return false;
                }
            } else if (iM88518o0 != 49) {
                if (iM88518o0 == 50 && !m88535z(obj, iM88520p0, i8)) {
                    return false;
                }
            } else if (!m88534y(obj, iM88520p0, i8)) {
                return false;
            }
            i7++;
            i5 = i3;
            i6 = i4;
        }
        return !this.f93898f || this.f93908p.mo88318c(obj).m88385t();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[SYNTHETIC] */
    @Override // com.google.protobuf.Schema
    public void makeImmutable(Object obj) {
        if (m88467A(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int length = this.f93893a.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iM88520p0 = m88520p0(i3);
                long jM88483Q = m88483Q(iM88520p0);
                int iM88518o0 = m88518o0(iM88520p0);
                if (iM88518o0 != 9) {
                    if (iM88518o0 != 60 && iM88518o0 != 68) {
                        switch (iM88518o0) {
                            case 17:
                                if (m88529u(obj, i3)) {
                                    m88519p(i3).makeImmutable(f93892s.getObject(obj, jM88483Q));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                            case 29:
                            case 30:
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                            case 32:
                            case 33:
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                            case C24020c9.f164483J /* 35 */:
                            case 36:
                            case 37:
                            case C24020c9.f164484K /* 38 */:
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f93906n.mo88437c(obj, jM88483Q);
                                break;
                            case 50:
                                Unsafe unsafe = f93892s;
                                Object object = unsafe.getObject(obj, jM88483Q);
                                if (object != null) {
                                    unsafe.putObject(obj, jM88483Q, this.f93909q.toImmutable(object));
                                }
                                break;
                        }
                    } else if (m88469C(obj, m88482P(i3), i3)) {
                        m88519p(i3).makeImmutable(f93892s.getObject(obj, jM88483Q));
                    }
                } else if (m88529u(obj, i3)) {
                    m88519p(i3).makeImmutable(f93892s.getObject(obj, jM88483Q));
                }
            }
            this.f93907o.mo88688j(obj);
            if (this.f93898f) {
                this.f93908p.mo88321f(obj);
            }
        }
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(Object obj, Object obj2) {
        m88499f(obj);
        obj2.getClass();
        for (int i3 = 0; i3 < this.f93893a.length; i3 += 3) {
            m88476J(obj, obj2, i3);
        }
        SchemaUtil.m88590G(this.f93907o, obj, obj2);
        if (this.f93898f) {
            SchemaUtil.m88588E(this.f93908p, obj, obj2);
        }
    }

    @Override // com.google.protobuf.Schema
    public Object newInstance() {
        return this.f93905m.newInstance(this.f93897e);
    }
}
