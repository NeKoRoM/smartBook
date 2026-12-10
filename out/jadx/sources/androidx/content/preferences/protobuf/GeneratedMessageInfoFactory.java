package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
class GeneratedMessageInfoFactory implements MessageInfoFactory {

    /* JADX INFO: renamed from: a */
    private static final GeneratedMessageInfoFactory f36870a = new GeneratedMessageInfoFactory();

    private GeneratedMessageInfoFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static GeneratedMessageInfoFactory m29698a() {
        return f36870a;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfoFactory
    public boolean isSupported(Class cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.content.preferences.protobuf.MessageInfoFactory
    public MessageInfo messageInfoFor(Class cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (MessageInfo) GeneratedMessageLite.m29702q(cls.asSubclass(GeneratedMessageLite.class)).m29711j();
        } catch (Exception e3) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e3);
        }
    }
}
