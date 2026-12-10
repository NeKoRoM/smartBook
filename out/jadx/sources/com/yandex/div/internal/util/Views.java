package com.yandex.div.internal.util;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class Views {

    /* JADX INFO: renamed from: a */
    private static final int[] f135726a = new int[2];

    public interface ViewProcessor {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewSideFlags {
    }

    /* JADX INFO: renamed from: a */
    public static View m123568a(View view, int i3) {
        View viewFindViewById = view.findViewById(i3);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalStateException("View with id [" + view.getResources().getResourceName(i3) + "] doesn't exist");
    }
}
