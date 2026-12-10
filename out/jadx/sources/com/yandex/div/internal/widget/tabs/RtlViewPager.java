package com.yandex.div.internal.widget.tabs;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.util.ViewsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001:\u0001 B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R8\u0010\u001f\u001a&\u0012\u0004\u0012\u00020\u0013\u0012\b\u0012\u00060\u001bR\u00020\u00000\u001aj\u0012\u0012\u0004\u0012\u00020\u0013\u0012\b\u0012\u00060\u001bR\u00020\u0000`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/internal/widget/tabs/RtlViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getCurrentItem", "()I", C14170v8.h.f104147L, "", "smoothScroll", "", "O", "(IZ)V", "setCurrentItem", "(I)V", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c", "(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V", "K", "g", "()V", "Ljava/util/HashMap;", "Lcom/yandex/div/internal/widget/tabs/RtlViewPager$ReversingOnPageChangeListener;", "Lkotlin/collections/HashMap;", "n0", "Ljava/util/HashMap;", "pageChangeListeners", "ReversingOnPageChangeListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class RtlViewPager extends ViewPager {

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final HashMap pageChangeListeners;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/internal/widget/tabs/RtlViewPager$ReversingOnPageChangeListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/yandex/div/internal/widget/tabs/RtlViewPager;Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V", "", "pos", "", "posOffset", "posOffsetPixels", "", "c", "(IFI)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public final class ReversingOnPageChangeListener implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ViewPager.OnPageChangeListener listener;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RtlViewPager f136234b;

        public ReversingOnPageChangeListener(RtlViewPager rtlViewPager, ViewPager.OnPageChangeListener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f136234b = rtlViewPager;
            this.listener = listener;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: b */
        public void mo41264b(int pos) {
            PagerAdapter adapter = RtlViewPager.super.getAdapter();
            if (ViewsKt.m120822f(this.f136234b) && adapter != null) {
                pos = (adapter.getCount() - pos) - 1;
            }
            this.listener.mo41264b(pos);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int pos, float posOffset, int posOffsetPixels) {
            PagerAdapter adapter = RtlViewPager.super.getAdapter();
            if (ViewsKt.m120822f(this.f136234b) && adapter != null) {
                int count = adapter.getCount();
                int width = ((int) (this.f136234b.getWidth() * (1 - adapter.getPageWidth(pos)))) + posOffsetPixels;
                while (pos < count && width > 0) {
                    pos++;
                    width -= (int) (this.f136234b.getWidth() * adapter.getPageWidth(pos));
                }
                pos = (count - pos) - 1;
                posOffsetPixels = -width;
                posOffset = posOffsetPixels / (this.f136234b.getWidth() * adapter.getPageWidth(pos));
            }
            this.listener.mo41265c(pos, posOffset, posOffsetPixels);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int state) {
            this.listener.mo41266d(state);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        this.pageChangeListeners = new HashMap();
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* JADX INFO: renamed from: K */
    public void mo41293K(ViewPager.OnPageChangeListener listener) {
        Intrinsics.m151744j(listener, "listener");
        ReversingOnPageChangeListener reversingOnPageChangeListener = (ReversingOnPageChangeListener) this.pageChangeListeners.remove(listener);
        if (reversingOnPageChangeListener != null) {
            super.mo41293K(reversingOnPageChangeListener);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* JADX INFO: renamed from: O */
    public void mo41294O(int position, boolean smoothScroll) {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && ViewsKt.m120822f(this)) {
            position = (adapter.getCount() - position) - 1;
        }
        super.mo41294O(position, smoothScroll);
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* JADX INFO: renamed from: c */
    public void mo41303c(ViewPager.OnPageChangeListener listener) {
        Intrinsics.m151744j(listener, "listener");
        ReversingOnPageChangeListener reversingOnPageChangeListener = new ReversingOnPageChangeListener(this, listener);
        this.pageChangeListeners.put(listener, reversingOnPageChangeListener);
        super.mo41303c(reversingOnPageChangeListener);
    }

    @Override // androidx.viewpager.widget.ViewPager
    /* JADX INFO: renamed from: g */
    public void mo41306g() {
        super.mo41306g();
        this.pageChangeListeners.clear();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        int currentItem = super.getCurrentItem();
        PagerAdapter adapter = super.getAdapter();
        return (adapter == null || !ViewsKt.m120822f(this)) ? currentItem : (adapter.getCount() - currentItem) - 1;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int position) {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && ViewsKt.m120822f(this)) {
            position = (adapter.getCount() - position) - 1;
        }
        super.setCurrentItem(position);
    }
}
