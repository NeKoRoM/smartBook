package org.koin.dsl;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.module.Module;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a6\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001b\u0010\u0007\u001a\u0017\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\b\u0010\t*,\u0010\n\"\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00062\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0006¨\u0006\u000b"}, m150671d2 = {"", "createdAtStart", "Lkotlin/Function1;", "Lorg/koin/core/module/Module;", "", "Lorg/koin/dsl/ModuleDeclaration;", "Lkotlin/ExtensionFunctionType;", "moduleDeclaration", "a", "(ZLkotlin/jvm/functions/Function1;)Lorg/koin/core/module/Module;", "ModuleDeclaration", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ModuleDSLKt {
    /* JADX INFO: renamed from: a */
    public static final Module m165202a(boolean z2, Function1 moduleDeclaration) {
        Intrinsics.m151744j(moduleDeclaration, "moduleDeclaration");
        Module module = new Module(z2);
        moduleDeclaration.invoke(module);
        return module;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Module m165203b(boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m165202a(z2, function1);
    }
}
