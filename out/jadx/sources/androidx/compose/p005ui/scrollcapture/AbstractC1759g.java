package androidx.compose.p005ui.scrollcapture;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureTarget;
import android.view.View;

/* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.g */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1759g {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ScrollCaptureTarget m21644a(View view, Rect rect, Point point, ScrollCaptureCallback scrollCaptureCallback) {
        return new ScrollCaptureTarget(view, rect, point, scrollCaptureCallback);
    }
}
