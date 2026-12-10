package com.p346my.target;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: com.my.target.h8 */
/* JADX INFO: loaded from: classes12.dex */
public interface InterfaceC17828h8 {

    /* JADX INFO: renamed from: com.my.target.h8$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116940a(int i3, Context context);

        /* JADX INFO: renamed from: a */
        void mo116941a(View view, int i3, int i4);

        /* JADX INFO: renamed from: a */
        void mo116942a(int[] iArr, Context context);
    }

    void dispose();

    Parcelable getState();

    int[] getVisibleCardNumbers();

    void restoreState(Parcelable parcelable);

    void setPromoCardSliderListener(a aVar);
}
