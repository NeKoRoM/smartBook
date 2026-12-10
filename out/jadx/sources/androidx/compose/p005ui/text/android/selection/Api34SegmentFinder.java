package androidx.compose.p005ui.text.android.selection;

import android.text.SegmentFinder;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.text.android.AbstractC1762a;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/text/android/selection/Api34SegmentFinder;", "", "<init>", "()V", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "Landroid/text/SegmentFinder;", "a", "(Landroidx/compose/ui/text/android/selection/SegmentFinder;)Landroid/text/SegmentFinder;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Api34SegmentFinder {

    /* JADX INFO: renamed from: a */
    public static final Api34SegmentFinder f30014a = new Api34SegmentFinder();

    private Api34SegmentFinder() {
    }

    @DoNotInline
    @NotNull
    /* JADX INFO: renamed from: a */
    public final SegmentFinder m22666a(@NotNull final SegmentFinder segmentFinder) {
        return AbstractC1762a.m22629a(new SegmentFinder() { // from class: androidx.compose.ui.text.android.selection.Api34SegmentFinder$toAndroidSegmentFinder$1
            @Override // android.text.SegmentFinder
            public int nextEndBoundary(int offset) {
                return segmentFinder.mo22670d(offset);
            }

            @Override // android.text.SegmentFinder
            public int nextStartBoundary(int offset) {
                return segmentFinder.mo22668b(offset);
            }

            @Override // android.text.SegmentFinder
            public int previousEndBoundary(int offset) {
                return segmentFinder.mo22667a(offset);
            }

            @Override // android.text.SegmentFinder
            public int previousStartBoundary(int offset) {
                return segmentFinder.mo22669c(offset);
            }
        });
    }
}
