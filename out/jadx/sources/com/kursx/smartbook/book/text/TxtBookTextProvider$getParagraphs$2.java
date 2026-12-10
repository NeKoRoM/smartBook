package com.kursx.smartbook.book.text;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.model.SbParagraph;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0004H\n"}, m150671d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/shared/model/SbParagraph;", "Lkotlin/collections/ArrayList;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.book.text.TxtBookTextProvider$getParagraphs$2", m151441f = "TxtBookTextProvider.kt", m151442l = {}, m151443m = "invokeSuspend")
final class TxtBookTextProvider$getParagraphs$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<SbParagraph>>, Object> {

    /* JADX INFO: renamed from: l */
    int f106052l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TxtBookTextProvider f106053m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f106054n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TxtBookTextProvider$getParagraphs$2(TxtBookTextProvider txtBookTextProvider, List list, Continuation continuation) {
        super(2, continuation);
        this.f106053m = txtBookTextProvider;
        this.f106054n = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TxtBookTextProvider$getParagraphs$2(this.f106053m, this.f106054n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TxtBookTextProvider$getParagraphs$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ChapterNotFound, OutOfMemoryBookException {
        SbParagraph sbParagraph;
        IntrinsicsKt.m151432f();
        if (this.f106052l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        File fileM100342b = SBBookTextProvider.INSTANCE.m100342b(this.f106053m.filesManager, this.f106053m.getBookEntity(), this.f106054n);
        ArrayList arrayList = new ArrayList();
        FilesManager.Companion companion = FilesManager.INSTANCE;
        File file = new File(fileM100342b, companion.m101118a());
        File file2 = new File(fileM100342b, companion.m101119b());
        try {
            for (String str : new Regex(this.f106053m.getBookEntity().getSplitter()).m157915n(StringsKt.m158044o1(this.f106053m.filesManager.m101114i(file, this.f106053m.getBookEntity().getEncoding())).toString(), 0)) {
                if (StringsKt.m158044o1(str).toString().length() > 0) {
                    arrayList.add(new SbParagraph(StringsKt.m158044o1(str).toString(), null, null, 6, null));
                }
            }
            if (this.f106053m.parseTranslation && file2.exists()) {
                try {
                    List listO0 = StringsKt.m157995O0(StringsKt.m158044o1(this.f106053m.filesManager.m101114i(file2, this.f106053m.getBookEntity().getEncoding())).toString(), new String[]{this.f106053m.getBookEntity().getSplitter()}, false, 0, 6, null);
                    for (int i3 = 0; i3 < listO0.size() && (sbParagraph = (SbParagraph) CollectionsKt.m151154x0(arrayList, i3)) != null; i3++) {
                        sbParagraph.m108885d((String) listO0.get(i3));
                    }
                } catch (FileNotFoundException e3) {
                    e3.printStackTrace();
                } catch (OutOfMemoryError e4) {
                    LoggerKt.m108355b(e4, String.valueOf(file2.length()));
                }
            }
            return arrayList;
        } catch (FileNotFoundException unused) {
            String name = fileM100342b.getName();
            Intrinsics.m151743i(name, "getName(...)");
            throw new ChapterNotFound(name);
        } catch (OutOfMemoryError e5) {
            throw new OutOfMemoryBookException(e5);
        }
    }
}
