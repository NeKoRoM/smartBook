package com.yandex.div.core.state;

import androidx.viewpager2.widget.ViewPager2;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/state/UpdateStateChangePageCallback;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "mBlockId", "Lcom/yandex/div/core/state/DivViewState;", "mDivViewState", "<init>", "(Ljava/lang/String;Lcom/yandex/div/core/state/DivViewState;)V", "", C14170v8.h.f104147L, "", "onPageSelected", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "e", "Lcom/yandex/div/core/state/DivViewState;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UpdateStateChangePageCallback extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String mBlockId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivViewState mDivViewState;

    public UpdateStateChangePageCallback(String mBlockId, DivViewState mDivViewState) {
        Intrinsics.m151744j(mBlockId, "mBlockId");
        Intrinsics.m151744j(mDivViewState, "mDivViewState");
        this.mBlockId = mBlockId;
        this.mDivViewState = mDivViewState;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        super.onPageSelected(position);
        this.mDivViewState.m120597d(this.mBlockId, new PagerState(position));
    }
}
