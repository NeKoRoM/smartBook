package com.arkivanov.decompose;

import androidx.view.BackEventCompat;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/arkivanov/decompose/DelegateOnBackPressedCallback;", "Landroidx/activity/OnBackPressedCallback;", "", "g", "()V", "Landroidx/activity/BackEventCompat;", "backEvent", "i", "(Landroidx/activity/BackEventCompat;)V", "h", "f", "Landroidx/activity/OnBackPressedDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class DelegateOnBackPressedCallback extends OnBackPressedCallback {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final OnBackPressedDispatcher dispatcher;

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: f */
    public void mo291f() {
        this.dispatcher.m315k();
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: g */
    public void mo292g() {
        this.dispatcher.m318o();
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: h */
    public void mo293h(BackEventCompat backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        this.dispatcher.m316l(backEvent);
    }

    @Override // androidx.view.OnBackPressedCallback
    /* JADX INFO: renamed from: i */
    public void mo294i(BackEventCompat backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
        this.dispatcher.m317m(backEvent);
    }
}
