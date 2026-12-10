package com.p346my.target;

import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.my.target.t5 */
/* JADX INFO: loaded from: classes8.dex */
public class C18041t5 extends RecyclerView {

    /* JADX INFO: renamed from: a */
    public a f129180a;

    /* JADX INFO: renamed from: com.my.target.t5$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo116856b();
    }

    public C18041t5(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i3) {
        a aVar;
        super.onScrollStateChanged(i3);
        if (i3 == 0 && (aVar = this.f129180a) != null) {
            aVar.mo116856b();
        }
    }

    public void setMoveStopListener(@Nullable a aVar) {
        this.f129180a = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i3, int i4) {
        super.smoothScrollBy(i3, i4, new AccelerateDecelerateInterpolator());
    }
}
