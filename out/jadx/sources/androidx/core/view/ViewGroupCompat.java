package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewGroupCompat {

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28095a(ViewGroup viewGroup) {
            return viewGroup.getNestedScrollAxes();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m28096b(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28097c(ViewGroup viewGroup, boolean z2) {
            viewGroup.setTransitionGroup(z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28094a(ViewGroup viewGroup) {
        return Api21Impl.m28096b(viewGroup);
    }
}
