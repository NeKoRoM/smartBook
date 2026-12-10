package com.monetization.ads.nativeads.view.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.yandex.mobile.ads.C21220R;
import com.yandex.mobile.ads.impl.a20;
import com.yandex.mobile.ads.impl.un1;
import com.yandex.mobile.ads.impl.v00;
import com.yandex.mobile.ads.impl.wp1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0011B+\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0013J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\u0014"}, m150671d2 = {"Lcom/monetization/ads/nativeads/view/pager/MultiBannerControlsContainer;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnClickLeftButtonListener", "(Landroid/view/View$OnClickListener;)V", "setOnClickRightButtonListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class MultiBannerControlsContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v00 f127810a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Lazy f127811b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final a20 f127812c;

    /* JADX INFO: renamed from: d */
    private boolean f127813d;

    /* JADX INFO: renamed from: com.monetization.ads.nativeads.view.pager.MultiBannerControlsContainer$a */
    /* JADX INFO: loaded from: classes8.dex */
    static final class C17684a extends Lambda implements Function0<Boolean> {
        C17684a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i3 = wp1.f160607l;
            wp1 wp1VarM142505a = wp1.C22708a.m142505a();
            Context context = MultiBannerControlsContainer.this.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
            return Boolean.valueOf((un1VarM142488a == null || un1VarM142488a.m141529d0()) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.nativeads.view.pager.MultiBannerControlsContainer$b */
    public static final class C17685b extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewPager2 f127815a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MultiBannerControlsContainer f127816b;

        C17685b(ViewPager2 viewPager2, MultiBannerControlsContainer multiBannerControlsContainer) {
            this.f127815a = viewPager2;
            this.f127816b = multiBannerControlsContainer;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i3) {
            RecyclerView.Adapter adapter = this.f127815a.getAdapter();
            this.f127816b.m116380a(i3, adapter != null ? adapter.getItemCount() : 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiBannerControlsContainer(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.f127810a = new v00();
        this.f127811b = LazyKt.m150666b(new C17684a());
        this.f127812c = new a20();
        this.f127813d = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiBannerControlsContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        this.f127810a = new v00();
        this.f127811b = LazyKt.m150666b(new C17684a());
        this.f127812c = new a20();
        this.f127813d = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiBannerControlsContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.f127810a = new v00();
        this.f127811b = LazyKt.m150666b(new C17684a());
        this.f127812c = new a20();
        this.f127813d = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiBannerControlsContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        Intrinsics.m151744j(context, "context");
        this.f127810a = new v00();
        this.f127811b = LazyKt.m150666b(new C17684a());
        this.f127812c = new a20();
        this.f127813d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m116380a(int i3, int i4) {
        View viewFindViewById = findViewById(C21220R.id.left_scroll_control_button);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        View viewFindViewById2 = findViewById(C21220R.id.right_scroll_control_button);
        ImageView imageView2 = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = findViewById(C21220R.id.dot_indicator);
        ImageView imageView3 = viewFindViewById3 instanceof ImageView ? (ImageView) viewFindViewById3 : null;
        if (!this.f127813d) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(8);
            return;
        }
        View viewFindViewById4 = findViewById(C21220R.id.dot_indicator);
        ImageView imageView4 = viewFindViewById4 instanceof ImageView ? (ImageView) viewFindViewById4 : null;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
            v00 v00Var = this.f127810a;
            Context context = getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            imageView4.setImageDrawable(v00Var.m141806a(context, i3, i4));
        }
        View viewFindViewById5 = findViewById(C21220R.id.left_scroll_control_button);
        ImageView imageView5 = viewFindViewById5 instanceof ImageView ? (ImageView) viewFindViewById5 : null;
        View viewFindViewById6 = findViewById(C21220R.id.right_scroll_control_button);
        ImageView imageView6 = viewFindViewById6 instanceof ImageView ? (ImageView) viewFindViewById6 : null;
        if (!((Boolean) this.f127811b.getValue()).booleanValue() || imageView5 == null || imageView6 == null) {
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            if (imageView6 == null) {
                return;
            }
            imageView6.setVisibility(8);
            return;
        }
        if (i3 == 0) {
            imageView5.setVisibility(8);
            imageView6.setVisibility(0);
        } else if (i3 == i4 - 1) {
            imageView5.setVisibility(0);
            imageView6.setVisibility(8);
        } else {
            imageView5.setVisibility(0);
            imageView6.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m116382a(MultiBannerControlsContainer this$0, View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        Intrinsics.m151744j(this$0, "this$0");
        if (view instanceof ViewPager2) {
            boolean z2 = this$0.f127813d;
            boolean zM133691a = this$0.f127812c.m133691a(view, i3, i4, i5, i6);
            this$0.f127813d = zM133691a;
            if (zM133691a != z2) {
                ViewPager2 viewPager2 = (ViewPager2) view;
                int currentItem = viewPager2.getCurrentItem();
                RecyclerView.Adapter adapter = viewPager2.getAdapter();
                this$0.m116380a(currentItem, adapter != null ? adapter.getItemCount() : 0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116384a(@NotNull ViewPager2 viewPager) {
        Intrinsics.m151744j(viewPager, "viewPager");
        viewPager.m41398h(new C17685b(viewPager, this));
        viewPager.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.monetization.ads.nativeads.view.pager.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                MultiBannerControlsContainer.m116382a(this.f127817b, view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        });
    }

    public final void setOnClickLeftButtonListener(@NotNull View.OnClickListener listener) {
        Intrinsics.m151744j(listener, "listener");
        View viewFindViewById = findViewById(C21220R.id.left_scroll_control_button);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        if (imageView != null) {
            imageView.setOnClickListener(listener);
        }
    }

    public final void setOnClickRightButtonListener(@NotNull View.OnClickListener listener) {
        Intrinsics.m151744j(listener, "listener");
        View viewFindViewById = findViewById(C21220R.id.right_scroll_control_button);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        if (imageView != null) {
            imageView.setOnClickListener(listener);
        }
    }
}
