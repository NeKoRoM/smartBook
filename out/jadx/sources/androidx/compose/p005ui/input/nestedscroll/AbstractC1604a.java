package androidx.compose.p005ui.input.nestedscroll;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.Velocity;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.compose.ui.input.nestedscroll.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1604a {
    /* JADX INFO: renamed from: a */
    public static Object m19255a(NestedScrollConnection nestedScrollConnection, long j3, long j4, Continuation continuation) {
        return m19259e(nestedScrollConnection, j3, j4, continuation);
    }

    /* JADX INFO: renamed from: b */
    public static long m19256b(NestedScrollConnection nestedScrollConnection, long j3, long j4, int i3) {
        return Offset.INSTANCE.m17474c();
    }

    /* JADX INFO: renamed from: c */
    public static Object m19257c(NestedScrollConnection nestedScrollConnection, long j3, Continuation continuation) {
        return m19260f(nestedScrollConnection, j3, continuation);
    }

    /* JADX INFO: renamed from: d */
    public static long m19258d(NestedScrollConnection nestedScrollConnection, long j3, int i3) {
        return Offset.INSTANCE.m17474c();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m19259e(NestedScrollConnection nestedScrollConnection, long j3, long j4, Continuation continuation) {
        return Velocity.m23685b(Velocity.INSTANCE.m23699a());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m19260f(NestedScrollConnection nestedScrollConnection, long j3, Continuation continuation) {
        return Velocity.m23685b(Velocity.INSTANCE.m23699a());
    }
}
