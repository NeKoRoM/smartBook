package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes10.dex */
public final class ProtoBufUtilKt {
    /* JADX INFO: renamed from: a */
    public static final Object m155394a(GeneratedMessageLite.ExtendableMessage extendableMessage, GeneratedMessageLite.GeneratedExtension extension) {
        Intrinsics.m151744j(extendableMessage, "<this>");
        Intrinsics.m151744j(extension, "extension");
        if (extendableMessage.m155935u(extension)) {
            return extendableMessage.m155932r(extension);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m155395b(GeneratedMessageLite.ExtendableMessage extendableMessage, GeneratedMessageLite.GeneratedExtension extension, int i3) {
        Intrinsics.m151744j(extendableMessage, "<this>");
        Intrinsics.m151744j(extension, "extension");
        if (i3 < extendableMessage.m155934t(extension)) {
            return extendableMessage.m155933s(extension, i3);
        }
        return null;
    }
}
