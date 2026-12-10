package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes8.dex */
class UnknownFieldSetLiteSchema extends UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> {
    UnknownFieldSetLiteSchema() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo30067g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo30068h(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.m30091f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo30069i(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.m30092g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo30071k(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        return unknownFieldSetLite2.equals(UnknownFieldSetLite.m30084e()) ? unknownFieldSetLite : UnknownFieldSetLite.m30087k(unknownFieldSetLite, unknownFieldSetLite2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo30074n() {
        return UnknownFieldSetLite.m30088l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo30075o(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        mo30076p(obj, unknownFieldSetLite);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo30076p(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLite;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo30078r(UnknownFieldSetLite unknownFieldSetLite) {
        unknownFieldSetLite.m30093j();
        return unknownFieldSetLite;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo30079s(UnknownFieldSetLite unknownFieldSetLite, Writer writer) {
        unknownFieldSetLite.m30096o(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo30080t(UnknownFieldSetLite unknownFieldSetLite, Writer writer) {
        unknownFieldSetLite.m30097q(writer);
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: j */
    void mo30070j(Object obj) {
        mo30067g(obj).m30093j();
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: q */
    boolean mo30077q(Reader reader) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo30061a(UnknownFieldSetLite unknownFieldSetLite, int i3, int i4) {
        unknownFieldSetLite.m30095n(WireFormat.m30263c(i3, 5), Integer.valueOf(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo30062b(UnknownFieldSetLite unknownFieldSetLite, int i3, long j3) {
        unknownFieldSetLite.m30095n(WireFormat.m30263c(i3, 1), Long.valueOf(j3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo30063c(UnknownFieldSetLite unknownFieldSetLite, int i3, UnknownFieldSetLite unknownFieldSetLite2) {
        unknownFieldSetLite.m30095n(WireFormat.m30263c(i3, 3), unknownFieldSetLite2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo30064d(UnknownFieldSetLite unknownFieldSetLite, int i3, ByteString byteString) {
        unknownFieldSetLite.m30095n(WireFormat.m30263c(i3, 2), byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo30065e(UnknownFieldSetLite unknownFieldSetLite, int i3, long j3) {
        unknownFieldSetLite.m30095n(WireFormat.m30263c(i3, 0), Long.valueOf(j3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo30066f(Object obj) {
        UnknownFieldSetLite unknownFieldSetLiteMo30067g = mo30067g(obj);
        if (unknownFieldSetLiteMo30067g != UnknownFieldSetLite.m30084e()) {
            return unknownFieldSetLiteMo30067g;
        }
        UnknownFieldSetLite unknownFieldSetLiteM30088l = UnknownFieldSetLite.m30088l();
        mo30076p(obj, unknownFieldSetLiteM30088l);
        return unknownFieldSetLiteM30088l;
    }
}
