package com.kursx.smartbook.reader.holder;

import android.text.SpannableString;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.controllers.SpeakingPosition;
import com.kursx.smartbook.reader.span.ReaderSpan;
import com.kursx.smartbook.reader.span.SpeakingSpan;
import com.kursx.smartbook.shared.LoggerKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$launchAndCollect$default$1", m151441f = "ParagraphHolder.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15223xf6fbe9dd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113452l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113453m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f113454n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ParagraphHolder f113455o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15223xf6fbe9dd(Flow flow, Continuation continuation, ParagraphHolder paragraphHolder) {
        super(2, continuation);
        this.f113454n = flow;
        this.f113455o = paragraphHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15223xf6fbe9dd c15223xf6fbe9dd = new C15223xf6fbe9dd(this.f113454n, continuation, this.f113455o);
        c15223xf6fbe9dd.f113453m = obj;
        return c15223xf6fbe9dd;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15223xf6fbe9dd) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113452l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f113453m;
            Flow flow = this.f113454n;
            final ParagraphHolder paragraphHolder = this.f113455o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$launchAndCollect$default$1.1
                /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int offset;
                    Object obj3;
                    SpeakingPosition speakingPosition = (SpeakingPosition) obj2;
                    SpannableString spannableString = new SpannableString(paragraphHolder.getEn().getText());
                    SpeakingSpan[] speakingSpanArr = (paragraphHolder.getCommonData().getHasTranslationInText() || speakingPosition == null) ? (SpeakingSpan[]) spannableString.getSpans(0, spannableString.length(), SpeakingSpan.class) : (SpeakingSpan[]) spannableString.getSpans(0, speakingPosition.getStart(), SpeakingSpan.class);
                    Iterator itM151696a = ArrayIteratorKt.m151696a(speakingSpanArr);
                    while (itM151696a.hasNext()) {
                        spannableString.removeSpan((SpeakingSpan) itM151696a.next());
                    }
                    if (speakingPosition == null) {
                        Intrinsics.m151741g(speakingSpanArr);
                        if (!(speakingSpanArr.length == 0)) {
                            paragraphHolder.getEn().setText(spannableString);
                        }
                    } else if (!paragraphHolder.getSpeakingController().getTts().m108543y().isNetworkConnectionRequired()) {
                        if (paragraphHolder.getCommonData().getHasTranslationInText()) {
                            Object[] spans = spannableString.getSpans(0, spannableString.length(), ReaderSpan.class);
                            Intrinsics.m151743i(spans, "getSpans(...)");
                            int length = spans.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = spans[i4];
                                ReaderSpan readerSpan = (ReaderSpan) obj3;
                                if (readerSpan.getSpanStart() - readerSpan.getOffset() == speakingPosition.getStart()) {
                                    break;
                                }
                                i4++;
                            }
                            ReaderSpan readerSpan2 = (ReaderSpan) obj3;
                            if (readerSpan2 != null) {
                                offset = readerSpan2.getOffset();
                            } else {
                                offset = 0;
                            }
                        } else {
                            offset = 0;
                        }
                        try {
                            spannableString.setSpan(new SpeakingSpan(paragraphHolder.m105496e0(), paragraphHolder.m105497i0(), paragraphHolder.getPrefs().m104950k(SBKey.SETTINGS_BIONIC_FUNCTION.f112677c, false) ? 0.0f : 15.0f), speakingPosition.getStart() + offset, offset + speakingPosition.getEnd(), 33);
                        } catch (IndexOutOfBoundsException e3) {
                            LoggerKt.m108355b(e3, "ParagraphHolder " + speakingPosition + " " + ((Object) spannableString));
                        }
                        paragraphHolder.getEn().setText(spannableString);
                    }
                    return Unit.f175455a;
                }
            };
            this.f113452l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
