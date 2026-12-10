package com.monetization.ads.mediation.banner;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.impl.C22170o9;
import com.yandex.mobile.ads.impl.ms1;
import com.yandex.mobile.ads.impl.vh1;
import com.yandex.mobile.ads.impl.wh1;
import com.yandex.mobile.ads.impl.zk0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.mediation.banner.d */
/* JADX INFO: loaded from: classes11.dex */
public final class C17674d {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty<Object>[] f127728d = {C22170o9.m139387a(C17674d.class, "adView", "getAdView()Landroid/view/ViewGroup;", 0)};

    /* JADX INFO: renamed from: a */
    @Nullable
    private final ms1 f127729a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f127730b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f127731c;

    /* JADX INFO: renamed from: com.monetization.ads.mediation.banner.d$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116364a();
    }

    public C17674d(@Nullable zk0 zk0Var, @Nullable ms1 ms1Var) {
        this.f127729a = ms1Var;
        this.f127731c = wh1.m142438a(zk0Var);
    }

    /* JADX INFO: renamed from: a */
    public static final ViewGroup m116367a(C17674d c17674d) {
        return (ViewGroup) c17674d.f127731c.getValue(c17674d, f127728d[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m116368a(C17674d this$0, View contentView, a contentViewShowListener) {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(contentView, "$contentView");
        Intrinsics.m151744j(contentViewShowListener, "$contentViewShowListener");
        ViewGroup viewGroup = (ViewGroup) this$0.f127731c.getValue(this$0, f127728d[0]);
        if (viewGroup != null && viewGroup.indexOfChild(contentView) == -1) {
            ms1 ms1Var = this$0.f127729a;
            if (ms1Var == null) {
                layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            } else {
                int height = ms1Var.getHeight();
                float f3 = Resources.getSystem().getDisplayMetrics().density;
                if (height >= 0) {
                    height = MathKt.m151831d(height * f3);
                }
                int width = this$0.f127729a.getWidth();
                float f4 = Resources.getSystem().getDisplayMetrics().density;
                if (width >= 0) {
                    width = MathKt.m151831d(width * f4);
                }
                contentView.measure(0, 0);
                int measuredHeight = contentView.getMeasuredHeight();
                layoutParams = new RelativeLayout.LayoutParams(Math.min(width, contentView.getMeasuredWidth()), Math.min(height, measuredHeight));
            }
            layoutParams.addRule(13);
            viewGroup.addView(contentView, layoutParams);
            viewGroup.setVisibility(0);
            contentView.setVisibility(0);
        }
        contentView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC17675e(this$0, contentView, contentViewShowListener));
    }

    /* JADX INFO: renamed from: a */
    public final void m116371a(@NotNull final View contentView, @NotNull final a contentViewShowListener) {
        Intrinsics.m151744j(contentView, "contentView");
        Intrinsics.m151744j(contentViewShowListener, "contentViewShowListener");
        this.f127730b.post(new Runnable() { // from class: com.monetization.ads.mediation.banner.f
            @Override // java.lang.Runnable
            public final void run() {
                C17674d.m116368a(this.f127735b, contentView, contentViewShowListener);
            }
        });
    }
}
