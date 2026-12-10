package androidx.compose.p005ui.draganddrop;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropTarget;", "", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", NotificationCompat.CATEGORY_EVENT, "", "h0", "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)Z", "", "O", "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)V", "Z0", "L0", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "K0", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface DragAndDropTarget {
    /* JADX INFO: renamed from: K0 */
    void mo4303K0(DragAndDropEvent event);

    /* JADX INFO: renamed from: L0 */
    void mo4304L0(DragAndDropEvent event);

    /* JADX INFO: renamed from: O */
    void mo4305O(DragAndDropEvent event);

    /* JADX INFO: renamed from: T */
    void mo4306T(DragAndDropEvent event);

    /* JADX INFO: renamed from: Z0 */
    void mo4307Z0(DragAndDropEvent event);

    /* JADX INFO: renamed from: h0 */
    boolean mo4308h0(DragAndDropEvent event);
}
