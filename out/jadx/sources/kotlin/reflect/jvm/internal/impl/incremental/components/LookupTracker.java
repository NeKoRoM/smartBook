package kotlin.reflect.jvm.internal.impl.incremental.components;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public interface LookupTracker {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DO_NOTHING implements LookupTracker {

        /* JADX INFO: renamed from: a */
        public static final DO_NOTHING f177248a = new DO_NOTHING();

        private DO_NOTHING() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        /* JADX INFO: renamed from: a */
        public boolean mo153314a() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        /* JADX INFO: renamed from: b */
        public void mo153315b(String filePath, Position position, String scopeFqName, ScopeKind scopeKind, String name) {
            Intrinsics.m151744j(filePath, "filePath");
            Intrinsics.m151744j(position, "position");
            Intrinsics.m151744j(scopeFqName, "scopeFqName");
            Intrinsics.m151744j(scopeKind, "scopeKind");
            Intrinsics.m151744j(name, "name");
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo153314a();

    /* JADX INFO: renamed from: b */
    void mo153315b(String str, Position position, String str2, ScopeKind scopeKind, String str3);
}
