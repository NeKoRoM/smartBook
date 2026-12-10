package com.yandex.div.core.view2.divs.widgets;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivViewVisitor;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Lcom/yandex/div/core/view2/divs/widgets/DivViewVisitor;Landroid/view/View;)V", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivViewVisitorKt {
    /* JADX INFO: renamed from: a */
    public static final void m122357a(DivViewVisitor divViewVisitor, View view) {
        Intrinsics.m151744j(divViewVisitor, "<this>");
        Intrinsics.m151744j(view, "view");
        if (view instanceof DivWrapLayout) {
            divViewVisitor.m122356s((DivWrapLayout) view);
            Iterator f180295a = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a.next());
            }
            return;
        }
        if (view instanceof DivFrameLayout) {
            divViewVisitor.m122341d((DivFrameLayout) view);
            Iterator f180295a2 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a2.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a2.next());
            }
            return;
        }
        if (view instanceof DivGridLayout) {
            divViewVisitor.m122343f((DivGridLayout) view);
            Iterator f180295a3 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a3.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a3.next());
            }
            return;
        }
        if (view instanceof DivLinearLayout) {
            divViewVisitor.m122346i((DivLinearLayout) view);
            Iterator f180295a4 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a4.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a4.next());
            }
            return;
        }
        if (view instanceof DivPagerView) {
            divViewVisitor.m122348k((DivPagerView) view);
            Iterator f180295a5 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a5.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a5.next());
            }
            return;
        }
        if (view instanceof DivRecyclerView) {
            divViewVisitor.m122349l((DivRecyclerView) view);
            Iterator f180295a6 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a6.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a6.next());
            }
            return;
        }
        if (view instanceof DivStateLayout) {
            divViewVisitor.m122353p((DivStateLayout) view);
            Iterator f180295a7 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a7.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a7.next());
            }
            return;
        }
        if (view instanceof DivTabsLayout) {
            divViewVisitor.m122354q((DivTabsLayout) view);
            Iterator f180295a8 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a8.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a8.next());
            }
            return;
        }
        if (view instanceof DivCustomWrapper) {
            divViewVisitor.mo122340c((DivCustomWrapper) view);
            Iterator f180295a9 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a9.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a9.next());
            }
            return;
        }
        if (view instanceof DivSeparatorView) {
            divViewVisitor.m122351n((DivSeparatorView) view);
            return;
        }
        if (view instanceof DivGifImageView) {
            divViewVisitor.m122342e((DivGifImageView) view);
            return;
        }
        if (view instanceof DivImageView) {
            divViewVisitor.m122344g((DivImageView) view);
            return;
        }
        if (view instanceof DivLineHeightTextView) {
            divViewVisitor.m122345h((DivLineHeightTextView) view);
            return;
        }
        if (view instanceof DivPagerIndicatorView) {
            divViewVisitor.m122347j((DivPagerIndicatorView) view);
            return;
        }
        if (view instanceof DivSliderView) {
            divViewVisitor.m122352o((DivSliderView) view);
            return;
        }
        if (view instanceof DivSelectView) {
            divViewVisitor.m122350m((DivSelectView) view);
            return;
        }
        if (view instanceof DivVideoView) {
            divViewVisitor.mo122355r((DivVideoView) view);
            return;
        }
        divViewVisitor.mo122339b(view);
        if (view instanceof ViewGroup) {
            Iterator f180295a10 = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a10.hasNext()) {
                m122357a(divViewVisitor, (View) f180295a10.next());
            }
        }
    }
}
