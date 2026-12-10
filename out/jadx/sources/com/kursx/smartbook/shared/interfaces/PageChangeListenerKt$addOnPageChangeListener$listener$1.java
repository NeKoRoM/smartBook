package com.kursx.smartbook.shared.interfaces;

import androidx.viewpager.widget.ViewPager;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"com/kursx/smartbook/shared/interfaces/PageChangeListenerKt$addOnPageChangeListener$listener$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "", C14170v8.h.f104147L, "", "positionOffset", "positionOffsetPixels", "", "c", "(IFI)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class PageChangeListenerKt$addOnPageChangeListener$listener$1 implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Function3 f118249a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f118250b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f118251c;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: b */
    public void mo41264b(int position) {
        this.f118250b.invoke(Integer.valueOf(position));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: c */
    public void mo41265c(int position, float positionOffset, int positionOffsetPixels) {
        this.f118249a.invoke(Integer.valueOf(position), Float.valueOf(positionOffset), Integer.valueOf(positionOffsetPixels));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: d */
    public void mo41266d(int state) {
        this.f118251c.invoke(Integer.valueOf(state));
    }
}
