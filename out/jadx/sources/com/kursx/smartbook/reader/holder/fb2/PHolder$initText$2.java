package com.kursx.smartbook.reader.holder.fb2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.kursx.fb2.C14346P;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.fonts.C14348A;
import com.kursx.fb2.fonts.Emphasis;
import com.kursx.fb2.fonts.Strong;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.source.FB2ChapterTextProvider;
import com.kursx.smartbook.reader.span.LinkSpan;
import com.kursx.smartbook.reader.span.NoteSpan;
import com.kursx.smartbook.shared.LoggerKt;
import java.util.ArrayList;
import java.util.Iterator;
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
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.fb2.PHolder$initText$2", m151441f = "PHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
final class PHolder$initText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113575l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f113576m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f113577n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.ObjectRef f113578o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C14346P f113579p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PHolder f113580q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f113581r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Ref.IntRef f113582s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PHolder$initText$2(String str, String str2, Ref.ObjectRef objectRef, C14346P c14346p, PHolder pHolder, int i3, Ref.IntRef intRef, Continuation continuation) {
        super(2, continuation);
        this.f113576m = str;
        this.f113577n = str2;
        this.f113578o = objectRef;
        this.f113579p = c14346p;
        this.f113580q = pHolder;
        this.f113581r = i3;
        this.f113582s = intRef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m105580k(Ref.IntRef intRef, int i3) {
        intRef.f175967b += i3;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m105581o(Ref.IntRef intRef, int i3) {
        intRef.f175967b += i3;
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PHolder$initText$2(this.f113576m, this.f113577n, this.f113578o, this.f113579p, this.f113580q, this.f113581r, this.f113582s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PHolder$initText$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f113575l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        ArrayList arrayListM101069l = StringUtil.f107087a.m101069l(this.f113576m, this.f113577n);
        final Ref.IntRef intRef = new Ref.IntRef();
        while (true) {
            boolean z2 = false;
            if (intRef.f175967b >= arrayListM101069l.size()) {
                break;
            }
            Object obj2 = arrayListM101069l.get(intRef.f175967b);
            Intrinsics.m151743i(obj2, "get(...)");
            String str = (String) obj2;
            int length = ((SpannableStringBuilder) this.f113578o.f175969b).length();
            int length2 = (str.length() + length) - 1;
            ((SpannableStringBuilder) this.f113578o.f175969b).append((CharSequence) str);
            Iterator it = this.f113579p.m99300b().iterator();
            Intrinsics.m151743i(it, "iterator(...)");
            while (it.hasNext()) {
                C14348A c14348a = (C14348A) it.next();
                if (c14348a.m99328d() && c14348a.m99331b() <= length && c14348a.m99330a() >= length2) {
                    z2 = true;
                }
            }
            if (z2) {
                intRef.f175967b++;
            } else {
                if (StringUtil.f107087a.m101065h(str)) {
                    PHolder pHolder = this.f113580q;
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.f113578o.f175969b;
                    String str2 = this.f113576m;
                    int i3 = this.f113581r;
                    int i4 = intRef.f175967b;
                    final Ref.IntRef intRef2 = this.f113582s;
                    if (!pHolder.m105515Q(spannableStringBuilder, str, str2, i3, arrayListM101069l, i4, intRef2.f175967b, new Function1() { // from class: com.kursx.smartbook.reader.holder.fb2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PHolder$initText$2.m105580k(intRef2, ((Integer) obj3).intValue());
                        }
                    }, new Function1() { // from class: com.kursx.smartbook.reader.holder.fb2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PHolder$initText$2.m105581o(intRef, ((Integer) obj3).intValue());
                        }
                    })) {
                    }
                }
                intRef.f175967b++;
            }
        }
        Iterator it2 = this.f113579p.m99300b().iterator();
        Intrinsics.m151743i(it2, "iterator(...)");
        while (it2.hasNext()) {
            C14348A c14348a2 = (C14348A) it2.next();
            if (c14348a2.m99329e()) {
                SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) this.f113578o.f175969b;
                Intrinsics.m151741g(c14348a2);
                ChapterTextProvider chapterTextProvider = this.f113580q.getChapterTextProvider();
                Intrinsics.m151742h(chapterTextProvider, "null cannot be cast to non-null type com.kursx.smartbook.reader.provider.source.FB2ChapterTextProvider");
                FictionBook fictionBookM105822i = ((FB2ChapterTextProvider) chapterTextProvider).getFb2();
                Context context = this.f113580q.itemView.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                ReaderAdapter adapter = this.f113580q.getAdapter();
                int i5 = this.f113581r;
                String strSubstring = this.f113577n.substring(c14348a2.m99331b(), c14348a2.m99330a());
                Intrinsics.m151743i(strSubstring, "substring(...)");
                spannableStringBuilder2.setSpan(new NoteSpan(c14348a2, fictionBookM105822i, context, adapter, i5, strSubstring, this.f113580q.getEn(), this.f113580q.getReaderUIState().getReWordDao(), this.f113580q.getReaderUIState().getChapterModel().getSourceLanguage(), this.f113582s.f175967b), c14348a2.m99331b(), c14348a2.m99330a(), 0);
            } else {
                try {
                    SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.f113578o.f175969b;
                    Intrinsics.m151741g(c14348a2);
                    ReaderAdapter adapter2 = this.f113580q.getAdapter();
                    int i6 = this.f113581r;
                    String strSubstring2 = this.f113577n.substring(c14348a2.m99331b(), c14348a2.m99330a());
                    Intrinsics.m151743i(strSubstring2, "substring(...)");
                    spannableStringBuilder3.setSpan(new LinkSpan(c14348a2, adapter2, i6, strSubstring2, this.f113580q.getEn(), this.f113580q.getReaderUIState().getReWordDao(), this.f113580q.getReaderUIState().getChapterModel().getSourceLanguage(), this.f113582s.f175967b), c14348a2.m99331b(), c14348a2.m99330a(), 0);
                } catch (StringIndexOutOfBoundsException e3) {
                    LoggerKt.m108355b(e3, this.f113581r + " " + c14348a2.m99331b() + " " + c14348a2.m99330a() + " " + this.f113577n);
                }
            }
        }
        Iterator it3 = this.f113579p.m99301c().iterator();
        Intrinsics.m151743i(it3, "iterator(...)");
        while (it3.hasNext()) {
            Emphasis emphasis = (Emphasis) it3.next();
            try {
                ((SpannableStringBuilder) this.f113578o.f175969b).setSpan(new StyleSpan(2), emphasis.m99331b(), emphasis.m99330a(), 0);
            } catch (IndexOutOfBoundsException e4) {
                LoggerKt.m108355b(e4, emphasis.m99331b() + " " + emphasis.m99330a() + " " + this.f113578o.f175969b);
            }
        }
        Iterator it4 = this.f113579p.m99303e().iterator();
        Intrinsics.m151743i(it4, "iterator(...)");
        while (it4.hasNext()) {
            Strong strong = (Strong) it4.next();
            try {
                ((SpannableStringBuilder) this.f113578o.f175969b).setSpan(new StyleSpan(1), strong.m99331b(), strong.m99330a(), 0);
            } catch (IndexOutOfBoundsException e5) {
                LoggerKt.m108355b(e5, strong.m99331b() + " " + strong.m99330a() + " " + this.f113578o.f175969b);
            }
        }
        return Unit.f175455a;
    }
}
