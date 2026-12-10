package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class tt1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22558ug f158934a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22842yi f158935b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ut1 f158936c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final mf0 f158937d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Bitmap f158938e;

    public tt1(@NotNull C22558ug axisBackgroundColorProvider, @NotNull C22842yi bestSmartCenterProvider, @NotNull ut1 smartCenterMatrixScaler, @NotNull mf0 imageValue, @NotNull Bitmap bitmap) {
        Intrinsics.m151744j(axisBackgroundColorProvider, "axisBackgroundColorProvider");
        Intrinsics.m151744j(bestSmartCenterProvider, "bestSmartCenterProvider");
        Intrinsics.m151744j(smartCenterMatrixScaler, "smartCenterMatrixScaler");
        Intrinsics.m151744j(imageValue, "imageValue");
        Intrinsics.m151744j(bitmap, "bitmap");
        this.f158934a = axisBackgroundColorProvider;
        this.f158935b = bestSmartCenterProvider;
        this.f158936c = smartCenterMatrixScaler;
        this.f158937d = imageValue;
        this.f158938e = bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141178a(tt1 this$0, RectF viewRect, ImageView view) {
        C22693wg c22693wgM142559a;
        ot1 ot1VarM142560b;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(viewRect, "$viewRect");
        Intrinsics.m151744j(view, "$view");
        this$0.getClass();
        if (viewRect.height() == 0.0f) {
            return;
        }
        C22558ug c22558ug = this$0.f158934a;
        mf0 imageValue = this$0.f158937d;
        c22558ug.getClass();
        Intrinsics.m151744j(imageValue, "imageValue");
        wt1 wt1VarM138869d = imageValue.m138869d();
        if (wt1VarM138869d != null && (c22693wgM142559a = wt1VarM138869d.m142559a()) != null) {
            boolean z2 = false;
            boolean z3 = (c22693wgM142559a.m142427a() == null || c22693wgM142559a.m142430d() == null || !Intrinsics.m151739e(c22693wgM142559a.m142427a(), c22693wgM142559a.m142430d())) ? false : true;
            if (c22693wgM142559a.m142428b() != null && c22693wgM142559a.m142429c() != null && Intrinsics.m151739e(c22693wgM142559a.m142428b(), c22693wgM142559a.m142429c())) {
                z2 = true;
            }
            if (z3 || z2) {
                C22558ug c22558ug2 = this$0.f158934a;
                mf0 mf0Var = this$0.f158937d;
                c22558ug2.getClass();
                String strM141410a = C22558ug.m141410a(viewRect, mf0Var);
                wt1 wt1VarM138869d2 = this$0.f158937d.m138869d();
                if (wt1VarM138869d2 == null || (ot1VarM142560b = wt1VarM138869d2.m142560b()) == null) {
                    return;
                }
                if (strM141410a != null) {
                    this$0.f158936c.m141769a(view, this$0.f158938e, ot1VarM142560b, strM141410a);
                    return;
                } else {
                    this$0.f158936c.m141768a(view, this$0.f158938e, ot1VarM142560b);
                    return;
                }
            }
        }
        ot1 ot1VarM143255a = this$0.f158935b.m143255a(viewRect, this$0.f158937d);
        if (ot1VarM143255a != null) {
            this$0.f158936c.m141768a(view, this$0.f158938e, ot1VarM143255a);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(@Nullable View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        final ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        if (imageView == null) {
            return;
        }
        boolean z2 = (i5 - i3 == i9 - i7 && i6 - i4 == i10 - i8) ? false : true;
        boolean z3 = (i6 == i4 || i3 == i5) ? false : true;
        if (z2 && z3) {
            final RectF rectF = new RectF(0.0f, 0.0f, imageView.getWidth(), imageView.getHeight());
            imageView.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.pt2
                @Override // java.lang.Runnable
                public final void run() {
                    tt1.m141178a(this.f156869b, rectF, imageView);
                }
            });
        }
    }
}
