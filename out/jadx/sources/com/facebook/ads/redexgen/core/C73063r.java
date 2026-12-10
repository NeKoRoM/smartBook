package com.facebook.ads.redexgen.core;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3r */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C73063r extends C7980FL {
    public static String[] A00 = {"4mrgyhu5NuMSfoRJ7wvth", "0QrbVGKHuGc2eSGsbm7N10peHve4GVgP", "Meba3O6SWeMBrZzPyfP10SBJe7jX", "3Oa5wanHMWuCrkjHvXNfwyLB0ZtCKHr4", "YOQh7xYBrfW2123ECT3lDkRgUFpenV07", "JuO7BKBrPjkMVs4", "5m", "UWhmaXdvjdchgK72Wd2HML9QO634NCpp"};

    public C73063r(C9237Zs c9237Zs) {
        super(c9237Zs);
        setCarouselLayoutManager(c9237Zs);
    }

    public AbstractC8845TU getFullscreenCarouselRecyclerViewAdapter() {
        getAdapter();
        if (0 != 0) {
            getAdapter();
            return null;
        }
        if (A00[6].length() != 2) {
            throw new RuntimeException();
        }
        A00[2] = "XAsjP5XwQSgGjSaOGRXjEIyXW47w";
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.C7980FL
    public C9299at getLayoutManager() {
        return (C9299at) super.getLayoutManager();
    }

    public AbstractC73694t getOnScrollListener() {
        return new C8971VX(this);
    }

    private void setCarouselLayoutManager(C9237Zs c9237Zs) {
        C9299at c9299at = new C9299at(c9237Zs, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c9299at.A1R(true);
        }
        super.setLayoutManager(c9299at);
    }

    @Override // com.facebook.ads.redexgen.core.C7980FL
    public void setLayoutManager(AbstractC73644o abstractC73644o) {
    }
}
