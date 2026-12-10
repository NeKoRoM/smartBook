package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface Parser<MessageType> {
    /* JADX INFO: renamed from: a */
    Object mo155720a(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: b */
    Object mo155721b(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: c */
    Object mo155722c(ByteString byteString, ExtensionRegistryLite extensionRegistryLite);

    /* JADX INFO: renamed from: d */
    Object mo154293d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);
}
