package com.kursx.smartbook.export;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.shared.files.Files;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "callback", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.Export$toCSV$1", m151441f = "Export.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class Export$toCSV$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f109170l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f109171m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f109172n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FragmentActivity f109173o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f109174p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Export$toCSV$1(List list, FragmentActivity fragmentActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.f109172n = list;
        this.f109173o = fragmentActivity;
        this.f109174p = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Export$toCSV$1 export$toCSV$1 = new Export$toCSV$1(this.f109172n, this.f109173o, this.f109174p, continuation);
        export$toCSV$1.f109171m = obj;
        return export$toCSV$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((Export$toCSV$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109170l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Function1 function1 = (Function1) this.f109171m;
        StringBuilder sb = new StringBuilder();
        List list = this.f109172n;
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            EnWord enWord = (EnWord) obj2;
            for (PairWord pairWord : enWord.getWordPairs()) {
                Export export = Export.f109164a;
                String word = enWord.getWord();
                String word2 = pairWord.getRussian().getWord();
                String transcription = enWord.getTranscription();
                String context = pairWord.getContext();
                String partOfSpeech = enWord.getPartOfSpeech();
                String tags = enWord.getTags();
                if (tags == null) {
                    tags = "";
                }
                sb.append(export.m102645e(StringUtils.COMMA, word, word2, transcription, context, partOfSpeech, tags));
                sb.append("\n");
            }
            function1.invoke(Boxing.m151437e((i3 * 100) / list.size()));
            i3 = i4;
        }
        return Files.f118226a.m108816i(sb, "smart-book.csv", this.f109173o, this.f109174p);
    }
}
