package androidx.core.graphics.drawable;

import android.graphics.Rect;
import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: classes5.dex */
public final class RoundedBitmapDrawableFactory {

    /* JADX INFO: loaded from: classes12.dex */
    private static class DefaultRoundedBitmapDrawable extends RoundedBitmapDrawable {
        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        /* JADX INFO: renamed from: b */
        void mo27256b(int i3, int i4, int i5, Rect rect, Rect rect2) {
            GravityCompat.m27751a(i3, i4, i5, rect, rect2, 0);
        }
    }
}
