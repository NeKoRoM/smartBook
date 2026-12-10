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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "callback", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager$click$3$1", m151441f = "EmphasisManager.kt", m151442l = {94}, m151443m = "invokeSuspend")
final class EmphasisManager$click$3$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111537l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f111538m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisManager f111539n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookEntity f111540o;

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.EmphasisManager$click$3$1$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m150671d2 = {"<anonymous>", "", "percent", "", "line", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager$click$3$1$1", m151441f = "EmphasisManager.kt", m151442l = {95, 96}, m151443m = "invokeSuspend")
    static final class C149891 extends SuspendLambda implements Function3<Integer, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111541l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ int f111542m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f111543n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ EmphasisManager f111544o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Function1 f111545p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149891(EmphasisManager emphasisManager, Function1 function1, Continuation continuation) {
            super(3, continuation);
            this.f111544o = emphasisManager;
            this.f111545p = function1;
        }

        /* JADX INFO: renamed from: g */
        public final Object m104225g(int i3, String str, Continuation continuation) {
            C149891 c149891 = new C149891(this.f111544o, this.f111545p, continuation);
            c149891.f111542m = i3;
            c149891.f111543n = str;
            return c149891.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m104225g(((Number) obj).intValue(), (String) obj2, (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i3;
            String str;
            int i4;
            Object objF = IntrinsicsKt.m151432f();
            int i5 = this.f111541l;
            if (i5 != 0) {
                if (i5 == 1) {
                    i3 = this.f111542m;
                    str = (String) this.f111543n;
                    ResultKt.m150695b(obj);
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = this.f111542m;
                    ResultKt.m150695b(obj);
                }
                i3 = i4;
                this.f111545p.invoke(Boxing.m151437e(i3));
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            int i6 = this.f111542m;
            String str2 = (String) this.f111543n;
            EmphasisRepository emphasisRepository = this.f111544o.emphasisRepository;
            String strM108766e = StringExtensionsKt.m108766e(str2);
            this.f111543n = str2;
            this.f111542m = i6;
            this.f111541l = 1;
            Object objM101580a = emphasisRepository.m101580a(strM108766e, this);
            if (objM101580a == objF) {
                return objF;
            }
            i3 = i6;
            obj = objM101580a;
            str = str2;
            if (((Number) obj).intValue() == 0) {
                EmphasisManager emphasisManager = this.f111544o;
                this.f111543n = null;
                this.f111542m = i3;
                this.f111541l = 2;
                if (emphasisManager.mo104213b(str, false, this) == objF) {
                    return objF;
                }
                i4 = i3;
                i3 = i4;
            }
            this.f111545p.invoke(Boxing.m151437e(i3));
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisManager$click$3$1(EmphasisManager emphasisManager, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f111539n = emphasisManager;
        this.f111540o = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EmphasisManager$click$3$1 emphasisManager$click$3$1 = new EmphasisManager$click$3$1(this.f111539n, this.f111540o, continuation);
        emphasisManager$click$3$1.f111538m = obj;
        return emphasisManager$click$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((EmphasisManager$click$3$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111537l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function1 = (Function1) this.f111538m;
            EmphasisManager emphasisManager = this.f111539n;
            BookEntity bookEntity = this.f111540o;
            C149891 c149891 = new C149891(emphasisManager, function1, null);
            this.f111537l = 1;
            if (emphasisManager.m104209y(bookEntity, c149891, this) == objF) {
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
