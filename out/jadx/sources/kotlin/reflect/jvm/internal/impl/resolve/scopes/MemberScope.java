package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes14.dex */
public interface MemberScope extends ResolutionScope {

    /* JADX INFO: renamed from: a */
    public static final Companion f179346a = Companion.f179347a;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f179347a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final Function1 f179348b = new Function1<Name, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope$Companion$ALL_NAME_FILTER$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Name it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.TRUE;
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Function1 m156708a() {
            return f179348b;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class DefaultImpls {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Empty extends MemberScopeImpl {

        /* JADX INFO: renamed from: b */
        public static final Empty f179350b = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        /* JADX INFO: renamed from: a */
        public Set mo152942a() {
            return SetsKt.m151242e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        /* JADX INFO: renamed from: d */
        public Set mo152945d() {
            return SetsKt.m151242e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        /* JADX INFO: renamed from: e */
        public Set mo152946e() {
            return SetsKt.m151242e();
        }
    }

    /* JADX INFO: renamed from: a */
    Set mo152942a();

    /* JADX INFO: renamed from: b */
    Collection mo152943b(Name name, LookupLocation lookupLocation);

    /* JADX INFO: renamed from: c */
    Collection mo152944c(Name name, LookupLocation lookupLocation);

    /* JADX INFO: renamed from: d */
    Set mo152945d();

    /* JADX INFO: renamed from: e */
    Set mo152946e();
}
