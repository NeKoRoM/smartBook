package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nh */
/* JADX INFO: loaded from: classes6.dex */
public final class C22130nh<T extends ViewGroup> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f155907a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ViewGroup f155908b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final tm0<T> f155909c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rm0<T> f155910d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22069mh<T> f155911e;

    public /* synthetic */ C22130nh(Context context, ViewGroup viewGroup, List list, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        this(context, viewGroup, list, onPreDrawListener, new tm0(list), new rm0(), new C22069mh(onPreDrawListener));
    }

    public C22130nh(@NotNull Context context, @NotNull ViewGroup container, @NotNull List<pm0<T>> designs, @NotNull ViewTreeObserver.OnPreDrawListener preDrawListener, @NotNull tm0<T> layoutDesignProvider, @NotNull rm0<T> layoutDesignCreator, @NotNull C22069mh<T> layoutDesignBinder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(designs, "designs");
        Intrinsics.m151744j(preDrawListener, "preDrawListener");
        Intrinsics.m151744j(layoutDesignProvider, "layoutDesignProvider");
        Intrinsics.m151744j(layoutDesignCreator, "layoutDesignCreator");
        Intrinsics.m151744j(layoutDesignBinder, "layoutDesignBinder");
        this.f155907a = context;
        this.f155908b = container;
        this.f155909c = layoutDesignProvider;
        this.f155910d = layoutDesignCreator;
        this.f155911e = layoutDesignBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m139125a() {
        this.f155911e.m138891a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final boolean m139126a(@Nullable ms1 ms1Var) {
        ViewGroup viewGroupM140389a;
        pm0<V> pm0VarM141132a = this.f155909c.m141132a(this.f155907a);
        if (pm0VarM141132a == 0 || (viewGroupM140389a = this.f155910d.m140389a(this.f155908b, pm0VarM141132a)) == null) {
            return false;
        }
        this.f155911e.m138892a(this.f155908b, viewGroupM140389a, pm0VarM141132a, ms1Var);
        return true;
    }
}
