package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class TextFormatEscaper {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.TextFormatEscaper$2 */
    /* JADX INFO: loaded from: classes13.dex */
    final class C22362 implements ByteSequence {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ byte[] f37084a;

        @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
        public byte byteAt(int i3) {
            return this.f37084a[i3];
        }

        @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
        public int size() {
            return this.f37084a.length;
        }
    }

    private interface ByteSequence {
        byte byteAt(int i3);

        int size();
    }

    /* JADX INFO: renamed from: a */
    static String m30053a(final ByteString byteString) {
        return m30054b(new ByteSequence() { // from class: androidx.datastore.preferences.protobuf.TextFormatEscaper.1
            @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
            public byte byteAt(int i3) {
                return byteString.mo29358d(i3);
            }

            @Override // androidx.datastore.preferences.protobuf.TextFormatEscaper.ByteSequence
            public int size() {
                return byteString.size();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    static String m30054b(ByteSequence byteSequence) {
        StringBuilder sb = new StringBuilder(byteSequence.size());
        for (int i3 = 0; i3 < byteSequence.size(); i3++) {
            byte bByteAt = byteSequence.byteAt(i3);
            if (bByteAt == 34) {
                sb.append("\\\"");
            } else if (bByteAt == 39) {
                sb.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb.append((char) ((bByteAt & 7) + 48));
                        } else {
                            sb.append((char) bByteAt);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    static String m30055c(String str) {
        return m30053a(ByteString.m29347k(str));
    }
}
