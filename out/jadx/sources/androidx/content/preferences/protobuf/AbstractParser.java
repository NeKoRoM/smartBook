package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.MessageLite;

/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {

    /* JADX INFO: renamed from: a */
    private static final ExtensionRegistryLite f36571a = ExtensionRegistryLite.m29622b();

    /* JADX INFO: renamed from: c */
    private MessageLite m29127c(MessageLite messageLite) throws InvalidProtocolBufferException {
        if (messageLite == null || messageLite.isInitialized()) {
            return messageLite;
        }
        throw m29128d(messageLite).m30060a().m29772j(messageLite);
    }

    /* JADX INFO: renamed from: d */
    private UninitializedMessageException m29128d(MessageLite messageLite) {
        return messageLite instanceof AbstractMessageLite ? ((AbstractMessageLite) messageLite).m29117f() : new UninitializedMessageException(messageLite);
    }

    @Override // androidx.content.preferences.protobuf.Parser
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageLite mo29129b(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return m29127c(m29131f(byteString, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: f */
    public MessageLite m29131f(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo29365w = byteString.mo29365w();
        MessageLite messageLite = (MessageLite) mo29726a(codedInputStreamMo29365w, extensionRegistryLite);
        try {
            codedInputStreamMo29365w.mo29392a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e3) {
            throw e3.m29772j(messageLite);
        }
    }
}
