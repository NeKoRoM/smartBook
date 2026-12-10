package androidx.core.view;

import android.view.ViewStructure;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
public class ViewStructureCompat {

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28138a(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m28139b(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28140c(ViewStructure viewStructure, int i3, int i4, int i5, int i6, int i7, int i8) {
            viewStructure.setDimens(i3, i4, i5, i6, i7, i8);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28141d(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }
    }
}
