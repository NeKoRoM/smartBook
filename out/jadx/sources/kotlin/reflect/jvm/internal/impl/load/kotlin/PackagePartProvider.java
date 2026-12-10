package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public interface PackagePartProvider {

    public static final class Empty implements PackagePartProvider {

        /* JADX INFO: renamed from: a */
        public static final Empty f177931a = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider
        /* JADX INFO: renamed from: a */
        public List mo154205a(String packageFqName) {
            Intrinsics.m151744j(packageFqName, "packageFqName");
            return CollectionsKt.m151042n();
        }
    }

    /* JADX INFO: renamed from: a */
    List mo154205a(String str);
}
