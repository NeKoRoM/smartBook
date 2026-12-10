package androidx.content.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: b */
    private final List f37089b;

    public UninitializedMessageException(MessageLite messageLite) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f37089b = null;
    }

    /* JADX INFO: renamed from: a */
    public InvalidProtocolBufferException m30060a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
