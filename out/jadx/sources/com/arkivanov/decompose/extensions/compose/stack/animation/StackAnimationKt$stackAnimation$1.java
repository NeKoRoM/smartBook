package com.arkivanov.decompose.extensions.compose.stack.animation;

import com.arkivanov.decompose.Child;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/Child$Created;", "it", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/Child$Created;)Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class StackAnimationKt$stackAnimation$1 extends Lambda implements Function1<Child.Created<Object, Object>, StackAnimator> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ StackAnimator f61337g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final StackAnimator invoke(Child.Created it) {
        Intrinsics.m151744j(it, "it");
        return this.f61337g;
    }
}
