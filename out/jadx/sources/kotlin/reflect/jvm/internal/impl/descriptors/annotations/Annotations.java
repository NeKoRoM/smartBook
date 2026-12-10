package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes8.dex */
public interface Annotations extends Iterable<AnnotationDescriptor>, KMappedMarker {

    /* JADX INFO: renamed from: A8 */
    public static final Companion f176841A8 = Companion.f176842a;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f176842a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final Annotations f176843b = new Annotations() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations$Companion$EMPTY$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
            /* JADX INFO: renamed from: X1 */
            public boolean mo152859X1(FqName fqName) {
                return Annotations.DefaultImpls.m152865b(this, fqName);
            }

            /* JADX INFO: renamed from: a */
            public Void m152863a(FqName fqName) {
                Intrinsics.m151744j(fqName, "fqName");
                return null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
            /* JADX INFO: renamed from: c */
            public /* bridge */ /* synthetic */ AnnotationDescriptor mo152860c(FqName fqName) {
                return (AnnotationDescriptor) m152863a(fqName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<AnnotationDescriptor> iterator() {
                return CollectionsKt.m151042n().iterator();
            }

            public String toString() {
                return "EMPTY";
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Annotations m152861a(List annotations) {
            Intrinsics.m151744j(annotations, "annotations");
            return annotations.isEmpty() ? f176843b : new AnnotationsImpl(annotations);
        }

        /* JADX INFO: renamed from: b */
        public final Annotations m152862b() {
            return f176843b;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static AnnotationDescriptor m152864a(Annotations annotations, FqName fqName) {
            AnnotationDescriptor next;
            Intrinsics.m151744j(fqName, "fqName");
            Iterator<AnnotationDescriptor> it = annotations.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m151739e(next.mo152850d(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m152865b(Annotations annotations, FqName fqName) {
            Intrinsics.m151744j(fqName, "fqName");
            return annotations.mo152860c(fqName) != null;
        }
    }

    /* JADX INFO: renamed from: X1 */
    boolean mo152859X1(FqName fqName);

    /* JADX INFO: renamed from: c */
    AnnotationDescriptor mo152860c(FqName fqName);

    boolean isEmpty();
}
