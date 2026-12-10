package androidx.work;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/work/NoOpInputMergerFactory;", "Landroidx/work/InputMergerFactory;", "<init>", "()V", "", "className", "", "c", "(Ljava/lang/String;)Ljava/lang/Void;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NoOpInputMergerFactory extends InputMergerFactory {

    /* JADX INFO: renamed from: a */
    public static final NoOpInputMergerFactory f48737a = new NoOpInputMergerFactory();

    private NoOpInputMergerFactory() {
    }

    @Override // androidx.work.InputMergerFactory
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InputMerger mo41892a(String str) {
        return (InputMerger) m41917c(str);
    }

    /* JADX INFO: renamed from: c */
    public Void m41917c(String className) {
        Intrinsics.m151744j(className, "className");
        return null;
    }
}
