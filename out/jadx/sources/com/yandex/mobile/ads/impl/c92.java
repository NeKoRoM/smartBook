package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
final class c92 extends Lambda implements Function2<AbstractC22526tv.h.a, Boolean, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ h92 f150840b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c92$a */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C21396a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f150841a;

        static {
            int[] iArr = new int[AbstractC22526tv.h.a.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f150841a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c92(h92 h92Var) {
        super(2);
        this.f150840b = h92Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AbstractC22526tv.h.a switchType = (AbstractC22526tv.h.a) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.m151744j(switchType, "switchType");
        if (C21396a.f150841a[switchType.ordinal()] == 1) {
            this.f150840b.f153117a.invoke(new InterfaceC22211ov.e(zBooleanValue));
        }
        return Unit.f175455a;
    }
}
