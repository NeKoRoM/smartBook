package com.kursx.smartbook.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.BottomTranslationLayout$translate$1", m151441f = "BottomTranslationLayout.kt", m151442l = {472, 473, 485}, m151443m = "invokeSuspend")
final class BottomTranslationLayout$translate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119697l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BottomTranslationLayout f119698m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f119699n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f119700o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f119701p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ boolean f119702q;

    /* JADX INFO: renamed from: com.kursx.smartbook.translation.BottomTranslationLayout$translate$1$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.translation.BottomTranslationLayout$translate$1$1", m151441f = "BottomTranslationLayout.kt", m151442l = {487, 496}, m151443m = "invokeSuspend")
    static final class C159001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f119703l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ ServerTranslation f119704m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ BottomTranslationLayout f119705n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ String f119706o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ String f119707p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C159001(ServerTranslation serverTranslation, BottomTranslationLayout bottomTranslationLayout, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f119704m = serverTranslation;
            this.f119705n = bottomTranslationLayout;
            this.f119706o = str;
            this.f119707p = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C159001(this.f119704m, this.f119705n, this.f119706o, this.f119707p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C159001) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f119703l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ServerTranslation serverTranslation = this.f119704m;
                if (serverTranslation == null) {
                    BottomTranslationLayout bottomTranslationLayout = this.f119705n;
                    String str = this.f119706o;
                    String str2 = this.f119707p;
                    String str3 = this.f119706o;
                    String string = this.f119705n.getActivity().getString(com.kursx.smartbook.shared.R.string.f117894v7);
                    Intrinsics.m151743i(string, "getString(...)");
                    ServerTranslation serverTranslation2 = new ServerTranslation(str3, string);
                    this.f119703l = 1;
                    if (bottomTranslationLayout.m110027S(str, str2, serverTranslation2, this) == objF) {
                        return objF;
                    }
                } else {
                    BottomTranslationLayout bottomTranslationLayout2 = this.f119705n;
                    String str4 = this.f119706o;
                    String str5 = this.f119707p;
                    this.f119703l = 2;
                    if (bottomTranslationLayout2.m110027S(str4, str5, serverTranslation, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomTranslationLayout$translate$1(BottomTranslationLayout bottomTranslationLayout, String str, String str2, Direction direction, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f119698m = bottomTranslationLayout;
        this.f119699n = str;
        this.f119700o = str2;
        this.f119701p = direction;
        this.f119702q = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BottomTranslationLayout$translate$1(this.f119698m, this.f119699n, this.f119700o, this.f119701p, this.f119702q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BottomTranslationLayout$translate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008d A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MainCoroutineDispatcher mainCoroutineDispatcherM158455c;
        C159001 c159001;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119697l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                ResultKt.m150695b(obj);
                ServerTranslation serverTranslation = (ServerTranslation) obj;
                mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                c159001 = new C159001(serverTranslation, this.f119698m, this.f119699n, this.f119700o, null);
                this.f119697l = 3;
                if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c159001, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BottomTranslationLayout bottomTranslationLayout = this.f119698m;
        String str = this.f119699n;
        String str2 = this.f119700o;
        this.f119697l = 1;
        if (bottomTranslationLayout.m109996Q(str, str2, this) == objF) {
            return objF;
        }
        TranslationManager translationManager = this.f119698m.getTranslationManager();
        String str3 = this.f119699n;
        Direction direction = this.f119701p;
        AppCompatImageView translator = this.f119698m.getShortTranslationController().getTranslator();
        String strM101713r = this.f119698m.getModel().getBookEntity().m101713r();
        String str4 = this.f119700o;
        TranslationType translationType = this.f119702q ? TranslationType.Word : TranslationType.Text;
        this.f119697l = 2;
        obj = translationManager.m110144I(str3, direction, translator, strM101713r, str4, translationType, this);
        if (obj == objF) {
            return objF;
        }
        ServerTranslation serverTranslation2 = (ServerTranslation) obj;
        mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
        c159001 = new C159001(serverTranslation2, this.f119698m, this.f119699n, this.f119700o, null);
        this.f119697l = 3;
        if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c159001, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
