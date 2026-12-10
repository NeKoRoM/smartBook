package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes4.dex */
public interface DeclaredMemberIndex {

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Empty implements DeclaredMemberIndex {

        /* JADX INFO: renamed from: a */
        public static final Empty f177562a = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* JADX INFO: renamed from: a */
        public Set mo153639a() {
            return SetsKt.m151242e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* JADX INFO: renamed from: b */
        public Set mo153640b() {
            return SetsKt.m151242e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* JADX INFO: renamed from: c */
        public JavaField mo153641c(Name name) {
            Intrinsics.m151744j(name, "name");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* JADX INFO: renamed from: d */
        public Set mo153642d() {
            return SetsKt.m151242e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* JADX INFO: renamed from: f */
        public JavaRecordComponent mo153644f(Name name) {
            Intrinsics.m151744j(name, "name");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List mo153643e(Name name) {
            Intrinsics.m151744j(name, "name");
            return CollectionsKt.m151042n();
        }
    }

    /* JADX INFO: renamed from: a */
    Set mo153639a();

    /* JADX INFO: renamed from: b */
    Set mo153640b();

    /* JADX INFO: renamed from: c */
    JavaField mo153641c(Name name);

    /* JADX INFO: renamed from: d */
    Set mo153642d();

    /* JADX INFO: renamed from: e */
    Collection mo153643e(Name name);

    /* JADX INFO: renamed from: f */
    JavaRecordComponent mo153644f(Name name);
}
