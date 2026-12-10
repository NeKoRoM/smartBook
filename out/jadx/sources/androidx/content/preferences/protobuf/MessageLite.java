package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes11.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    /* JADX INFO: loaded from: classes12.dex */
    public interface Builder extends MessageLiteOrBuilder, Cloneable {
        MessageLite build();

        MessageLite buildPartial();

        /* JADX INFO: renamed from: g */
        Builder mo29126g(MessageLite messageLite);
    }

    /* JADX INFO: renamed from: a */
    void mo29710a(CodedOutputStream codedOutputStream);

    Parser getParserForType();

    int getSerializedSize();

    Builder newBuilderForType();

    Builder toBuilder();

    ByteString toByteString();
}
