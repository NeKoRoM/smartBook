package androidx.compose.p005ui.node;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "distance", "", "isInLayer", "Landroidx/compose/ui/node/DistanceAndInLayer;", "a", "(FZ)J", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class HitTestResultKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final long m20060a(float f3, boolean z2) {
        return DistanceAndInLayer.m20027b(((z2 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f3)) << 32));
    }
}
