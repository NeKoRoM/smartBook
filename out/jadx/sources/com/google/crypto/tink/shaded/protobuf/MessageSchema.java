package com.google.crypto.tink.shaded.protobuf;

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

/* JADX INFO: loaded from: classes6.dex */
final class MessageSchema<T> implements Schema<T> {
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.MessageSchema$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C116411 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i3, int i4, MessageLite messageLite, boolean z2, boolean z3, int[] iArr2, int i5, int i6, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i3;
        this.maxFieldNumber = i4;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.proto3 = z2;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(messageLite);
        this.useCachedSizeField = z3;
        this.intArray = iArr2;
        this.checkInitializedCount = i5;
        this.repeatedFieldOffsetStart = i6;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = mapFieldSchema;
    }

    private boolean arePresentForEquals(T t2, T t3, int i3) {
        return isFieldPresent(t2, i3) == isFieldPresent(t3, i3);
    }

    private static <T> boolean booleanAt(T t2, long j3) {
        return UnsafeUtil.getBoolean(t2, j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i3, int i4, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32;
        int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
        int i5 = registers.int1;
        if (i5 < 0 || i5 > i4 - iDecodeVarint33) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i6 = iDecodeVarint33 + i5;
        Object obj = metadata.defaultKey;
        Object obj2 = metadata.defaultValue;
        while (iDecodeVarint33 < i6) {
            int i7 = iDecodeVarint33 + 1;
            int i8 = bArr[iDecodeVarint33];
            if (i8 < 0) {
                iDecodeVarint32 = ArrayDecoders.decodeVarint32(i8, bArr, i7, registers);
                i8 = registers.int1;
            } else {
                iDecodeVarint32 = i7;
            }
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i9 != 1) {
                if (i9 == 2 && i10 == metadata.valueType.getWireType()) {
                    iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i4, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    obj2 = registers.object1;
                } else {
                    iDecodeVarint33 = ArrayDecoders.skipField(i8, bArr, iDecodeVarint32, i4, registers);
                }
            } else if (i10 == metadata.keyType.getWireType()) {
                iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i4, metadata.keyType, null, registers);
                obj = registers.object1;
            } else {
                iDecodeVarint33 = ArrayDecoders.skipField(i8, bArr, iDecodeVarint32, i4, registers);
            }
        }
        if (iDecodeVarint33 != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i6;
    }

    private int decodeMapEntryValue(byte[] bArr, int i3, int i4, WireFormat.FieldType fieldType, Class<?> cls, ArrayDecoders.Registers registers) throws IOException {
        switch (C116411.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                registers.object1 = Boolean.valueOf(registers.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return ArrayDecoders.decodeBytes(bArr, i3, registers);
            case 3:
                registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(bArr, i3));
                return i3 + 8;
            case 4:
            case 5:
                registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i3));
                return i3 + 4;
            case 6:
            case 7:
                registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i3));
                return i3 + 8;
            case 8:
                registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(bArr, i3));
                return i3 + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                registers.object1 = Integer.valueOf(registers.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                registers.object1 = Long.valueOf(registers.long1);
                return iDecodeVarint65;
            case 14:
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor((Class) cls), bArr, i3, i4, registers);
            case 15:
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                return iDecodeVarint33;
            case 16:
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                return iDecodeVarint66;
            case 17:
                return ArrayDecoders.decodeStringRequireUtf8(bArr, i3, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t2, long j3) {
        return UnsafeUtil.getDouble(t2, j3);
    }

    private boolean equals(T t2, T t3, int i3) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(t2, t3, i3) && Double.doubleToLongBits(UnsafeUtil.getDouble(t2, jOffset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(t3, jOffset));
            case 1:
                return arePresentForEquals(t2, t3, i3) && Float.floatToIntBits(UnsafeUtil.getFloat(t2, jOffset)) == Float.floatToIntBits(UnsafeUtil.getFloat(t3, jOffset));
            case 2:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 3:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 4:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 5:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 6:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 7:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getBoolean(t2, jOffset) == UnsafeUtil.getBoolean(t3, jOffset);
            case 8:
                return arePresentForEquals(t2, t3, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 9:
                return arePresentForEquals(t2, t3, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 10:
                return arePresentForEquals(t2, t3, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 11:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 12:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 13:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 14:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 15:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getInt(t2, jOffset) == UnsafeUtil.getInt(t3, jOffset);
            case 16:
                return arePresentForEquals(t2, t3, i3) && UnsafeUtil.getLong(t2, jOffset) == UnsafeUtil.getLong(t3, jOffset);
            case 17:
                return arePresentForEquals(t2, t3, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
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
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 50:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            case 51:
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
                return isOneofCaseEqual(t2, t3, i3) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t2, jOffset), UnsafeUtil.getObject(t3, jOffset));
            default:
                return true;
        }
    }

    private final <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i3, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i3);
        Object object = UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i3)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i3)) == null) ? ub : (UB) filterUnknownEnumMap(i3, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB filterUnknownEnumMap(int i3, int i4, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i3));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.newBuilder();
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(ub, i4, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t2, long j3) {
        return UnsafeUtil.getFloat(t2, j3);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i3) {
        return (Internal.EnumVerifier) this.objects[((i3 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i3) {
        return this.objects[(i3 / 3) * 2];
    }

    private Schema getMessageFieldSchema(int i3) {
        int i4 = (i3 / 3) * 2;
        Schema schema = (Schema) this.objects[i4];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaSchemaFor = Protobuf.getInstance().schemaFor((Class) this.objects[i4 + 1]);
        this.objects[i4] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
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
    private int getSerializedSizeProto2(T t2) {
        int i3;
        int i4;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSFixed32Size;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < this.buffer.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i6);
            int iNumberAt = numberAt(i6);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                i3 = this.buffer[i6 + 2];
                int i9 = OFFSET_MASK & i3;
                int i10 = 1 << (i3 >>> 20);
                if (i9 != i5) {
                    i8 = unsafe.getInt(t2, i9);
                    i5 = i9;
                }
                i4 = i10;
            } else {
                i3 = (!this.useCachedSizeField || iType < FieldType.DOUBLE_LIST_PACKED.m82244id() || iType > FieldType.SINT64_LIST_PACKED.m82244id()) ? 0 : this.buffer[i6 + 2] & OFFSET_MASK;
                i4 = 0;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            int i11 = i5;
            switch (iType) {
                case 0:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(t2, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(t2, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(t2, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if ((i8 & i4) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if ((i8 & i4) != 0) {
                        Object object = unsafe.getObject(t2, jOffset);
                        iComputeBoolSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 9:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i6));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if ((i8 & i4) != 0) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if ((i8 & i4) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i6));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 19:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 20:
                    iComputeBoolSize = SchemaUtil.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 21:
                    iComputeBoolSize = SchemaUtil.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 22:
                    iComputeBoolSize = SchemaUtil.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 23:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 24:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 25:
                    iComputeBoolSize = SchemaUtil.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 26:
                    iComputeBoolSize = SchemaUtil.computeSizeStringList(iNumberAt, (List) unsafe.getObject(t2, jOffset));
                    i7 += iComputeBoolSize;
                    break;
                case 27:
                    iComputeBoolSize = SchemaUtil.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i6));
                    i7 += iComputeBoolSize;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iComputeBoolSize = SchemaUtil.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(t2, jOffset));
                    i7 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = SchemaUtil.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 30:
                    iComputeBoolSize = SchemaUtil.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 32:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case 33:
                    iComputeBoolSize = SchemaUtil.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iComputeBoolSize = SchemaUtil.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(t2, jOffset), false);
                    i7 += iComputeBoolSize;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i3, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 49:
                    iComputeBoolSize = SchemaUtil.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i6));
                    i7 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = this.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(t2, jOffset), getMapFieldDefaultEntry(i6));
                    i7 += iComputeBoolSize;
                    break;
                case 51:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        Object object2 = unsafe.getObject(t2, jOffset);
                        iComputeBoolSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i6));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i7 += iComputeSFixed32Size;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i7 += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i6)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t2, jOffset), getMessageFieldSchema(i6));
                        i7 += iComputeBoolSize;
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i5 = i11;
        }
        int unknownFieldsSerializedSize = i7 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t2);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t2).getSerializedSize() : unknownFieldsSerializedSize;
    }

    private int getSerializedSizeProto3(T t2) {
        int iComputeDoubleSize;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i3 = 0;
        for (int i4 = 0; i4 < this.buffer.length; i4 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i4);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i4);
            long jOffset = offset(iTypeAndOffsetAt);
            int i5 = (iType < FieldType.DOUBLE_LIST_PACKED.m82244id() || iType > FieldType.SINT64_LIST_PACKED.m82244id()) ? 0 : this.buffer[i4 + 2] & OFFSET_MASK;
            switch (iType) {
                case 0:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, UnsafeUtil.getLong(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, UnsafeUtil.getLong(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 8:
                    if (isFieldPresent(t2, i4)) {
                        Object object = UnsafeUtil.getObject(t2, jOffset);
                        iComputeDoubleSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 9:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i4));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 10:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 11:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 12:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 13:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 14:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 15:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, UnsafeUtil.getInt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 16:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, UnsafeUtil.getLong(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 17:
                    if (isFieldPresent(t2, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i4));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 18:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 19:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 20:
                    iComputeDoubleSize = SchemaUtil.computeSizeInt64List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 21:
                    iComputeDoubleSize = SchemaUtil.computeSizeUInt64List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 22:
                    iComputeDoubleSize = SchemaUtil.computeSizeInt32List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 23:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 24:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 25:
                    iComputeDoubleSize = SchemaUtil.computeSizeBoolList(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 26:
                    iComputeDoubleSize = SchemaUtil.computeSizeStringList(iNumberAt, listAt(t2, jOffset));
                    i3 += iComputeDoubleSize;
                    break;
                case 27:
                    iComputeDoubleSize = SchemaUtil.computeSizeMessageList(iNumberAt, listAt(t2, jOffset), getMessageFieldSchema(i4));
                    i3 += iComputeDoubleSize;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeByteStringList(iNumberAt, listAt(t2, jOffset));
                    i3 += iComputeDoubleSize;
                    break;
                case 29:
                    iComputeDoubleSize = SchemaUtil.computeSizeUInt32List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 30:
                    iComputeDoubleSize = SchemaUtil.computeSizeEnumList(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 32:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case 33:
                    iComputeDoubleSize = SchemaUtil.computeSizeSInt32List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iComputeDoubleSize = SchemaUtil.computeSizeSInt64List(iNumberAt, listAt(t2, jOffset), false);
                    i3 += iComputeDoubleSize;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t2, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t2, i5, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 49:
                    iComputeDoubleSize = SchemaUtil.computeSizeGroupList(iNumberAt, listAt(t2, jOffset), getMessageFieldSchema(i4));
                    i3 += iComputeDoubleSize;
                    break;
                case 50:
                    iComputeDoubleSize = this.mapFieldSchema.getSerializedSize(iNumberAt, UnsafeUtil.getObject(t2, jOffset), getMapFieldDefaultEntry(i4));
                    i3 += iComputeDoubleSize;
                    break;
                case 51:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        Object object2 = UnsafeUtil.getObject(t2, jOffset);
                        iComputeDoubleSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i4));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t2, jOffset));
                        i3 += iComputeDoubleSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t2, jOffset), getMessageFieldSchema(i4));
                        i3 += iComputeDoubleSize;
                    }
                    break;
            }
        }
        return i3 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t2);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t2) {
        return unknownFieldSchema.getSerializedSize(unknownFieldSchema.getFromMessage(t2));
    }

    private static <T> int intAt(T t2, long j3) {
        return UnsafeUtil.getInt(t2, j3);
    }

    private static boolean isEnforceUtf8(int i3) {
        return (i3 & 536870912) != 0;
    }

    private boolean isFieldPresent(T t2, int i3) {
        if (!this.proto3) {
            int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i3);
            return (UnsafeUtil.getInt(t2, (long) (iPresenceMaskAndOffsetAt & OFFSET_MASK)) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return UnsafeUtil.getDouble(t2, jOffset) != 0.0d;
            case 1:
                return UnsafeUtil.getFloat(t2, jOffset) != 0.0f;
            case 2:
                return UnsafeUtil.getLong(t2, jOffset) != 0;
            case 3:
                return UnsafeUtil.getLong(t2, jOffset) != 0;
            case 4:
                return UnsafeUtil.getInt(t2, jOffset) != 0;
            case 5:
                return UnsafeUtil.getLong(t2, jOffset) != 0;
            case 6:
                return UnsafeUtil.getInt(t2, jOffset) != 0;
            case 7:
                return UnsafeUtil.getBoolean(t2, jOffset);
            case 8:
                Object object = UnsafeUtil.getObject(t2, jOffset);
                if (object instanceof String) {
                    return !((String) object).isEmpty();
                }
                if (object instanceof ByteString) {
                    return !ByteString.EMPTY.equals(object);
                }
                throw new IllegalArgumentException();
            case 9:
                return UnsafeUtil.getObject(t2, jOffset) != null;
            case 10:
                return !ByteString.EMPTY.equals(UnsafeUtil.getObject(t2, jOffset));
            case 11:
                return UnsafeUtil.getInt(t2, jOffset) != 0;
            case 12:
                return UnsafeUtil.getInt(t2, jOffset) != 0;
            case 13:
                return UnsafeUtil.getInt(t2, jOffset) != 0;
            case 14:
                return UnsafeUtil.getLong(t2, jOffset) != 0;
            case 15:
                return UnsafeUtil.getInt(t2, jOffset) != 0;
            case 16:
                return UnsafeUtil.getLong(t2, jOffset) != 0;
            case 17:
                return UnsafeUtil.getObject(t2, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean isFieldPresent(T t2, int i3, int i4, int i5) {
        if (this.proto3) {
            return isFieldPresent(t2, i3);
        }
        return (i4 & i5) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object obj, int i3, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(obj, offset(i3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object obj, int i3, int i4) {
        List list = (List) UnsafeUtil.getObject(obj, offset(i3));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(i4);
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!messageFieldSchema.isInitialized(list.get(i5))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.crypto.tink.shaded.protobuf.Schema] */
    private boolean isMapInitialized(T t2, int i3, int i4) {
        Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(t2, offset(i3)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i4)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (Object obj : mapForMapData.values()) {
            SchemaFor = SchemaFor;
            if (SchemaFor == 0) {
                SchemaFor = Protobuf.getInstance().schemaFor((Class) obj.getClass());
            }
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t2, T t3, int i3) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i3) & OFFSET_MASK;
        return UnsafeUtil.getInt(t2, jPresenceMaskAndOffsetAt) == UnsafeUtil.getInt(t3, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(T t2, int i3, int i4) {
        return UnsafeUtil.getInt(t2, (long) (presenceMaskAndOffsetAt(i4) & OFFSET_MASK)) == i3;
    }

    private static boolean isRequired(int i3) {
        return (i3 & 268435456) != 0;
    }

    private static List<?> listAt(Object obj, long j3) {
        return (List) UnsafeUtil.getObject(obj, j3);
    }

    private static <T> long longAt(T t2, long j3) {
        return UnsafeUtil.getLong(t2, j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t2, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object objFilterMapUnknownEnumValues = null;
        Object mutableExtensions = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iPositionForFieldNumber = positionForFieldNumber(fieldNumber);
                if (iPositionForFieldNumber >= 0) {
                    int iTypeAndOffsetAt = typeAndOffsetAt(iPositionForFieldNumber);
                    try {
                        switch (type(iTypeAndOffsetAt)) {
                            case 0:
                                UnsafeUtil.putDouble(t2, offset(iTypeAndOffsetAt), reader.readDouble());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 1:
                                UnsafeUtil.putFloat(t2, offset(iTypeAndOffsetAt), reader.readFloat());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 2:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readInt64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 3:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readUInt64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 4:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readInt32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 5:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readFixed64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 6:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readFixed32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 7:
                                UnsafeUtil.putBoolean(t2, offset(iTypeAndOffsetAt), reader.readBool());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 8:
                                readString(t2, iTypeAndOffsetAt, reader);
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 9:
                                if (isFieldPresent(t2, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                }
                                break;
                            case 10:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readBytes());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 11:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readUInt32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 12:
                                int i3 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i3)) {
                                    UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), i3);
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i3, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 13:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readSFixed32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 14:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readSFixed64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 15:
                                UnsafeUtil.putInt(t2, offset(iTypeAndOffsetAt), reader.readSInt32());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 16:
                                UnsafeUtil.putLong(t2, offset(iTypeAndOffsetAt), reader.readSInt64());
                                setFieldPresent(t2, iPositionForFieldNumber);
                                break;
                            case 17:
                                if (isFieldPresent(t2, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                }
                                break;
                            case 18:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 19:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 20:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 21:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 22:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 23:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 24:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 25:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 26:
                                readStringList(t2, iTypeAndOffsetAt, reader);
                                break;
                            case 27:
                                readMessageList(t2, iTypeAndOffsetAt, reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                reader.readBytesList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 29:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 30:
                                List<Integer> listMutableListAt = this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 32:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 33:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case C24020c9.f164483J /* 35 */:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 36:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 37:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case C24020c9.f164484K /* 38 */:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 40:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 41:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 42:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 43:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 44:
                                List<Integer> listMutableListAt2 = this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt2);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt2, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case 45:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 46:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 47:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 48:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t2, offset(iTypeAndOffsetAt)));
                                break;
                            case 49:
                                readGroupList(t2, offset(iTypeAndOffsetAt), reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case 50:
                                mergeMap(t2, iPositionForFieldNumber, getMapFieldDefaultEntry(iPositionForFieldNumber), extensionRegistryLite, reader);
                                break;
                            case 51:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Double.valueOf(reader.readDouble()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Float.valueOf(reader.readFloat()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readInt64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readUInt64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readInt32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readFixed64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readFixed32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 58:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Boolean.valueOf(reader.readBool()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 59:
                                readString(t2, iTypeAndOffsetAt, reader);
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case C13864o6.f102389f /* 60 */:
                                if (isOneofPresent(t2, fieldNumber, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t2, iPositionForFieldNumber);
                                }
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 61:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readBytes());
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readUInt32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 63:
                                int i4 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier2 = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier2 == null || enumFieldVerifier2.isInRange(i4)) {
                                    UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(i4));
                                    setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i4, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 64:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSFixed32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSFixed64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 66:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSInt32()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 67:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSInt64()));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 68:
                                UnsafeUtil.putObject(t2, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                setOneofPresent(t2, fieldNumber, iPositionForFieldNumber);
                                break;
                            default:
                                if (objFilterMapUnknownEnumValues == null) {
                                    objFilterMapUnknownEnumValues = unknownFieldSchema.newBuilder();
                                }
                                if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                    for (int i5 = this.checkInitializedCount; i5 < this.repeatedFieldOffsetStart; i5++) {
                                        objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i5], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                    }
                                    if (objFilterMapUnknownEnumValues != null) {
                                        unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                            if (objFilterMapUnknownEnumValues == null) {
                                objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t2);
                            }
                            if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                for (int i6 = this.checkInitializedCount; i6 < this.repeatedFieldOffsetStart; i6++) {
                                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i6], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                if (objFilterMapUnknownEnumValues != null) {
                                    unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                                    return;
                                }
                                return;
                            }
                        } else if (!reader.skipField()) {
                            for (int i7 = this.checkInitializedCount; i7 < this.repeatedFieldOffsetStart; i7++) {
                                objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i7], objFilterMapUnknownEnumValues, unknownFieldSchema);
                            }
                            if (objFilterMapUnknownEnumValues != null) {
                                unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        for (int i8 = this.checkInitializedCount; i8 < this.repeatedFieldOffsetStart; i8++) {
                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i8], objFilterMapUnknownEnumValues, unknownFieldSchema);
                        }
                        if (objFilterMapUnknownEnumValues != null) {
                            unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                            return;
                        }
                        return;
                    }
                    Object objFindExtensionByNumber = !this.hasExtensions ? null : extensionSchema.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, fieldNumber);
                    if (objFindExtensionByNumber != null) {
                        if (mutableExtensions == null) {
                            mutableExtensions = extensionSchema.getMutableExtensions(t2);
                        }
                        objFilterMapUnknownEnumValues = extensionSchema.parseExtension(reader, objFindExtensionByNumber, extensionRegistryLite, mutableExtensions, objFilterMapUnknownEnumValues, unknownFieldSchema);
                    } else if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                        if (objFilterMapUnknownEnumValues == null) {
                            objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t2);
                        }
                        if (unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                        }
                    } else if (reader.skipField()) {
                    }
                }
            } catch (Throwable th) {
                for (int i9 = this.checkInitializedCount; i9 < this.repeatedFieldOffsetStart; i9++) {
                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i9], objFilterMapUnknownEnumValues, unknownFieldSchema);
                }
                if (objFilterMapUnknownEnumValues != null) {
                    unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
                }
                throw th;
            }
        }
        for (int i10 = this.checkInitializedCount; i10 < this.repeatedFieldOffsetStart; i10++) {
            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t2, this.intArray[i10], objFilterMapUnknownEnumValues, unknownFieldSchema);
        }
        if (objFilterMapUnknownEnumValues != null) {
            unknownFieldSchema.setBuilderToMessage(t2, objFilterMapUnknownEnumValues);
        }
    }

    private final <K, V> void mergeMap(Object obj, int i3, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i3));
        Object object = UnsafeUtil.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            UnsafeUtil.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            UnsafeUtil.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(T t2, T t3, int i3) {
        long jOffset = offset(typeAndOffsetAt(i3));
        if (isFieldPresent(t3, i3)) {
            Object object = UnsafeUtil.getObject(t2, jOffset);
            Object object2 = UnsafeUtil.getObject(t3, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, Internal.mergeMessage(object, object2));
                setFieldPresent(t2, i3);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, object2);
                setFieldPresent(t2, i3);
            }
        }
    }

    private void mergeOneofMessage(T t2, T t3, int i3) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        int iNumberAt = numberAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        if (isOneofPresent(t3, iNumberAt, i3)) {
            Object object = UnsafeUtil.getObject(t2, jOffset);
            Object object2 = UnsafeUtil.getObject(t3, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, Internal.mergeMessage(object, object2));
                setOneofPresent(t2, iNumberAt, i3);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t2, jOffset, object2);
                setOneofPresent(t2, iNumberAt, i3);
            }
        }
    }

    private void mergeSingleField(T t2, T t3, int i3) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i3);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i3);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putDouble(t2, jOffset, UnsafeUtil.getDouble(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 1:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putFloat(t2, jOffset, UnsafeUtil.getFloat(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 2:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 3:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 4:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 5:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 6:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 7:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putBoolean(t2, jOffset, UnsafeUtil.getBoolean(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 8:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 9:
                mergeMessage(t2, t3, i3);
                break;
            case 10:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 11:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 12:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 13:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 14:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 15:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putInt(t2, jOffset, UnsafeUtil.getInt(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 16:
                if (isFieldPresent(t3, i3)) {
                    UnsafeUtil.putLong(t2, jOffset, UnsafeUtil.getLong(t3, jOffset));
                    setFieldPresent(t2, i3);
                }
                break;
            case 17:
                mergeMessage(t2, t3, i3);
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
                this.listFieldSchema.mergeListsAt(t2, t3, jOffset);
                break;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, t2, t3, jOffset);
                break;
            case 51:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
                if (isOneofPresent(t3, iNumberAt, i3)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setOneofPresent(t2, iNumberAt, i3);
                }
                break;
            case C13864o6.f102389f /* 60 */:
                mergeOneofMessage(t2, t3, i3);
                break;
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (isOneofPresent(t3, iNumberAt, i3)) {
                    UnsafeUtil.putObject(t2, jOffset, UnsafeUtil.getObject(t3, jOffset));
                    setOneofPresent(t2, iNumberAt, i3);
                }
                break;
            case 68:
                mergeOneofMessage(t2, t3, i3);
                break;
        }
    }

    static <T> MessageSchema<T> newSchema(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : newSchemaForMessageInfo((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        boolean z2 = structuralMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i3 = 0;
        int i4 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i3++;
            } else if (fieldInfo.getType().m82244id() >= 18 && fieldInfo.getType().m82244id() <= 49) {
                i4++;
            }
        }
        int[] iArr2 = i3 > 0 ? new int[i3] : null;
        int[] iArr3 = i4 > 0 ? new int[i4] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < fields.length) {
            FieldInfo fieldInfo2 = fields[i5];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr, i6, z2, objArr);
            if (i7 < checkInitialized.length && checkInitialized[i7] == fieldNumber3) {
                checkInitialized[i7] = i6;
                i7++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr2[i8] = i6;
                i8++;
            } else {
                if (fieldInfo2.getType().m82244id() >= 18 && fieldInfo2.getType().m82244id() <= 49) {
                    iArr3[i9] = (int) UnsafeUtil.objectFieldOffset(fieldInfo2.getField());
                    i9++;
                }
                i5++;
                i6 += 3;
            }
            i5++;
            i6 += 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), z2, true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0278  */
    /* JADX WARN: Code duplicated, block: B:126:0x027e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:131:0x0298  */
    /* JADX WARN: Code duplicated, block: B:166:0x034d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0398  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a1  */
    static <T> MessageSchema<T> newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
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
        Field fieldReflectField;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldReflectField2;
        int i26;
        Object obj2;
        Field fieldReflectField3;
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
        String stringInfo = rawMessageInfo.getStringInfo();
        int length = stringInfo.length();
        int iCharAt4 = stringInfo.charAt(0);
        if (iCharAt4 >= 55296) {
            int i32 = iCharAt4 & 8191;
            int i33 = 1;
            int i34 = 13;
            while (true) {
                i3 = i33 + 1;
                cCharAt14 = stringInfo.charAt(i33);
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
        int iCharAt5 = stringInfo.charAt(i3);
        if (iCharAt5 >= 55296) {
            int i36 = iCharAt5 & 8191;
            int i37 = 13;
            while (true) {
                i30 = i35 + 1;
                cCharAt13 = stringInfo.charAt(i35);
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
            iArr = EMPTY_INT_ARRAY;
            i5 = 0;
            i6 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt6 = stringInfo.charAt(i35);
            if (iCharAt6 >= 55296) {
                int i39 = iCharAt6 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt8 = stringInfo.charAt(i38);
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
            int iCharAt7 = stringInfo.charAt(i38);
            if (iCharAt7 >= 55296) {
                int i42 = iCharAt7 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt7 = stringInfo.charAt(i41);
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
            int iCharAt8 = stringInfo.charAt(i41);
            if (iCharAt8 >= 55296) {
                int i45 = iCharAt8 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt6 = stringInfo.charAt(i44);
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
            iCharAt = stringInfo.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt5 = stringInfo.charAt(i47);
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
            iCharAt2 = stringInfo.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt4 = stringInfo.charAt(i50);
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
            int iCharAt9 = stringInfo.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt3 = stringInfo.charAt(i53);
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
            int iCharAt10 = stringInfo.charAt(i53);
            if (iCharAt10 >= 55296) {
                int i57 = iCharAt10 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt2 = stringInfo.charAt(i56);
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
            iCharAt3 = stringInfo.charAt(i56);
            if (iCharAt3 >= 55296) {
                int i60 = iCharAt3 & 8191;
                int i61 = i59;
                int i62 = 13;
                while (true) {
                    i7 = i61 + 1;
                    cCharAt = stringInfo.charAt(i61);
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
        Unsafe unsafe = UNSAFE;
        Object[] objects = rawMessageInfo.getObjects();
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
            int iCharAt11 = stringInfo.charAt(i35);
            int i70 = length;
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = i69;
                int i73 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt12 = stringInfo.charAt(i72);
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
            int iCharAt12 = stringInfo.charAt(i16);
            if (iCharAt12 >= 55296) {
                int i75 = iCharAt12 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i28 = i76 + 1;
                    cCharAt11 = stringInfo.charAt(i76);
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
                int iCharAt13 = stringInfo.charAt(i17);
                char c3 = 55296;
                if (iCharAt13 >= 55296) {
                    int i82 = iCharAt13 & 8191;
                    int i83 = 13;
                    while (true) {
                        i27 = i81 + 1;
                        cCharAt10 = stringInfo.charAt(i81);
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
                    objArr[((i68 / 3) * 2) + 1] = objects[i4];
                } else {
                    if (i84 == 12 && (iCharAt4 & 1) == 1) {
                        i24 = i4 + 1;
                        objArr[((i68 / 3) * 2) + 1] = objects[i4];
                    }
                    i25 = iCharAt13 * 2;
                    obj = objects[i25];
                    if (obj instanceof Field) {
                        fieldReflectField2 = (Field) obj;
                    } else {
                        fieldReflectField2 = reflectField(cls, (String) obj);
                        objects[i25] = fieldReflectField2;
                    }
                    iArr2 = iArr4;
                    i18 = iCharAt11;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                    i26 = i25 + 1;
                    obj2 = objects[i26];
                    if (obj2 instanceof Field) {
                        fieldReflectField3 = (Field) obj2;
                    } else {
                        fieldReflectField3 = reflectField(cls, (String) obj2);
                        objects[i26] = fieldReflectField3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldReflectField3);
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
                obj = objects[i25];
                if (obj instanceof Field) {
                    fieldReflectField2 = (Field) obj;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj);
                    objects[i25] = fieldReflectField2;
                }
                iArr2 = iArr4;
                i18 = iCharAt11;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                i26 = i25 + 1;
                obj2 = objects[i26];
                if (obj2 instanceof Field) {
                    fieldReflectField3 = (Field) obj2;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj2);
                    objects[i26] = fieldReflectField3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldReflectField3);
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
                Field fieldReflectField4 = reflectField(cls, (String) objects[i4]);
                if (i78 == 9 || i78 == 17) {
                    i20 = i31;
                    objArr[((i68 / 3) * 2) + 1] = fieldReflectField4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i20 = i31;
                        i23 = i4 + 2;
                        objArr[((i68 / 3) * 2) + 1] = objects[i19];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i20 = i31;
                        if ((iCharAt4 & 1) == 1) {
                            i23 = i4 + 2;
                            objArr[((i68 / 3) * 2) + 1] = objects[i19];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                        if ((iCharAt4 & 1) == 1 || i78 > 17) {
                            iObjectFieldOffset2 = 0;
                            i21 = 0;
                        } else {
                            int i86 = i17 + 1;
                            int iCharAt14 = stringInfo.charAt(i17);
                            if (iCharAt14 >= 55296) {
                                int i87 = iCharAt14 & 8191;
                                int i88 = 13;
                                while (true) {
                                    i22 = i86 + 1;
                                    cCharAt9 = stringInfo.charAt(i86);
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
                            Object obj3 = objects[i89];
                            if (obj3 instanceof Field) {
                                fieldReflectField = (Field) obj3;
                            } else {
                                fieldReflectField = reflectField(cls, (String) obj3);
                                objects[i89] = fieldReflectField;
                            }
                            i17 = i86;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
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
                        objArr[i91] = objects[i19];
                        if ((iCharAt12 & C13781a.f101803n) != 0) {
                            i19 = i4 + 3;
                            objArr[i91 + 1] = objects[i92];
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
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
            String str = stringInfo;
            iArr2[i93] = ((iCharAt12 & 512) != 0 ? 536870912 : 0) | ((iCharAt12 & 256) != 0 ? 268435456 : 0) | (i78 << 20) | iObjectFieldOffset;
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
            stringInfo = str;
        }
        return new MessageSchema<>(iArr4, objArr, i31, iCharAt, rawMessageInfo.getDefaultInstance(), z3, false, iArr, iCharAt3, i64, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private int numberAt(int i3) {
        return this.buffer[i3];
    }

    private static long offset(int i3) {
        return i3 & OFFSET_MASK;
    }

    private static <T> boolean oneofBooleanAt(T t2, long j3) {
        return ((Boolean) UnsafeUtil.getObject(t2, j3)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t2, long j3) {
        return ((Double) UnsafeUtil.getObject(t2, j3)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t2, long j3) {
        return ((Float) UnsafeUtil.getObject(t2, j3)).floatValue();
    }

    private static <T> int oneofIntAt(T t2, long j3) {
        return ((Integer) UnsafeUtil.getObject(t2, j3)).intValue();
    }

    private static <T> long oneofLongAt(T t2, long j3) {
        return ((Long) UnsafeUtil.getObject(t2, j3)).longValue();
    }

    private <K, V> int parseMapField(T t2, byte[] bArr, int i3, int i4, int i5, long j3, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i5);
        Object object = unsafe.getObject(t2, j3);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(t2, j3, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i3, i4, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), registers);
    }

    private int parseOneofField(T t2, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j4 = this.buffer[i10 + 2] & OFFSET_MASK;
        switch (i9) {
            case 51:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Double.valueOf(ArrayDecoders.decodeDouble(bArr, i3)));
                int i11 = i3 + 8;
                unsafe.putInt(t2, j4, i6);
                return i11;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Float.valueOf(ArrayDecoders.decodeFloat(bArr, i3)));
                int i12 = i3 + 4;
                unsafe.putInt(t2, j4, i6);
                return i12;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                if (i7 != 0) {
                    return i3;
                }
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                unsafe.putObject(t2, j3, Long.valueOf(registers.long1));
                unsafe.putInt(t2, j4, i6);
                return iDecodeVarint64;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                if (i7 != 0) {
                    return i3;
                }
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                unsafe.putObject(t2, j3, Integer.valueOf(registers.int1));
                unsafe.putInt(t2, j4, i6);
                return iDecodeVarint32;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i3)));
                int i13 = i3 + 8;
                unsafe.putInt(t2, j4, i6);
                return i13;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 64:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i3)));
                int i14 = i3 + 4;
                unsafe.putInt(t2, j4, i6);
                return i14;
            case 58:
                if (i7 != 0) {
                    return i3;
                }
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                unsafe.putObject(t2, j3, Boolean.valueOf(registers.long1 != 0));
                unsafe.putInt(t2, j4, i6);
                return iDecodeVarint65;
            case 59:
                if (i7 != 2) {
                    return i3;
                }
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                int i15 = registers.int1;
                if (i15 == 0) {
                    unsafe.putObject(t2, j3, "");
                } else {
                    if ((i8 & 536870912) != 0 && !Utf8.isValidUtf8(bArr, iDecodeVarint33, iDecodeVarint33 + i15)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t2, j3, new String(bArr, iDecodeVarint33, i15, Internal.UTF_8));
                    iDecodeVarint33 += i15;
                }
                unsafe.putInt(t2, j4, i6);
                return iDecodeVarint33;
            case C13864o6.f102389f /* 60 */:
                if (i7 != 2) {
                    return i3;
                }
                int iDecodeMessageField = ArrayDecoders.decodeMessageField(getMessageFieldSchema(i10), bArr, i3, i4, registers);
                Object object = unsafe.getInt(t2, j4) == i6 ? unsafe.getObject(t2, j3) : null;
                if (object == null) {
                    unsafe.putObject(t2, j3, registers.object1);
                } else {
                    unsafe.putObject(t2, j3, Internal.mergeMessage(object, registers.object1));
                }
                unsafe.putInt(t2, j4, i6);
                return iDecodeMessageField;
            case 61:
                if (i7 != 2) {
                    return i3;
                }
                int iDecodeBytes = ArrayDecoders.decodeBytes(bArr, i3, registers);
                unsafe.putObject(t2, j3, registers.object1);
                unsafe.putInt(t2, j4, i6);
                return iDecodeBytes;
            case 63:
                if (i7 != 0) {
                    return i3;
                }
                int iDecodeVarint34 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                int i16 = registers.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i10);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i16)) {
                    unsafe.putObject(t2, j3, Integer.valueOf(i16));
                    unsafe.putInt(t2, j4, i6);
                } else {
                    getMutableUnknownFields(t2).storeField(i5, Long.valueOf(i16));
                }
                return iDecodeVarint34;
            case 66:
                if (i7 != 0) {
                    return i3;
                }
                int iDecodeVarint35 = ArrayDecoders.decodeVarint32(bArr, i3, registers);
                unsafe.putObject(t2, j3, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                unsafe.putInt(t2, j4, i6);
                return iDecodeVarint35;
            case 67:
                if (i7 != 0) {
                    return i3;
                }
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i3, registers);
                unsafe.putObject(t2, j3, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                unsafe.putInt(t2, j4, i6);
                return iDecodeVarint66;
            case 68:
                if (i7 != 3) {
                    return i3;
                }
                int iDecodeGroupField = ArrayDecoders.decodeGroupField(getMessageFieldSchema(i10), bArr, i3, i4, (i5 & (-8)) | 4, registers);
                Object object2 = unsafe.getInt(t2, j4) == i6 ? unsafe.getObject(t2, j3) : null;
                if (object2 == null) {
                    unsafe.putObject(t2, j3, registers.object1);
                } else {
                    unsafe.putObject(t2, j3, Internal.mergeMessage(object2, registers.object1));
                }
                unsafe.putInt(t2, j4, i6);
                return iDecodeGroupField;
            default:
                return i3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x023a, code lost:
    
        if (r0 != r15) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01db, code lost:
    
        if (r0 != r15) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ef, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021b, code lost:
    
        if (r0 != r15) goto L91;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x005c. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int parseProto3Message(T t2, byte[] bArr, int i3, int i4, ArrayDecoders.Registers registers) throws IOException {
        int i5;
        int iDecodeVarint32;
        int i6;
        int i7;
        int i8;
        int iDecodeVarint64;
        MessageSchema<T> messageSchema = this;
        T t3 = t2;
        byte[] bArr2 = bArr;
        int i9 = i4;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe = UNSAFE;
        int i10 = -1;
        int oneofField = i3;
        int i11 = -1;
        int i12 = 0;
        while (oneofField < i9) {
            int i13 = oneofField + 1;
            byte b3 = bArr2[oneofField];
            if (b3 < 0) {
                iDecodeVarint32 = ArrayDecoders.decodeVarint32(b3, bArr2, i13, registers2);
                i5 = registers2.int1;
            } else {
                i5 = b3;
                iDecodeVarint32 = i13;
            }
            int i14 = i5 >>> 3;
            int i15 = i5 & 7;
            int iPositionForFieldNumber = i14 > i11 ? messageSchema.positionForFieldNumber(i14, i12 / 3) : messageSchema.positionForFieldNumber(i14);
            if (iPositionForFieldNumber == i10) {
                i14 = i14;
                i7 = iDecodeVarint32;
                unsafe = unsafe;
                i6 = 0;
            } else {
                int i16 = messageSchema.buffer[iPositionForFieldNumber + 1];
                int iType = type(i16);
                long jOffset = offset(i16);
                if (iType <= 17) {
                    switch (iType) {
                        case 0:
                            i8 = iPositionForFieldNumber;
                            if (i15 == 1) {
                                UnsafeUtil.putDouble(t3, jOffset, ArrayDecoders.decodeDouble(bArr2, iDecodeVarint32));
                                oneofField = iDecodeVarint32 + 8;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iDecodeVarint32;
                            break;
                        case 1:
                            i8 = iPositionForFieldNumber;
                            if (i15 == 5) {
                                UnsafeUtil.putFloat(t3, jOffset, ArrayDecoders.decodeFloat(bArr2, iDecodeVarint32));
                                oneofField = iDecodeVarint32 + 4;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iDecodeVarint32;
                            break;
                        case 2:
                        case 3:
                            i8 = iPositionForFieldNumber;
                            if (i15 == 0) {
                                iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr2, iDecodeVarint32, registers2);
                                unsafe.putLong(t2, jOffset, registers2.long1);
                                oneofField = iDecodeVarint64;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iDecodeVarint32;
                            break;
                        case 4:
                        case 11:
                            i8 = iPositionForFieldNumber;
                            if (i15 == 0) {
                                oneofField = ArrayDecoders.decodeVarint32(bArr2, iDecodeVarint32, registers2);
                                unsafe.putInt(t3, jOffset, registers2.int1);
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iDecodeVarint32;
                            break;
                        case 5:
                        case 14:
                            if (i15 == 1) {
                                i8 = iPositionForFieldNumber;
                                unsafe.putLong(t2, jOffset, ArrayDecoders.decodeFixed64(bArr2, iDecodeVarint32));
                                oneofField = iDecodeVarint32 + 8;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        case 6:
                        case 13:
                            if (i15 == 5) {
                                unsafe.putInt(t3, jOffset, ArrayDecoders.decodeFixed32(bArr2, iDecodeVarint32));
                                oneofField = iDecodeVarint32 + 4;
                                i12 = iPositionForFieldNumber;
                                i11 = i14;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        case 7:
                            if (i15 == 0) {
                                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr2, iDecodeVarint32, registers2);
                                UnsafeUtil.putBoolean(t3, jOffset, registers2.long1 != 0);
                                oneofField = iDecodeVarint65;
                                i12 = iPositionForFieldNumber;
                                i11 = i14;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        case 8:
                            if (i15 == 2) {
                                oneofField = (536870912 & i16) == 0 ? ArrayDecoders.decodeString(bArr2, iDecodeVarint32, registers2) : ArrayDecoders.decodeStringRequireUtf8(bArr2, iDecodeVarint32, registers2);
                                unsafe.putObject(t3, jOffset, registers2.object1);
                                i12 = iPositionForFieldNumber;
                                i11 = i14;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        case 9:
                            if (i15 == 2) {
                                oneofField = ArrayDecoders.decodeMessageField(messageSchema.getMessageFieldSchema(iPositionForFieldNumber), bArr2, iDecodeVarint32, i9, registers2);
                                Object object = unsafe.getObject(t3, jOffset);
                                if (object == null) {
                                    unsafe.putObject(t3, jOffset, registers2.object1);
                                } else {
                                    unsafe.putObject(t3, jOffset, Internal.mergeMessage(object, registers2.object1));
                                }
                                i12 = iPositionForFieldNumber;
                                i11 = i14;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        case 10:
                            if (i15 == 2) {
                                oneofField = ArrayDecoders.decodeBytes(bArr2, iDecodeVarint32, registers2);
                                unsafe.putObject(t3, jOffset, registers2.object1);
                                i12 = iPositionForFieldNumber;
                                i11 = i14;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        case 12:
                            i8 = iPositionForFieldNumber;
                            if (i15 == 0) {
                                oneofField = ArrayDecoders.decodeVarint32(bArr2, iDecodeVarint32, registers2);
                                unsafe.putInt(t3, jOffset, registers2.int1);
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iDecodeVarint32;
                            break;
                        case 15:
                            i8 = iPositionForFieldNumber;
                            if (i15 == 0) {
                                oneofField = ArrayDecoders.decodeVarint32(bArr2, iDecodeVarint32, registers2);
                                unsafe.putInt(t3, jOffset, CodedInputStream.decodeZigZag32(registers2.int1));
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iDecodeVarint32;
                            break;
                        case 16:
                            if (i15 == 0) {
                                iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr2, iDecodeVarint32, registers2);
                                i8 = iPositionForFieldNumber;
                                unsafe.putLong(t2, jOffset, CodedInputStream.decodeZigZag64(registers2.long1));
                                oneofField = iDecodeVarint64;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                        default:
                            i6 = iPositionForFieldNumber;
                            i7 = iDecodeVarint32;
                            break;
                    }
                } else if (iType != 27) {
                    i6 = iPositionForFieldNumber;
                    if (iType <= 49) {
                        i14 = i14;
                        int i17 = iDecodeVarint32;
                        unsafe = unsafe;
                        oneofField = parseRepeatedField(t2, bArr, iDecodeVarint32, i4, i5, i14, i15, i6, i16, iType, jOffset, registers);
                    } else {
                        i14 = i14;
                        iDecodeVarint32 = iDecodeVarint32;
                        unsafe = unsafe;
                        if (iType != 50) {
                            oneofField = parseOneofField(t2, bArr, iDecodeVarint32, i4, i5, i14, i15, i16, iType, jOffset, i6, registers);
                        } else if (i15 == 2) {
                            oneofField = parseMapField(t2, bArr, iDecodeVarint32, i4, i6, jOffset, registers);
                        } else {
                            i7 = iDecodeVarint32;
                        }
                    }
                    messageSchema = this;
                    t3 = t2;
                    bArr2 = bArr;
                    i9 = i4;
                    registers2 = registers;
                    unsafe = unsafe;
                    i12 = i6;
                    i11 = i14;
                } else if (i15 == 2) {
                    Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(t3, jOffset);
                    if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                        int size = protobufListMutableCopyWithCapacity2.size();
                        protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                        unsafe.putObject(t3, jOffset, protobufListMutableCopyWithCapacity2);
                    }
                    oneofField = ArrayDecoders.decodeMessageList(messageSchema.getMessageFieldSchema(iPositionForFieldNumber), i5, bArr, iDecodeVarint32, i4, protobufListMutableCopyWithCapacity2, registers);
                    i11 = i14;
                    i12 = iPositionForFieldNumber;
                } else {
                    i6 = iPositionForFieldNumber;
                    i7 = iDecodeVarint32;
                }
                i10 = -1;
            }
            oneofField = ArrayDecoders.decodeUnknownField(i5, bArr, i7, i4, getMutableUnknownFields(t2), registers);
            messageSchema = this;
            t3 = t2;
            bArr2 = bArr;
            i9 = i4;
            registers2 = registers;
            unsafe = unsafe;
            i12 = i6;
            i11 = i14;
            i10 = -1;
        }
        if (oneofField == i9) {
            return oneofField;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int parseRepeatedField(T t2, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, long j3, int i9, long j4, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(t2, j4);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t2, j4, protobufListMutableCopyWithCapacity2);
        }
        switch (i9) {
            case 18:
            case C24020c9.f164483J /* 35 */:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedDoubleList(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 1 ? ArrayDecoders.decodeDoubleList(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 19:
            case 36:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedFloatList(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 5 ? ArrayDecoders.decodeFloatList(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 20:
            case 21:
            case 37:
            case C24020c9.f164484K /* 38 */:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedVarint64List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.decodeVarint64List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 22:
            case 29:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 43:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedVarint32List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.decodeVarint32List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedFixed64List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 1 ? ArrayDecoders.decodeFixed64List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 24:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 41:
            case 45:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedFixed32List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 5 ? ArrayDecoders.decodeFixed32List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 25:
            case 42:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedBoolList(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.decodeBoolList(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 26:
                if (i7 == 2) {
                    return (j3 & 536870912) == 0 ? ArrayDecoders.decodeStringList(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : ArrayDecoders.decodeStringListRequireUtf8(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers);
                }
                return i3;
            case 27:
                return i7 == 2 ? ArrayDecoders.decodeMessageList(getMessageFieldSchema(i8), i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return i7 == 2 ? ArrayDecoders.decodeBytesList(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 30:
            case 44:
                if (i7 == 2) {
                    iDecodeVarint32List = ArrayDecoders.decodePackedVarint32List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                } else {
                    if (i7 != 0) {
                        return i3;
                    }
                    iDecodeVarint32List = ArrayDecoders.decodeVarint32List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t2;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.filterUnknownEnumList(i6, (List<Integer>) protobufListMutableCopyWithCapacity2, getEnumFieldVerifier(i8), unknownFieldSetLite, (UnknownFieldSchema<UT, UnknownFieldSetLite>) this.unknownFieldSchema);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.unknownFields = unknownFieldSetLite2;
                }
                return iDecodeVarint32List;
            case 33:
            case 47:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedSInt32List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.decodeSInt32List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 48:
                if (i7 == 2) {
                    return ArrayDecoders.decodePackedSInt64List(bArr, i3, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7 == 0 ? ArrayDecoders.decodeSInt64List(i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            case 49:
                return i7 == 3 ? ArrayDecoders.decodeGroupList(getMessageFieldSchema(i8), i5, bArr, i3, i4, protobufListMutableCopyWithCapacity2, registers) : i3;
            default:
                return i3;
        }
    }

    private int positionForFieldNumber(int i3) {
        if (i3 < this.minFieldNumber || i3 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i3, 0);
    }

    private int positionForFieldNumber(int i3, int i4) {
        if (i3 < this.minFieldNumber || i3 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i3, i4);
    }

    private int presenceMaskAndOffsetAt(int i3) {
        return this.buffer[i3 + 2];
    }

    private <E> void readGroupList(Object obj, long j3, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readGroupList(this.listFieldSchema.mutableListAt(obj, j3), schema, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i3, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i3)), schema, extensionRegistryLite);
    }

    private void readString(Object obj, int i3, Reader reader) throws IOException {
        if (isEnforceUtf8(i3)) {
            UnsafeUtil.putObject(obj, offset(i3), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(obj, offset(i3), reader.readString());
        } else {
            UnsafeUtil.putObject(obj, offset(i3), reader.readBytes());
        }
    }

    private void readStringList(Object obj, int i3, Reader reader) throws IOException {
        if (isEnforceUtf8(i3)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i3)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i3)));
        }
    }

    private static Field reflectField(Class<?> cls, String str) {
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

    private void setFieldPresent(T t2, int i3) {
        if (this.proto3) {
            return;
        }
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i3);
        long j3 = iPresenceMaskAndOffsetAt & OFFSET_MASK;
        UnsafeUtil.putInt(t2, j3, UnsafeUtil.getInt(t2, j3) | (1 << (iPresenceMaskAndOffsetAt >>> 20)));
    }

    private void setOneofPresent(T t2, int i3, int i4) {
        UnsafeUtil.putInt(t2, presenceMaskAndOffsetAt(i4) & OFFSET_MASK, i3);
    }

    private int slowPositionForFieldNumber(int i3, int i4) {
        int length = (this.buffer.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int iNumberAt = numberAt(i6);
            if (i3 == iNumberAt) {
                return i6;
            }
            if (i3 < iNumberAt) {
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
    private static void storeFieldData(FieldInfo fieldInfo, int[] iArr, int i3, boolean z2, Object[] objArr) {
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int iM82244id;
        int iNumberOfTrailingZeros;
        int i4;
        int i5;
        Class<?> messageFieldClass;
        int i6;
        OneofInfo oneof = fieldInfo.getOneof();
        if (oneof == null) {
            FieldType type = fieldInfo.getType();
            iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getField());
            int iM82244id2 = type.m82244id();
            if (!z2 && !type.isList() && !type.isMap()) {
                int iObjectFieldOffset3 = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getPresenceField());
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.getPresenceMask());
                iM82244id = iM82244id2;
                i4 = iObjectFieldOffset3;
            } else if (fieldInfo.getCachedSizeField() == null) {
                iM82244id = iM82244id2;
                iNumberOfTrailingZeros = 0;
                i4 = 0;
            } else {
                iObjectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getCachedSizeField());
                iM82244id = iM82244id2;
            }
            iArr[i3] = fieldInfo.getFieldNumber();
            int i7 = i3 + 1;
            if (fieldInfo.isEnforceUtf8()) {
                i5 = 536870912;
            } else {
                i5 = 0;
            }
            iArr[i7] = (iM82244id << 20) | (fieldInfo.isRequired() ? 268435456 : 0) | i5 | iObjectFieldOffset;
            iArr[i3 + 2] = (iNumberOfTrailingZeros << 20) | i4;
            messageFieldClass = fieldInfo.getMessageFieldClass();
            if (fieldInfo.getMapDefaultEntry() != null) {
                if (messageFieldClass != null) {
                    objArr[((i3 / 3) * 2) + 1] = messageFieldClass;
                    return;
                } else {
                    if (fieldInfo.getEnumVerifier() != null) {
                        objArr[((i3 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            i6 = (i3 / 3) * 2;
            objArr[i6] = fieldInfo.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objArr[i6 + 1] = messageFieldClass;
            } else if (fieldInfo.getEnumVerifier() != null) {
                objArr[i6 + 1] = fieldInfo.getEnumVerifier();
            }
        }
        iM82244id = fieldInfo.getType().m82244id() + 51;
        iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(oneof.getValueField());
        iObjectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(oneof.getCaseField());
        i4 = iObjectFieldOffset2;
        iNumberOfTrailingZeros = 0;
        iArr[i3] = fieldInfo.getFieldNumber();
        int i8 = i3 + 1;
        if (fieldInfo.isEnforceUtf8()) {
            i5 = 536870912;
        } else {
            i5 = 0;
        }
        iArr[i8] = (iM82244id << 20) | (fieldInfo.isRequired() ? 268435456 : 0) | i5 | iObjectFieldOffset;
        iArr[i3 + 2] = (iNumberOfTrailingZeros << 20) | i4;
        messageFieldClass = fieldInfo.getMessageFieldClass();
        if (fieldInfo.getMapDefaultEntry() != null) {
            if (messageFieldClass != null) {
                objArr[((i3 / 3) * 2) + 1] = messageFieldClass;
                return;
            } else {
                if (fieldInfo.getEnumVerifier() != null) {
                    objArr[((i3 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        i6 = (i3 / 3) * 2;
        objArr[i6] = fieldInfo.getMapDefaultEntry();
        if (messageFieldClass != null) {
            objArr[i6 + 1] = messageFieldClass;
        } else if (fieldInfo.getEnumVerifier() != null) {
            objArr[i6 + 1] = fieldInfo.getEnumVerifier();
        }
    }

    private static int type(int i3) {
        return (i3 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i3) {
        return this.buffer[i3 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInAscendingOrderProto2(T t2, Writer writer) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        Map.Entry<?, ?> entry2;
        int i3;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t2);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.buffer.length;
        Unsafe unsafe = UNSAFE;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i5);
            int iNumberAt = numberAt(i5);
            int iType = type(iTypeAndOffsetAt);
            if (this.proto3 || iType > 17) {
                entry2 = entry;
                i3 = 0;
            } else {
                int i7 = this.buffer[i5 + 2];
                int i8 = i7 & OFFSET_MASK;
                Map.Entry<?, ?> entry3 = entry;
                if (i8 != i4) {
                    i6 = unsafe.getInt(t2, i8);
                    i4 = i8;
                }
                i3 = 1 << (i7 >>> 20);
                entry2 = entry3;
            }
            while (entry2 != null && this.extensionSchema.extensionNumber(entry2) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            Map.Entry<?, ?> entry4 = entry2;
            int i9 = length;
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    if ((i3 & i6) != 0) {
                        writer.writeDouble(iNumberAt, doubleAt(t2, jOffset));
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 1:
                    if ((i3 & i6) != 0) {
                        writer.writeFloat(iNumberAt, floatAt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 2:
                    if ((i3 & i6) != 0) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 3:
                    if ((i3 & i6) != 0) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 4:
                    if ((i3 & i6) != 0) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 5:
                    if ((i3 & i6) != 0) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 6:
                    if ((i3 & i6) != 0) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 7:
                    if ((i3 & i6) != 0) {
                        writer.writeBool(iNumberAt, booleanAt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 8:
                    if ((i3 & i6) != 0) {
                        writeString(iNumberAt, unsafe.getObject(t2, jOffset), writer);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 9:
                    if ((i3 & i6) != 0) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 10:
                    if ((i3 & i6) != 0) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 11:
                    if ((i3 & i6) != 0) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 12:
                    if ((i3 & i6) != 0) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 13:
                    if ((i3 & i6) != 0) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 14:
                    if ((i3 & i6) != 0) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 15:
                    if ((i3 & i6) != 0) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 16:
                    if ((i3 & i6) != 0) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(t2, jOffset));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 17:
                    if ((i3 & i6) != 0) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, getMessageFieldSchema(i5));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.writeBytesList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.writeSFixed32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.writeSInt64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, false);
                    continue;
                    i5 += 3;
                    length = i9;
                    entry = entry4;
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.writeDoubleList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.writeUInt64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.writeInt32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i5), (List) unsafe.getObject(t2, jOffset), writer, getMessageFieldSchema(i5));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, unsafe.getObject(t2, jOffset), i5);
                    break;
                case 51:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t2, jOffset));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writeString(iNumberAt, unsafe.getObject(t2, jOffset), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t2, jOffset));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t2, jOffset));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t2, jOffset));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t2, jOffset), getMessageFieldSchema(i5));
                    }
                    break;
            }
            i5 += 3;
            length = i9;
            entry = entry4;
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t2, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void writeFieldsInAscendingOrderProto3(T t2, Writer writer) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t2);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.buffer.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i3);
            int iNumberAt = numberAt(i3);
            while (entry != null && this.extensionSchema.extensionNumber(entry) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeDouble(iNumberAt, doubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeFloat(iNumberAt, floatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeUInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeBool(iNumberAt, booleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t2, i3)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i3));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeUInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeEnum(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeSFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeSFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeSInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeSInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t2, i3)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i3));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i3));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.writeBytesList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.writeSFixed32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.writeSInt64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.writeDoubleList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.writeUInt64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.writeInt32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i3), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i3));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), i3);
                    break;
                case 51:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i3));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i3)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i3));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t2, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInDescendingOrder(T t2, Writer writer) throws IOException {
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry;
        writeUnknownInMessageTo(this.unknownFieldSchema, t2, writer);
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t2);
            if (extensions.isEmpty()) {
                itDescendingIterator = null;
                entry = null;
            } else {
                itDescendingIterator = extensions.descendingIterator();
                entry = (Map.Entry) itDescendingIterator.next();
            }
        } else {
            itDescendingIterator = null;
            entry = null;
        }
        for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.extensionSchema.extensionNumber(entry) > iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t2, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t2, length)) {
                        writer.writeFloat(iNumberAt, floatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t2, length)) {
                        writer.writeInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t2, length)) {
                        writer.writeUInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t2, length)) {
                        writer.writeInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t2, length)) {
                        writer.writeFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t2, length)) {
                        writer.writeFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t2, length)) {
                        writer.writeBool(iNumberAt, booleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t2, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t2, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t2, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t2, length)) {
                        writer.writeUInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t2, length)) {
                        writer.writeEnum(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSInt32(iNumberAt, intAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t2, length)) {
                        writer.writeSInt64(iNumberAt, longAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t2, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    SchemaUtil.writeBytesList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(length), (List) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), length);
                    break;
                case 51:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t2, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t2, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
        }
    }

    private <K, V> void writeMapHelper(Writer writer, int i3, Object obj, int i4) throws IOException {
        if (obj != null) {
            writer.writeMap(i3, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i4)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i3, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i3, (String) obj);
        } else {
            writer.writeBytes(i3, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t2, Writer writer) throws IOException {
        unknownFieldSchema.writeTo(unknownFieldSchema.getFromMessage(t2), writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public boolean equals(T t2, T t3) {
        int length = this.buffer.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            if (!equals(t2, t3, i3)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(t2).equals(this.unknownFieldSchema.getFromMessage(t3))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t2).equals(this.extensionSchema.getExtensions(t3));
        }
        return true;
    }

    int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int getSerializedSize(T t2) {
        return this.proto3 ? getSerializedSizeProto3(t2) : getSerializedSizeProto2(t2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int hashCode(T t2) {
        int i3;
        int iHashLong;
        int length = this.buffer.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i5);
            int iNumberAt = numberAt(i5);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(t2, jOffset)));
                    i4 = i3 + iHashLong;
                    break;
                case 1:
                    i3 = i4 * 53;
                    iHashLong = Float.floatToIntBits(UnsafeUtil.getFloat(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 2:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 3:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i4 = i3 + iHashLong;
                    break;
                case 5:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i4 = i3 + iHashLong;
                    break;
                case 7:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashBoolean(UnsafeUtil.getBoolean(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 8:
                    i3 = i4 * 53;
                    iHashLong = ((String) UnsafeUtil.getObject(t2, jOffset)).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(t2, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i4 = i3 + iHashLong;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i4 = i3 + iHashLong;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i4 = i3 + iHashLong;
                    break;
                case 14:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getInt(t2, jOffset);
                    i4 = i3 + iHashLong;
                    break;
                case 16:
                    i3 = i4 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t2, jOffset));
                    i4 = i3 + iHashLong;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(t2, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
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
                    iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 50:
                    i3 = i4 * 53;
                    iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                    i4 = i3 + iHashLong;
                    break;
                case 51:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(t2, jOffset)));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = ((String) UnsafeUtil.getObject(t2, jOffset)).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = oneofIntAt(t2, jOffset);
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t2, jOffset));
                        i4 = i3 + iHashLong;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t2, iNumberAt, i5)) {
                        i3 = i4 * 53;
                        iHashLong = UnsafeUtil.getObject(t2, jOffset).hashCode();
                        i4 = i3 + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + this.unknownFieldSchema.getFromMessage(t2).hashCode();
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(t2).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:58:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public final boolean isInitialized(T t2) {
        int i3;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < this.checkInitializedCount; i6++) {
            int i7 = this.intArray[i6];
            int iNumberAt = numberAt(i7);
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            if (this.proto3) {
                i3 = 0;
            } else {
                int i8 = this.buffer[i7 + 2];
                int i9 = OFFSET_MASK & i8;
                i3 = 1 << (i8 >>> 20);
                if (i9 != i4) {
                    i5 = UNSAFE.getInt(t2, i9);
                    i4 = i9;
                }
            }
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(t2, i7, i5, i3)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(t2, i7, i5, i3) && !isInitialized(t2, iTypeAndOffsetAt, getMessageFieldSchema(i7))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(t2, iTypeAndOffsetAt, i7)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(t2, iNumberAt, i7) && !isInitialized(t2, iTypeAndOffsetAt, getMessageFieldSchema(i7))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(t2, iTypeAndOffsetAt, i7)) {
                    return false;
                }
            } else if (!isListInitialized(t2, iTypeAndOffsetAt, i7)) {
                return false;
            }
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t2).isInitialized();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void makeImmutable(T t2) {
        int i3;
        int i4 = this.checkInitializedCount;
        while (true) {
            i3 = this.repeatedFieldOffsetStart;
            if (i4 >= i3) {
                break;
            }
            long jOffset = offset(typeAndOffsetAt(this.intArray[i4]));
            Object object = UnsafeUtil.getObject(t2, jOffset);
            if (object != null) {
                UnsafeUtil.putObject(t2, jOffset, this.mapFieldSchema.toImmutable(object));
            }
            i4++;
        }
        int length = this.intArray.length;
        while (i3 < length) {
            this.listFieldSchema.makeImmutableListAt(t2, this.intArray[i3]);
            i3++;
        }
        this.unknownFieldSchema.makeImmutable(t2);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(t2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(T t2, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t2, reader, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(T t2, T t3) {
        t3.getClass();
        for (int i3 = 0; i3 < this.buffer.length; i3 += 3) {
            mergeSingleField(t2, t3, i3);
        }
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, t2, t3);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, t2, t3);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(T t2, byte[] bArr, int i3, int i4, ArrayDecoders.Registers registers) throws IOException {
        if (this.proto3) {
            parseProto3Message(t2, bArr, i3, i4, registers);
        } else {
            parseProto2Message(t2, bArr, i3, i4, 0, registers);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x033f A[PHI: r0 r19 r25 r27
      0x033f: PHI (r0v27 int) = (r0v21 int), (r0v24 int), (r0v29 int) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r19v6 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r25v2 int) = (r25v0 int), (r25v0 int), (r25v4 int) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r27v7 sun.misc.Unsafe) = (r27v5 sun.misc.Unsafe), (r27v5 sun.misc.Unsafe), (r27v8 sun.misc.Unsafe) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x0359 A[PHI: r0 r19 r25 r27
      0x0359: PHI (r0v25 int) = (r0v21 int), (r0v24 int), (r0v29 int) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r19v5 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r25v1 int) = (r25v0 int), (r25v0 int), (r25v4 int) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r27v6 sun.misc.Unsafe) = (r27v5 sun.misc.Unsafe), (r27v5 sun.misc.Unsafe), (r27v8 sun.misc.Unsafe) binds: [B:132:0x03b0, B:128:0x038d, B:119:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008c. Please report as an issue. */
    int parseProto2Message(T t2, byte[] bArr, int i3, int i4, int i5, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe;
        int i6;
        MessageSchema<T> messageSchema;
        T t3;
        int i7;
        int iDecodeVarint32;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iDecodeVarint64;
        int i20;
        MessageSchema<T> messageSchema2 = this;
        t2 = t2;
        bArr = bArr;
        i4 = i4;
        i5 = i5;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe2 = UNSAFE;
        int iDecodeUnknownField = i3;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = -1;
        while (true) {
            if (iDecodeUnknownField < i4) {
                int i26 = iDecodeUnknownField + 1;
                byte b3 = bArr[iDecodeUnknownField];
                if (b3 < 0) {
                    iDecodeVarint32 = ArrayDecoders.decodeVarint32(b3, bArr, i26, registers2);
                    i7 = registers2.int1;
                } else {
                    i7 = b3;
                    iDecodeVarint32 = i26;
                }
                int i27 = i7 >>> 3;
                int i28 = i7 & 7;
                int iPositionForFieldNumber = i27 > i21 ? messageSchema2.positionForFieldNumber(i27, i22 / 3) : messageSchema2.positionForFieldNumber(i27);
                if (iPositionForFieldNumber == -1) {
                    i8 = i27;
                    i9 = iDecodeVarint32;
                    i10 = i7;
                    i11 = i24;
                    i12 = i25;
                    unsafe = unsafe2;
                    i13 = i5;
                    i14 = 0;
                } else {
                    int i29 = messageSchema2.buffer[iPositionForFieldNumber + 1];
                    int iType = type(i29);
                    long jOffset = offset(i29);
                    int i30 = i7;
                    if (iType <= 17) {
                        int i31 = messageSchema2.buffer[iPositionForFieldNumber + 2];
                        int i32 = 1 << (i31 >>> 20);
                        int i33 = i31 & OFFSET_MASK;
                        if (i33 != i25) {
                            if (i25 != -1) {
                                unsafe2.putInt(t2, i25, i24);
                            }
                            i24 = unsafe2.getInt(t2, i33);
                            i25 = i33;
                        }
                        switch (iType) {
                            case 0:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i19 = iDecodeVarint32;
                                if (i28 == 1) {
                                    UnsafeUtil.putDouble(t2, jOffset, ArrayDecoders.decodeDouble(bArr, i19));
                                    iDecodeUnknownField = i19 + 8;
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 1:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i19 = iDecodeVarint32;
                                if (i28 == 5) {
                                    UnsafeUtil.putFloat(t2, jOffset, ArrayDecoders.decodeFloat(bArr, i19));
                                    iDecodeUnknownField = i19 + 4;
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 2:
                            case 3:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i19 = iDecodeVarint32;
                                if (i28 == 0) {
                                    iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i19, registers2);
                                    unsafe2.putLong(t2, jOffset, registers2.long1);
                                    i24 |= i32;
                                    i22 = i17;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                    i5 = i5;
                                } else {
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 4:
                            case 11:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i19 = iDecodeVarint32;
                                if (i28 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, i19, registers2);
                                    unsafe2.putInt(t2, jOffset, registers2.int1);
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 5:
                            case 14:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                if (i28 == 1) {
                                    i19 = iDecodeVarint32;
                                    unsafe2.putLong(t2, jOffset, ArrayDecoders.decodeFixed64(bArr, iDecodeVarint32));
                                    iDecodeUnknownField = i19 + 8;
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 6:
                            case 13:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i20 = i4;
                                if (i28 == 5) {
                                    unsafe2.putInt(t2, jOffset, ArrayDecoders.decodeFixed32(bArr, iDecodeVarint32));
                                    iDecodeUnknownField = iDecodeVarint32 + 4;
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i20;
                                    i5 = i5;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 7:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i20 = i4;
                                if (i28 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint64(bArr, iDecodeVarint32, registers2);
                                    UnsafeUtil.putBoolean(t2, jOffset, registers2.long1 != 0);
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i20;
                                    i5 = i5;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 8:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                i20 = i4;
                                if (i28 == 2) {
                                    iDecodeUnknownField = (i29 & 536870912) == 0 ? ArrayDecoders.decodeString(bArr, iDecodeVarint32, registers2) : ArrayDecoders.decodeStringRequireUtf8(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putObject(t2, jOffset, registers2.object1);
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i20;
                                    i5 = i5;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 9:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                if (i28 == 2) {
                                    i20 = i4;
                                    iDecodeUnknownField = ArrayDecoders.decodeMessageField(messageSchema2.getMessageFieldSchema(i17), bArr, iDecodeVarint32, i20, registers2);
                                    if ((i24 & i32) == 0) {
                                        unsafe2.putObject(t2, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t2, jOffset, Internal.mergeMessage(unsafe2.getObject(t2, jOffset), registers2.object1));
                                    }
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i20;
                                    i5 = i5;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 10:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                if (i28 == 2) {
                                    iDecodeUnknownField = ArrayDecoders.decodeBytes(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putObject(t2, jOffset, registers2.object1);
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 12:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                if (i28 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, iDecodeVarint32, registers2);
                                    int i34 = registers2.int1;
                                    Internal.EnumVerifier enumFieldVerifier = messageSchema2.getEnumFieldVerifier(i17);
                                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i34)) {
                                        unsafe2.putInt(t2, jOffset, i34);
                                        i24 |= i32;
                                    } else {
                                        getMutableUnknownFields(t2).storeField(i18, Long.valueOf(i34));
                                    }
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 15:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                bArr = bArr;
                                if (i28 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putInt(t2, jOffset, CodedInputStream.decodeZigZag32(registers2.int1));
                                    i24 |= i32;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 16:
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                if (i28 == 0) {
                                    bArr = bArr;
                                    iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putLong(t2, jOffset, CodedInputStream.decodeZigZag64(registers2.long1));
                                    i24 |= i32;
                                    i22 = i17;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                    i5 = i5;
                                } else {
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i17 = iPositionForFieldNumber;
                                    i8 = i27;
                                    i18 = i30;
                                    iDecodeUnknownField = ArrayDecoders.decodeGroupField(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), bArr, iDecodeVarint32, i4, (i27 << 3) | 4, registers);
                                    if ((i24 & i32) == 0) {
                                        unsafe2.putObject(t2, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t2, jOffset, Internal.mergeMessage(unsafe2.getObject(t2, jOffset), registers2.object1));
                                    }
                                    i24 |= i32;
                                    bArr = bArr;
                                    i22 = i17;
                                    i23 = i18;
                                    i21 = i8;
                                    i4 = i4;
                                } else {
                                    i17 = iPositionForFieldNumber;
                                    i18 = i30;
                                    i8 = i27;
                                    i19 = iDecodeVarint32;
                                    i13 = i5;
                                    i11 = i24;
                                    i12 = i25;
                                    i14 = i17;
                                    unsafe = unsafe2;
                                    i9 = i19;
                                    i10 = i18;
                                }
                                break;
                            default:
                                i19 = iDecodeVarint32;
                                i17 = iPositionForFieldNumber;
                                i18 = i30;
                                i8 = i27;
                                i13 = i5;
                                i11 = i24;
                                i12 = i25;
                                i14 = i17;
                                unsafe = unsafe2;
                                i9 = i19;
                                i10 = i18;
                                break;
                        }
                    } else {
                        i8 = i27;
                        bArr = bArr;
                        int i35 = iDecodeVarint32;
                        if (iType != 27) {
                            i14 = iPositionForFieldNumber;
                            i11 = i24;
                            if (iType <= 49) {
                                i12 = i25;
                                unsafe = unsafe2;
                                i16 = i30;
                                iDecodeUnknownField = parseRepeatedField(t2, bArr, i35, i4, i30, i8, i28, i14, i29, iType, jOffset, registers);
                                if (iDecodeUnknownField != i35) {
                                    messageSchema2 = this;
                                    i5 = i5;
                                    registers2 = registers;
                                    i21 = i8;
                                    i25 = i12;
                                    i22 = i14;
                                    i24 = i11;
                                    i23 = i16;
                                } else {
                                    i9 = iDecodeUnknownField;
                                    i10 = i16;
                                    i13 = i5;
                                }
                                unsafe2 = unsafe;
                            } else {
                                unsafe = unsafe2;
                                i15 = i35;
                                i16 = i30;
                                i12 = i25;
                                if (iType != 50) {
                                    iDecodeUnknownField = parseOneofField(t2, bArr, i15, i4, i16, i8, i28, i29, iType, jOffset, i14, registers);
                                    if (iDecodeUnknownField != i15) {
                                        messageSchema2 = this;
                                        i5 = i5;
                                        registers2 = registers;
                                        i21 = i8;
                                        i25 = i12;
                                        i22 = i14;
                                        i24 = i11;
                                        i23 = i16;
                                    } else {
                                        i9 = iDecodeUnknownField;
                                        i10 = i16;
                                        i13 = i5;
                                    }
                                    unsafe2 = unsafe;
                                } else if (i28 == 2) {
                                    iDecodeUnknownField = parseMapField(t2, bArr, i15, i4, i14, jOffset, registers);
                                    if (iDecodeUnknownField != i15) {
                                        messageSchema2 = this;
                                        i5 = i5;
                                        registers2 = registers;
                                        i21 = i8;
                                        i25 = i12;
                                        i22 = i14;
                                        i24 = i11;
                                        i23 = i16;
                                    } else {
                                        i9 = iDecodeUnknownField;
                                        i10 = i16;
                                        i13 = i5;
                                    }
                                    unsafe2 = unsafe;
                                }
                            }
                        } else if (i28 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(t2, jOffset);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t2, jOffset, protobufListMutableCopyWithCapacity2);
                            }
                            iDecodeUnknownField = ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), i30, bArr, i35, i4, protobufListMutableCopyWithCapacity2, registers);
                            i23 = i30;
                            i21 = i8;
                            i22 = iPositionForFieldNumber;
                            i24 = i24;
                            i4 = i4;
                        } else {
                            i14 = iPositionForFieldNumber;
                            i11 = i24;
                            i12 = i25;
                            unsafe = unsafe2;
                            i15 = i35;
                            i16 = i30;
                        }
                        i13 = i5;
                        i9 = i15;
                        i10 = i16;
                    }
                }
                if (i10 != i13 || i13 == 0) {
                    int i36 = i13;
                    iDecodeUnknownField = (!this.hasExtensions || registers.extensionRegistry == ExtensionRegistryLite.getEmptyRegistry()) ? ArrayDecoders.decodeUnknownField(i10, bArr, i9, i4, getMutableUnknownFields(t2), registers) : ArrayDecoders.decodeExtensionOrUnknownField(i10, bArr, i9, i4, t2, this.defaultInstance, this.unknownFieldSchema, registers);
                    i23 = i10;
                    messageSchema2 = this;
                    registers2 = registers;
                    i21 = i8;
                    i25 = i12;
                    i22 = i14;
                    i24 = i11;
                    i5 = i36;
                    unsafe2 = unsafe;
                } else {
                    messageSchema = this;
                    i6 = i13;
                    iDecodeUnknownField = i9;
                    i23 = i10;
                    i25 = i12;
                    i24 = i11;
                }
            } else {
                unsafe = unsafe2;
                i6 = i5;
                messageSchema = messageSchema2;
            }
        }
        if (i25 != -1) {
            t3 = t2;
            unsafe.putInt(t3, i25, i24);
        } else {
            t3 = t2;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i37 = messageSchema.checkInitializedCount; i37 < messageSchema.repeatedFieldOffsetStart; i37++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(t3, messageSchema.intArray[i37], unknownFieldSetLite, messageSchema.unknownFieldSchema);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.unknownFieldSchema.setBuilderToMessage(t3, unknownFieldSetLite);
        }
        if (i6 == 0) {
            if (iDecodeUnknownField != i4) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (iDecodeUnknownField > i4 || i23 != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return iDecodeUnknownField;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void writeTo(T t2, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t2, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(t2, writer);
        } else {
            writeFieldsInAscendingOrderProto2(t2, writer);
        }
    }
}
