package ru.yoomoney.sdk.gui.widget.pager;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/pager/ViewPager2AttacherPagerIndicator;", "Lru/yoomoney/sdk/gui/widget/pager/AttacherPagerIndicator;", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "<init>", "(Landroidx/viewpager2/widget/ViewPager2;)V", "", "getCount", "()I", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;)V", C14170v8.h.f104147L, "a", "(I)V", "Landroidx/viewpager2/widget/ViewPager2;", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ViewPager2AttacherPagerIndicator implements AttacherPagerIndicator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewPager2 viewPager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ScrollListener listener;

    public ViewPager2AttacherPagerIndicator(ViewPager2 viewPager) {
        Intrinsics.m151744j(viewPager, "viewPager");
        this.viewPager = viewPager;
        viewPager.m41398h(new ViewPager2.OnPageChangeCallback() { // from class: ru.yoomoney.sdk.gui.widget.pager.ViewPager2AttacherPagerIndicator.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                ScrollListener scrollListener = ViewPager2AttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166489c(state);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                ScrollListener scrollListener = ViewPager2AttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166488b(position, positionOffset);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ScrollListener scrollListener = ViewPager2AttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166487a(position);
                }
            }
        });
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.AttacherPagerIndicator
    /* JADX INFO: renamed from: a */
    public void mo166474a(int position) {
        this.viewPager.setCurrentItem(position);
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.AttacherPagerIndicator
    /* JADX INFO: renamed from: b */
    public void mo166475b(ScrollListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listener = listener;
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.AttacherPagerIndicator
    public int getCount() {
        RecyclerView.Adapter adapter = this.viewPager.getAdapter();
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }
}
