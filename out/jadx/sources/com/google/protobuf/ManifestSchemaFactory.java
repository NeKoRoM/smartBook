package com.google.protobuf;

/* JADX INFO: loaded from: classes12.dex */
@CheckReturnValue
final class ManifestSchemaFactory implements SchemaFactory {

    /* JADX INFO: renamed from: b */
    private static final MessageInfoFactory f93879b = new MessageInfoFactory() { // from class: com.google.protobuf.ManifestSchemaFactory.1
        @Override // com.google.protobuf.MessageInfoFactory
        public boolean isSupported(Class cls) {
            return false;
        }

        @Override // com.google.protobuf.MessageInfoFactory
        public MessageInfo messageInfoFor(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    };

    /* JADX INFO: renamed from: a */
    private final MessageInfoFactory f93880a;

    /* JADX INFO: renamed from: com.google.protobuf.ManifestSchemaFactory$2 */
    static /* synthetic */ class C124362 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93881a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f93881a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class CompositeMessageInfoFactory implements MessageInfoFactory {

        /* JADX INFO: renamed from: a */
        private MessageInfoFactory[] f93882a;

        CompositeMessageInfoFactory(MessageInfoFactory... messageInfoFactoryArr) {
            this.f93882a = messageInfoFactoryArr;
        }

        @Override // com.google.protobuf.MessageInfoFactory
        public boolean isSupported(Class cls) {
            for (MessageInfoFactory messageInfoFactory : this.f93882a) {
                if (messageInfoFactory.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.MessageInfoFactory
        public MessageInfo messageInfoFor(Class cls) {
            for (MessageInfoFactory messageInfoFactory : this.f93882a) {
                if (messageInfoFactory.isSupported(cls)) {
                    return messageInfoFactory.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public ManifestSchemaFactory() {
        this(m88453b());
    }

    private ManifestSchemaFactory(MessageInfoFactory messageInfoFactory) {
        this.f93880a = (MessageInfoFactory) Internal.checkNotNull(messageInfoFactory, "messageInfoFactory");
    }

    /* JADX INFO: renamed from: a */
    private static boolean m88452a(MessageInfo messageInfo) {
        return C124362.f93881a[messageInfo.getSyntax().ordinal()] != 1;
    }

    /* JADX INFO: renamed from: b */
    private static MessageInfoFactory m88453b() {
        return new CompositeMessageInfoFactory(GeneratedMessageInfoFactory.m88401a(), m88454c());
    }

    /* JADX INFO: renamed from: c */
    private static MessageInfoFactory m88454c() {
        try {
            return (MessageInfoFactory) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f93879b;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Schema m88455d(Class cls, MessageInfo messageInfo) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return m88452a(messageInfo) ? MessageSchema.m88479M(cls, messageInfo, NewInstanceSchemas.m88546b(), ListFieldSchema.m88436b(), SchemaUtil.m88595L(), ExtensionSchemas.m88327b(), MapFieldSchemas.m88459b()) : MessageSchema.m88479M(cls, messageInfo, NewInstanceSchemas.m88546b(), ListFieldSchema.m88436b(), SchemaUtil.m88595L(), null, MapFieldSchemas.m88459b());
        }
        return m88452a(messageInfo) ? MessageSchema.m88479M(cls, messageInfo, NewInstanceSchemas.m88545a(), ListFieldSchema.m88435a(), SchemaUtil.m88594K(), ExtensionSchemas.m88326a(), MapFieldSchemas.m88458a()) : MessageSchema.m88479M(cls, messageInfo, NewInstanceSchemas.m88545a(), ListFieldSchema.m88435a(), SchemaUtil.m88594K(), null, MapFieldSchemas.m88458a());
    }

    @Override // com.google.protobuf.SchemaFactory
    public Schema createSchema(Class cls) {
        SchemaUtil.m88591H(cls);
        MessageInfo messageInfoMessageInfoFor = this.f93880a.messageInfoFor(cls);
        if (messageInfoMessageInfoFor.isMessageSetWireFormat()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? MessageSetSchema.m88542f(SchemaUtil.m88595L(), ExtensionSchemas.m88327b(), messageInfoMessageInfoFor.getDefaultInstance()) : MessageSetSchema.m88542f(SchemaUtil.m88594K(), ExtensionSchemas.m88326a(), messageInfoMessageInfoFor.getDefaultInstance());
        }
        return m88455d(cls, messageInfoMessageInfoFor);
    }
}
