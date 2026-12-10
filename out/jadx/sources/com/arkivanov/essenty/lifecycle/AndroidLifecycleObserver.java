package com.arkivanov.essenty.lifecycle;

import androidx.p504lifecycle.DefaultLifecycleObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/AndroidLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "delegate", "Lkotlin/Function0;", "", "onDestroy", "<init>", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "r", "(Landroidx/lifecycle/LifecycleOwner;)V", CampaignEx.JSON_KEY_AD_Q, "g", "i", "K", TtmlNode.TAG_P, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "c", "Lkotlin/jvm/functions/Function0;", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class AndroidLifecycleObserver implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lifecycle.Callbacks delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 onDestroy;

    public AndroidLifecycleObserver(Lifecycle.Callbacks delegate, Function0 onDestroy) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(onDestroy, "onDestroy");
        this.delegate = delegate;
        this.onDestroy = onDestroy;
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: K */
    public void mo17045K(androidx.p504lifecycle.LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        this.delegate.onStop();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: g */
    public void mo17047g(androidx.p504lifecycle.LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        this.delegate.onResume();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: i */
    public void mo17048i(androidx.p504lifecycle.LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        this.delegate.onPause();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: p */
    public void mo17052p(androidx.p504lifecycle.LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        this.delegate.onDestroy();
        this.onDestroy.invoke();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: q */
    public void mo17053q(androidx.p504lifecycle.LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        this.delegate.onStart();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: r */
    public void mo17054r(androidx.p504lifecycle.LifecycleOwner owner) {
        Intrinsics.m151744j(owner, "owner");
        this.delegate.onCreate();
    }
}
