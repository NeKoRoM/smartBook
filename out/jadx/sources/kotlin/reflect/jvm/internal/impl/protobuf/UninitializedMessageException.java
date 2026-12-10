package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: b */
    private final List f178995b;

    public UninitializedMessageException(MessageLite messageLite) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f178995b = null;
    }

    /* JADX INFO: renamed from: a */
    public InvalidProtocolBufferException m156017a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
