package androidx.compose.foundation.lazy.layout;

import androidx.compose.p005ui.semantics.CollectionInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "", "Landroidx/compose/ui/semantics/CollectionInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/semantics/CollectionInfo;", "", "index", "", "a", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()I", "viewport", "getContentPadding", "contentPadding", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "scrollOffset", "c", "maxScrollOffset", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface LazyLayoutSemanticState {
    /* JADX INFO: renamed from: a */
    Object mo5730a(int i3, Continuation continuation);

    /* JADX INFO: renamed from: b */
    float mo5731b();

    /* JADX INFO: renamed from: c */
    float mo5732c();

    /* JADX INFO: renamed from: d */
    CollectionInfo mo5733d();

    /* JADX INFO: renamed from: e */
    int mo5734e();

    int getContentPadding();
}
