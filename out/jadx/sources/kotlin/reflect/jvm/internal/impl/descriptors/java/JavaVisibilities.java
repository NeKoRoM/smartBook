package kotlin.reflect.jvm.internal.impl.descriptors.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

/* JADX INFO: loaded from: classes11.dex */
public final class JavaVisibilities {

    /* JADX INFO: renamed from: a */
    public static final JavaVisibilities f177165a = new JavaVisibilities();

    /* JADX INFO: loaded from: classes9.dex */
    public static final class PackageVisibility extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final PackageVisibility f177166c = new PackageVisibility();

        private PackageVisibility() {
            super("package", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: a */
        public Integer mo152845a(Visibility visibility) {
            Intrinsics.m151744j(visibility, "visibility");
            if (this == visibility) {
                return 0;
            }
            return Visibilities.f176806a.m152843b(visibility) ? 1 : -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: b */
        public String mo152844b() {
            return "public/*package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: d */
        public Visibility mo152847d() {
            return Visibilities.Protected.f176815c;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class ProtectedAndPackage extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final ProtectedAndPackage f177167c = new ProtectedAndPackage();

        private ProtectedAndPackage() {
            super("protected_and_package", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: a */
        public Integer mo152845a(Visibility visibility) {
            Intrinsics.m151744j(visibility, "visibility");
            if (Intrinsics.m151739e(this, visibility)) {
                return 0;
            }
            if (visibility == Visibilities.Internal.f176810c) {
                return null;
            }
            return Integer.valueOf(Visibilities.f176806a.m152843b(visibility) ? 1 : -1);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: b */
        public String mo152844b() {
            return "protected/*protected and package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: d */
        public Visibility mo152847d() {
            return Visibilities.Protected.f176815c;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ProtectedStaticVisibility extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final ProtectedStaticVisibility f177168c = new ProtectedStaticVisibility();

        private ProtectedStaticVisibility() {
            super("protected_static", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: b */
        public String mo152844b() {
            return "protected/*protected static*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: d */
        public Visibility mo152847d() {
            return Visibilities.Protected.f176815c;
        }
    }

    private JavaVisibilities() {
    }
}
