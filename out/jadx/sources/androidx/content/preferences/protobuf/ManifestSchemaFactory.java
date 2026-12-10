package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes10.dex */
final class ManifestSchemaFactory implements SchemaFactory {

    /* JADX INFO: renamed from: b */
    private static final MessageInfoFactory f36957b = new MessageInfoFactory() { // from class: androidx.datastore.preferences.protobuf.ManifestSchemaFactory.1
        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public boolean isSupported(Class cls) {
            return false;
        }

        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public MessageInfo messageInfoFor(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    };

    /* JADX INFO: renamed from: a */
    private final MessageInfoFactory f36958a;

    private static class CompositeMessageInfoFactory implements MessageInfoFactory {

        /* JADX INFO: renamed from: a */
        private MessageInfoFactory[] f36959a;

        CompositeMessageInfoFactory(MessageInfoFactory... messageInfoFactoryArr) {
            this.f36959a = messageInfoFactoryArr;
        }

        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public boolean isSupported(Class cls) {
            for (MessageInfoFactory messageInfoFactory : this.f36959a) {
                if (messageInfoFactory.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.content.preferences.protobuf.MessageInfoFactory
        public MessageInfo messageInfoFor(Class cls) {
            for (MessageInfoFactory messageInfoFactory : this.f36959a) {
                if (messageInfoFactory.isSupported(cls)) {
                    return messageInfoFactory.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public ManifestSchemaFactory() {
        this(m29830a());
    }

    private ManifestSchemaFactory(MessageInfoFactory messageInfoFactory) {
        this.f36958a = (MessageInfoFactory) Internal.m29748b(messageInfoFactory, "messageInfoFactory");
    }

    /* JADX INFO: renamed from: a */
    private static MessageInfoFactory m29830a() {
        return new CompositeMessageInfoFactory(GeneratedMessageInfoFactory.m29698a(), m29831b());
    }

    /* JADX INFO: renamed from: b */
    private static MessageInfoFactory m29831b() {
        try {
            return (MessageInfoFactory) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f36957b;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m29832c(MessageInfo messageInfo) {
        return messageInfo.getSyntax() == ProtoSyntax.PROTO2;
    }

    /* JADX INFO: renamed from: d */
    private static Schema m29833d(Class cls, MessageInfo messageInfo) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return m29832c(messageInfo) ? MessageSchema.m29866G(cls, messageInfo, NewInstanceSchemas.m29929b(), ListFieldSchema.m29813b(), SchemaUtil.m29972M(), ExtensionSchemas.m29636b(), MapFieldSchemas.m29853b()) : MessageSchema.m29866G(cls, messageInfo, NewInstanceSchemas.m29929b(), ListFieldSchema.m29813b(), SchemaUtil.m29972M(), null, MapFieldSchemas.m29853b());
        }
        return m29832c(messageInfo) ? MessageSchema.m29866G(cls, messageInfo, NewInstanceSchemas.m29928a(), ListFieldSchema.m29812a(), SchemaUtil.m29967H(), ExtensionSchemas.m29635a(), MapFieldSchemas.m29852a()) : MessageSchema.m29866G(cls, messageInfo, NewInstanceSchemas.m29928a(), ListFieldSchema.m29812a(), SchemaUtil.m29968I(), null, MapFieldSchemas.m29852a());
    }

    @Override // androidx.content.preferences.protobuf.SchemaFactory
    public Schema createSchema(Class cls) {
        SchemaUtil.m29969J(cls);
        MessageInfo messageInfoMessageInfoFor = this.f36958a.messageInfoFor(cls);
        if (messageInfoMessageInfoFor.isMessageSetWireFormat()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? MessageSetSchema.m29923e(SchemaUtil.m29972M(), ExtensionSchemas.m29636b(), messageInfoMessageInfoFor.getDefaultInstance()) : MessageSetSchema.m29923e(SchemaUtil.m29967H(), ExtensionSchemas.m29635a(), messageInfoMessageInfoFor.getDefaultInstance());
        }
        return m29833d(cls, messageInfoMessageInfoFor);
    }
}
