package androidx.compose.foundation.text.selection;

import androidx.collection.LongObjectMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0000H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0014\u0010(\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006,À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionLayout;", "", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "", "block", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function1;)V", "other", "", "e", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)Z", "Landroidx/compose/foundation/text/selection/Selection;", "selection", "Landroidx/collection/LongObjectMap;", "l", "(Landroidx/compose/foundation/text/selection/Selection;)Landroidx/collection/LongObjectMap;", "", "getSize", "()I", "size", "h", "startSlot", "j", "endSlot", "Landroidx/compose/foundation/text/selection/CrossStatus;", "c", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "crossStatus", "g", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "startInfo", "f", "endInfo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "currentInfo", "i", "firstInfo", "a", "()Z", "isStartHandle", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/foundation/text/selection/Selection;", "previousSelection", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SelectionLayout {
    /* JADX INFO: renamed from: a */
    boolean mo8602a();

    /* JADX INFO: renamed from: b */
    SelectableInfo mo8603b();

    /* JADX INFO: renamed from: c */
    CrossStatus mo8604c();

    /* JADX INFO: renamed from: d */
    Selection mo8605d();

    /* JADX INFO: renamed from: e */
    boolean mo8606e(SelectionLayout other);

    /* JADX INFO: renamed from: f */
    SelectableInfo mo8607f();

    /* JADX INFO: renamed from: g */
    SelectableInfo mo8608g();

    int getSize();

    /* JADX INFO: renamed from: h */
    int mo8609h();

    /* JADX INFO: renamed from: i */
    SelectableInfo mo8610i();

    /* JADX INFO: renamed from: j */
    int mo8611j();

    /* JADX INFO: renamed from: k */
    void mo8612k(Function1 block);

    /* JADX INFO: renamed from: l */
    LongObjectMap mo8613l(Selection selection);
}
