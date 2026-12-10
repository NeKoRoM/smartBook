package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
final class b92 extends Lambda implements Function1<AbstractC22526tv.c.a, Unit> {

    /* JADX INFO: renamed from: b */
    public static final b92 f150254b = new b92();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b92$a */
    /* JADX INFO: loaded from: classes2.dex */
    public /* synthetic */ class C21318a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f150255a;

        static {
            int[] iArr = new int[AbstractC22526tv.c.a.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f150255a = iArr;
        }
    }

    b92() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC22526tv.c.a actionType = (AbstractC22526tv.c.a) obj;
        Intrinsics.m151744j(actionType, "actionType");
        int i3 = C21318a.f150255a[actionType.ordinal()];
        return Unit.f175455a;
    }
}
