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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "callback", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.Export$toTxt$1", m151441f = "Export.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class Export$toTxt$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f109201l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f109202m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f109203n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FragmentActivity f109204o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f109205p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Export$toTxt$1(List list, FragmentActivity fragmentActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.f109203n = list;
        this.f109204o = fragmentActivity;
        this.f109205p = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Export$toTxt$1 export$toTxt$1 = new Export$toTxt$1(this.f109203n, this.f109204o, this.f109205p, continuation);
        export$toTxt$1.f109202m = obj;
        return export$toTxt$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((Export$toTxt$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109201l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Function1 function1 = (Function1) this.f109202m;
        StringBuilder sb = new StringBuilder();
        List list = this.f109203n;
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            EnWord enWord = (EnWord) obj2;
            for (PairWord pairWord : enWord.getWordPairs()) {
                sb.append(enWord.getWord());
                sb.append(" [");
                sb.append(enWord.getTranscription());
                sb.append("] ");
                sb.append(enWord.getPartOfSpeech());
                sb.append("\n");
                sb.append(pairWord.getRussian().getWord());
                if (pairWord.getContext().length() > 0) {
                    sb.append(" (");
                    sb.append(pairWord.getContext());
                    sb.append(")");
                }
                sb.append("\n");
            }
            sb.append(enWord.getWord());
            sb.append("\t");
            sb.append(CollectionsKt.m151091E0(enWord.getAnswersStringList(), StringUtils.COMMA, null, null, 0, null, null, 62, null));
            sb.append("\n");
            function1.invoke(Boxing.m151437e((i3 * 100) / list.size()));
            i3 = i4;
        }
        return Files.f118226a.m108816i(sb, "smart-book.txt", this.f109204o, this.f109205p);
    }
}
