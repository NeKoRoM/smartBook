package androidx.profileinstaller;

/* JADX INFO: loaded from: classes5.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: b */
    private final long f46368b;

    FileSectionType(long j3) {
        this.f46368b = j3;
    }

    /* JADX INFO: renamed from: b */
    public long m39466b() {
        return this.f46368b;
    }
}
