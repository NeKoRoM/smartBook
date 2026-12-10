package androidx.work;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"", "className", "Landroidx/work/InputMerger;", "a", "(Ljava/lang/String;)Landroidx/work/InputMerger;", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class InputMergerKt {

    /* JADX INFO: renamed from: a */
    private static final String f48717a;

    static {
        String strM41906i = Logger.m41906i("InputMerger");
        Intrinsics.m151743i(strM41906i, "tagWithPrefix(\"InputMerger\")");
        f48717a = strM41906i;
    }

    /* JADX INFO: renamed from: a */
    public static final InputMerger m41894a(String className) {
        Intrinsics.m151744j(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (InputMerger) objNewInstance;
        } catch (Exception e3) {
            Logger.m41904e().mo41910d(f48717a, "Trouble instantiating " + className, e3);
            return null;
        }
    }
}
