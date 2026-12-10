package com.kursx.smartbook.cards;

import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/server/ServerTranslation;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingActivity$translate$1", m151441f = "WordCreatingActivity.kt", m151442l = {258}, m151443m = "invokeSuspend")
final class WordCreatingActivity$translate$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super ServerTranslation>, Object> {

    /* JADX INFO: renamed from: l */
    int f106510l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCreatingActivity f106511m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f106512n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCreatingActivity$translate$1(WordCreatingActivity wordCreatingActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.f106511m = wordCreatingActivity;
        this.f106512n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCreatingActivity$translate$1(this.f106511m, this.f106512n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((WordCreatingActivity$translate$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106510l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String strM108775H = ViewExtensionsKt.m108775H(this.f106511m.m100673Y0());
            TranslationManager translationManagerM100672X0 = this.f106511m.m100672X0();
            String strM108775H2 = ViewExtensionsKt.m108775H(this.f106511m.m100673Y0());
            Direction direction = new Direction(this.f106511m.m100665N0(), this.f106511m.m100667Q0().m104959v());
            String str = this.f106511m.bookExtra;
            String str2 = this.f106512n;
            TranslationType translationType = StringUtil.f107087a.m101065h(strM108775H) ? TranslationType.Word : TranslationType.Text;
            this.f106510l = 1;
            obj = translationManagerM100672X0.m110144I(strM108775H2, direction, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? null : str, (4 & 16) != 0 ? null : str2, translationType, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
