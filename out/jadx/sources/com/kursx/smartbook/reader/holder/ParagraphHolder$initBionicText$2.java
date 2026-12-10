package com.kursx.smartbook.reader.holder;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.reader.span.FontSpan;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$initBionicText$2", m151441f = "ParagraphHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ParagraphHolder$initBionicText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113465l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113466m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ParagraphHolder f113467n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TextView f113468o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f113469p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParagraphHolder$initBionicText$2(ParagraphHolder paragraphHolder, TextView textView, int i3, Continuation continuation) {
        super(2, continuation);
        this.f113467n = paragraphHolder;
        this.f113468o = textView;
        this.f113469p = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ParagraphHolder$initBionicText$2 paragraphHolder$initBionicText$2 = new ParagraphHolder$initBionicText$2(this.f113467n, this.f113468o, this.f113469p, continuation);
        paragraphHolder$initBionicText$2.f113466m = obj;
        return paragraphHolder$initBionicText$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParagraphHolder$initBionicText$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f113465l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f113466m;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList<String> arrayListM101069l = StringUtil.f107087a.m101069l(this.f113467n.getPrefs().m104959v(), ViewExtensionsKt.m108775H(this.f113468o));
        ParagraphHolder paragraphHolder = this.f113467n;
        int i3 = this.f113469p;
        for (String str : arrayListM101069l) {
            spannableStringBuilder.append((CharSequence) str);
            if (StringUtil.f107087a.m101065h(str)) {
                int length = spannableStringBuilder.length() - str.length();
                spannableStringBuilder.setSpan(new FontSpan(paragraphHolder.getAdapter().getParagraphConfigurator().m105453i(), Boxing.m151437e(i3)), length, paragraphHolder.m105494Y(str.length()) + length, 0);
            }
        }
        if (CoroutineScopeKt.m158415i(coroutineScope)) {
            this.f113468o.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        }
        return Unit.f175455a;
    }
}
