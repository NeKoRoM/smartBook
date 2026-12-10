package com.kursx.smartbook.words.count;

import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13832nb;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.ViewModelFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\"B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/DatabaseHelper;Lkotlinx/serialization/json/Json;)V", "", "text", "Lcom/kursx/smartbook/words/count/BookWordsDto;", C13832nb.f102296q, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "()Lcom/kursx/smartbook/words/count/BookWordsDto;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "l", "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/kursx/smartbook/common/files/FilesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/DatabaseHelper;", "f", "Lkotlinx/serialization/json/Json;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "g", "Lkotlinx/coroutines/flow/MutableStateFlow;", "bookWordsDto", "Factory", "words-count_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordsCountViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableStateFlow bookWordsDto;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m150671d2 = {"Lcom/kursx/smartbook/words/count/WordsCountViewModel$Factory;", "Lcom/kursx/smartbook/shared/ViewModelFactory;", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "words-count_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends ViewModelFactory<WordsCountViewModel> {
    }

    public WordsCountViewModel(FilesManager filesManager, DatabaseHelper databaseHelper, Json json) {
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(json, "json");
        this.filesManager = filesManager;
        this.databaseHelper = databaseHelper;
        this.json = json;
        this.bookWordsDto = StateFlowKt.m159308a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final Object m111204n(String str, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158453a(), new WordsCountViewModel$parseCache$2(this, str, null), continuation);
    }

    /* JADX INFO: renamed from: l */
    public final Object m111205l(BookEntity bookEntity, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new WordsCountViewModel$initBook$2(this, bookEntity, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public final BookWordsDto m111206o() {
        return (BookWordsDto) this.bookWordsDto.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final Object m111207p(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), EmptyCoroutineContext.f175698b, null, new C16151x7667f909(FlowKt.m159125z(this.bookWordsDto), null, safeContinuation), 2, null);
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }
}
