package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes6.dex */
abstract class UnknownFieldSchema<T, B> {
    UnknownFieldSchema() {
    }

    /* JADX INFO: renamed from: a */
    abstract void mo30061a(Object obj, int i3, int i4);

    /* JADX INFO: renamed from: b */
    abstract void mo30062b(Object obj, int i3, long j3);

    /* JADX INFO: renamed from: c */
    abstract void mo30063c(Object obj, int i3, Object obj2);

    /* JADX INFO: renamed from: d */
    abstract void mo30064d(Object obj, int i3, ByteString byteString);

    /* JADX INFO: renamed from: e */
    abstract void mo30065e(Object obj, int i3, long j3);

    /* JADX INFO: renamed from: f */
    abstract Object mo30066f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo30067g(Object obj);

    /* JADX INFO: renamed from: h */
    abstract int mo30068h(Object obj);

    /* JADX INFO: renamed from: i */
    abstract int mo30069i(Object obj);

    /* JADX INFO: renamed from: j */
    abstract void mo30070j(Object obj);

    /* JADX INFO: renamed from: k */
    abstract Object mo30071k(Object obj, Object obj2);

    /* JADX INFO: renamed from: l */
    final void m30072l(Object obj, Reader reader) {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && m30073m(obj, reader)) {
        }
    }

    /* JADX INFO: renamed from: m */
    final boolean m30073m(Object obj, Reader reader) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        int iM30261a = WireFormat.m30261a(tag);
        int iM30262b = WireFormat.m30262b(tag);
        if (iM30262b == 0) {
            mo30065e(obj, iM30261a, reader.readInt64());
            return true;
        }
        if (iM30262b == 1) {
            mo30062b(obj, iM30261a, reader.readFixed64());
            return true;
        }
        if (iM30262b == 2) {
            mo30064d(obj, iM30261a, reader.readBytes());
            return true;
        }
        if (iM30262b != 3) {
            if (iM30262b == 4) {
                return false;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            mo30061a(obj, iM30261a, reader.readFixed32());
            return true;
        }
        Object objMo30074n = mo30074n();
        int iM30263c = WireFormat.m30263c(iM30261a, 4);
        m30072l(objMo30074n, reader);
        if (iM30263c != reader.getTag()) {
            throw InvalidProtocolBufferException.m29762a();
        }
        mo30063c(obj, iM30261a, mo30078r(objMo30074n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    abstract Object mo30074n();

    /* JADX INFO: renamed from: o */
    abstract void mo30075o(Object obj, Object obj2);

    /* JADX INFO: renamed from: p */
    abstract void mo30076p(Object obj, Object obj2);

    /* JADX INFO: renamed from: q */
    abstract boolean mo30077q(Reader reader);

    /* JADX INFO: renamed from: r */
    abstract Object mo30078r(Object obj);

    /* JADX INFO: renamed from: s */
    abstract void mo30079s(Object obj, Writer writer);

    /* JADX INFO: renamed from: t */
    abstract void mo30080t(Object obj, Writer writer);
}
