package com.google.firebase.encoders.proto;

/* JADX INFO: loaded from: classes10.dex */
public final class AtProtobuf {

    /* JADX INFO: renamed from: a */
    private int f90939a;

    /* JADX INFO: renamed from: b */
    private Protobuf.IntEncoding f90940b = Protobuf.IntEncoding.DEFAULT;

    /* JADX INFO: loaded from: classes.dex */
    private static final class ProtobufImpl implements Protobuf {

        /* JADX INFO: renamed from: y */
        private final int f90941y;

        /* JADX INFO: renamed from: z */
        private final Protobuf.IntEncoding f90942z;

        ProtobufImpl(int i3, Protobuf.IntEncoding intEncoding) {
            this.f90941y = i3;
            this.f90942z = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            return this.f90941y == protobuf.tag() && this.f90942z.equals(protobuf.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f90941y) + (this.f90942z.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f90942z;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.f90941y;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f90941y + "intEncoding=" + this.f90942z + ')';
        }
    }

    /* JADX INFO: renamed from: b */
    public static AtProtobuf m84994b() {
        return new AtProtobuf();
    }

    /* JADX INFO: renamed from: a */
    public Protobuf m84995a() {
        return new ProtobufImpl(this.f90939a, this.f90940b);
    }

    /* JADX INFO: renamed from: c */
    public AtProtobuf m84996c(int i3) {
        this.f90939a = i3;
        return this;
    }
}
