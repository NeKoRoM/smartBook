package androidx.p507navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.navigation.ActivityKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/app/Activity;", "", "viewId", "Landroidx/navigation/NavController;", "a", "(Landroid/app/Activity;I)Landroidx/navigation/NavController;", "navigation-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Activity {
    /* JADX INFO: renamed from: a */
    public static final NavController m38500a(android.app.Activity activity, int i3) {
        Intrinsics.m151744j(activity, "<this>");
        return Navigation.m38971b(activity, i3);
    }
}
