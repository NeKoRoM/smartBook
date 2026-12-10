package ru.yoomoney.sdk.gui.widget.pager;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/pager/ViewPagerAttacherPagerIndicator;", "Lru/yoomoney/sdk/gui/widget/pager/AttacherPagerIndicator;", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "<init>", "(Landroidx/viewpager/widget/ViewPager;)V", "", "getCount", "()I", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;)V", C14170v8.h.f104147L, "a", "(I)V", "Landroidx/viewpager/widget/ViewPager;", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ViewPagerAttacherPagerIndicator implements AttacherPagerIndicator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewPager viewPager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ScrollListener listener;

    public ViewPagerAttacherPagerIndicator(ViewPager viewPager) {
        Intrinsics.m151744j(viewPager, "viewPager");
        this.viewPager = viewPager;
        viewPager.mo41303c(new ViewPager.OnPageChangeListener() { // from class: ru.yoomoney.sdk.gui.widget.pager.ViewPagerAttacherPagerIndicator.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: b */
            public void mo41264b(int position) {
                ScrollListener scrollListener = ViewPagerAttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166487a(position);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: c */
            public void mo41265c(int position, float positionOffset, int positionOffsetPixels) {
                ScrollListener scrollListener = ViewPagerAttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166488b(position, positionOffset);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /* JADX INFO: renamed from: d */
            public void mo41266d(int state) {
                ScrollListener scrollListener = ViewPagerAttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166489c(state);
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
        PagerAdapter adapter = this.viewPager.getAdapter();
        if (adapter != null) {
            return adapter.getCount();
        }
        return 0;
    }
}
