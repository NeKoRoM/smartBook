package com.kursx.smartbook.translation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.kursx.smartbook.shared.view.ViewPagerAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001%B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010#\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001dj\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, m150671d2 = {"Lcom/kursx/smartbook/translation/TranslationViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "n0", "Z", "getAutoHeight", "()Z", "setAutoHeight", "(Z)V", "autoHeight", "o0", "I", "getMaxHeight", "()I", "setMaxHeight", "(I)V", "maxHeight", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "p0", "Ljava/util/ArrayList;", "getHeights", "()Ljava/util/ArrayList;", "heights", "q0", "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslationViewPager extends ViewPager {

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private boolean autoHeight;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private int maxHeight;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private final ArrayList heights;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TranslationViewPager(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        this.autoHeight = true;
        ArrayList arrayList = new ArrayList();
        this.heights = arrayList;
        arrayList.add(null);
        arrayList.add(null);
        arrayList.add(null);
        arrayList.add(null);
        arrayList.add(null);
        arrayList.add(null);
        mo41303c(new ViewPager.OnPageChangeListener() { // from class: com.kursx.smartbook.translation.TranslationViewPager$special$$inlined$addOnPageChangeListener$default$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: b */
            public void mo41264b(int position) {
                this.f120102a.requestLayout();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: c */
            public void mo41265c(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: d */
            public void mo41266d(int state) {
            }
        });
    }

    public final boolean getAutoHeight() {
        return this.autoHeight;
    }

    @NotNull
    public final ArrayList<Integer> getHeights() {
        return this.heights;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iIntValue;
        if (!this.autoHeight) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            Intrinsics.m151743i(childAt, "getChildAt(...)");
            childAt.measure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = childAt.getMeasuredHeight();
            int currentItem = getCurrentItem() == 0 ? i3 : (getCurrentItem() + i3) - 1;
            if (CollectionsKt.m151154x0(this.heights, currentItem) != null) {
                Object obj = this.heights.get(currentItem);
                Intrinsics.m151741g(obj);
                if (((Number) obj).intValue() < measuredHeight) {
                    this.heights.set(currentItem, Integer.valueOf(childAt.getMeasuredHeight()));
                }
            } else {
                this.heights.set(currentItem, Integer.valueOf(childAt.getMeasuredHeight()));
            }
        }
        if (getChildCount() == 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        PagerAdapter adapter = getAdapter();
        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.kursx.smartbook.shared.view.ViewPagerAdapter<*>");
        Object tag = ((View) ((ViewPagerAdapter) adapter).getPages().get(getCurrentItem())).getTag(com.kursx.smartbook.shared.R.id.f117438v);
        if (Intrinsics.m151739e(tag, "CONTEXT")) {
            Object obj2 = this.heights.get(getCurrentItem());
            Intrinsics.m151741g(obj2);
            int iMin = Math.min(((Number) obj2).intValue(), this.maxHeight);
            Object obj3 = this.heights.get(0);
            Intrinsics.m151741g(obj3);
            iIntValue = Math.max(((Number) obj3).intValue(), iMin);
        } else if (Intrinsics.m151739e(tag, "DEFINITIONS")) {
            Object obj4 = this.heights.get(getCurrentItem());
            Intrinsics.m151741g(obj4);
            int iIntValue2 = ((Number) obj4).intValue();
            Object obj5 = this.heights.get(0);
            Intrinsics.m151741g(obj5);
            iIntValue = Math.max(iIntValue2, ((Number) obj5).intValue());
        } else {
            Object obj6 = this.heights.get(0);
            Intrinsics.m151741g(obj6);
            iIntValue = ((Number) obj6).intValue();
        }
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(iIntValue, this.maxHeight), 1073741824));
    }

    public final void setAutoHeight(boolean z2) {
        this.autoHeight = z2;
    }

    public final void setMaxHeight(int i3) {
        this.maxHeight = i3;
    }
}
