package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {

    /* JADX INFO: renamed from: a */
    private static final ExtensionRegistryLite f178880a = ExtensionRegistryLite.m155883c();

    /* JADX INFO: renamed from: e */
    private MessageLite m155718e(MessageLite messageLite) throws InvalidProtocolBufferException {
        if (messageLite == null || messageLite.isInitialized()) {
            return messageLite;
        }
        throw m155719f(messageLite).m156017a().m155958j(messageLite);
    }

    /* JADX INFO: renamed from: f */
    private UninitializedMessageException m155719f(MessageLite messageLite) {
        return messageLite instanceof AbstractMessageLite ? ((AbstractMessageLite) messageLite).m155715b() : new UninitializedMessageException(messageLite);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageLite mo155720a(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return m155718e(m155726j(inputStream, extensionRegistryLite));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageLite mo155721b(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return m155718e(m155727k(inputStream, extensionRegistryLite));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageLite mo155722c(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return m155718e(m155728l(byteString, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: j */
    public MessageLite m155726j(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            int i3 = inputStream.read();
            if (i3 == -1) {
                return null;
            }
            return m155727k(new AbstractMessageLite.Builder.LimitedInputStream(inputStream, CodedInputStream.m155759B(i3, inputStream)), extensionRegistryLite);
        } catch (IOException e3) {
            throw new InvalidProtocolBufferException(e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: k */
    public MessageLite m155727k(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamM155767g = CodedInputStream.m155767g(inputStream);
        MessageLite messageLite = (MessageLite) mo154293d(codedInputStreamM155767g, extensionRegistryLite);
        try {
            codedInputStreamM155767g.m155785a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e3) {
            throw e3.m155958j(messageLite);
        }
    }

    /* JADX INFO: renamed from: l */
    public MessageLite m155728l(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo155746o = byteString.mo155746o();
        MessageLite messageLite = (MessageLite) mo154293d(codedInputStreamMo155746o, extensionRegistryLite);
        try {
            codedInputStreamMo155746o.m155785a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e3) {
            throw e3.m155958j(messageLite);
        }
    }
}
