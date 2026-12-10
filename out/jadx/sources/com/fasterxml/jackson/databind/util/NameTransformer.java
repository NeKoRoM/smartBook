package com.fasterxml.jackson.databind.util;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NameTransformer {

    /* JADX INFO: renamed from: b */
    public static final NameTransformer f71550b = new NopTransformer();

    /* JADX INFO: loaded from: classes9.dex */
    public static class Chained extends NameTransformer implements Serializable {

        /* JADX INFO: renamed from: c */
        protected final NameTransformer f71555c;

        /* JADX INFO: renamed from: d */
        protected final NameTransformer f71556d;

        public Chained(NameTransformer nameTransformer, NameTransformer nameTransformer2) {
            this.f71555c = nameTransformer;
            this.f71556d = nameTransformer2;
        }

        @Override // com.fasterxml.jackson.databind.util.NameTransformer
        /* JADX INFO: renamed from: c */
        public String mo65605c(String str) {
            return this.f71555c.mo65605c(this.f71556d.mo65605c(str));
        }

        public String toString() {
            return "[ChainedTransformer(" + this.f71555c + ", " + this.f71556d + ")]";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    protected static final class NopTransformer extends NameTransformer implements Serializable {
        protected NopTransformer() {
        }

        @Override // com.fasterxml.jackson.databind.util.NameTransformer
        /* JADX INFO: renamed from: c */
        public String mo65605c(String str) {
            return str;
        }
    }

    protected NameTransformer() {
    }

    /* JADX INFO: renamed from: a */
    public static NameTransformer m65603a(NameTransformer nameTransformer, NameTransformer nameTransformer2) {
        return new Chained(nameTransformer, nameTransformer2);
    }

    /* JADX INFO: renamed from: b */
    public static NameTransformer m65604b(final String str, final String str2) {
        boolean z2 = false;
        boolean z3 = (str == null || str.isEmpty()) ? false : true;
        if (str2 != null && !str2.isEmpty()) {
            z2 = true;
        }
        if (z3) {
            return z2 ? new NameTransformer() { // from class: com.fasterxml.jackson.databind.util.NameTransformer.1
                @Override // com.fasterxml.jackson.databind.util.NameTransformer
                /* JADX INFO: renamed from: c */
                public String mo65605c(String str3) {
                    return str + str3 + str2;
                }

                public String toString() {
                    return "[PreAndSuffixTransformer('" + str + "','" + str2 + "')]";
                }
            } : new NameTransformer() { // from class: com.fasterxml.jackson.databind.util.NameTransformer.2
                @Override // com.fasterxml.jackson.databind.util.NameTransformer
                /* JADX INFO: renamed from: c */
                public String mo65605c(String str3) {
                    return str + str3;
                }

                public String toString() {
                    return "[PrefixTransformer('" + str + "')]";
                }
            };
        }
        return z2 ? new NameTransformer() { // from class: com.fasterxml.jackson.databind.util.NameTransformer.3
            @Override // com.fasterxml.jackson.databind.util.NameTransformer
            /* JADX INFO: renamed from: c */
            public String mo65605c(String str3) {
                return str3 + str2;
            }

            public String toString() {
                return "[SuffixTransformer('" + str2 + "')]";
            }
        } : f71550b;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo65605c(String str);
}
