package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes5.dex */
final class StructuralMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a */
    private final ProtoSyntax f37071a;

    /* JADX INFO: renamed from: b */
    private final boolean f37072b;

    /* JADX INFO: renamed from: c */
    private final int[] f37073c;

    /* JADX INFO: renamed from: d */
    private final FieldInfo[] f37074d;

    /* JADX INFO: renamed from: e */
    private final MessageLite f37075e;

    public static final class Builder {
    }

    /* JADX INFO: renamed from: a */
    public int[] m30049a() {
        return this.f37073c;
    }

    /* JADX INFO: renamed from: b */
    public FieldInfo[] m30050b() {
        return this.f37074d;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f37075e;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        return this.f37071a;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.f37072b;
    }
}
