package androidx.window.sidecar;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/window/layout/EmptyDecorator;", "Landroidx/window/layout/WindowInfoTrackerDecorator;", "<init>", "()V", "Landroidx/window/layout/WindowInfoTracker;", "tracker", "a", "(Landroidx/window/layout/WindowInfoTracker;)Landroidx/window/layout/WindowInfoTracker;", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
final class EmptyDecorator implements WindowInfoTrackerDecorator {

    /* JADX INFO: renamed from: a */
    public static final EmptyDecorator f48536a = new EmptyDecorator();

    private EmptyDecorator() {
    }

    @Override // androidx.window.sidecar.WindowInfoTrackerDecorator
    /* JADX INFO: renamed from: a */
    public WindowInfoTracker mo41693a(WindowInfoTracker tracker) {
        Intrinsics.m151744j(tracker, "tracker");
        return tracker;
    }
}
