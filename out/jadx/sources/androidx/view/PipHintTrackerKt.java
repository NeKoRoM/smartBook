package androidx.view;

import android.graphics.Rect;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m150671d2 = {"activity-ktx_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PipHintTrackerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Rect m333b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
