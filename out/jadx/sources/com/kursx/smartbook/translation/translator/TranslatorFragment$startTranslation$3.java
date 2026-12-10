package com.kursx.smartbook.translation.translator;

import android.content.Context;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import com.kursx.smartbook.translation.picker.TranslationPresenter;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.translator.TranslatorFragment$startTranslation$3", m151441f = "TranslatorFragment.kt", m151442l = {345, 347, 351, 369, 386}, m151443m = "invokeSuspend")
final class TranslatorFragment$startTranslation$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f120867l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f120868m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TranslatorFragment f120869n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f120870o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f120871p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorFragment$startTranslation$3(TranslatorFragment translatorFragment, String str, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f120869n = translatorFragment;
        this.f120870o = str;
        this.f120871p = direction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110764i(TranslatorFragment translatorFragment, String str, Direction direction, BottomTranslatorHolder bottomTranslatorHolder, Translator translator) {
        TranslationPresenter translationPresenterM110751P0 = translatorFragment.m110751P0();
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(translatorFragment);
        Context contextRequireContext = translatorFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        translationPresenterM110751P0.m110541A(lifecycleCoroutineScopeM31350a, contextRequireContext, str, translatorFragment.m110683S0(), bottomTranslatorHolder, translator, false, direction);
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TranslatorFragment$startTranslation$3 translatorFragment$startTranslation$3 = new TranslatorFragment$startTranslation$3(this.f120869n, this.f120870o, this.f120871p, continuation);
        translatorFragment$startTranslation$3.f120868m = obj;
        return translatorFragment$startTranslation$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslatorFragment$startTranslation$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x011d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0122  */
    /* JADX WARN: Code duplicated, block: B:39:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x013f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0175  */
    /* JADX WARN: Code duplicated, block: B:49:0x019a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        CoroutineScope coroutineScope2;
        Object objM110144I;
        ServerTranslation serverTranslation;
        Translator translatorM102627a;
        TranslationPresenter translationPresenterM110751P0;
        Direction direction;
        Translator translator;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f120867l;
        if (i3 != 0) {
            if (i3 == 1 || i3 == 2) {
                coroutineScope = (CoroutineScope) this.f120868m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 == 3) {
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.f120868m;
                    ResultKt.m150695b(obj);
                    coroutineScope2 = coroutineScope3;
                    objM110144I = obj;
                    serverTranslation = (ServerTranslation) objM110144I;
                    this.f120869n.lastTranslation = serverTranslation;
                    ProgressBar progress = this.f120869n.m110680G0().f120216i;
                    Intrinsics.m151743i(progress, "progress");
                    ViewExtensionsKt.m108795p(progress);
                    if (!CoroutineScopeKt.m158415i(coroutineScope2)) {
                        return Unit.f175455a;
                    }
                    if (serverTranslation != null) {
                        translatorM102627a = Translator.INSTANCE.m102627a(serverTranslation.getTranslator());
                        translationPresenterM110751P0 = this.f120869n.m110751P0();
                        direction = this.f120871p;
                        this.f120868m = translatorM102627a;
                        this.f120867l = 4;
                        if (translationPresenterM110751P0.m110543z(serverTranslation, false, direction, this) == objF) {
                            return objF;
                        }
                        translator = translatorM102627a;
                        RecyclerView.Adapter adapter = this.f120869n.m110680G0().f120224q.getAdapter();
                        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter");
                        final String str = this.f120870o;
                        final TranslatorFragment translatorFragment = this.f120869n;
                        final Direction direction2 = this.f120871p;
                        ((BottomTranslatorsAdapter) adapter).m110629o(str, translator, new Function2() { // from class: com.kursx.smartbook.translation.translator.c0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return TranslatorFragment$startTranslation$3.m110764i(translatorFragment, str, direction2, (BottomTranslatorHolder) obj2, (Translator) obj3);
                            }
                        });
                        if (this.f120869n.m110680G0().f120220m.getSelectionEnd() == this.f120870o.length()) {
                            this.f120868m = null;
                            this.f120867l = 5;
                            if (DelayKt.m158438b(1000L, this) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        this.f120869n.mo102079B(R.string.f117894v7);
                    }
                    return Unit.f175455a;
                }
                if (i3 == 4) {
                    translator = (Translator) this.f120868m;
                    ResultKt.m150695b(obj);
                    RecyclerView.Adapter adapter2 = this.f120869n.m110680G0().f120224q.getAdapter();
                    Intrinsics.m151742h(adapter2, "null cannot be cast to non-null type com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter");
                    final String str2 = this.f120870o;
                    final TranslatorFragment translatorFragment2 = this.f120869n;
                    final Direction direction3 = this.f120871p;
                    ((BottomTranslatorsAdapter) adapter2).m110629o(str2, translator, new Function2() { // from class: com.kursx.smartbook.translation.translator.c0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return TranslatorFragment$startTranslation$3.m110764i(translatorFragment2, str2, direction3, (BottomTranslatorHolder) obj2, (Translator) obj3);
                        }
                    });
                    if (this.f120869n.m110680G0().f120220m.getSelectionEnd() == this.f120870o.length() && StringUtil.f107087a.m101065h(this.f120870o) && CollectionsKt.m151126j0(Translator.INSTANCE.m102633g(), translator)) {
                        this.f120868m = null;
                        this.f120867l = 5;
                        if (DelayKt.m158438b(1000L, this) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                }
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f120869n.m110680G0().f120220m.clearFocus();
            Util util = Util.f118038a;
            EditText text = this.f120869n.m110680G0().f120220m;
            Intrinsics.m151743i(text, "text");
            util.m108592g(text);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope4 = (CoroutineScope) this.f120868m;
        List listQ = CollectionsKt.m151045q(TextTranslator.DeepL, TextTranslator.GoogleText, TextTranslator.YandexText);
        Translator.Companion companion = Translator.INSTANCE;
        if (CollectionsKt.m151126j0(CollectionsKt.m151106T0(CollectionsKt.m151106T0(listQ, companion.m102629c()), companion.m102630d()), companion.m102627a(this.f120869n.m110746K0().m108247A()))) {
            this.f120868m = coroutineScope4;
            this.f120867l = 1;
            if (DelayKt.m158438b(1500L, this) == objF) {
                return objF;
            }
        } else {
            this.f120868m = coroutineScope4;
            this.f120867l = 2;
            if (DelayKt.m158438b(750L, this) == objF) {
                return objF;
            }
        }
        coroutineScope = coroutineScope4;
        CoroutineScope coroutineScope5 = coroutineScope;
        this.f120869n.m110720m1("");
        ProgressBar progress2 = this.f120869n.m110680G0().f120216i;
        Intrinsics.m151743i(progress2, "progress");
        ViewExtensionsKt.m108797r(progress2);
        TranslationManager translationManager = (TranslationManager) this.f120869n.m110754U0().get();
        String str3 = this.f120870o;
        Direction direction4 = this.f120871p;
        String strM110681H0 = this.f120869n.m110681H0();
        String strM110688W0 = this.f120869n.m110688W0();
        TranslationType translationType = StringUtil.f107087a.m101065h(this.f120870o) ? TranslationType.Word : TranslationType.Text;
        this.f120868m = coroutineScope5;
        this.f120867l = 3;
        coroutineScope2 = coroutineScope5;
        objM110144I = translationManager.m110144I(str3, direction4, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? null : strM110681H0, (4 & 16) != 0 ? null : strM110688W0, translationType, this);
        if (objM110144I == objF) {
            return objF;
        }
        serverTranslation = (ServerTranslation) objM110144I;
        this.f120869n.lastTranslation = serverTranslation;
        ProgressBar progress3 = this.f120869n.m110680G0().f120216i;
        Intrinsics.m151743i(progress3, "progress");
        ViewExtensionsKt.m108795p(progress3);
        if (!CoroutineScopeKt.m158415i(coroutineScope2)) {
            return Unit.f175455a;
        }
        if (serverTranslation != null) {
            translatorM102627a = Translator.INSTANCE.m102627a(serverTranslation.getTranslator());
            translationPresenterM110751P0 = this.f120869n.m110751P0();
            direction = this.f120871p;
            this.f120868m = translatorM102627a;
            this.f120867l = 4;
            if (translationPresenterM110751P0.m110543z(serverTranslation, false, direction, this) == objF) {
                return objF;
            }
            translator = translatorM102627a;
            RecyclerView.Adapter adapter3 = this.f120869n.m110680G0().f120224q.getAdapter();
            Intrinsics.m151742h(adapter3, "null cannot be cast to non-null type com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter");
            final String str4 = this.f120870o;
            final TranslatorFragment translatorFragment3 = this.f120869n;
            final Direction direction5 = this.f120871p;
            ((BottomTranslatorsAdapter) adapter3).m110629o(str4, translator, new Function2() { // from class: com.kursx.smartbook.translation.translator.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TranslatorFragment$startTranslation$3.m110764i(translatorFragment3, str4, direction5, (BottomTranslatorHolder) obj2, (Translator) obj3);
                }
            });
            if (this.f120869n.m110680G0().f120220m.getSelectionEnd() == this.f120870o.length()) {
                this.f120868m = null;
                this.f120867l = 5;
                if (DelayKt.m158438b(1000L, this) == objF) {
                    return objF;
                }
                this.f120869n.m110680G0().f120220m.clearFocus();
                Util util2 = Util.f118038a;
                EditText text2 = this.f120869n.m110680G0().f120220m;
                Intrinsics.m151743i(text2, "text");
                util2.m108592g(text2);
            }
        } else {
            this.f120869n.mo102079B(R.string.f117894v7);
        }
        return Unit.f175455a;
    }
}
