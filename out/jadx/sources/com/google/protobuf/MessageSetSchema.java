package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@CheckReturnValue
final class MessageSetSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: a */
    private final MessageLite f93911a;

    /* JADX INFO: renamed from: b */
    private final UnknownFieldSchema f93912b;

    /* JADX INFO: renamed from: c */
    private final boolean f93913c;

    /* JADX INFO: renamed from: d */
    private final ExtensionSchema f93914d;

    private MessageSetSchema(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite messageLite) {
        this.f93912b = unknownFieldSchema;
        this.f93913c = extensionSchema.mo88320e(messageLite);
        this.f93914d = extensionSchema;
        this.f93911a = messageLite;
    }

    /* JADX INFO: renamed from: d */
    private int m88540d(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.mo88687i(unknownFieldSchema.mo88685g(obj));
    }

    /* JADX INFO: renamed from: e */
    private void m88541e(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        Object objMo88684f = unknownFieldSchema.mo88684f(obj);
        FieldSet fieldSetMo88319d = extensionSchema.mo88319d(obj);
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                if (!m88543g(reader, extensionRegistryLite, extensionSchema, fieldSetMo88319d, unknownFieldSchema, objMo88684f)) {
                    return;
                }
            } finally {
                unknownFieldSchema.mo88692o(obj, objMo88684f);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    static MessageSetSchema m88542f(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite messageLite) {
        return new MessageSetSchema(unknownFieldSchema, extensionSchema, messageLite);
    }

    /* JADX INFO: renamed from: g */
    private boolean m88543g(Reader reader, ExtensionRegistryLite extensionRegistryLite, ExtensionSchema extensionSchema, FieldSet fieldSet, UnknownFieldSchema unknownFieldSchema, Object obj) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        int uInt32 = 0;
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) != 2) {
                return reader.skipField();
            }
            Object objMo88317b = extensionSchema.mo88317b(extensionRegistryLite, this.f93911a, WireFormat.getTagFieldNumber(tag));
            if (objMo88317b == null) {
                return unknownFieldSchema.m88690m(obj, reader, 0);
            }
            extensionSchema.mo88323h(reader, objMo88317b, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objMo88317b2 = null;
        ByteString bytes = null;
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                uInt32 = reader.readUInt32();
                objMo88317b2 = extensionSchema.mo88317b(extensionRegistryLite, this.f93911a, uInt32);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (objMo88317b2 != null) {
                    extensionSchema.mo88323h(reader, objMo88317b2, extensionRegistryLite, fieldSet);
                } else {
                    bytes = reader.readBytes();
                }
            } else if (!reader.skipField()) {
                break;
            }
        }
        if (reader.getTag() != WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (bytes != null) {
            if (objMo88317b2 != null) {
                extensionSchema.mo88324i(bytes, objMo88317b2, extensionRegistryLite, fieldSet);
            } else {
                unknownFieldSchema.mo88682d(obj, uInt32, bytes);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private void m88544h(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.mo88696s(unknownFieldSchema.mo88685g(obj), writer);
    }

    @Override // com.google.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo88537a(Object obj, Writer writer) {
        Iterator itM88386x = this.f93914d.mo88318c(obj).m88386x();
        while (itM88386x.hasNext()) {
            Map.Entry entry = (Map.Entry) itM88386x.next();
            FieldSet.FieldDescriptorLite fieldDescriptorLite = (FieldSet.FieldDescriptorLite) entry.getKey();
            if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof LazyField.LazyEntry) {
                writer.writeMessageSetItem(fieldDescriptorLite.getNumber(), ((LazyField.LazyEntry) entry).m88425a().toByteString());
            } else {
                writer.writeMessageSetItem(fieldDescriptorLite.getNumber(), entry.getValue());
            }
        }
        m88544h(this.f93912b, obj, writer);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    @Override // com.google.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo88538b(Object obj, byte[] bArr, int i3, int i4, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteNewInstance == UnknownFieldSetLite.getDefaultInstance()) {
            unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
            generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        }
        FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSetEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        GeneratedMessageLite.GeneratedExtension generatedExtension = null;
        while (i3 < i4) {
            int iM88005J = ArrayDecoders.m88005J(bArr, i3, registers);
            int i5 = registers.f93650a;
            if (i5 == WireFormat.MESSAGE_SET_ITEM_TAG) {
                int i6 = 0;
                ByteString byteString = null;
                while (iM88005J < i4) {
                    iM88005J = ArrayDecoders.m88005J(bArr, iM88005J, registers);
                    int i7 = registers.f93650a;
                    int tagFieldNumber = WireFormat.getTagFieldNumber(i7);
                    int tagWireType = WireFormat.getTagWireType(i7);
                    if (tagFieldNumber != 2) {
                        if (tagFieldNumber == 3) {
                            if (generatedExtension != null) {
                                iM88005J = ArrayDecoders.m88029q(Protobuf.m88553a().m88555c(generatedExtension.getMessageDefaultInstance().getClass()), bArr, iM88005J, i4, registers);
                                fieldSetEnsureExtensionsAreMutable.m88371D(generatedExtension.descriptor, registers.f93652c);
                            } else if (tagWireType == 2) {
                                iM88005J = ArrayDecoders.m88015c(bArr, iM88005J, registers);
                                byteString = (ByteString) registers.f93652c;
                            }
                        }
                        if (i7 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                            break;
                        } else {
                            iM88005J = ArrayDecoders.m88012Q(i7, bArr, iM88005J, i4, registers);
                        }
                    } else if (tagWireType == 0) {
                        iM88005J = ArrayDecoders.m88005J(bArr, iM88005J, registers);
                        i6 = registers.f93650a;
                        generatedExtension = (GeneratedMessageLite.GeneratedExtension) this.f93914d.mo88317b(registers.f93653d, this.f93911a, i6);
                    } else {
                        if (i7 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                            break;
                            break;
                        }
                        iM88005J = ArrayDecoders.m88012Q(i7, bArr, iM88005J, i4, registers);
                    }
                }
                if (byteString != null) {
                    unknownFieldSetLiteNewInstance.storeField(WireFormat.makeTag(i6, 2), byteString);
                }
                i3 = iM88005J;
            } else if (WireFormat.getTagWireType(i5) == 2) {
                GeneratedMessageLite.GeneratedExtension generatedExtension2 = (GeneratedMessageLite.GeneratedExtension) this.f93914d.mo88317b(registers.f93653d, this.f93911a, WireFormat.getTagFieldNumber(i5));
                if (generatedExtension2 != null) {
                    i3 = ArrayDecoders.m88029q(Protobuf.m88553a().m88555c(generatedExtension2.getMessageDefaultInstance().getClass()), bArr, iM88005J, i4, registers);
                    fieldSetEnsureExtensionsAreMutable.m88371D(generatedExtension2.descriptor, registers.f93652c);
                } else {
                    i3 = ArrayDecoders.m88003H(i5, bArr, iM88005J, i4, unknownFieldSetLiteNewInstance, registers);
                }
                generatedExtension = generatedExtension2;
            } else {
                i3 = ArrayDecoders.m88012Q(i5, bArr, iM88005J, i4, registers);
            }
        }
        if (i3 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.Schema
    /* JADX INFO: renamed from: c */
    public void mo88539c(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        m88541e(this.f93912b, this.f93914d, obj, reader, extensionRegistryLite);
    }

    @Override // com.google.protobuf.Schema
    public boolean equals(Object obj, Object obj2) {
        if (!this.f93912b.mo88685g(obj).equals(this.f93912b.mo88685g(obj2))) {
            return false;
        }
        if (this.f93913c) {
            return this.f93914d.mo88318c(obj).equals(this.f93914d.mo88318c(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.Schema
    public int getSerializedSize(Object obj) {
        int iM88540d = m88540d(this.f93912b, obj);
        return this.f93913c ? iM88540d + this.f93914d.mo88318c(obj).m88378k() : iM88540d;
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(Object obj) {
        int iHashCode = this.f93912b.mo88685g(obj).hashCode();
        return this.f93913c ? (iHashCode * 53) + this.f93914d.mo88318c(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        return this.f93914d.mo88318c(obj).m88385t();
    }

    @Override // com.google.protobuf.Schema
    public void makeImmutable(Object obj) {
        this.f93912b.mo88688j(obj);
        this.f93914d.mo88321f(obj);
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(Object obj, Object obj2) {
        SchemaUtil.m88590G(this.f93912b, obj, obj2);
        if (this.f93913c) {
            SchemaUtil.m88588E(this.f93914d, obj, obj2);
        }
    }

    @Override // com.google.protobuf.Schema
    public Object newInstance() {
        MessageLite messageLite = this.f93911a;
        return messageLite instanceof GeneratedMessageLite ? ((GeneratedMessageLite) messageLite).newMutableInstance() : messageLite.newBuilderForType().buildPartial();
    }
}
