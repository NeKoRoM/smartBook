package androidx.content.preferences.protobuf;

import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes14.dex */
final class MessageSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: r */
    private static final int[] f36972r = new int[0];

    /* JADX INFO: renamed from: s */
    private static final Unsafe f36973s = UnsafeUtil.m30127G();

    /* JADX INFO: renamed from: a */
    private final int[] f36974a;

    /* JADX INFO: renamed from: b */
    private final Object[] f36975b;

    /* JADX INFO: renamed from: c */
    private final int f36976c;

    /* JADX INFO: renamed from: d */
    private final int f36977d;

    /* JADX INFO: renamed from: e */
    private final MessageLite f36978e;

    /* JADX INFO: renamed from: f */
    private final boolean f36979f;

    /* JADX INFO: renamed from: g */
    private final boolean f36980g;

    /* JADX INFO: renamed from: h */
    private final boolean f36981h;

    /* JADX INFO: renamed from: i */
    private final boolean f36982i;

    /* JADX INFO: renamed from: j */
    private final int[] f36983j;

    /* JADX INFO: renamed from: k */
    private final int f36984k;

    /* JADX INFO: renamed from: l */
    private final int f36985l;

    /* JADX INFO: renamed from: m */
    private final NewInstanceSchema f36986m;

    /* JADX INFO: renamed from: n */
    private final ListFieldSchema f36987n;

    /* JADX INFO: renamed from: o */
    private final UnknownFieldSchema f36988o;

    /* JADX INFO: renamed from: p */
    private final ExtensionSchema f36989p;

    /* JADX INFO: renamed from: q */
    private final MapFieldSchema f36990q;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MessageSchema$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C22201 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36991a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36991a = iArr;
            try {
                iArr[WireFormat.FieldType.f37150l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36991a[WireFormat.FieldType.f37154p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36991a[WireFormat.FieldType.f37143d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36991a[WireFormat.FieldType.f37149k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36991a[WireFormat.FieldType.f37157s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36991a[WireFormat.FieldType.f37148j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36991a[WireFormat.FieldType.f37158t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36991a[WireFormat.FieldType.f37144f.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36991a[WireFormat.FieldType.f37156r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36991a[WireFormat.FieldType.f37147i.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36991a[WireFormat.FieldType.f37155q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36991a[WireFormat.FieldType.f37145g.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36991a[WireFormat.FieldType.f37146h.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36991a[WireFormat.FieldType.f37153o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36991a[WireFormat.FieldType.f37159u.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36991a[WireFormat.FieldType.f37160v.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36991a[WireFormat.FieldType.f37151m.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i3, int i4, MessageLite messageLite, boolean z2, boolean z3, int[] iArr2, int i5, int i6, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        this.f36974a = iArr;
        this.f36975b = objArr;
        this.f36976c = i3;
        this.f36977d = i4;
        this.f36980g = messageLite instanceof GeneratedMessageLite;
        this.f36981h = z2;
        this.f36979f = extensionSchema != null && extensionSchema.mo29629e(messageLite);
        this.f36982i = z3;
        this.f36983j = iArr2;
        this.f36984k = i5;
        this.f36985l = i6;
        this.f36986m = newInstanceSchema;
        this.f36987n = listFieldSchema;
        this.f36988o = unknownFieldSchema;
        this.f36989p = extensionSchema;
        this.f36978e = messageLite;
        this.f36990q = mapFieldSchema;
    }

    /* JADX INFO: renamed from: A */
    private static long m29860A(Object obj, long j3) {
        return UnsafeUtil.m30124D(obj, j3);
    }

    /* JADX INFO: renamed from: B */
    private void m29861B(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        Object objM29896g = null;
        FieldSet fieldSetMo29628d = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iM29876Q = m29876Q(fieldNumber);
                if (iM29876Q >= 0) {
                    int iM29889c0 = m29889c0(iM29876Q);
                    try {
                        switch (m29887b0(iM29889c0)) {
                            case 0:
                                UnsafeUtil.m30138R(obj, m29870K(iM29889c0), reader.readDouble());
                                m29883X(obj, iM29876Q);
                                break;
                            case 1:
                                UnsafeUtil.m30139S(obj, m29870K(iM29889c0), reader.readFloat());
                                m29883X(obj, iM29876Q);
                                break;
                            case 2:
                                UnsafeUtil.m30141U(obj, m29870K(iM29889c0), reader.readInt64());
                                m29883X(obj, iM29876Q);
                                break;
                            case 3:
                                UnsafeUtil.m30141U(obj, m29870K(iM29889c0), reader.readUInt64());
                                m29883X(obj, iM29876Q);
                                break;
                            case 4:
                                UnsafeUtil.m30140T(obj, m29870K(iM29889c0), reader.readInt32());
                                m29883X(obj, iM29876Q);
                                break;
                            case 5:
                                UnsafeUtil.m30141U(obj, m29870K(iM29889c0), reader.readFixed64());
                                m29883X(obj, iM29876Q);
                                break;
                            case 6:
                                UnsafeUtil.m30140T(obj, m29870K(iM29889c0), reader.readFixed32());
                                m29883X(obj, iM29876Q);
                                break;
                            case 7:
                                UnsafeUtil.m30131K(obj, m29870K(iM29889c0), reader.readBool());
                                m29883X(obj, iM29876Q);
                                break;
                            case 8:
                                m29880U(obj, iM29889c0, reader);
                                m29883X(obj, iM29876Q);
                                break;
                            case 9:
                                if (m29910r(obj, iM29876Q)) {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Internal.m29754h(UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), reader.mo29173c(m29904l(iM29876Q), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), reader.mo29173c(m29904l(iM29876Q), extensionRegistryLite));
                                    m29883X(obj, iM29876Q);
                                }
                                break;
                            case 10:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), reader.readBytes());
                                m29883X(obj, iM29876Q);
                                break;
                            case 11:
                                UnsafeUtil.m30140T(obj, m29870K(iM29889c0), reader.readUInt32());
                                m29883X(obj, iM29876Q);
                                break;
                            case 12:
                                int i3 = reader.readEnum();
                                Internal.EnumVerifier enumVerifierM29902j = m29902j(iM29876Q);
                                if (enumVerifierM29902j == null || enumVerifierM29902j.isInRange(i3)) {
                                    UnsafeUtil.m30140T(obj, m29870K(iM29889c0), i3);
                                    m29883X(obj, iM29876Q);
                                } else {
                                    objM29896g = SchemaUtil.m29971L(fieldNumber, i3, objM29896g, unknownFieldSchema);
                                }
                                break;
                            case 13:
                                UnsafeUtil.m30140T(obj, m29870K(iM29889c0), reader.readSFixed32());
                                m29883X(obj, iM29876Q);
                                break;
                            case 14:
                                UnsafeUtil.m30141U(obj, m29870K(iM29889c0), reader.readSFixed64());
                                m29883X(obj, iM29876Q);
                                break;
                            case 15:
                                UnsafeUtil.m30140T(obj, m29870K(iM29889c0), reader.readSInt32());
                                m29883X(obj, iM29876Q);
                                break;
                            case 16:
                                UnsafeUtil.m30141U(obj, m29870K(iM29889c0), reader.readSInt64());
                                m29883X(obj, iM29876Q);
                                break;
                            case 17:
                                if (m29910r(obj, iM29876Q)) {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Internal.m29754h(UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), reader.mo29171a(m29904l(iM29876Q), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), reader.mo29171a(m29904l(iM29876Q), extensionRegistryLite));
                                    m29883X(obj, iM29876Q);
                                }
                                break;
                            case 18:
                                reader.readDoubleList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 19:
                                reader.readFloatList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 20:
                                reader.readInt64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 21:
                                reader.readUInt64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 22:
                                reader.readInt32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 23:
                                reader.readFixed64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 24:
                                reader.readFixed32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 25:
                                reader.readBoolList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 26:
                                m29881V(obj, iM29889c0, reader);
                                break;
                            case 27:
                                m29879T(obj, iM29889c0, reader, m29904l(iM29876Q), extensionRegistryLite);
                                break;
                            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                reader.readBytesList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 29:
                                reader.readUInt32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 30:
                                List listMo29816e = this.f36987n.mo29816e(obj, m29870K(iM29889c0));
                                reader.readEnumList(listMo29816e);
                                objM29896g = SchemaUtil.m29960A(fieldNumber, listMo29816e, m29902j(iM29876Q), objM29896g, unknownFieldSchema);
                                break;
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                reader.readSFixed32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 32:
                                reader.readSFixed64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 33:
                                reader.readSInt32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                reader.readSInt64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case C24020c9.f164483J /* 35 */:
                                reader.readDoubleList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 36:
                                reader.readFloatList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 37:
                                reader.readInt64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case C24020c9.f164484K /* 38 */:
                                reader.readUInt64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                reader.readInt32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 40:
                                reader.readFixed64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 41:
                                reader.readFixed32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 42:
                                reader.readBoolList(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 43:
                                reader.readUInt32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 44:
                                List listMo29816e2 = this.f36987n.mo29816e(obj, m29870K(iM29889c0));
                                reader.readEnumList(listMo29816e2);
                                objM29896g = SchemaUtil.m29960A(fieldNumber, listMo29816e2, m29902j(iM29876Q), objM29896g, unknownFieldSchema);
                                break;
                            case 45:
                                reader.readSFixed32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 46:
                                reader.readSFixed64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 47:
                                reader.readSInt32List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 48:
                                reader.readSInt64List(this.f36987n.mo29816e(obj, m29870K(iM29889c0)));
                                break;
                            case 49:
                                m29878S(obj, m29870K(iM29889c0), reader, m29904l(iM29876Q), extensionRegistryLite);
                                break;
                            case 50:
                                m29862C(obj, iM29876Q, m29903k(iM29876Q), extensionRegistryLite, reader);
                                break;
                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Double.valueOf(reader.readDouble()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Float.valueOf(reader.readFloat()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Long.valueOf(reader.readInt64()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Long.valueOf(reader.readUInt64()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Integer.valueOf(reader.readInt32()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Long.valueOf(reader.readFixed64()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Integer.valueOf(reader.readFixed32()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 58:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Boolean.valueOf(reader.readBool()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 59:
                                m29880U(obj, iM29889c0, reader);
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case C13864o6.f102389f /* 60 */:
                                if (m29916x(obj, fieldNumber, iM29876Q)) {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Internal.m29754h(UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), reader.mo29173c(m29904l(iM29876Q), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), reader.mo29173c(m29904l(iM29876Q), extensionRegistryLite));
                                    m29883X(obj, iM29876Q);
                                }
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 61:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), reader.readBytes());
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Integer.valueOf(reader.readUInt32()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 63:
                                int i4 = reader.readEnum();
                                Internal.EnumVerifier enumVerifierM29902j2 = m29902j(iM29876Q);
                                if (enumVerifierM29902j2 == null || enumVerifierM29902j2.isInRange(i4)) {
                                    UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Integer.valueOf(i4));
                                    m29884Y(obj, fieldNumber, iM29876Q);
                                } else {
                                    objM29896g = SchemaUtil.m29971L(fieldNumber, i4, objM29896g, unknownFieldSchema);
                                }
                                break;
                            case 64:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Integer.valueOf(reader.readSFixed32()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Long.valueOf(reader.readSFixed64()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 66:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Integer.valueOf(reader.readSInt32()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 67:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), Long.valueOf(reader.readSInt64()));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            case 68:
                                UnsafeUtil.m30142V(obj, m29870K(iM29889c0), reader.mo29171a(m29904l(iM29876Q), extensionRegistryLite));
                                m29884Y(obj, fieldNumber, iM29876Q);
                                break;
                            default:
                                if (objM29896g == null) {
                                    objM29896g = unknownFieldSchema.mo30074n();
                                }
                                if (!unknownFieldSchema.m30073m(objM29896g, reader)) {
                                    for (int i5 = this.f36984k; i5 < this.f36985l; i5++) {
                                        objM29896g = m29896g(obj, this.f36983j[i5], objM29896g, unknownFieldSchema);
                                    }
                                    if (objM29896g != null) {
                                        unknownFieldSchema.mo30075o(obj, objM29896g);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!unknownFieldSchema.mo30077q(reader)) {
                            if (objM29896g == null) {
                                objM29896g = unknownFieldSchema.mo30066f(obj);
                            }
                            if (!unknownFieldSchema.m30073m(objM29896g, reader)) {
                                for (int i6 = this.f36984k; i6 < this.f36985l; i6++) {
                                    objM29896g = m29896g(obj, this.f36983j[i6], objM29896g, unknownFieldSchema);
                                }
                                if (objM29896g != null) {
                                    unknownFieldSchema.mo30075o(obj, objM29896g);
                                    return;
                                }
                                return;
                            }
                        } else if (!reader.skipField()) {
                            for (int i7 = this.f36984k; i7 < this.f36985l; i7++) {
                                objM29896g = m29896g(obj, this.f36983j[i7], objM29896g, unknownFieldSchema);
                            }
                            if (objM29896g != null) {
                                unknownFieldSchema.mo30075o(obj, objM29896g);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        for (int i8 = this.f36984k; i8 < this.f36985l; i8++) {
                            objM29896g = m29896g(obj, this.f36983j[i8], objM29896g, unknownFieldSchema);
                        }
                        if (objM29896g != null) {
                            unknownFieldSchema.mo30075o(obj, objM29896g);
                            return;
                        }
                        return;
                    }
                    Object objMo29626b = !this.f36979f ? null : extensionSchema.mo29626b(extensionRegistryLite, this.f36978e, fieldNumber);
                    if (objMo29626b != null) {
                        if (fieldSetMo29628d == null) {
                            fieldSetMo29628d = extensionSchema.mo29628d(obj);
                        }
                        objM29896g = extensionSchema.mo29631g(reader, objMo29626b, extensionRegistryLite, fieldSetMo29628d, objM29896g, unknownFieldSchema);
                    } else if (!unknownFieldSchema.mo30077q(reader)) {
                        if (objM29896g == null) {
                            objM29896g = unknownFieldSchema.mo30066f(obj);
                        }
                        if (unknownFieldSchema.m30073m(objM29896g, reader)) {
                        }
                    } else if (reader.skipField()) {
                    }
                }
            } catch (Throwable th) {
                for (int i9 = this.f36984k; i9 < this.f36985l; i9++) {
                    objM29896g = m29896g(obj, this.f36983j[i9], objM29896g, unknownFieldSchema);
                }
                if (objM29896g != null) {
                    unknownFieldSchema.mo30075o(obj, objM29896g);
                }
                throw th;
            }
        }
        for (int i10 = this.f36984k; i10 < this.f36985l; i10++) {
            objM29896g = m29896g(obj, this.f36983j[i10], objM29896g, unknownFieldSchema);
        }
        if (objM29896g != null) {
            unknownFieldSchema.mo30075o(obj, objM29896g);
        }
    }

    /* JADX INFO: renamed from: C */
    private final void m29862C(Object obj, int i3, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jM29870K = m29870K(m29889c0(i3));
        Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
        if (objM30126F == null) {
            objM30126F = this.f36990q.newMapField(obj2);
            UnsafeUtil.m30142V(obj, jM29870K, objM30126F);
        } else if (this.f36990q.isImmutable(objM30126F)) {
            Object objNewMapField = this.f36990q.newMapField(obj2);
            this.f36990q.mergeFrom(objNewMapField, objM30126F);
            UnsafeUtil.m30142V(obj, jM29870K, objNewMapField);
            objM30126F = objNewMapField;
        }
        reader.mo29176f(this.f36990q.forMutableMapData(objM30126F), this.f36990q.forMapMetadata(obj2), extensionRegistryLite);
    }

    /* JADX INFO: renamed from: D */
    private void m29863D(Object obj, Object obj2, int i3) {
        long jM29870K = m29870K(m29889c0(i3));
        if (m29910r(obj2, i3)) {
            Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
            Object objM30126F2 = UnsafeUtil.m30126F(obj2, jM29870K);
            if (objM30126F != null && objM30126F2 != null) {
                UnsafeUtil.m30142V(obj, jM29870K, Internal.m29754h(objM30126F, objM30126F2));
                m29883X(obj, i3);
            } else if (objM30126F2 != null) {
                UnsafeUtil.m30142V(obj, jM29870K, objM30126F2);
                m29883X(obj, i3);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m29864E(Object obj, Object obj2, int i3) {
        int iM29889c0 = m29889c0(i3);
        int iM29869J = m29869J(i3);
        long jM29870K = m29870K(iM29889c0);
        if (m29916x(obj2, iM29869J, i3)) {
            Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
            Object objM30126F2 = UnsafeUtil.m30126F(obj2, jM29870K);
            if (objM30126F != null && objM30126F2 != null) {
                UnsafeUtil.m30142V(obj, jM29870K, Internal.m29754h(objM30126F, objM30126F2));
                m29884Y(obj, iM29869J, i3);
            } else if (objM30126F2 != null) {
                UnsafeUtil.m30142V(obj, jM29870K, objM30126F2);
                m29884Y(obj, iM29869J, i3);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private void m29865F(Object obj, Object obj2, int i3) {
        int iM29889c0 = m29889c0(i3);
        long jM29870K = m29870K(iM29889c0);
        int iM29869J = m29869J(i3);
        switch (m29887b0(iM29889c0)) {
            case 0:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30138R(obj, jM29870K, UnsafeUtil.m30170z(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 1:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30139S(obj, jM29870K, UnsafeUtil.m30121A(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 2:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30141U(obj, jM29870K, UnsafeUtil.m30124D(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 3:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30141U(obj, jM29870K, UnsafeUtil.m30124D(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 4:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30140T(obj, jM29870K, UnsafeUtil.m30122B(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 5:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30141U(obj, jM29870K, UnsafeUtil.m30124D(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 6:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30140T(obj, jM29870K, UnsafeUtil.m30122B(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 7:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30131K(obj, jM29870K, UnsafeUtil.m30163s(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 8:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30142V(obj, jM29870K, UnsafeUtil.m30126F(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 9:
                m29863D(obj, obj2, i3);
                break;
            case 10:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30142V(obj, jM29870K, UnsafeUtil.m30126F(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 11:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30140T(obj, jM29870K, UnsafeUtil.m30122B(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 12:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30140T(obj, jM29870K, UnsafeUtil.m30122B(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 13:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30140T(obj, jM29870K, UnsafeUtil.m30122B(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 14:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30141U(obj, jM29870K, UnsafeUtil.m30124D(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 15:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30140T(obj, jM29870K, UnsafeUtil.m30122B(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 16:
                if (m29910r(obj2, i3)) {
                    UnsafeUtil.m30141U(obj, jM29870K, UnsafeUtil.m30124D(obj2, jM29870K));
                    m29883X(obj, i3);
                }
                break;
            case 17:
                m29863D(obj, obj2, i3);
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
                this.f36987n.mo29815d(obj, obj2, jM29870K);
                break;
            case 50:
                SchemaUtil.m29965F(this.f36990q, obj, obj2, jM29870K);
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
                if (m29916x(obj2, iM29869J, i3)) {
                    UnsafeUtil.m30142V(obj, jM29870K, UnsafeUtil.m30126F(obj2, jM29870K));
                    m29884Y(obj, iM29869J, i3);
                }
                break;
            case C13864o6.f102389f /* 60 */:
                m29864E(obj, obj2, i3);
                break;
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m29916x(obj2, iM29869J, i3)) {
                    UnsafeUtil.m30142V(obj, jM29870K, UnsafeUtil.m30126F(obj2, jM29870K));
                    m29884Y(obj, iM29869J, i3);
                }
                break;
            case 68:
                m29864E(obj, obj2, i3);
                break;
        }
    }

    /* JADX INFO: renamed from: G */
    static MessageSchema m29866G(Class cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? m29868I((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : m29867H((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: H */
    static MessageSchema m29867H(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int iM29647e;
        int iM29647e2;
        boolean z2 = structuralMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fieldInfoArrM30050b = structuralMessageInfo.m30050b();
        if (fieldInfoArrM30050b.length == 0) {
            iM29647e = 0;
            iM29647e2 = 0;
        } else {
            iM29647e = fieldInfoArrM30050b[0].m29647e();
            iM29647e2 = fieldInfoArrM30050b[fieldInfoArrM30050b.length - 1].m29647e();
        }
        int length = fieldInfoArrM30050b.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i3 = 0;
        int i4 = 0;
        for (FieldInfo fieldInfo : fieldInfoArrM30050b) {
            if (fieldInfo.m29653l() == FieldType.f36830f0) {
                i3++;
            } else if (fieldInfo.m29653l().m29684a() >= 18 && fieldInfo.m29653l().m29684a() <= 49) {
                i4++;
            }
        }
        int[] iArr2 = i3 > 0 ? new int[i3] : null;
        int[] iArr3 = i4 > 0 ? new int[i4] : null;
        int[] iArrM30049a = structuralMessageInfo.m30049a();
        if (iArrM30049a == null) {
            iArrM30049a = f36972r;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < fieldInfoArrM30050b.length) {
            FieldInfo fieldInfo2 = fieldInfoArrM30050b[i5];
            int iM29647e3 = fieldInfo2.m29647e();
            m29886a0(fieldInfo2, iArr, i6, z2, objArr);
            if (i7 < iArrM30049a.length && iArrM30049a[i7] == iM29647e3) {
                iArrM30049a[i7] = i6;
                i7++;
            }
            if (fieldInfo2.m29653l() == FieldType.f36830f0) {
                iArr2[i8] = i6;
                i8++;
            } else {
                if (fieldInfo2.m29653l().m29684a() >= 18 && fieldInfo2.m29653l().m29684a() <= 49) {
                    iArr3[i9] = (int) UnsafeUtil.m30130J(fieldInfo2.m29646d());
                    i9++;
                }
                i5++;
                i6 += 3;
            }
            i5++;
            i6 += 3;
        }
        if (iArr2 == null) {
            iArr2 = f36972r;
        }
        if (iArr3 == null) {
            iArr3 = f36972r;
        }
        int[] iArr4 = new int[iArrM30049a.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM30049a, 0, iArr4, 0, iArrM30049a.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM30049a.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM30049a.length + iArr2.length, iArr3.length);
        return new MessageSchema(iArr, objArr, iM29647e, iM29647e2, structuralMessageInfo.getDefaultInstance(), z2, true, iArr4, iArrM30049a.length, iArrM30049a.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0278  */
    /* JADX WARN: Code duplicated, block: B:126:0x027e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:131:0x0298  */
    /* JADX WARN: Code duplicated, block: B:166:0x034d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0398  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a1  */
    /* JADX INFO: renamed from: I */
    static MessageSchema m29868I(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        boolean z2;
        int i17;
        int[] iArr2;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i21;
        Field fieldM29882W;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldM29882W2;
        int i26;
        Object obj2;
        Field fieldM29882W3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        char cCharAt14;
        int i31 = 0;
        boolean z3 = rawMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        String strM29949b = rawMessageInfo.m29949b();
        int length = strM29949b.length();
        int iCharAt4 = strM29949b.charAt(0);
        if (iCharAt4 >= 55296) {
            int i32 = iCharAt4 & 8191;
            int i33 = 1;
            int i34 = 13;
            while (true) {
                i3 = i33 + 1;
                cCharAt14 = strM29949b.charAt(i33);
                if (cCharAt14 < 55296) {
                    break;
                }
                i32 |= (cCharAt14 & 8191) << i34;
                i34 += 13;
                i33 = i3;
            }
            iCharAt4 = i32 | (cCharAt14 << i34);
        } else {
            i3 = 1;
        }
        int i35 = i3 + 1;
        int iCharAt5 = strM29949b.charAt(i3);
        if (iCharAt5 >= 55296) {
            int i36 = iCharAt5 & 8191;
            int i37 = 13;
            while (true) {
                i30 = i35 + 1;
                cCharAt13 = strM29949b.charAt(i35);
                if (cCharAt13 < 55296) {
                    break;
                }
                i36 |= (cCharAt13 & 8191) << i37;
                i37 += 13;
                i35 = i30;
            }
            iCharAt5 = i36 | (cCharAt13 << i37);
            i35 = i30;
        }
        if (iCharAt5 == 0) {
            iArr = f36972r;
            i5 = 0;
            i6 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt6 = strM29949b.charAt(i35);
            if (iCharAt6 >= 55296) {
                int i39 = iCharAt6 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt8 = strM29949b.charAt(i38);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt8 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt6 = i39 | (cCharAt8 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt7 = strM29949b.charAt(i38);
            if (iCharAt7 >= 55296) {
                int i42 = iCharAt7 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt7 = strM29949b.charAt(i41);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt7 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt7 = i42 | (cCharAt7 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt8 = strM29949b.charAt(i41);
            if (iCharAt8 >= 55296) {
                int i45 = iCharAt8 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt6 = strM29949b.charAt(i44);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt6 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt8 = i45 | (cCharAt6 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            iCharAt = strM29949b.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt5 = strM29949b.charAt(i47);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt5 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt = i48 | (cCharAt5 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            iCharAt2 = strM29949b.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt4 = strM29949b.charAt(i50);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt4 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt2 = i51 | (cCharAt4 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt9 = strM29949b.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt3 = strM29949b.charAt(i53);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt3 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt9 = i54 | (cCharAt3 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int iCharAt10 = strM29949b.charAt(i53);
            if (iCharAt10 >= 55296) {
                int i57 = iCharAt10 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt2 = strM29949b.charAt(i56);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt2 & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                iCharAt10 = i57 | (cCharAt2 << i58);
                i56 = i8;
            }
            int i59 = i56 + 1;
            iCharAt3 = strM29949b.charAt(i56);
            if (iCharAt3 >= 55296) {
                int i60 = iCharAt3 & 8191;
                int i61 = i59;
                int i62 = 13;
                while (true) {
                    i7 = i61 + 1;
                    cCharAt = strM29949b.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i60 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i61 = i7;
                }
                iCharAt3 = i60 | (cCharAt << i62);
                i59 = i7;
            }
            int[] iArr3 = new int[iCharAt3 + iCharAt9 + iCharAt10];
            i4 = (iCharAt6 * 2) + iCharAt7;
            i5 = iCharAt6;
            i35 = i59;
            int i63 = iCharAt9;
            iArr = iArr3;
            i31 = iCharAt8;
            i6 = i63;
        }
        Unsafe unsafe = f36973s;
        Object[] objArrM29948a = rawMessageInfo.m29948a();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr4 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 * 2];
        int i64 = iCharAt3 + i6;
        int i65 = iCharAt3;
        int i66 = i64;
        int i67 = 0;
        int i68 = 0;
        while (i35 < length) {
            int i69 = i35 + 1;
            int iCharAt11 = strM29949b.charAt(i35);
            int i70 = length;
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = i69;
                int i73 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt12 = strM29949b.charAt(i72);
                    i15 = iCharAt3;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i29;
                    iCharAt3 = i15;
                }
                iCharAt11 = i71 | (cCharAt12 << i73);
                i16 = i29;
            } else {
                i15 = iCharAt3;
                i16 = i69;
            }
            int i74 = i16 + 1;
            int iCharAt12 = strM29949b.charAt(i16);
            if (iCharAt12 >= 55296) {
                int i75 = iCharAt12 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i28 = i76 + 1;
                    cCharAt11 = strM29949b.charAt(i76);
                    z2 = z3;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i28;
                    z3 = z2;
                }
                iCharAt12 = i75 | (cCharAt11 << i77);
                i17 = i28;
            } else {
                z2 = z3;
                i17 = i74;
            }
            int i78 = iCharAt12 & 255;
            int i79 = iCharAt;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i80 = i67;
            if (i78 >= 51) {
                int i81 = i17 + 1;
                int iCharAt13 = strM29949b.charAt(i17);
                char c3 = 55296;
                if (iCharAt13 >= 55296) {
                    int i82 = iCharAt13 & 8191;
                    int i83 = 13;
                    while (true) {
                        i27 = i81 + 1;
                        cCharAt10 = strM29949b.charAt(i81);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i82 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i81 = i27;
                        c3 = 55296;
                    }
                    iCharAt13 = i82 | (cCharAt10 << i83);
                    i81 = i27;
                }
                int i84 = i78 - 51;
                int i85 = i81;
                if (i84 == 9 || i84 == 17) {
                    i24 = i4 + 1;
                    objArr[((i68 / 3) * 2) + 1] = objArrM29948a[i4];
                } else {
                    if (i84 == 12 && (iCharAt4 & 1) == 1) {
                        i24 = i4 + 1;
                        objArr[((i68 / 3) * 2) + 1] = objArrM29948a[i4];
                    }
                    i25 = iCharAt13 * 2;
                    obj = objArrM29948a[i25];
                    if (obj instanceof Field) {
                        fieldM29882W2 = (Field) obj;
                    } else {
                        fieldM29882W2 = m29882W(cls, (String) obj);
                        objArrM29948a[i25] = fieldM29882W2;
                    }
                    iArr2 = iArr4;
                    i18 = iCharAt11;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM29882W2);
                    i26 = i25 + 1;
                    obj2 = objArrM29948a[i26];
                    if (obj2 instanceof Field) {
                        fieldM29882W3 = (Field) obj2;
                    } else {
                        fieldM29882W3 = m29882W(cls, (String) obj2);
                        objArrM29948a[i26] = fieldM29882W3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM29882W3);
                    i20 = i31;
                    i19 = i4;
                    i17 = i85;
                    i21 = 0;
                    cls = cls;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset = iObjectFieldOffset3;
                }
                i4 = i24;
                i25 = iCharAt13 * 2;
                obj = objArrM29948a[i25];
                if (obj instanceof Field) {
                    fieldM29882W2 = (Field) obj;
                } else {
                    fieldM29882W2 = m29882W(cls, (String) obj);
                    objArrM29948a[i25] = fieldM29882W2;
                }
                iArr2 = iArr4;
                i18 = iCharAt11;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM29882W2);
                i26 = i25 + 1;
                obj2 = objArrM29948a[i26];
                if (obj2 instanceof Field) {
                    fieldM29882W3 = (Field) obj2;
                } else {
                    fieldM29882W3 = m29882W(cls, (String) obj2);
                    objArrM29948a[i26] = fieldM29882W3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldM29882W3);
                i20 = i31;
                i19 = i4;
                i17 = i85;
                i21 = 0;
                cls = cls;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                iObjectFieldOffset = iObjectFieldOffset5;
            } else {
                iArr2 = iArr4;
                i18 = iCharAt11;
                i19 = i4 + 1;
                Field fieldM29882W4 = m29882W(cls, (String) objArrM29948a[i4]);
                if (i78 == 9 || i78 == 17) {
                    i20 = i31;
                    objArr[((i68 / 3) * 2) + 1] = fieldM29882W4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i20 = i31;
                        i23 = i4 + 2;
                        objArr[((i68 / 3) * 2) + 1] = objArrM29948a[i19];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i20 = i31;
                        if ((iCharAt4 & 1) == 1) {
                            i23 = i4 + 2;
                            objArr[((i68 / 3) * 2) + 1] = objArrM29948a[i19];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM29882W4);
                        if ((iCharAt4 & 1) == 1 || i78 > 17) {
                            iObjectFieldOffset2 = 0;
                            i21 = 0;
                        } else {
                            int i86 = i17 + 1;
                            int iCharAt14 = strM29949b.charAt(i17);
                            if (iCharAt14 >= 55296) {
                                int i87 = iCharAt14 & 8191;
                                int i88 = 13;
                                while (true) {
                                    i22 = i86 + 1;
                                    cCharAt9 = strM29949b.charAt(i86);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i87 |= (cCharAt9 & 8191) << i88;
                                    i88 += 13;
                                    i86 = i22;
                                }
                                iCharAt14 = i87 | (cCharAt9 << i88);
                                i86 = i22;
                            }
                            int i89 = (i5 * 2) + (iCharAt14 / 32);
                            Object obj3 = objArrM29948a[i89];
                            if (obj3 instanceof Field) {
                                fieldM29882W = (Field) obj3;
                            } else {
                                fieldM29882W = m29882W(cls, (String) obj3);
                                objArrM29948a[i89] = fieldM29882W;
                            }
                            i17 = i86;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM29882W);
                            i21 = iCharAt14 % 32;
                        }
                        if (i78 >= 18 && i78 <= 49) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                    } else if (i78 == 50) {
                        int i90 = i65 + 1;
                        iArr[i65] = i68;
                        int i91 = (i68 / 3) * 2;
                        int i92 = i4 + 2;
                        objArr[i91] = objArrM29948a[i19];
                        if ((iCharAt12 & C13781a.f101803n) != 0) {
                            i19 = i4 + 3;
                            objArr[i91 + 1] = objArrM29948a[i92];
                            i20 = i31;
                            i65 = i90;
                        } else {
                            i65 = i90;
                            i19 = i92;
                            i20 = i31;
                        }
                    } else {
                        i20 = i31;
                    }
                    i19 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM29882W4);
                    if ((iCharAt4 & 1) == 1) {
                        iObjectFieldOffset2 = 0;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 0;
                        i21 = 0;
                    }
                    if (i78 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM29882W4);
                if ((iCharAt4 & 1) == 1) {
                    iObjectFieldOffset2 = 0;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 0;
                    i21 = 0;
                }
                if (i78 >= 18) {
                    iArr[i66] = iObjectFieldOffset;
                    i66++;
                }
            }
            int i93 = i68 + 1;
            iArr2[i68] = i18;
            int i94 = i68 + 2;
            String str = strM29949b;
            iArr2[i93] = ((iCharAt12 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | ((iCharAt12 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | (i78 << 20) | iObjectFieldOffset;
            i68 += 3;
            iArr2[i94] = (i21 << 20) | iObjectFieldOffset2;
            i4 = i19;
            cls = cls;
            iArr4 = iArr2;
            i35 = i17;
            iCharAt = i79;
            length = i70;
            i31 = i20;
            iCharAt3 = i15;
            z3 = z2;
            i67 = i80;
            strM29949b = str;
        }
        return new MessageSchema(iArr4, objArr, i31, iCharAt, rawMessageInfo.getDefaultInstance(), z3, false, iArr, iCharAt3, i64, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX INFO: renamed from: J */
    private int m29869J(int i3) {
        return this.f36974a[i3];
    }

    /* JADX INFO: renamed from: K */
    private static long m29870K(int i3) {
        return i3 & 1048575;
    }

    /* JADX INFO: renamed from: L */
    private static boolean m29871L(Object obj, long j3) {
        return ((Boolean) UnsafeUtil.m30126F(obj, j3)).booleanValue();
    }

    /* JADX INFO: renamed from: M */
    private static double m29872M(Object obj, long j3) {
        return ((Double) UnsafeUtil.m30126F(obj, j3)).doubleValue();
    }

    /* JADX INFO: renamed from: N */
    private static float m29873N(Object obj, long j3) {
        return ((Float) UnsafeUtil.m30126F(obj, j3)).floatValue();
    }

    /* JADX INFO: renamed from: O */
    private static int m29874O(Object obj, long j3) {
        return ((Integer) UnsafeUtil.m30126F(obj, j3)).intValue();
    }

    /* JADX INFO: renamed from: P */
    private static long m29875P(Object obj, long j3) {
        return ((Long) UnsafeUtil.m30126F(obj, j3)).longValue();
    }

    /* JADX INFO: renamed from: Q */
    private int m29876Q(int i3) {
        if (i3 < this.f36976c || i3 > this.f36977d) {
            return -1;
        }
        return m29885Z(i3, 0);
    }

    /* JADX INFO: renamed from: R */
    private int m29877R(int i3) {
        return this.f36974a[i3 + 2];
    }

    /* JADX INFO: renamed from: S */
    private void m29878S(Object obj, long j3, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo29177g(this.f36987n.mo29816e(obj, j3), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: T */
    private void m29879T(Object obj, int i3, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.mo29174d(this.f36987n.mo29816e(obj, m29870K(i3)), schema, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: U */
    private void m29880U(Object obj, int i3, Reader reader) {
        if (m29909q(i3)) {
            UnsafeUtil.m30142V(obj, m29870K(i3), reader.readStringRequireUtf8());
        } else if (this.f36980g) {
            UnsafeUtil.m30142V(obj, m29870K(i3), reader.readString());
        } else {
            UnsafeUtil.m30142V(obj, m29870K(i3), reader.readBytes());
        }
    }

    /* JADX INFO: renamed from: V */
    private void m29881V(Object obj, int i3, Reader reader) {
        if (m29909q(i3)) {
            reader.readStringListRequireUtf8(this.f36987n.mo29816e(obj, m29870K(i3)));
        } else {
            reader.readStringList(this.f36987n.mo29816e(obj, m29870K(i3)));
        }
    }

    /* JADX INFO: renamed from: W */
    private static Field m29882W(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: X */
    private void m29883X(Object obj, int i3) {
        if (this.f36981h) {
            return;
        }
        int iM29877R = m29877R(i3);
        long j3 = iM29877R & 1048575;
        UnsafeUtil.m30140T(obj, j3, UnsafeUtil.m30122B(obj, j3) | (1 << (iM29877R >>> 20)));
    }

    /* JADX INFO: renamed from: Y */
    private void m29884Y(Object obj, int i3, int i4) {
        UnsafeUtil.m30140T(obj, m29877R(i4) & 1048575, i3);
    }

    /* JADX INFO: renamed from: Z */
    private int m29885Z(int i3, int i4) {
        int length = (this.f36974a.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int iM29869J = m29869J(i6);
            if (i3 == iM29869J) {
                return i6;
            }
            if (i3 < iM29869J) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a0 */
    private static void m29886a0(FieldInfo fieldInfo, int[] iArr, int i3, boolean z2, Object[] objArr) {
        int iM30130J;
        int iM30130J2;
        int iM29684a;
        int iNumberOfTrailingZeros;
        int i4;
        int i5;
        Class clsM29649h;
        int i6;
        OneofInfo oneofInfoM29650i = fieldInfo.m29650i();
        if (oneofInfoM29650i == null) {
            FieldType fieldTypeM29653l = fieldInfo.m29653l();
            iM30130J = (int) UnsafeUtil.m30130J(fieldInfo.m29646d());
            int iM29684a2 = fieldTypeM29653l.m29684a();
            if (!z2 && !fieldTypeM29653l.m29685b() && !fieldTypeM29653l.m29686c()) {
                int iM30130J3 = (int) UnsafeUtil.m30130J(fieldInfo.m29651j());
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.m29652k());
                iM29684a = iM29684a2;
                i4 = iM30130J3;
            } else if (fieldInfo.m29644b() == null) {
                iM29684a = iM29684a2;
                iNumberOfTrailingZeros = 0;
                i4 = 0;
            } else {
                iM30130J2 = (int) UnsafeUtil.m30130J(fieldInfo.m29644b());
                iM29684a = iM29684a2;
            }
            iArr[i3] = fieldInfo.m29647e();
            int i7 = i3 + 1;
            if (fieldInfo.m29654m()) {
                i5 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i5 = 0;
            }
            iArr[i7] = (iM29684a << 20) | (fieldInfo.m29655n() ? DriveFile.MODE_READ_ONLY : 0) | i5 | iM30130J;
            iArr[i3 + 2] = (iNumberOfTrailingZeros << 20) | i4;
            clsM29649h = fieldInfo.m29649h();
            if (fieldInfo.m29648g() != null) {
                if (clsM29649h != null) {
                    objArr[((i3 / 3) * 2) + 1] = clsM29649h;
                    return;
                } else {
                    if (fieldInfo.m29645c() != null) {
                        objArr[((i3 / 3) * 2) + 1] = fieldInfo.m29645c();
                        return;
                    }
                    return;
                }
            }
            i6 = (i3 / 3) * 2;
            objArr[i6] = fieldInfo.m29648g();
            if (clsM29649h != null) {
                objArr[i6 + 1] = clsM29649h;
            } else if (fieldInfo.m29645c() != null) {
                objArr[i6 + 1] = fieldInfo.m29645c();
            }
        }
        iM29684a = fieldInfo.m29653l().m29684a() + 51;
        iM30130J = (int) UnsafeUtil.m30130J(oneofInfoM29650i.m29935b());
        iM30130J2 = (int) UnsafeUtil.m30130J(oneofInfoM29650i.m29934a());
        i4 = iM30130J2;
        iNumberOfTrailingZeros = 0;
        iArr[i3] = fieldInfo.m29647e();
        int i8 = i3 + 1;
        if (fieldInfo.m29654m()) {
            i5 = DriveFile.MODE_WRITE_ONLY;
        } else {
            i5 = 0;
        }
        iArr[i8] = (iM29684a << 20) | (fieldInfo.m29655n() ? DriveFile.MODE_READ_ONLY : 0) | i5 | iM30130J;
        iArr[i3 + 2] = (iNumberOfTrailingZeros << 20) | i4;
        clsM29649h = fieldInfo.m29649h();
        if (fieldInfo.m29648g() != null) {
            if (clsM29649h != null) {
                objArr[((i3 / 3) * 2) + 1] = clsM29649h;
                return;
            } else {
                if (fieldInfo.m29645c() != null) {
                    objArr[((i3 / 3) * 2) + 1] = fieldInfo.m29645c();
                    return;
                }
                return;
            }
        }
        i6 = (i3 / 3) * 2;
        objArr[i6] = fieldInfo.m29648g();
        if (clsM29649h != null) {
            objArr[i6 + 1] = clsM29649h;
        } else if (fieldInfo.m29645c() != null) {
            objArr[i6 + 1] = fieldInfo.m29645c();
        }
    }

    /* JADX INFO: renamed from: b0 */
    private static int m29887b0(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: c */
    private boolean m29888c(Object obj, Object obj2, int i3) {
        return m29910r(obj, i3) == m29910r(obj2, i3);
    }

    /* JADX INFO: renamed from: c0 */
    private int m29889c0(int i3) {
        return this.f36974a[i3 + 1];
    }

    /* JADX INFO: renamed from: d */
    private static boolean m29890d(Object obj, long j3) {
        return UnsafeUtil.m30163s(obj, j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: d0 */
    private void m29891d0(Object obj, Writer writer) {
        Iterator itM29679r;
        Map.Entry entry;
        Map.Entry entry2;
        int i3;
        if (this.f36979f) {
            FieldSet fieldSetMo29627c = this.f36989p.mo29627c(obj);
            if (fieldSetMo29627c.m29676m()) {
                itM29679r = null;
                entry = null;
            } else {
                itM29679r = fieldSetMo29627c.m29679r();
                entry = (Map.Entry) itM29679r.next();
            }
        } else {
            itM29679r = null;
            entry = null;
        }
        int length = this.f36974a.length;
        Unsafe unsafe = f36973s;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iM29889c0 = m29889c0(i5);
            int iM29869J = m29869J(i5);
            int iM29887b0 = m29887b0(iM29889c0);
            if (this.f36981h || iM29887b0 > 17) {
                entry2 = entry;
                i3 = 0;
            } else {
                int i7 = this.f36974a[i5 + 2];
                int i8 = i7 & 1048575;
                Map.Entry entry3 = entry;
                if (i8 != i4) {
                    i6 = unsafe.getInt(obj, i8);
                    i4 = i8;
                }
                i3 = 1 << (i7 >>> 20);
                entry2 = entry3;
            }
            while (entry2 != null && this.f36989p.mo29625a(entry2) <= iM29869J) {
                this.f36989p.mo29634j(writer, entry2);
                entry2 = itM29679r.hasNext() ? (Map.Entry) itM29679r.next() : null;
            }
            Map.Entry entry4 = entry2;
            int i9 = length;
            long jM29870K = m29870K(iM29889c0);
            switch (iM29887b0) {
                case 0:
                    if ((i3 & i6) != 0) {
                        writer.writeDouble(iM29869J, m29892e(obj, jM29870K));
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 1:
                    if ((i3 & i6) != 0) {
                        writer.writeFloat(iM29869J, m29900i(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 2:
                    if ((i3 & i6) != 0) {
                        writer.writeInt64(iM29869J, unsafe.getLong(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 3:
                    if ((i3 & i6) != 0) {
                        writer.writeUInt64(iM29869J, unsafe.getLong(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 4:
                    if ((i3 & i6) != 0) {
                        writer.writeInt32(iM29869J, unsafe.getInt(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 5:
                    if ((i3 & i6) != 0) {
                        writer.writeFixed64(iM29869J, unsafe.getLong(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 6:
                    if ((i3 & i6) != 0) {
                        writer.writeFixed32(iM29869J, unsafe.getInt(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 7:
                    if ((i3 & i6) != 0) {
                        writer.writeBool(iM29869J, m29890d(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 8:
                    if ((i3 & i6) != 0) {
                        m29899h0(iM29869J, unsafe.getObject(obj, jM29870K), writer);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 9:
                    if ((i3 & i6) != 0) {
                        writer.mo29246b(iM29869J, unsafe.getObject(obj, jM29870K), m29904l(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 10:
                    if ((i3 & i6) != 0) {
                        writer.mo29245a(iM29869J, (ByteString) unsafe.getObject(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 11:
                    if ((i3 & i6) != 0) {
                        writer.writeUInt32(iM29869J, unsafe.getInt(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 12:
                    if ((i3 & i6) != 0) {
                        writer.writeEnum(iM29869J, unsafe.getInt(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 13:
                    if ((i3 & i6) != 0) {
                        writer.writeSFixed32(iM29869J, unsafe.getInt(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 14:
                    if ((i3 & i6) != 0) {
                        writer.writeSFixed64(iM29869J, unsafe.getLong(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 15:
                    if ((i3 & i6) != 0) {
                        writer.writeSInt32(iM29869J, unsafe.getInt(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 16:
                    if ((i3 & i6) != 0) {
                        writer.writeSInt64(iM29869J, unsafe.getLong(obj, jM29870K));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 17:
                    if ((i3 & i6) != 0) {
                        writer.mo29249e(iM29869J, unsafe.getObject(obj, jM29870K), m29904l(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 18:
                    SchemaUtil.m29975P(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 19:
                    SchemaUtil.m29979T(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 20:
                    SchemaUtil.m29982W(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 21:
                    SchemaUtil.m29995e0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 22:
                    SchemaUtil.m29981V(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 23:
                    SchemaUtil.m29978S(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 24:
                    SchemaUtil.m29977R(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 25:
                    SchemaUtil.m29973N(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 26:
                    SchemaUtil.m29991c0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer);
                    break;
                case 27:
                    SchemaUtil.m29983X(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, m29904l(i5));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.m29974O(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer);
                    break;
                case 29:
                    SchemaUtil.m29993d0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 30:
                    SchemaUtil.m29976Q(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.m29984Y(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 32:
                    SchemaUtil.m29985Z(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 33:
                    SchemaUtil.m29987a0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.m29989b0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.m29975P(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 36:
                    SchemaUtil.m29979T(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 37:
                    SchemaUtil.m29982W(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.m29995e0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.m29981V(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 40:
                    SchemaUtil.m29978S(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 41:
                    SchemaUtil.m29977R(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 42:
                    SchemaUtil.m29973N(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 43:
                    SchemaUtil.m29993d0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 44:
                    SchemaUtil.m29976Q(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 45:
                    SchemaUtil.m29984Y(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 46:
                    SchemaUtil.m29985Z(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 47:
                    SchemaUtil.m29987a0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 48:
                    SchemaUtil.m29989b0(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, true);
                    break;
                case 49:
                    SchemaUtil.m29980U(m29869J(i5), (List) unsafe.getObject(obj, jM29870K), writer, m29904l(i5));
                    break;
                case 50:
                    m29897g0(writer, iM29869J, unsafe.getObject(obj, jM29870K), i5);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeDouble(iM29869J, m29872M(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeFloat(iM29869J, m29873N(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeInt64(iM29869J, m29875P(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeUInt64(iM29869J, m29875P(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeInt32(iM29869J, m29874O(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeFixed64(iM29869J, m29875P(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeFixed32(iM29869J, m29874O(obj, jM29870K));
                    }
                    break;
                case 58:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeBool(iM29869J, m29871L(obj, jM29870K));
                    }
                    break;
                case 59:
                    if (m29916x(obj, iM29869J, i5)) {
                        m29899h0(iM29869J, unsafe.getObject(obj, jM29870K), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.mo29246b(iM29869J, unsafe.getObject(obj, jM29870K), m29904l(i5));
                    }
                    break;
                case 61:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.mo29245a(iM29869J, (ByteString) unsafe.getObject(obj, jM29870K));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeUInt32(iM29869J, m29874O(obj, jM29870K));
                    }
                    break;
                case 63:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeEnum(iM29869J, m29874O(obj, jM29870K));
                    }
                    break;
                case 64:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeSFixed32(iM29869J, m29874O(obj, jM29870K));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeSFixed64(iM29869J, m29875P(obj, jM29870K));
                    }
                    break;
                case 66:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeSInt32(iM29869J, m29874O(obj, jM29870K));
                    }
                    break;
                case 67:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.writeSInt64(iM29869J, m29875P(obj, jM29870K));
                    }
                    break;
                case 68:
                    if (m29916x(obj, iM29869J, i5)) {
                        writer.mo29249e(iM29869J, unsafe.getObject(obj, jM29870K), m29904l(i5));
                    }
                    break;
            }
            i5 += 3;
            length = i9;
            entry = entry4;
        }
        while (entry != null) {
            this.f36989p.mo29634j(writer, entry);
            entry = itM29679r.hasNext() ? (Map.Entry) itM29679r.next() : null;
        }
        m29901i0(this.f36988o, obj, writer);
    }

    /* JADX INFO: renamed from: e */
    private static double m29892e(Object obj, long j3) {
        return UnsafeUtil.m30170z(obj, j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: e0 */
    private void m29893e0(Object obj, Writer writer) {
        Iterator itM29679r;
        Map.Entry entry;
        if (this.f36979f) {
            FieldSet fieldSetMo29627c = this.f36989p.mo29627c(obj);
            if (fieldSetMo29627c.m29676m()) {
                itM29679r = null;
                entry = null;
            } else {
                itM29679r = fieldSetMo29627c.m29679r();
                entry = (Map.Entry) itM29679r.next();
            }
        } else {
            itM29679r = null;
            entry = null;
        }
        int length = this.f36974a.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iM29889c0 = m29889c0(i3);
            int iM29869J = m29869J(i3);
            while (entry != null && this.f36989p.mo29625a(entry) <= iM29869J) {
                this.f36989p.mo29634j(writer, entry);
                entry = itM29679r.hasNext() ? (Map.Entry) itM29679r.next() : null;
            }
            switch (m29887b0(iM29889c0)) {
                case 0:
                    if (m29910r(obj, i3)) {
                        writer.writeDouble(iM29869J, m29892e(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 1:
                    if (m29910r(obj, i3)) {
                        writer.writeFloat(iM29869J, m29900i(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 2:
                    if (m29910r(obj, i3)) {
                        writer.writeInt64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 3:
                    if (m29910r(obj, i3)) {
                        writer.writeUInt64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 4:
                    if (m29910r(obj, i3)) {
                        writer.writeInt32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 5:
                    if (m29910r(obj, i3)) {
                        writer.writeFixed64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 6:
                    if (m29910r(obj, i3)) {
                        writer.writeFixed32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 7:
                    if (m29910r(obj, i3)) {
                        writer.writeBool(iM29869J, m29890d(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 8:
                    if (m29910r(obj, i3)) {
                        m29899h0(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    }
                    break;
                case 9:
                    if (m29910r(obj, i3)) {
                        writer.mo29246b(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(i3));
                    }
                    break;
                case 10:
                    if (m29910r(obj, i3)) {
                        writer.mo29245a(iM29869J, (ByteString) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 11:
                    if (m29910r(obj, i3)) {
                        writer.writeUInt32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 12:
                    if (m29910r(obj, i3)) {
                        writer.writeEnum(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 13:
                    if (m29910r(obj, i3)) {
                        writer.writeSFixed32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 14:
                    if (m29910r(obj, i3)) {
                        writer.writeSFixed64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 15:
                    if (m29910r(obj, i3)) {
                        writer.writeSInt32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 16:
                    if (m29910r(obj, i3)) {
                        writer.writeSInt64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 17:
                    if (m29910r(obj, i3)) {
                        writer.mo29249e(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(i3));
                    }
                    break;
                case 18:
                    SchemaUtil.m29975P(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m29979T(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m29982W(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m29995e0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m29981V(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m29978S(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m29977R(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m29973N(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m29991c0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    break;
                case 27:
                    SchemaUtil.m29983X(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, m29904l(i3));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.m29974O(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    break;
                case 29:
                    SchemaUtil.m29993d0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m29976Q(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.m29984Y(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m29985Z(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m29987a0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.m29989b0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.m29975P(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m29979T(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m29982W(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.m29995e0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.m29981V(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m29978S(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m29977R(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m29973N(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m29993d0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m29976Q(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m29984Y(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m29985Z(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m29987a0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m29989b0(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 49:
                    SchemaUtil.m29980U(m29869J(i3), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, m29904l(i3));
                    break;
                case 50:
                    m29897g0(writer, iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), i3);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeDouble(iM29869J, m29872M(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeFloat(iM29869J, m29873N(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeInt64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeUInt64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeInt32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeFixed64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeFixed32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 58:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeBool(iM29869J, m29871L(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 59:
                    if (m29916x(obj, iM29869J, i3)) {
                        m29899h0(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.mo29246b(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(i3));
                    }
                    break;
                case 61:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.mo29245a(iM29869J, (ByteString) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeUInt32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 63:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeEnum(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 64:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeSFixed32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeSFixed64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 66:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeSInt32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 67:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.writeSInt64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 68:
                    if (m29916x(obj, iM29869J, i3)) {
                        writer.mo29249e(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(i3));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f36989p.mo29634j(writer, entry);
            entry = itM29679r.hasNext() ? (Map.Entry) itM29679r.next() : null;
        }
        m29901i0(this.f36988o, obj, writer);
    }

    /* JADX INFO: renamed from: f */
    private boolean m29894f(Object obj, Object obj2, int i3) {
        int iM29889c0 = m29889c0(i3);
        long jM29870K = m29870K(iM29889c0);
        switch (m29887b0(iM29889c0)) {
            case 0:
                return m29888c(obj, obj2, i3) && Double.doubleToLongBits(UnsafeUtil.m30170z(obj, jM29870K)) == Double.doubleToLongBits(UnsafeUtil.m30170z(obj2, jM29870K));
            case 1:
                return m29888c(obj, obj2, i3) && Float.floatToIntBits(UnsafeUtil.m30121A(obj, jM29870K)) == Float.floatToIntBits(UnsafeUtil.m30121A(obj2, jM29870K));
            case 2:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30124D(obj, jM29870K) == UnsafeUtil.m30124D(obj2, jM29870K);
            case 3:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30124D(obj, jM29870K) == UnsafeUtil.m30124D(obj2, jM29870K);
            case 4:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30122B(obj, jM29870K) == UnsafeUtil.m30122B(obj2, jM29870K);
            case 5:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30124D(obj, jM29870K) == UnsafeUtil.m30124D(obj2, jM29870K);
            case 6:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30122B(obj, jM29870K) == UnsafeUtil.m30122B(obj2, jM29870K);
            case 7:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30163s(obj, jM29870K) == UnsafeUtil.m30163s(obj2, jM29870K);
            case 8:
                return m29888c(obj, obj2, i3) && SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
            case 9:
                return m29888c(obj, obj2, i3) && SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
            case 10:
                return m29888c(obj, obj2, i3) && SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
            case 11:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30122B(obj, jM29870K) == UnsafeUtil.m30122B(obj2, jM29870K);
            case 12:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30122B(obj, jM29870K) == UnsafeUtil.m30122B(obj2, jM29870K);
            case 13:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30122B(obj, jM29870K) == UnsafeUtil.m30122B(obj2, jM29870K);
            case 14:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30124D(obj, jM29870K) == UnsafeUtil.m30124D(obj2, jM29870K);
            case 15:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30122B(obj, jM29870K) == UnsafeUtil.m30122B(obj2, jM29870K);
            case 16:
                return m29888c(obj, obj2, i3) && UnsafeUtil.m30124D(obj, jM29870K) == UnsafeUtil.m30124D(obj2, jM29870K);
            case 17:
                return m29888c(obj, obj2, i3) && SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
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
                return SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
            case 50:
                return SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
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
                return m29915w(obj, obj2, i3) && SchemaUtil.m29970K(UnsafeUtil.m30126F(obj, jM29870K), UnsafeUtil.m30126F(obj2, jM29870K));
            default:
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: f0 */
    private void m29895f0(Object obj, Writer writer) {
        Iterator itM29672g;
        Map.Entry entry;
        m29901i0(this.f36988o, obj, writer);
        if (this.f36979f) {
            FieldSet fieldSetMo29627c = this.f36989p.mo29627c(obj);
            if (fieldSetMo29627c.m29676m()) {
                itM29672g = null;
                entry = null;
            } else {
                itM29672g = fieldSetMo29627c.m29672g();
                entry = (Map.Entry) itM29672g.next();
            }
        } else {
            itM29672g = null;
            entry = null;
        }
        for (int length = this.f36974a.length - 3; length >= 0; length -= 3) {
            int iM29889c0 = m29889c0(length);
            int iM29869J = m29869J(length);
            while (entry != null && this.f36989p.mo29625a(entry) > iM29869J) {
                this.f36989p.mo29634j(writer, entry);
                entry = itM29672g.hasNext() ? (Map.Entry) itM29672g.next() : null;
            }
            switch (m29887b0(iM29889c0)) {
                case 0:
                    if (m29910r(obj, length)) {
                        writer.writeDouble(iM29869J, m29892e(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 1:
                    if (m29910r(obj, length)) {
                        writer.writeFloat(iM29869J, m29900i(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 2:
                    if (m29910r(obj, length)) {
                        writer.writeInt64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 3:
                    if (m29910r(obj, length)) {
                        writer.writeUInt64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 4:
                    if (m29910r(obj, length)) {
                        writer.writeInt32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 5:
                    if (m29910r(obj, length)) {
                        writer.writeFixed64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 6:
                    if (m29910r(obj, length)) {
                        writer.writeFixed32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 7:
                    if (m29910r(obj, length)) {
                        writer.writeBool(iM29869J, m29890d(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 8:
                    if (m29910r(obj, length)) {
                        m29899h0(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    }
                    break;
                case 9:
                    if (m29910r(obj, length)) {
                        writer.mo29246b(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(length));
                    }
                    break;
                case 10:
                    if (m29910r(obj, length)) {
                        writer.mo29245a(iM29869J, (ByteString) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 11:
                    if (m29910r(obj, length)) {
                        writer.writeUInt32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 12:
                    if (m29910r(obj, length)) {
                        writer.writeEnum(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 13:
                    if (m29910r(obj, length)) {
                        writer.writeSFixed32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 14:
                    if (m29910r(obj, length)) {
                        writer.writeSFixed64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 15:
                    if (m29910r(obj, length)) {
                        writer.writeSInt32(iM29869J, m29908p(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 16:
                    if (m29910r(obj, length)) {
                        writer.writeSInt64(iM29869J, m29860A(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 17:
                    if (m29910r(obj, length)) {
                        writer.mo29249e(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(length));
                    }
                    break;
                case 18:
                    SchemaUtil.m29975P(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.m29979T(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.m29982W(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.m29995e0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.m29981V(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.m29978S(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.m29977R(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.m29973N(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.m29991c0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    break;
                case 27:
                    SchemaUtil.m29983X(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, m29904l(length));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.m29974O(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    break;
                case 29:
                    SchemaUtil.m29993d0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.m29976Q(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.m29984Y(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.m29985Z(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.m29987a0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.m29989b0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.m29975P(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.m29979T(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.m29982W(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.m29995e0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.m29981V(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.m29978S(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.m29977R(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.m29973N(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.m29993d0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.m29976Q(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.m29984Y(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.m29985Z(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.m29987a0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.m29989b0(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, true);
                    break;
                case 49:
                    SchemaUtil.m29980U(m29869J(length), (List) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer, m29904l(length));
                    break;
                case 50:
                    m29897g0(writer, iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), length);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeDouble(iM29869J, m29872M(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeFloat(iM29869J, m29873N(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeInt64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeUInt64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeInt32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeFixed64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeFixed32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 58:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeBool(iM29869J, m29871L(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 59:
                    if (m29916x(obj, iM29869J, length)) {
                        m29899h0(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.mo29246b(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(length));
                    }
                    break;
                case 61:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.mo29245a(iM29869J, (ByteString) UnsafeUtil.m30126F(obj, m29870K(iM29889c0)));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeUInt32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 63:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeEnum(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 64:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeSFixed32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeSFixed64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 66:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeSInt32(iM29869J, m29874O(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 67:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.writeSInt64(iM29869J, m29875P(obj, m29870K(iM29889c0)));
                    }
                    break;
                case 68:
                    if (m29916x(obj, iM29869J, length)) {
                        writer.mo29249e(iM29869J, UnsafeUtil.m30126F(obj, m29870K(iM29889c0)), m29904l(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f36989p.mo29634j(writer, entry);
            entry = itM29672g.hasNext() ? (Map.Entry) itM29672g.next() : null;
        }
    }

    /* JADX INFO: renamed from: g */
    private final Object m29896g(Object obj, int i3, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        Internal.EnumVerifier enumVerifierM29902j;
        int iM29869J = m29869J(i3);
        Object objM30126F = UnsafeUtil.m30126F(obj, m29870K(m29889c0(i3)));
        return (objM30126F == null || (enumVerifierM29902j = m29902j(i3)) == null) ? obj2 : m29898h(i3, iM29869J, this.f36990q.forMutableMapData(objM30126F), enumVerifierM29902j, obj2, unknownFieldSchema);
    }

    /* JADX INFO: renamed from: g0 */
    private void m29897g0(Writer writer, int i3, Object obj, int i4) {
        if (obj != null) {
            writer.mo29211c(i3, this.f36990q.forMapMetadata(m29903k(i4)), this.f36990q.forMapData(obj));
        }
    }

    /* JADX INFO: renamed from: h */
    private final Object m29898h(int i3, int i4, Map map, Internal.EnumVerifier enumVerifier, Object obj, UnknownFieldSchema unknownFieldSchema) {
        MapEntryLite.Metadata metadataForMapMetadata = this.f36990q.forMapMetadata(m29903k(i3));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!enumVerifier.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = unknownFieldSchema.mo30074n();
                }
                ByteString.CodedBuilder codedBuilderM29348v = ByteString.m29348v(MapEntryLite.m29834b(metadataForMapMetadata, entry.getKey(), entry.getValue()));
                try {
                    MapEntryLite.m29836e(codedBuilderM29348v.m29373b(), metadataForMapMetadata, entry.getKey(), entry.getValue());
                    unknownFieldSchema.mo30064d(obj, i4, codedBuilderM29348v.m29372a());
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: h0 */
    private void m29899h0(int i3, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i3, (String) obj);
        } else {
            writer.mo29245a(i3, (ByteString) obj);
        }
    }

    /* JADX INFO: renamed from: i */
    private static float m29900i(Object obj, long j3) {
        return UnsafeUtil.m30121A(obj, j3);
    }

    /* JADX INFO: renamed from: i0 */
    private void m29901i0(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.mo30080t(unknownFieldSchema.mo30067g(obj), writer);
    }

    /* JADX INFO: renamed from: j */
    private Internal.EnumVerifier m29902j(int i3) {
        return (Internal.EnumVerifier) this.f36975b[((i3 / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: k */
    private Object m29903k(int i3) {
        return this.f36975b[(i3 / 3) * 2];
    }

    /* JADX INFO: renamed from: l */
    private Schema m29904l(int i3) {
        int i4 = (i3 / 3) * 2;
        Schema schema = (Schema) this.f36975b[i4];
        if (schema != null) {
            return schema;
        }
        Schema schemaM29940d = Protobuf.m29937a().m29940d((Class) this.f36975b[i4 + 1]);
        this.f36975b[i4] = schemaM29940d;
        return schemaM29940d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[PHI: r6
      0x0079: PHI (r6v4 int) = 
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v7 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v8 int)
      (r6v1 int)
     binds: [B:21:0x0060, B:224:0x04cd, B:221:0x04c2, B:215:0x04a6, B:212:0x0494, B:209:0x0484, B:206:0x0476, B:203:0x0468, B:200:0x045d, B:197:0x0453, B:194:0x0445, B:191:0x0437, B:188:0x0423, B:165:0x032f, B:159:0x0311, B:153:0x02f3, B:147:0x02d5, B:141:0x02b7, B:135:0x0299, B:129:0x027b, B:123:0x025d, B:117:0x023f, B:111:0x0222, B:105:0x0205, B:99:0x01e8, B:93:0x01cb, B:86:0x01ab, B:81:0x0177, B:78:0x016b, B:75:0x015b, B:72:0x014b, B:69:0x013b, B:66:0x012f, B:63:0x0123, B:60:0x0116, B:54:0x00f8, B:51:0x00e5, B:48:0x00d4, B:45:0x00c5, B:42:0x00b6, B:40:0x00b0, B:38:0x00a9, B:35:0x009e, B:32:0x008f, B:29:0x0080, B:26:0x0078, B:24:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: m */
    private int m29905m(Object obj) {
        int i3;
        int i4;
        int iM29530q;
        int iM29522l;
        int iM29504T;
        int iM29999i;
        int iM29514d0;
        int iM29516f0;
        Unsafe unsafe = f36973s;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < this.f36974a.length) {
            int iM29889c0 = m29889c0(i6);
            int iM29869J = m29869J(i6);
            int iM29887b0 = m29887b0(iM29889c0);
            if (iM29887b0 <= 17) {
                i3 = this.f36974a[i6 + 2];
                int i9 = 1048575 & i3;
                int i10 = 1 << (i3 >>> 20);
                if (i9 != i5) {
                    i8 = unsafe.getInt(obj, i9);
                    i5 = i9;
                }
                i4 = i10;
            } else {
                i3 = (!this.f36982i || iM29887b0 < FieldType.f36815Q.m29684a() || iM29887b0 > FieldType.f36828d0.m29684a()) ? 0 : this.f36974a[i6 + 2] & 1048575;
                i4 = 0;
            }
            long jM29870K = m29870K(iM29889c0);
            int i11 = i5;
            switch (iM29887b0) {
                case 0:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29530q(iM29869J, 0.0d);
                        i7 += iM29530q;
                    }
                    break;
                case 1:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29538y(iM29869J, 0.0f);
                        i7 += iM29530q;
                    }
                    break;
                case 2:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29490F(iM29869J, unsafe.getLong(obj, jM29870K));
                        i7 += iM29530q;
                    }
                    break;
                case 3:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29517g0(iM29869J, unsafe.getLong(obj, jM29870K));
                        i7 += iM29530q;
                    }
                    break;
                case 4:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29488D(iM29869J, unsafe.getInt(obj, jM29870K));
                        i7 += iM29530q;
                    }
                    break;
                case 5:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29536w(iM29869J, 0L);
                        i7 += iM29530q;
                    }
                    break;
                case 6:
                    if ((i8 & i4) != 0) {
                        iM29530q = CodedOutputStream.m29534u(iM29869J, 0);
                        i7 += iM29530q;
                    }
                    break;
                case 7:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29522l(iM29869J, true);
                        i7 += iM29522l;
                    }
                    break;
                case 8:
                    if ((i8 & i4) != 0) {
                        Object object = unsafe.getObject(obj, jM29870K);
                        iM29522l = object instanceof ByteString ? CodedOutputStream.m29526o(iM29869J, (ByteString) object) : CodedOutputStream.m29512b0(iM29869J, (String) object);
                        i7 += iM29522l;
                    }
                    break;
                case 9:
                    if ((i8 & i4) != 0) {
                        iM29522l = SchemaUtil.m30005o(iM29869J, unsafe.getObject(obj, jM29870K), m29904l(i6));
                        i7 += iM29522l;
                    }
                    break;
                case 10:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29526o(iM29869J, (ByteString) unsafe.getObject(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 11:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29515e0(iM29869J, unsafe.getInt(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 12:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29532s(iM29869J, unsafe.getInt(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 13:
                    if ((i8 & i4) != 0) {
                        iM29504T = CodedOutputStream.m29504T(iM29869J, 0);
                        i7 += iM29504T;
                    }
                    break;
                case 14:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29506V(iM29869J, 0L);
                        i7 += iM29522l;
                    }
                    break;
                case 15:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29508X(iM29869J, unsafe.getInt(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 16:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29510Z(iM29869J, unsafe.getLong(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 17:
                    if ((i8 & i4) != 0) {
                        iM29522l = CodedOutputStream.m29485A(iM29869J, (MessageLite) unsafe.getObject(obj, jM29870K), m29904l(i6));
                        i7 += iM29522l;
                    }
                    break;
                case 18:
                    iM29522l = SchemaUtil.m29998h(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 19:
                    iM29522l = SchemaUtil.m29996f(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 20:
                    iM29522l = SchemaUtil.m30003m(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 21:
                    iM29522l = SchemaUtil.m30014x(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 22:
                    iM29522l = SchemaUtil.m30001k(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 23:
                    iM29522l = SchemaUtil.m29998h(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 24:
                    iM29522l = SchemaUtil.m29996f(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 25:
                    iM29522l = SchemaUtil.m29986a(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 26:
                    iM29522l = SchemaUtil.m30011u(iM29869J, (List) unsafe.getObject(obj, jM29870K));
                    i7 += iM29522l;
                    break;
                case 27:
                    iM29522l = SchemaUtil.m30006p(iM29869J, (List) unsafe.getObject(obj, jM29870K), m29904l(i6));
                    i7 += iM29522l;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iM29522l = SchemaUtil.m29990c(iM29869J, (List) unsafe.getObject(obj, jM29870K));
                    i7 += iM29522l;
                    break;
                case 29:
                    iM29522l = SchemaUtil.m30012v(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 30:
                    iM29522l = SchemaUtil.m29992d(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iM29522l = SchemaUtil.m29996f(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 32:
                    iM29522l = SchemaUtil.m29998h(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case 33:
                    iM29522l = SchemaUtil.m30007q(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iM29522l = SchemaUtil.m30009s(iM29869J, (List) unsafe.getObject(obj, jM29870K), false);
                    i7 += iM29522l;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iM29999i = SchemaUtil.m29999i((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 36:
                    iM29999i = SchemaUtil.m29997g((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 37:
                    iM29999i = SchemaUtil.m30004n((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iM29999i = SchemaUtil.m30015y((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iM29999i = SchemaUtil.m30002l((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 40:
                    iM29999i = SchemaUtil.m29999i((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 41:
                    iM29999i = SchemaUtil.m29997g((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 42:
                    iM29999i = SchemaUtil.m29988b((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 43:
                    iM29999i = SchemaUtil.m30013w((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 44:
                    iM29999i = SchemaUtil.m29994e((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 45:
                    iM29999i = SchemaUtil.m29997g((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 46:
                    iM29999i = SchemaUtil.m29999i((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 47:
                    iM29999i = SchemaUtil.m30008r((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 48:
                    iM29999i = SchemaUtil.m30010t((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i3, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29504T = iM29514d0 + iM29516f0 + iM29999i;
                        i7 += iM29504T;
                    }
                    break;
                case 49:
                    iM29522l = SchemaUtil.m30000j(iM29869J, (List) unsafe.getObject(obj, jM29870K), m29904l(i6));
                    i7 += iM29522l;
                    break;
                case 50:
                    iM29522l = this.f36990q.getSerializedSize(iM29869J, unsafe.getObject(obj, jM29870K), m29903k(i6));
                    i7 += iM29522l;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29530q(iM29869J, 0.0d);
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29538y(iM29869J, 0.0f);
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29490F(iM29869J, m29875P(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29517g0(iM29869J, m29875P(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29488D(iM29869J, m29874O(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29536w(iM29869J, 0L);
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29504T = CodedOutputStream.m29534u(iM29869J, 0);
                        i7 += iM29504T;
                    }
                    break;
                case 58:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29522l(iM29869J, true);
                        i7 += iM29522l;
                    }
                    break;
                case 59:
                    if (m29916x(obj, iM29869J, i6)) {
                        Object object2 = unsafe.getObject(obj, jM29870K);
                        iM29522l = object2 instanceof ByteString ? CodedOutputStream.m29526o(iM29869J, (ByteString) object2) : CodedOutputStream.m29512b0(iM29869J, (String) object2);
                        i7 += iM29522l;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = SchemaUtil.m30005o(iM29869J, unsafe.getObject(obj, jM29870K), m29904l(i6));
                        i7 += iM29522l;
                    }
                    break;
                case 61:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29526o(iM29869J, (ByteString) unsafe.getObject(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29515e0(iM29869J, m29874O(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 63:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29532s(iM29869J, m29874O(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 64:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29504T = CodedOutputStream.m29504T(iM29869J, 0);
                        i7 += iM29504T;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29506V(iM29869J, 0L);
                        i7 += iM29522l;
                    }
                    break;
                case 66:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29508X(iM29869J, m29874O(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 67:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29510Z(iM29869J, m29875P(obj, jM29870K));
                        i7 += iM29522l;
                    }
                    break;
                case 68:
                    if (m29916x(obj, iM29869J, i6)) {
                        iM29522l = CodedOutputStream.m29485A(iM29869J, (MessageLite) unsafe.getObject(obj, jM29870K), m29904l(i6));
                        i7 += iM29522l;
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i5 = i11;
        }
        int iM29907o = i7 + m29907o(this.f36988o, obj);
        return this.f36979f ? iM29907o + this.f36989p.mo29627c(obj).m29675k() : iM29907o;
    }

    /* JADX INFO: renamed from: n */
    private int m29906n(Object obj) {
        int iM29530q;
        int iM29999i;
        int iM29514d0;
        int iM29516f0;
        Unsafe unsafe = f36973s;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f36974a.length; i4 += 3) {
            int iM29889c0 = m29889c0(i4);
            int iM29887b0 = m29887b0(iM29889c0);
            int iM29869J = m29869J(i4);
            long jM29870K = m29870K(iM29889c0);
            int i5 = (iM29887b0 < FieldType.f36815Q.m29684a() || iM29887b0 > FieldType.f36828d0.m29684a()) ? 0 : this.f36974a[i4 + 2] & 1048575;
            switch (iM29887b0) {
                case 0:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29530q(iM29869J, 0.0d);
                        i3 += iM29530q;
                    }
                    break;
                case 1:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29538y(iM29869J, 0.0f);
                        i3 += iM29530q;
                    }
                    break;
                case 2:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29490F(iM29869J, UnsafeUtil.m30124D(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 3:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29517g0(iM29869J, UnsafeUtil.m30124D(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 4:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29488D(iM29869J, UnsafeUtil.m30122B(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 5:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29536w(iM29869J, 0L);
                        i3 += iM29530q;
                    }
                    break;
                case 6:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29534u(iM29869J, 0);
                        i3 += iM29530q;
                    }
                    break;
                case 7:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29522l(iM29869J, true);
                        i3 += iM29530q;
                    }
                    break;
                case 8:
                    if (m29910r(obj, i4)) {
                        Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
                        iM29530q = objM30126F instanceof ByteString ? CodedOutputStream.m29526o(iM29869J, (ByteString) objM30126F) : CodedOutputStream.m29512b0(iM29869J, (String) objM30126F);
                        i3 += iM29530q;
                    }
                    break;
                case 9:
                    if (m29910r(obj, i4)) {
                        iM29530q = SchemaUtil.m30005o(iM29869J, UnsafeUtil.m30126F(obj, jM29870K), m29904l(i4));
                        i3 += iM29530q;
                    }
                    break;
                case 10:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29526o(iM29869J, (ByteString) UnsafeUtil.m30126F(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 11:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29515e0(iM29869J, UnsafeUtil.m30122B(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 12:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29532s(iM29869J, UnsafeUtil.m30122B(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 13:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29504T(iM29869J, 0);
                        i3 += iM29530q;
                    }
                    break;
                case 14:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29506V(iM29869J, 0L);
                        i3 += iM29530q;
                    }
                    break;
                case 15:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29508X(iM29869J, UnsafeUtil.m30122B(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 16:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29510Z(iM29869J, UnsafeUtil.m30124D(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 17:
                    if (m29910r(obj, i4)) {
                        iM29530q = CodedOutputStream.m29485A(iM29869J, (MessageLite) UnsafeUtil.m30126F(obj, jM29870K), m29904l(i4));
                        i3 += iM29530q;
                    }
                    break;
                case 18:
                    iM29530q = SchemaUtil.m29998h(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 19:
                    iM29530q = SchemaUtil.m29996f(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 20:
                    iM29530q = SchemaUtil.m30003m(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 21:
                    iM29530q = SchemaUtil.m30014x(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 22:
                    iM29530q = SchemaUtil.m30001k(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 23:
                    iM29530q = SchemaUtil.m29998h(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 24:
                    iM29530q = SchemaUtil.m29996f(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 25:
                    iM29530q = SchemaUtil.m29986a(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 26:
                    iM29530q = SchemaUtil.m30011u(iM29869J, m29918z(obj, jM29870K));
                    i3 += iM29530q;
                    break;
                case 27:
                    iM29530q = SchemaUtil.m30006p(iM29869J, m29918z(obj, jM29870K), m29904l(i4));
                    i3 += iM29530q;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iM29530q = SchemaUtil.m29990c(iM29869J, m29918z(obj, jM29870K));
                    i3 += iM29530q;
                    break;
                case 29:
                    iM29530q = SchemaUtil.m30012v(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 30:
                    iM29530q = SchemaUtil.m29992d(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iM29530q = SchemaUtil.m29996f(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 32:
                    iM29530q = SchemaUtil.m29998h(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case 33:
                    iM29530q = SchemaUtil.m30007q(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iM29530q = SchemaUtil.m30009s(iM29869J, m29918z(obj, jM29870K), false);
                    i3 += iM29530q;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iM29999i = SchemaUtil.m29999i((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 36:
                    iM29999i = SchemaUtil.m29997g((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 37:
                    iM29999i = SchemaUtil.m30004n((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iM29999i = SchemaUtil.m30015y((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iM29999i = SchemaUtil.m30002l((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 40:
                    iM29999i = SchemaUtil.m29999i((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 41:
                    iM29999i = SchemaUtil.m29997g((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 42:
                    iM29999i = SchemaUtil.m29988b((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 43:
                    iM29999i = SchemaUtil.m30013w((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 44:
                    iM29999i = SchemaUtil.m29994e((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 45:
                    iM29999i = SchemaUtil.m29997g((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 46:
                    iM29999i = SchemaUtil.m29999i((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 47:
                    iM29999i = SchemaUtil.m30008r((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 48:
                    iM29999i = SchemaUtil.m30010t((List) unsafe.getObject(obj, jM29870K));
                    if (iM29999i > 0) {
                        if (this.f36982i) {
                            unsafe.putInt(obj, i5, iM29999i);
                        }
                        iM29514d0 = CodedOutputStream.m29514d0(iM29869J);
                        iM29516f0 = CodedOutputStream.m29516f0(iM29999i);
                        iM29530q = iM29514d0 + iM29516f0 + iM29999i;
                        i3 += iM29530q;
                    }
                    break;
                case 49:
                    iM29530q = SchemaUtil.m30000j(iM29869J, m29918z(obj, jM29870K), m29904l(i4));
                    i3 += iM29530q;
                    break;
                case 50:
                    iM29530q = this.f36990q.getSerializedSize(iM29869J, UnsafeUtil.m30126F(obj, jM29870K), m29903k(i4));
                    i3 += iM29530q;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29530q(iM29869J, 0.0d);
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29538y(iM29869J, 0.0f);
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29490F(iM29869J, m29875P(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29517g0(iM29869J, m29875P(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29488D(iM29869J, m29874O(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29536w(iM29869J, 0L);
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29534u(iM29869J, 0);
                        i3 += iM29530q;
                    }
                    break;
                case 58:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29522l(iM29869J, true);
                        i3 += iM29530q;
                    }
                    break;
                case 59:
                    if (m29916x(obj, iM29869J, i4)) {
                        Object objM30126F2 = UnsafeUtil.m30126F(obj, jM29870K);
                        iM29530q = objM30126F2 instanceof ByteString ? CodedOutputStream.m29526o(iM29869J, (ByteString) objM30126F2) : CodedOutputStream.m29512b0(iM29869J, (String) objM30126F2);
                        i3 += iM29530q;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = SchemaUtil.m30005o(iM29869J, UnsafeUtil.m30126F(obj, jM29870K), m29904l(i4));
                        i3 += iM29530q;
                    }
                    break;
                case 61:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29526o(iM29869J, (ByteString) UnsafeUtil.m30126F(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29515e0(iM29869J, m29874O(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 63:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29532s(iM29869J, m29874O(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 64:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29504T(iM29869J, 0);
                        i3 += iM29530q;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29506V(iM29869J, 0L);
                        i3 += iM29530q;
                    }
                    break;
                case 66:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29508X(iM29869J, m29874O(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 67:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29510Z(iM29869J, m29875P(obj, jM29870K));
                        i3 += iM29530q;
                    }
                    break;
                case 68:
                    if (m29916x(obj, iM29869J, i4)) {
                        iM29530q = CodedOutputStream.m29485A(iM29869J, (MessageLite) UnsafeUtil.m30126F(obj, jM29870K), m29904l(i4));
                        i3 += iM29530q;
                    }
                    break;
            }
        }
        return i3 + m29907o(this.f36988o, obj);
    }

    /* JADX INFO: renamed from: o */
    private int m29907o(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.mo30068h(unknownFieldSchema.mo30067g(obj));
    }

    /* JADX INFO: renamed from: p */
    private static int m29908p(Object obj, long j3) {
        return UnsafeUtil.m30122B(obj, j3);
    }

    /* JADX INFO: renamed from: q */
    private static boolean m29909q(int i3) {
        return (i3 & DriveFile.MODE_WRITE_ONLY) != 0;
    }

    /* JADX INFO: renamed from: r */
    private boolean m29910r(Object obj, int i3) {
        if (!this.f36981h) {
            int iM29877R = m29877R(i3);
            return (UnsafeUtil.m30122B(obj, (long) (iM29877R & 1048575)) & (1 << (iM29877R >>> 20))) != 0;
        }
        int iM29889c0 = m29889c0(i3);
        long jM29870K = m29870K(iM29889c0);
        switch (m29887b0(iM29889c0)) {
            case 0:
                return UnsafeUtil.m30170z(obj, jM29870K) != 0.0d;
            case 1:
                return UnsafeUtil.m30121A(obj, jM29870K) != 0.0f;
            case 2:
                return UnsafeUtil.m30124D(obj, jM29870K) != 0;
            case 3:
                return UnsafeUtil.m30124D(obj, jM29870K) != 0;
            case 4:
                return UnsafeUtil.m30122B(obj, jM29870K) != 0;
            case 5:
                return UnsafeUtil.m30124D(obj, jM29870K) != 0;
            case 6:
                return UnsafeUtil.m30122B(obj, jM29870K) != 0;
            case 7:
                return UnsafeUtil.m30163s(obj, jM29870K);
            case 8:
                Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
                if (objM30126F instanceof String) {
                    return !((String) objM30126F).isEmpty();
                }
                if (objM30126F instanceof ByteString) {
                    return !ByteString.f36625c.equals(objM30126F);
                }
                throw new IllegalArgumentException();
            case 9:
                return UnsafeUtil.m30126F(obj, jM29870K) != null;
            case 10:
                return !ByteString.f36625c.equals(UnsafeUtil.m30126F(obj, jM29870K));
            case 11:
                return UnsafeUtil.m30122B(obj, jM29870K) != 0;
            case 12:
                return UnsafeUtil.m30122B(obj, jM29870K) != 0;
            case 13:
                return UnsafeUtil.m30122B(obj, jM29870K) != 0;
            case 14:
                return UnsafeUtil.m30124D(obj, jM29870K) != 0;
            case 15:
                return UnsafeUtil.m30122B(obj, jM29870K) != 0;
            case 16:
                return UnsafeUtil.m30124D(obj, jM29870K) != 0;
            case 17:
                return UnsafeUtil.m30126F(obj, jM29870K) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: s */
    private boolean m29911s(Object obj, int i3, int i4, int i5) {
        if (this.f36981h) {
            return m29910r(obj, i3);
        }
        return (i4 & i5) != 0;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m29912t(Object obj, int i3, Schema schema) {
        return schema.isInitialized(UnsafeUtil.m30126F(obj, m29870K(i3)));
    }

    /* JADX INFO: renamed from: u */
    private boolean m29913u(Object obj, int i3, int i4) {
        List list = (List) UnsafeUtil.m30126F(obj, m29870K(i3));
        if (list.isEmpty()) {
            return true;
        }
        Schema schemaM29904l = m29904l(i4);
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!schemaM29904l.isInitialized(list.get(i5))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private boolean m29914v(Object obj, int i3, int i4) {
        Map mapForMapData = this.f36990q.forMapData(UnsafeUtil.m30126F(obj, m29870K(i3)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.f36990q.forMapMetadata(m29903k(i4)).f36966c.m30264a() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        Schema schemaM29940d = null;
        for (Object obj2 : mapForMapData.values()) {
            if (schemaM29940d == null) {
                schemaM29940d = Protobuf.m29937a().m29940d(obj2.getClass());
            }
            if (!schemaM29940d.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    private boolean m29915w(Object obj, Object obj2, int i3) {
        long jM29877R = m29877R(i3) & 1048575;
        return UnsafeUtil.m30122B(obj, jM29877R) == UnsafeUtil.m30122B(obj2, jM29877R);
    }

    /* JADX INFO: renamed from: x */
    private boolean m29916x(Object obj, int i3, int i4) {
        return UnsafeUtil.m30122B(obj, (long) (m29877R(i4) & 1048575)) == i3;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m29917y(int i3) {
        return (i3 & DriveFile.MODE_READ_ONLY) != 0;
    }

    /* JADX INFO: renamed from: z */
    private static List m29918z(Object obj, long j3) {
        return (List) UnsafeUtil.m30126F(obj, j3);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo29919a(Object obj, Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            m29895f0(obj, writer);
        } else if (this.f36981h) {
            m29893e0(obj, writer);
        } else {
            m29891d0(obj, writer);
        }
    }

    @Override // androidx.content.preferences.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo29920b(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.getClass();
        m29861B(this.f36988o, this.f36989p, obj, reader, extensionRegistryLite);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public boolean equals(Object obj, Object obj2) {
        int length = this.f36974a.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            if (!m29894f(obj, obj2, i3)) {
                return false;
            }
        }
        if (!this.f36988o.mo30067g(obj).equals(this.f36988o.mo30067g(obj2))) {
            return false;
        }
        if (this.f36979f) {
            return this.f36989p.mo29627c(obj).equals(this.f36989p.mo29627c(obj2));
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public int getSerializedSize(Object obj) {
        return this.f36981h ? m29906n(obj) : m29905m(obj);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public int hashCode(Object obj) {
        int i3;
        int iM29752f;
        int length = this.f36974a.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iM29889c0 = m29889c0(i5);
            int iM29869J = m29869J(i5);
            long jM29870K = m29870K(iM29889c0);
            int iHashCode = 37;
            switch (m29887b0(iM29889c0)) {
                case 0:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29752f(Double.doubleToLongBits(UnsafeUtil.m30170z(obj, jM29870K)));
                    i4 = i3 + iM29752f;
                    break;
                case 1:
                    i3 = i4 * 53;
                    iM29752f = Float.floatToIntBits(UnsafeUtil.m30121A(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 2:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29752f(UnsafeUtil.m30124D(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 3:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29752f(UnsafeUtil.m30124D(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30122B(obj, jM29870K);
                    i4 = i3 + iM29752f;
                    break;
                case 5:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29752f(UnsafeUtil.m30124D(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30122B(obj, jM29870K);
                    i4 = i3 + iM29752f;
                    break;
                case 7:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29749c(UnsafeUtil.m30163s(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 8:
                    i3 = i4 * 53;
                    iM29752f = ((String) UnsafeUtil.m30126F(obj, jM29870K)).hashCode();
                    i4 = i3 + iM29752f;
                    break;
                case 9:
                    Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
                    if (objM30126F != null) {
                        iHashCode = objM30126F.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30126F(obj, jM29870K).hashCode();
                    i4 = i3 + iM29752f;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30122B(obj, jM29870K);
                    i4 = i3 + iM29752f;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30122B(obj, jM29870K);
                    i4 = i3 + iM29752f;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30122B(obj, jM29870K);
                    i4 = i3 + iM29752f;
                    break;
                case 14:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29752f(UnsafeUtil.m30124D(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30122B(obj, jM29870K);
                    i4 = i3 + iM29752f;
                    break;
                case 16:
                    i3 = i4 * 53;
                    iM29752f = Internal.m29752f(UnsafeUtil.m30124D(obj, jM29870K));
                    i4 = i3 + iM29752f;
                    break;
                case 17:
                    Object objM30126F2 = UnsafeUtil.m30126F(obj, jM29870K);
                    if (objM30126F2 != null) {
                        iHashCode = objM30126F2.hashCode();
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
                    iM29752f = UnsafeUtil.m30126F(obj, jM29870K).hashCode();
                    i4 = i3 + iM29752f;
                    break;
                case 50:
                    i3 = i4 * 53;
                    iM29752f = UnsafeUtil.m30126F(obj, jM29870K).hashCode();
                    i4 = i3 + iM29752f;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29752f(Double.doubleToLongBits(m29872M(obj, jM29870K)));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Float.floatToIntBits(m29873N(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29752f(m29875P(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29752f(m29875P(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = m29874O(obj, jM29870K);
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29752f(m29875P(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = m29874O(obj, jM29870K);
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 58:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29749c(m29871L(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 59:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = ((String) UnsafeUtil.m30126F(obj, jM29870K)).hashCode();
                        i4 = i3 + iM29752f;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = UnsafeUtil.m30126F(obj, jM29870K).hashCode();
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 61:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = UnsafeUtil.m30126F(obj, jM29870K).hashCode();
                        i4 = i3 + iM29752f;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = m29874O(obj, jM29870K);
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 63:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = m29874O(obj, jM29870K);
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 64:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = m29874O(obj, jM29870K);
                        i4 = i3 + iM29752f;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29752f(m29875P(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 66:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = m29874O(obj, jM29870K);
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 67:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = Internal.m29752f(m29875P(obj, jM29870K));
                        i4 = i3 + iM29752f;
                    }
                    break;
                case 68:
                    if (m29916x(obj, iM29869J, i5)) {
                        i3 = i4 * 53;
                        iM29752f = UnsafeUtil.m30126F(obj, jM29870K).hashCode();
                        i4 = i3 + iM29752f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + this.f36988o.mo30067g(obj).hashCode();
        return this.f36979f ? (iHashCode2 * 53) + this.f36989p.mo29627c(obj).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:58:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    @Override // androidx.content.preferences.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        int i3;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f36984k; i6++) {
            int i7 = this.f36983j[i6];
            int iM29869J = m29869J(i7);
            int iM29889c0 = m29889c0(i7);
            if (this.f36981h) {
                i3 = 0;
            } else {
                int i8 = this.f36974a[i7 + 2];
                int i9 = 1048575 & i8;
                i3 = 1 << (i8 >>> 20);
                if (i9 != i4) {
                    i5 = f36973s.getInt(obj, i9);
                    i4 = i9;
                }
            }
            if (m29917y(iM29889c0) && !m29911s(obj, i7, i5, i3)) {
                return false;
            }
            int iM29887b0 = m29887b0(iM29889c0);
            if (iM29887b0 == 9 || iM29887b0 == 17) {
                if (m29911s(obj, i7, i5, i3) && !m29912t(obj, iM29889c0, m29904l(i7))) {
                    return false;
                }
            } else if (iM29887b0 == 27) {
                if (!m29913u(obj, iM29889c0, i7)) {
                    return false;
                }
            } else if (iM29887b0 == 60 || iM29887b0 == 68) {
                if (m29916x(obj, iM29869J, i7) && !m29912t(obj, iM29889c0, m29904l(i7))) {
                    return false;
                }
            } else if (iM29887b0 != 49) {
                if (iM29887b0 == 50 && !m29914v(obj, iM29889c0, i7)) {
                    return false;
                }
            } else if (!m29913u(obj, iM29889c0, i7)) {
                return false;
            }
        }
        return !this.f36979f || this.f36989p.mo29627c(obj).m29678o();
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public void makeImmutable(Object obj) {
        int i3;
        int i4 = this.f36984k;
        while (true) {
            i3 = this.f36985l;
            if (i4 >= i3) {
                break;
            }
            long jM29870K = m29870K(m29889c0(this.f36983j[i4]));
            Object objM30126F = UnsafeUtil.m30126F(obj, jM29870K);
            if (objM30126F != null) {
                UnsafeUtil.m30142V(obj, jM29870K, this.f36990q.toImmutable(objM30126F));
            }
            i4++;
        }
        int length = this.f36983j.length;
        while (i3 < length) {
            this.f36987n.mo29814c(obj, this.f36983j[i3]);
            i3++;
        }
        this.f36988o.mo30070j(obj);
        if (this.f36979f) {
            this.f36989p.mo29630f(obj);
        }
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public void mergeFrom(Object obj, Object obj2) {
        obj2.getClass();
        for (int i3 = 0; i3 < this.f36974a.length; i3 += 3) {
            m29865F(obj, obj2, i3);
        }
        if (this.f36981h) {
            return;
        }
        SchemaUtil.m29966G(this.f36988o, obj, obj2);
        if (this.f36979f) {
            SchemaUtil.m29964E(this.f36989p, obj, obj2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public Object newInstance() {
        return this.f36986m.newInstance(this.f36978e);
    }
}
