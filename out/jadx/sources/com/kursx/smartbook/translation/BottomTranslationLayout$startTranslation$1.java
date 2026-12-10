package com.kursx.smartbook.translation;

import androidx.fragment.app.FragmentContainerView;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.BottomTranslationLayout$startTranslation$1", m151441f = "BottomTranslationLayout.kt", m151442l = {381, 397, 406}, m151443m = "invokeSuspend")
final class BottomTranslationLayout$startTranslation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f119690l;

    /* JADX INFO: renamed from: m */
    int f119691m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BottomTranslationLayout f119692n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f119693o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f119694p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BottomTranslatorHolder f119695q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Translator f119696r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomTranslationLayout$startTranslation$1(BottomTranslationLayout bottomTranslationLayout, String str, String str2, BottomTranslatorHolder bottomTranslatorHolder, Translator translator, Continuation continuation) {
        super(2, continuation);
        this.f119692n = bottomTranslationLayout;
        this.f119693o = str;
        this.f119694p = str2;
        this.f119695q = bottomTranslatorHolder;
        this.f119696r = translator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BottomTranslationLayout$startTranslation$1(this.f119692n, this.f119693o, this.f119694p, this.f119695q, this.f119696r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BottomTranslationLayout$startTranslation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:49:0x011c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object objM110116N;
        String str;
        ServerTranslation serverTranslation;
        BottomTranslationLayout bottomTranslationLayout;
        String str2;
        String str3;
        BottomTranslatorHolder bottomTranslatorHolder;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119691m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                ResultKt.m150695b(obj);
                objM110116N = obj;
                serverTranslation = (ServerTranslation) objM110116N;
                if (serverTranslation != null) {
                    bottomTranslationLayout = this.f119692n;
                    str2 = this.f119693o;
                    str3 = this.f119694p;
                    this.f119690l = serverTranslation;
                    this.f119691m = 3;
                    if (bottomTranslationLayout.m110027S(str2, str3, serverTranslation, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                serverTranslation = (ServerTranslation) this.f119690l;
                ResultKt.m150695b(obj);
            }
            bottomTranslatorHolder = this.f119695q;
            if (bottomTranslatorHolder != null) {
                bottomTranslatorHolder.m110612h(serverTranslation == null);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BottomTranslationLayout bottomTranslationLayout2 = this.f119692n;
        String str4 = this.f119693o;
        String str5 = this.f119694p;
        this.f119691m = 1;
        if (bottomTranslationLayout2.m109996Q(str4, str5, this) == objF) {
            return objF;
        }
        ((FragmentContainerView) this.f119692n.getActivity().findViewById(R.id.f119752F0)).removeAllViews();
        BottomTranslatorHolder bottomTranslatorHolder2 = this.f119695q;
        if (bottomTranslatorHolder2 != null) {
            bottomTranslatorHolder2.m110611g();
        }
        if (!CollectionsKt.m151126j0(Translator.INSTANCE.m102629c(), this.f119696r) || (str = this.f119694p) == null || str.length() == 0) {
            obj2 = this.f119696r;
        } else {
            Translator translator = this.f119696r;
            if (translator == TextTranslator.ChatGpt) {
                obj2 = WordTranslator.ChatGpt;
            } else if (translator == TextTranslator.Gemini) {
                obj2 = WordTranslator.Gemini;
            } else {
                if (translator != TextTranslator.Claude) {
                    throw new IllegalArgumentException("ai translator " + this.f119696r + " error");
                }
                obj2 = WordTranslator.Claude;
            }
        }
        TranslationManager translationManager = this.f119692n.getTranslationManager();
        List listE = CollectionsKt.m151033e(obj2);
        String str6 = this.f119693o;
        Direction direction = new Direction(this.f119692n.getModel().getSourceLanguage(), this.f119692n.getPrefs().m104959v());
        String str7 = this.f119694p;
        String strM101713r = this.f119692n.getModel().getBookEntity().m101713r();
        TranslationType translationType = obj2 instanceof WordTranslator ? TranslationType.Word : TranslationType.Text;
        this.f119691m = 2;
        objM110116N = TranslationManager.m110116N(translationManager, listE, str6, direction, str7, strM101713r, translationType, false, null, this, PsExtractor.AUDIO_STREAM, null);
        if (objM110116N == objF) {
            return objF;
        }
        serverTranslation = (ServerTranslation) objM110116N;
        if (serverTranslation != null) {
            bottomTranslationLayout = this.f119692n;
            str2 = this.f119693o;
            str3 = this.f119694p;
            this.f119690l = serverTranslation;
            this.f119691m = 3;
            if (bottomTranslationLayout.m110027S(str2, str3, serverTranslation, this) == objF) {
                return objF;
            }
        }
        bottomTranslatorHolder = this.f119695q;
        if (bottomTranslatorHolder != null) {
            bottomTranslatorHolder.m110612h(serverTranslation == null);
        }
        return Unit.f175455a;
    }
}
