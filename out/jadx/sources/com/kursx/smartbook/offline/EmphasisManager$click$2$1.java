package com.kursx.smartbook.offline;

import com.kursx.smartbook.p211db.repository.EmphasisRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "callback", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager$click$2$1", m151441f = "EmphasisManager.kt", m151442l = {79}, m151443m = "invokeSuspend")
final class EmphasisManager$click$2$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111528l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f111529m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisManager f111530n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookEntity f111531o;

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.EmphasisManager$click$2$1$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m150671d2 = {"<anonymous>", "", "percent", "", "line", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager$click$2$1$1", m151441f = "EmphasisManager.kt", m151442l = {80}, m151443m = "invokeSuspend")
    static final class C149881 extends SuspendLambda implements Function3<Integer, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111532l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ int f111533m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f111534n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ EmphasisManager f111535o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Function1 f111536p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149881(EmphasisManager emphasisManager, Function1 function1, Continuation continuation) {
            super(3, continuation);
            this.f111535o = emphasisManager;
            this.f111536p = function1;
        }

        /* JADX INFO: renamed from: g */
        public final Object m104223g(int i3, String str, Continuation continuation) {
            C149881 c149881 = new C149881(this.f111535o, this.f111536p, continuation);
            c149881.f111533m = i3;
            c149881.f111534n = str;
            return c149881.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m104223g(((Number) obj).intValue(), (String) obj2, (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i3;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = this.f111532l;
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                int i5 = this.f111533m;
                String str = (String) this.f111534n;
                EmphasisRepository emphasisRepository = this.f111535o.emphasisRepository;
                String strM108766e = StringExtensionsKt.m108766e(str);
                this.f111533m = i5;
                this.f111532l = 1;
                if (emphasisRepository.m101581b(strM108766e, this) == objF) {
                    return objF;
                }
                i3 = i5;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.f111533m;
                ResultKt.m150695b(obj);
            }
            this.f111536p.invoke(Boxing.m151437e(i3));
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisManager$click$2$1(EmphasisManager emphasisManager, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f111530n = emphasisManager;
        this.f111531o = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EmphasisManager$click$2$1 emphasisManager$click$2$1 = new EmphasisManager$click$2$1(this.f111530n, this.f111531o, continuation);
        emphasisManager$click$2$1.f111529m = obj;
        return emphasisManager$click$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((EmphasisManager$click$2$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111528l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function1 = (Function1) this.f111529m;
            EmphasisManager emphasisManager = this.f111530n;
            BookEntity bookEntity = this.f111531o;
            C149881 c149881 = new C149881(emphasisManager, function1, null);
            this.f111528l = 1;
            if (emphasisManager.m104209y(bookEntity, c149881, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
