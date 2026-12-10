package androidx.content.preferences.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ExtensionSchemaLite$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C22021 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36741a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36741a = iArr;
            try {
                iArr[WireFormat.FieldType.f37143d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36741a[WireFormat.FieldType.f37144f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36741a[WireFormat.FieldType.f37145g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36741a[WireFormat.FieldType.f37146h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36741a[WireFormat.FieldType.f37147i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36741a[WireFormat.FieldType.f37148j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36741a[WireFormat.FieldType.f37149k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36741a[WireFormat.FieldType.f37150l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36741a[WireFormat.FieldType.f37155q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36741a[WireFormat.FieldType.f37157s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36741a[WireFormat.FieldType.f37158t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36741a[WireFormat.FieldType.f37159u.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36741a[WireFormat.FieldType.f37160v.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36741a[WireFormat.FieldType.f37156r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36741a[WireFormat.FieldType.f37154p.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36741a[WireFormat.FieldType.f37151m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36741a[WireFormat.FieldType.f37152n.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f36741a[WireFormat.FieldType.f37153o.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    ExtensionSchemaLite() {
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: a */
    int mo29625a(Map.Entry entry) {
        return ((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).getNumber();
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: b */
    Object mo29626b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i3) {
        return extensionRegistryLite.m29624a(messageLite, i3);
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: c */
    FieldSet mo29627c(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: d */
    FieldSet mo29628d(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).m29729C();
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: e */
    boolean mo29629e(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: f */
    void mo29630f(Object obj) {
        mo29627c(obj).m29680s();
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: g */
    Object mo29631g(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        Object objValueOf;
        Object objM29673h;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        int iM29734c = generatedExtension.m29734c();
        if (generatedExtension.f36882b.isRepeated() && generatedExtension.f36882b.isPacked()) {
            switch (C22021.f36741a[generatedExtension.m29732a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    reader.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    reader.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    reader.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    reader.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    reader.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    reader.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    reader.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    reader.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    reader.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    reader.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    reader.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    reader.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    reader.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    reader.readEnumList(arrayList);
                    obj2 = SchemaUtil.m30016z(iM29734c, arrayList, generatedExtension.f36882b.m29731b(), obj2, unknownFieldSchema);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.f36882b.getLiteType());
            }
            fieldSet.m29682w(generatedExtension.f36882b, arrayList);
        } else {
            if (generatedExtension.m29732a() != WireFormat.FieldType.f37156r) {
                switch (C22021.f36741a[generatedExtension.m29732a().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(reader.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(reader.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(reader.readInt64());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(reader.readUInt64());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(reader.readInt32());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(reader.readFixed64());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(reader.readFixed32());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(reader.readBool());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(reader.readUInt32());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(reader.readSFixed32());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(reader.readSFixed64());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(reader.readSInt32());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(reader.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = reader.readBytes();
                        break;
                    case 16:
                        objValueOf = reader.readString();
                        break;
                    case 17:
                        objValueOf = reader.mo29175e(generatedExtension.m29733b().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        objValueOf = reader.mo29172b(generatedExtension.m29733b().getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = reader.readInt32();
                if (generatedExtension.f36882b.m29731b().findValueByNumber(int32) == null) {
                    return SchemaUtil.m29971L(iM29734c, int32, obj2, unknownFieldSchema);
                }
                objValueOf = Integer.valueOf(int32);
            }
            if (generatedExtension.m29735d()) {
                fieldSet.m29670a(generatedExtension.f36882b, objValueOf);
            } else {
                int i3 = C22021.f36741a[generatedExtension.m29732a().ordinal()];
                if ((i3 == 17 || i3 == 18) && (objM29673h = fieldSet.m29673h(generatedExtension.f36882b)) != null) {
                    objValueOf = Internal.m29754h(objM29673h, objValueOf);
                }
                fieldSet.m29682w(generatedExtension.f36882b, objValueOf);
            }
        }
        return obj2;
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: h */
    void mo29632h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        fieldSet.m29682w(generatedExtension.f36882b, reader.mo29172b(generatedExtension.m29733b().getClass(), extensionRegistryLite));
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: i */
    void mo29633i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws InvalidProtocolBufferException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        MessageLite messageLiteBuildPartial = generatedExtension.m29733b().newBuilderForType().buildPartial();
        BinaryReader binaryReaderM29150h = BinaryReader.m29150h(ByteBuffer.wrap(byteString.m29351C()), true);
        Protobuf.m29937a().m29938b(messageLiteBuildPartial, binaryReaderM29150h, extensionRegistryLite);
        fieldSet.m29682w(generatedExtension.f36882b, messageLiteBuildPartial);
        if (binaryReaderM29150h.getFieldNumber() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.m29762a();
        }
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: j */
    void mo29634j(Writer writer, Map.Entry entry) {
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = (GeneratedMessageLite.ExtensionDescriptor) entry.getKey();
        if (!extensionDescriptor.isRepeated()) {
            switch (C22021.f36741a[extensionDescriptor.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(extensionDescriptor.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(extensionDescriptor.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(extensionDescriptor.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.mo29245a(extensionDescriptor.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(extensionDescriptor.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.mo29249e(extensionDescriptor.getNumber(), entry.getValue(), Protobuf.m29937a().m29940d(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.mo29246b(extensionDescriptor.getNumber(), entry.getValue(), Protobuf.m29937a().m29940d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (C22021.f36741a[extensionDescriptor.getLiteType().ordinal()]) {
            case 1:
                SchemaUtil.m29975P(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 2:
                SchemaUtil.m29979T(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 3:
                SchemaUtil.m29982W(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 4:
                SchemaUtil.m29995e0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 5:
                SchemaUtil.m29981V(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 6:
                SchemaUtil.m29978S(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 7:
                SchemaUtil.m29977R(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 8:
                SchemaUtil.m29973N(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 9:
                SchemaUtil.m29993d0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 10:
                SchemaUtil.m29984Y(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 11:
                SchemaUtil.m29985Z(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 12:
                SchemaUtil.m29987a0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 13:
                SchemaUtil.m29989b0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 14:
                SchemaUtil.m29981V(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 15:
                SchemaUtil.m29974O(extensionDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.m29991c0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    SchemaUtil.m29980U(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, Protobuf.m29937a().m29940d(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    SchemaUtil.m29983X(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, Protobuf.m29937a().m29940d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
