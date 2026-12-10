package com.kursx.smartbook.translation;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import androidx.appcompat.widget.AppCompatImageView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationManager$makeTranslatorVisible$2", m151441f = "TranslationManager.kt", m151442l = {}, m151443m = "invokeSuspend")
final class TranslationManager$makeTranslatorVisible$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119981l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AppCompatImageView f119982m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f119983n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TranslationManager f119984o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationManager$makeTranslatorVisible$2(AppCompatImageView appCompatImageView, int i3, TranslationManager translationManager, Continuation continuation) {
        super(2, continuation);
        this.f119982m = appCompatImageView;
        this.f119983n = i3;
        this.f119984o = translationManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslationManager$makeTranslatorVisible$2(this.f119982m, this.f119983n, this.f119984o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslationManager$makeTranslatorVisible$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f119981l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        AppCompatImageView appCompatImageView = this.f119982m;
        if (appCompatImageView != null) {
            Boxing.m151433a(ViewExtensionsKt.m108773F(appCompatImageView, Boxing.m151437e(this.f119983n)));
        }
        if (this.f119983n != com.kursx.smartbook.res.R.drawable.f114231L) {
            AppCompatImageView appCompatImageView2 = this.f119982m;
            if (appCompatImageView2 == null) {
                return null;
            }
            appCompatImageView2.setColorFilter((ColorFilter) null);
            return Unit.f175455a;
        }
        AppCompatImageView appCompatImageView3 = this.f119982m;
        if (appCompatImageView3 == null) {
            return null;
        }
        Colors colors = this.f119984o.colors;
        Context context = this.f119982m.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        appCompatImageView3.setColorFilter(colors.m108899c(context), PorterDuff.Mode.SRC_IN);
        return Unit.f175455a;
    }
}
