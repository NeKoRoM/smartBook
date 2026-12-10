package org.apache.commons.lang3.arch;

/* JADX INFO: loaded from: classes.dex */
public class Processor {

    /* JADX INFO: renamed from: a */
    private final Arch f185512a;

    /* JADX INFO: renamed from: b */
    private final Type f185513b;

    /* JADX INFO: loaded from: classes8.dex */
    public enum Arch {
        BIT_32("32-bit"),
        BIT_64("64-bit"),
        UNKNOWN("Unknown");


        /* JADX INFO: renamed from: b */
        private final String f185518b;

        Arch(String str) {
            this.f185518b = str;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public enum Type {
        X86,
        IA_64,
        PPC,
        UNKNOWN
    }

    public Processor(Arch arch, Type type) {
        this.f185512a = arch;
        this.f185513b = type;
    }
}
