package kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: loaded from: classes9.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    /* JADX INFO: loaded from: classes13.dex */
    public interface Builder extends Cloneable, MessageLiteOrBuilder {
        MessageLite build();

        /* JADX INFO: renamed from: j */
        Builder mo154317j(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);
    }

    /* JADX INFO: renamed from: a */
    void mo154287a(CodedOutputStream codedOutputStream);

    Parser getParserForType();

    int getSerializedSize();

    Builder newBuilderForType();

    Builder toBuilder();
}
