package com.kursx.smartbook.reader.holder;

import android.text.SpannableStringBuilder;
import com.kursx.smartbook.common.StringUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$initText$2", m151441f = "ParagraphHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ParagraphHolder$initText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113476l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f113477m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f113478n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SpannableStringBuilder f113479o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ParagraphHolder f113480p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f113481q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.IntRef f113482r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParagraphHolder$initText$2(String str, String str2, SpannableStringBuilder spannableStringBuilder, ParagraphHolder paragraphHolder, int i3, Ref.IntRef intRef, Continuation continuation) {
        super(2, continuation);
        this.f113477m = str;
        this.f113478n = str2;
        this.f113479o = spannableStringBuilder;
        this.f113480p = paragraphHolder;
        this.f113481q = i3;
        this.f113482r = intRef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m105535k(Ref.IntRef intRef, int i3) {
        intRef.f175967b += i3;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m105536o(Ref.IntRef intRef, int i3) {
        intRef.f175967b += i3;
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ParagraphHolder$initText$2(this.f113477m, this.f113478n, this.f113479o, this.f113480p, this.f113481q, this.f113482r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParagraphHolder$initText$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f113476l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            ArrayList arrayListM101069l = StringUtil.f107087a.m101069l(this.f113477m, this.f113478n);
            final Ref.IntRef intRef = new Ref.IntRef();
            while (intRef.f175967b < arrayListM101069l.size()) {
                Object obj2 = arrayListM101069l.get(intRef.f175967b);
                Intrinsics.m151743i(obj2, "get(...)");
                String str = (String) obj2;
                this.f113479o.append((CharSequence) str);
                if (StringUtil.f107087a.m101065h(str)) {
                    ParagraphHolder paragraphHolder = this.f113480p;
                    SpannableStringBuilder spannableStringBuilder = this.f113479o;
                    String str2 = this.f113477m;
                    int i3 = this.f113481q;
                    int i4 = intRef.f175967b;
                    final Ref.IntRef intRef2 = this.f113482r;
                    if (!paragraphHolder.m105515Q(spannableStringBuilder, str, str2, i3, arrayListM101069l, i4, intRef2.f175967b, new Function1() { // from class: com.kursx.smartbook.reader.holder.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return ParagraphHolder$initText$2.m105535k(intRef2, ((Integer) obj3).intValue());
                        }
                    }, new Function1() { // from class: com.kursx.smartbook.reader.holder.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return ParagraphHolder$initText$2.m105536o(intRef, ((Integer) obj3).intValue());
                        }
                    })) {
                    }
                }
                intRef.f175967b++;
            }
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
        return Unit.f175455a;
    }
}
