package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.AnnotatedString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0016H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H&¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006)À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/Selectable;", "", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "builder", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;)V", "Landroidx/compose/foundation/text/selection/Selection;", "j", "()Landroidx/compose/foundation/text/selection/Selection;", "selection", "", "isStartHandle", "Landroidx/compose/ui/geometry/Offset;", "f", "(Landroidx/compose/foundation/text/selection/Selection;Z)J", "Landroidx/compose/ui/layout/LayoutCoordinates;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/text/AnnotatedString;", "a", "()Landroidx/compose/ui/text/AnnotatedString;", "", "offset", "Landroidx/compose/ui/geometry/Rect;", "e", "(I)Landroidx/compose/ui/geometry/Rect;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)F", "c", "h", "Landroidx/compose/ui/text/TextRange;", "l", "(I)J", "g", "()I", "", "i", "()J", "selectableId", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Selectable {
    /* JADX INFO: renamed from: a */
    AnnotatedString mo8617a();

    /* JADX INFO: renamed from: b */
    float mo8618b(int offset);

    /* JADX INFO: renamed from: c */
    float mo8619c(int offset);

    /* JADX INFO: renamed from: e */
    Rect mo8620e(int offset);

    /* JADX INFO: renamed from: f */
    long mo8621f(Selection selection, boolean isStartHandle);

    /* JADX INFO: renamed from: g */
    int mo8622g();

    /* JADX INFO: renamed from: h */
    float mo8623h(int offset);

    /* JADX INFO: renamed from: i */
    long mo8624i();

    /* JADX INFO: renamed from: j */
    Selection mo8625j();

    /* JADX INFO: renamed from: k */
    void mo8626k(SelectionLayoutBuilder builder);

    /* JADX INFO: renamed from: l */
    long mo8627l(int offset);

    /* JADX INFO: renamed from: q */
    LayoutCoordinates mo8628q();
}
