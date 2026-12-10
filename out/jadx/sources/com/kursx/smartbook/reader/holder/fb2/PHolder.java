package com.kursx.smartbook.reader.holder.fb2;

import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.kursx.fb2.C14346P;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ParagraphsCommonData;
import com.kursx.smartbook.reader.item.PItem;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/fb2/PHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/kursx/smartbook/reader/holder/ParagraphHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "model", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "paragraphsCommonData", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "", "src", "", C14170v8.h.f104147L, "item", "", "binding", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "", "m0", "(Ljava/lang/String;ILjava/lang/Object;ZLkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class PHolder<T> extends ParagraphHolder<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PHolder(ViewGroup parent, ReaderAdapter adapter, ReaderUIState model, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, Preferences prefs, WordsRepository wordsRepository, ParagraphsCommonData paragraphsCommonData, ParagraphConfigurator paragraphConfigurator) {
        super(parent, adapter, model, prefs, adapter.getSpeakingController(), chapterTextProvider, chapterTranslationProvider, wordsRepository, paragraphsCommonData, paragraphConfigurator);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(paragraphsCommonData, "paragraphsCommonData");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: x0 */
    static /* synthetic */ Object m105577x0(PHolder pHolder, String str, int i3, Object obj, boolean z2, CoroutineScope coroutineScope, Continuation continuation) {
        PHolder$initText$1 pHolder$initText$1;
        Ref.ObjectRef objectRef;
        CoroutineScope coroutineScope2;
        String str2;
        PHolder pHolder2 = pHolder;
        if (continuation instanceof PHolder$initText$1) {
            pHolder$initText$1 = (PHolder$initText$1) continuation;
            int i4 = pHolder$initText$1.f113574r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pHolder$initText$1.f113574r = i4 - Integer.MIN_VALUE;
            } else {
                pHolder$initText$1 = new PHolder$initText$1(pHolder2, continuation);
            }
        } else {
            pHolder$initText$1 = new PHolder$initText$1(pHolder2, continuation);
        }
        PHolder$initText$1 pHolder$initText$2 = pHolder$initText$1;
        Object obj2 = pHolder$initText$2.f113572p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = pHolder$initText$2.f113574r;
        if (i5 == 0) {
            ResultKt.m150695b(obj2);
            String str3 = pHolder.getCommonData().getHasParagraphIndent() ? "\t\t\t\t" : "";
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.PItem");
            C14346P c14346p = ((PItem) obj).getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P java.lang.String();
            if (z2) {
                pHolder.getEn().setText(str3 + StringsKt.m158044o1(str).toString());
            }
            String strMo101403e = pHolder.getReaderUIState().getChapterModel().mo101403e();
            if (!pHolder.getReaderUIState().getChapterModel().m101404f()) {
                objectRef = new Ref.ObjectRef();
                objectRef.f175969b = new SpannableStringBuilder();
                Ref.IntRef intRef = new Ref.IntRef();
                CoroutineDispatcher coroutineDispatcherM158453a = Dispatchers.m158453a();
                PHolder$initText$2 pHolder$initText$3 = new PHolder$initText$2(strMo101403e, str, objectRef, c14346p, pHolder, i3, intRef, null);
                pHolder$initText$2.f113568l = pHolder2;
                coroutineScope2 = coroutineScope;
                pHolder$initText$2.f113569m = coroutineScope2;
                pHolder$initText$2.f113570n = str3;
                pHolder$initText$2.f113571o = objectRef;
                pHolder$initText$2.f113574r = 1;
                if (BuildersKt.m158288g(coroutineDispatcherM158453a, pHolder$initText$3, pHolder$initText$2) == objF) {
                    return objF;
                }
                str2 = str3;
            }
            return Unit.f175455a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) pHolder$initText$2.f113571o;
        str2 = (String) pHolder$initText$2.f113570n;
        CoroutineScope coroutineScope3 = (CoroutineScope) pHolder$initText$2.f113569m;
        PHolder pHolder3 = (PHolder) pHolder$initText$2.f113568l;
        ResultKt.m150695b(obj2);
        objectRef = objectRef2;
        coroutineScope2 = coroutineScope3;
        pHolder2 = pHolder3;
        CharSequence charSequenceO1 = StringsKt.m158044o1((CharSequence) objectRef.f175969b);
        Intrinsics.m151742h(charSequenceO1, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequenceO1;
        objectRef.f175969b = spannableStringBuilder;
        spannableStringBuilder.insert(0, (CharSequence) str2);
        if (CoroutineScopeKt.m158415i(coroutineScope2)) {
            pHolder2.getEn().setText((CharSequence) objectRef.f175969b, TextView.BufferType.SPANNABLE);
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.reader.holder.ParagraphHolder
    /* JADX INFO: renamed from: m0 */
    public Object mo105526m0(String str, int i3, Object obj, boolean z2, CoroutineScope coroutineScope, Continuation continuation) {
        return m105577x0(this, str, i3, obj, z2, coroutineScope, continuation);
    }
}
