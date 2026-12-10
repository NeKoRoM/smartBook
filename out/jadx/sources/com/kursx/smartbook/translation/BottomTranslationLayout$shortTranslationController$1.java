package com.kursx.smartbook.translation;

import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class BottomTranslationLayout$shortTranslationController$1 extends FunctionReferenceImpl implements Function4<Translator, String, String, BottomTranslatorHolder, Unit> {
    BottomTranslationLayout$shortTranslationController$1(Object obj) {
        super(4, obj, BottomTranslationLayout.class, "startTranslation", "startTranslation(Lcom/kursx/smartbook/entities/Translator;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m110036M(Translator p2, String p3, String str, BottomTranslatorHolder bottomTranslatorHolder) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        ((BottomTranslationLayout) this.receiver).m110028U(p2, p3, str, bottomTranslatorHolder);
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        m110036M((Translator) obj, (String) obj2, (String) obj3, (BottomTranslatorHolder) obj4);
        return Unit.f175455a;
    }
}
