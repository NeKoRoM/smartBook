package com.applovin.impl.adview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.applovin.impl.adview.e */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4145e extends View {

    /* JADX INFO: renamed from: a */
    protected float f53002a;

    /* JADX INFO: renamed from: b */
    protected final Context f53003b;

    /* JADX INFO: renamed from: com.applovin.impl.adview.e$a */
    /* JADX INFO: loaded from: classes3.dex */
    public enum a {
        WHITE_ON_BLACK(0),
        WHITE_ON_TRANSPARENT(1),
        INVISIBLE(2),
        TRANSPARENT_SKIP(3);


        /* JADX INFO: renamed from: a */
        private final int f53009a;

        a(int i3) {
            this.f53009a = i3;
        }

        /* JADX INFO: renamed from: b */
        public int m45997b() {
            return this.f53009a;
        }
    }

    protected AbstractC4145e(Context context) {
        super(context);
        this.f53002a = 1.0f;
        this.f53003b = context;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4145e m45994a(a aVar, Context context) {
        if (aVar.equals(a.INVISIBLE)) {
            return new C4151h(context);
        }
        if (aVar.equals(a.WHITE_ON_TRANSPARENT)) {
            return new C4153i(context);
        }
        return aVar.equals(a.TRANSPARENT_SKIP) ? new C4155j(context) : new C4161n(context);
    }

    /* JADX INFO: renamed from: a */
    public void mo45995a(int i3) {
        setViewScale(i3 / 30.0f);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) getSize();
            layoutParams.height = (int) getSize();
        }
    }

    public float getSize() {
        return this.f53002a * 30.0f;
    }

    public abstract a getStyle();

    public void setViewScale(float f3) {
        this.f53002a = f3;
    }
}
