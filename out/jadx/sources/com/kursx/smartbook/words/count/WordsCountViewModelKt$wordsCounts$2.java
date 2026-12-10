package com.kursx.smartbook.words.count;

import com.kursx.smartbook.book.text.BookTextProvider;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/words/count/BookWordsDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.words.count.WordsCountViewModelKt$wordsCounts$2", m151441f = "WordsCountViewModel.kt", m151442l = {102}, m151443m = "invokeSuspend")
final class WordsCountViewModelKt$wordsCounts$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BookWordsDto>, Object> {

    /* JADX INFO: renamed from: l */
    Object f121655l;

    /* JADX INFO: renamed from: m */
    int f121656m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookTextProvider f121657n;

    /* JADX INFO: renamed from: com.kursx.smartbook.words.count.WordsCountViewModelKt$wordsCounts$2$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "line", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.words.count.WordsCountViewModelKt$wordsCounts$2$1", m151441f = "WordsCountViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C161521 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f121658l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f121659m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ BookTextProvider f121660n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ HashMap f121661o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C161521(BookTextProvider bookTextProvider, HashMap map, Continuation continuation) {
            super(2, continuation);
            this.f121660n = bookTextProvider;
            this.f121661o = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final Unit m111210k(HashMap map, String str) {
            String strM108765d = StringExtensionsKt.m108765d(str);
            if (StringUtil.f107087a.m101065h(strM108765d)) {
                Object obj = map.get(strM108765d);
                if (obj == null) {
                    obj = 0;
                }
                map.put(strM108765d, Integer.valueOf(((Number) obj).intValue() + 1));
            }
            return Unit.f175455a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C161521 c161521 = new C161521(this.f121660n, this.f121661o, continuation);
            c161521.f121659m = obj;
            return c161521;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, Continuation continuation) {
            return ((C161521) create(str, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f121658l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            String str = (String) this.f121659m;
            try {
                StringUtil stringUtil = StringUtil.f107087a;
                String strM101715t = this.f121660n.getBookEntity().m101715t();
                final HashMap map = this.f121661o;
                stringUtil.m101070m(strM101715t, str, new Function1() { // from class: com.kursx.smartbook.words.count.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WordsCountViewModelKt$wordsCounts$2.C161521.m111210k(map, (String) obj2);
                    }
                });
            } catch (OutOfMemoryError e3) {
                e3.printStackTrace();
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCountViewModelKt$wordsCounts$2(BookTextProvider bookTextProvider, Continuation continuation) {
        super(2, continuation);
        this.f121657n = bookTextProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordsCountViewModelKt$wordsCounts$2(this.f121657n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordsCountViewModelKt$wordsCounts$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121656m;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                HashMap map2 = new HashMap();
                BookTextProvider bookTextProvider = this.f121657n;
                C161521 c161521 = new C161521(bookTextProvider, map2, null);
                this.f121655l = map2;
                this.f121656m = 1;
                if (bookTextProvider.mo100295c(c161521, this) == objF) {
                    return objF;
                }
                map = map2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (HashMap) this.f121655l;
                ResultKt.m150695b(obj);
            }
            return new BookWordsDto(map);
        } catch (BookException e3) {
            e3.m101338b();
            return new BookWordsDto(new HashMap());
        }
    }
}
